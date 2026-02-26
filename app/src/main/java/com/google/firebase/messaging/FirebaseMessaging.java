package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC2452e;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.tasks.Task;
import com.google.firebase.AbstractC11926b;
import com.google.firebase.C12096f;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.RequestDeduplicator;
import com.google.firebase.messaging.Store;
import d00.AbstractC13910m;
import h40.AbstractC15040a;
import h40.InterfaceC15041b;
import h40.InterfaceC15043d;
import i10.AbstractC15274l;
import i10.C15270j;
import i10.InterfaceC15264g;
import i10.InterfaceC15268i;
import j40.InterfaceC17431a;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import k40.InterfaceC17676b;
import l40.InterfaceC18858g;
import o00.ThreadFactoryC19536b;
import p30.InterfaceC20048a;
import p315j$.util.Objects;
import p797yy.InterfaceC23277i;

/* loaded from: classes.dex */
public class FirebaseMessaging {
    private static final String EXTRA_DUMMY_P_INTENT = "app";
    static final String GMS_PACKAGE = "com.google.android.gms";

    @Deprecated
    public static final String INSTANCE_ID_SCOPE = "FCM";
    private static final long MIN_DELAY_SEC = 30;
    private static final String SEND_INTENT_ACTION = "com.google.android.gcm.intent.SEND";
    private static final String SUBTYPE_DEFAULT = "";
    static final String TAG = "FirebaseMessaging";

    @GuardedBy
    private static Store store;

    @GuardedBy
    @VisibleForTesting
    static ScheduledExecutorService syncExecutor;
    private final AutoInit autoInit;
    private final Context context;
    private final Executor fileExecutor;
    private final C12096f firebaseApp;
    private final GmsRpc gmsRpc;

    @Nullable
    private final InterfaceC17431a iid;
    private final Executor initExecutor;
    private final Application.ActivityLifecycleCallbacks lifecycleCallbacks;
    private final Metadata metadata;
    private final RequestDeduplicator requestDeduplicator;

    @GuardedBy
    private boolean syncScheduledOrRunning;
    private final Task topicsSubscriberTask;
    private static final long MAX_DELAY_SEC = TimeUnit.HOURS.toSeconds(8);

    @VisibleForTesting
    static InterfaceC17676b transportFactory = new InterfaceC17676b() { // from class: com.google.firebase.messaging.o
        @Override // k40.InterfaceC17676b
        public final Object get() {
            return FirebaseMessaging.m43648f();
        }
    };

    public class AutoInit {
        private static final String AUTO_INIT_PREF = "auto_init";
        private static final String FCM_PREFERENCES = "com.google.firebase.messaging";
        private static final String MANIFEST_METADATA_AUTO_INIT_ENABLED = "firebase_messaging_auto_init_enabled";

        @Nullable
        @GuardedBy
        private Boolean autoInitEnabled;

        @Nullable
        @GuardedBy
        private InterfaceC15041b dataCollectionDefaultChangeEventHandler;

        @GuardedBy
        private boolean initialized;
        private final InterfaceC15043d subscriber;

        public AutoInit(InterfaceC15043d interfaceC15043d) {
            this.subscriber = interfaceC15043d;
        }

        /* renamed from: a */
        public static /* synthetic */ void m43656a(AutoInit autoInit, AbstractC15040a abstractC15040a) {
            if (autoInit.isEnabled()) {
                FirebaseMessaging.this.startSyncIfNecessary();
            }
        }

        @Nullable
        private Boolean readEnabled() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextM43498l = FirebaseMessaging.this.firebaseApp.m43498l();
            SharedPreferences sharedPreferences = contextM43498l.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains(AUTO_INIT_PREF)) {
                return Boolean.valueOf(sharedPreferences.getBoolean(AUTO_INIT_PREF, false));
            }
            try {
                PackageManager packageManager = contextM43498l.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextM43498l.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey(MANIFEST_METADATA_AUTO_INIT_ENABLED)) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean(MANIFEST_METADATA_AUTO_INIT_ENABLED));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        public synchronized void initialize() {
            try {
                if (this.initialized) {
                    return;
                }
                Boolean enabled = readEnabled();
                this.autoInitEnabled = enabled;
                if (enabled == null) {
                    InterfaceC15041b interfaceC15041b = new InterfaceC15041b() { // from class: com.google.firebase.messaging.x
                        @Override // h40.InterfaceC15041b
                        /* renamed from: a */
                        public final void mo43670a(AbstractC15040a abstractC15040a) {
                            FirebaseMessaging.AutoInit.m43656a(this.f36597a, abstractC15040a);
                        }
                    };
                    this.dataCollectionDefaultChangeEventHandler = interfaceC15041b;
                    this.subscriber.mo43055a(AbstractC11926b.class, interfaceC15041b);
                }
                this.initialized = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public synchronized boolean isEnabled() {
            Boolean bool;
            try {
                initialize();
                bool = this.autoInitEnabled;
            } catch (Throwable th2) {
                throw th2;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.firebaseApp.m43503v();
        }

        public synchronized void setEnabled(boolean z11) {
            try {
                initialize();
                InterfaceC15041b interfaceC15041b = this.dataCollectionDefaultChangeEventHandler;
                if (interfaceC15041b != null) {
                    this.subscriber.mo43057c(AbstractC11926b.class, interfaceC15041b);
                    this.dataCollectionDefaultChangeEventHandler = null;
                }
                SharedPreferences.Editor editorEdit = FirebaseMessaging.this.firebaseApp.m43498l().getSharedPreferences("com.google.firebase.messaging", 0).edit();
                editorEdit.putBoolean(AUTO_INIT_PREF, z11);
                editorEdit.apply();
                if (z11) {
                    FirebaseMessaging.this.startSyncIfNecessary();
                }
                this.autoInitEnabled = Boolean.valueOf(z11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public FirebaseMessaging(C12096f c12096f, @Nullable InterfaceC17431a interfaceC17431a, InterfaceC17676b interfaceC17676b, InterfaceC17676b interfaceC17676b2, InterfaceC18858g interfaceC18858g, InterfaceC17676b interfaceC17676b3, InterfaceC15043d interfaceC15043d) {
        this(c12096f, interfaceC17431a, interfaceC17676b, interfaceC17676b2, interfaceC18858g, interfaceC17676b3, interfaceC15043d, new Metadata(c12096f.m43498l()));
    }

    /* renamed from: b */
    public static /* synthetic */ Task m43644b(FirebaseMessaging firebaseMessaging, String str, Store.Token token, String str2) {
        getStore(firebaseMessaging.context).saveToken(firebaseMessaging.getSubtype(), str, str2, firebaseMessaging.metadata.getAppVersionCode());
        if (token == null || !str2.equals(token.token)) {
            firebaseMessaging.lambda$new$1(str2);
        }
        return AbstractC15274l.m53186e(str2);
    }

    /* renamed from: c */
    public static /* synthetic */ void m43645c(FirebaseMessaging firebaseMessaging) {
        if (firebaseMessaging.isAutoInitEnabled()) {
            firebaseMessaging.startSyncIfNecessary();
        }
    }

    @VisibleForTesting
    public static synchronized void clearStoreForTest() {
        store = null;
    }

    public static void clearTransportFactoryForTest() {
        transportFactory = new InterfaceC17676b() { // from class: com.google.firebase.messaging.n
            @Override // k40.InterfaceC17676b
            public final Object get() {
                return FirebaseMessaging.m43651i();
            }
        };
    }

    /* renamed from: d */
    public static /* synthetic */ void m43646d(FirebaseMessaging firebaseMessaging, C15270j c15270j) {
        firebaseMessaging.getClass();
        try {
            c15270j.m53169c(firebaseMessaging.blockingGetToken());
        } catch (Exception e11) {
            c15270j.m53168b(e11);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ InterfaceC23277i m43648f() {
        return null;
    }

    @NonNull
    public static synchronized FirebaseMessaging getInstance() {
        return getInstance(C12096f.m43488m());
    }

    @NonNull
    private static synchronized Store getStore(Context context) {
        try {
            if (store == null) {
                store = new Store(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return store;
    }

    private String getSubtype() {
        return "[DEFAULT]".equals(this.firebaseApp.m43499o()) ? "" : this.firebaseApp.m43501q();
    }

    @Nullable
    public static InterfaceC23277i getTransportFactory() {
        return (InterfaceC23277i) transportFactory.get();
    }

    /* renamed from: h */
    public static /* synthetic */ void m43650h(FirebaseMessaging firebaseMessaging, CloudMessage cloudMessage) {
        firebaseMessaging.getClass();
        if (cloudMessage != null) {
            MessagingAnalytics.logNotificationReceived(cloudMessage.m33975i());
            firebaseMessaging.handleProxiedNotificationData();
        }
    }

    private void handleProxiedNotificationData() {
        this.gmsRpc.getProxyNotificationData().mo37724h(this.initExecutor, new InterfaceC15264g() { // from class: com.google.firebase.messaging.t
            @Override // i10.InterfaceC15264g
            public final void onSuccess(Object obj) {
                FirebaseMessaging.m43650h(this.f36590a, (CloudMessage) obj);
            }
        });
    }

    /* renamed from: i */
    public static /* synthetic */ InterfaceC23277i m43651i() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initializeProxyNotifications() {
        ProxyNotificationInitializer.initialize(this.context);
        ProxyNotificationPreferences.setProxyRetention(this.context, this.gmsRpc, shouldRetainProxyNotifications());
        if (shouldRetainProxyNotifications()) {
            handleProxiedNotificationData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: invokeOnTokenRefresh, reason: merged with bridge method [inline-methods] */
    public void lambda$new$1(String str) {
        if ("[DEFAULT]".equals(this.firebaseApp.m43499o())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                this.firebaseApp.m43499o();
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new FcmBroadcastProcessor(this.context).process(intent);
        }
    }

    /* renamed from: k */
    public static /* synthetic */ void m43653k(FirebaseMessaging firebaseMessaging, TopicsSubscriber topicsSubscriber) {
        if (firebaseMessaging.isAutoInitEnabled()) {
            topicsSubscriber.startTopicsSyncIfNecessary();
        }
    }

    /* renamed from: m */
    public static /* synthetic */ void m43655m(FirebaseMessaging firebaseMessaging, C15270j c15270j) {
        firebaseMessaging.getClass();
        try {
            AbstractC15274l.m53182a(firebaseMessaging.gmsRpc.deleteToken());
            getStore(firebaseMessaging.context).deleteToken(firebaseMessaging.getSubtype(), Metadata.getDefaultSenderId(firebaseMessaging.firebaseApp));
            c15270j.m53169c(null);
        } catch (Exception e11) {
            c15270j.m53168b(e11);
        }
    }

    private boolean shouldRetainProxyNotifications() {
        ProxyNotificationInitializer.initialize(this.context);
        if (!ProxyNotificationInitializer.isProxyNotificationEnabled(this.context)) {
            return false;
        }
        if (this.firebaseApp.m43497j(InterfaceC20048a.class) != null) {
            return true;
        }
        return MessagingAnalytics.deliveryMetricsExportToBigQueryEnabled() && transportFactory != null;
    }

    private synchronized void startSync() {
        if (!this.syncScheduledOrRunning) {
            syncWithDelaySecondsInternal(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSyncIfNecessary() {
        if (tokenNeedsRefresh(getTokenWithoutTriggeringSync())) {
            startSync();
        }
    }

    public String blockingGetToken() throws IOException {
        final Store.Token tokenWithoutTriggeringSync = getTokenWithoutTriggeringSync();
        if (!tokenNeedsRefresh(tokenWithoutTriggeringSync)) {
            return tokenWithoutTriggeringSync.token;
        }
        final String defaultSenderId = Metadata.getDefaultSenderId(this.firebaseApp);
        try {
            return (String) AbstractC15274l.m53182a(this.requestDeduplicator.getOrStartGetTokenRequest(defaultSenderId, new RequestDeduplicator.GetTokenRequest() { // from class: com.google.firebase.messaging.v
                @Override // com.google.firebase.messaging.RequestDeduplicator.GetTokenRequest
                public final Task start() {
                    FirebaseMessaging firebaseMessaging = this.f36592a;
                    return firebaseMessaging.gmsRpc.getToken().mo37735s(firebaseMessaging.fileExecutor, new InterfaceC15268i() { // from class: com.google.firebase.messaging.p
                        @Override // i10.InterfaceC15268i
                        public final Task then(Object obj) {
                            return FirebaseMessaging.m43644b(this.f36584a, str, token, (String) obj);
                        }
                    });
                }
            }));
        } catch (InterruptedException | ExecutionException e11) {
            throw new IOException(e11);
        }
    }

    @NonNull
    public Task deleteToken() {
        if (getTokenWithoutTriggeringSync() == null) {
            return AbstractC15274l.m53186e(null);
        }
        final C15270j c15270j = new C15270j();
        FcmExecutors.newNetworkIOExecutor().execute(new Runnable() { // from class: com.google.firebase.messaging.w
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.m43655m(this.f36595a, c15270j);
            }
        });
        return c15270j.m53167a();
    }

    @NonNull
    public boolean deliveryMetricsExportToBigQueryEnabled() {
        return MessagingAnalytics.deliveryMetricsExportToBigQueryEnabled();
    }

    @SuppressLint({"ThreadPoolCreation"})
    public void enqueueTaskWithDelaySeconds(Runnable runnable, long j11) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (syncExecutor == null) {
                    syncExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC19536b("TAG"));
                }
                syncExecutor.schedule(runnable, j11, TimeUnit.SECONDS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Context getApplicationContext() {
        return this.context;
    }

    @NonNull
    public Task getToken() {
        final C15270j c15270j = new C15270j();
        this.initExecutor.execute(new Runnable() { // from class: com.google.firebase.messaging.s
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.m43646d(this.f36588a, c15270j);
            }
        });
        return c15270j.m53167a();
    }

    @Nullable
    @VisibleForTesting
    public Store.Token getTokenWithoutTriggeringSync() {
        return getStore(this.context).getToken(getSubtype(), Metadata.getDefaultSenderId(this.firebaseApp));
    }

    public Task getTopicsSubscriberTask() {
        return this.topicsSubscriberTask;
    }

    public boolean isAutoInitEnabled() {
        return this.autoInit.isEnabled();
    }

    @VisibleForTesting
    public boolean isGmsCorePresent() {
        return this.metadata.isGmscorePresent();
    }

    public boolean isNotificationDelegationEnabled() {
        return ProxyNotificationInitializer.isProxyNotificationEnabled(this.context);
    }

    @Deprecated
    public void send(@NonNull RemoteMessage remoteMessage) {
        if (TextUtils.isEmpty(remoteMessage.getTo())) {
            throw new IllegalArgumentException("Missing 'to'");
        }
        Intent intent = new Intent(SEND_INTENT_ACTION);
        Intent intent2 = new Intent();
        intent2.setPackage("com.google.example.invalidpackage");
        intent.putExtra(EXTRA_DUMMY_P_INTENT, PendingIntent.getBroadcast(this.context, 0, intent2, Build.VERSION.SDK_INT >= 23 ? 67108864 : 0));
        intent.setPackage(GMS_PACKAGE);
        remoteMessage.populateSendMessageIntent(intent);
        this.context.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    public void setAutoInitEnabled(boolean z11) {
        this.autoInit.setEnabled(z11);
    }

    public void setDeliveryMetricsExportToBigQuery(boolean z11) {
        MessagingAnalytics.setDeliveryMetricsExportToBigQuery(z11);
        ProxyNotificationPreferences.setProxyRetention(this.context, this.gmsRpc, shouldRetainProxyNotifications());
    }

    @NonNull
    public Task setNotificationDelegationEnabled(boolean z11) {
        return ProxyNotificationInitializer.setEnableProxyNotification(this.initExecutor, this.context, z11).mo37724h(new ExecutorC2452e(), new InterfaceC15264g() { // from class: com.google.firebase.messaging.q
            @Override // i10.InterfaceC15264g
            public final void onSuccess(Object obj) {
                FirebaseMessaging firebaseMessaging = this.f36587a;
                ProxyNotificationPreferences.setProxyRetention(firebaseMessaging.context, firebaseMessaging.gmsRpc, firebaseMessaging.shouldRetainProxyNotifications());
            }
        });
    }

    public synchronized void setSyncScheduledOrRunning(boolean z11) {
        this.syncScheduledOrRunning = z11;
    }

    @NonNull
    @SuppressLint({"TaskMainThread"})
    public Task subscribeToTopic(@NonNull final String str) {
        return this.topicsSubscriberTask.mo37734r(new InterfaceC15268i() { // from class: com.google.firebase.messaging.i
            @Override // i10.InterfaceC15268i
            public final Task then(Object obj) {
                return ((TopicsSubscriber) obj).subscribeToTopic(str);
            }
        });
    }

    public synchronized void syncWithDelaySecondsInternal(long j11) {
        enqueueTaskWithDelaySeconds(new SyncTask(this, Math.min(Math.max(MIN_DELAY_SEC, 2 * j11), MAX_DELAY_SEC)), j11);
        this.syncScheduledOrRunning = true;
    }

    @VisibleForTesting
    public boolean tokenNeedsRefresh(@Nullable Store.Token token) {
        return token == null || token.needsRefresh(this.metadata.getAppVersionCode());
    }

    @NonNull
    @SuppressLint({"TaskMainThread"})
    public Task unsubscribeFromTopic(@NonNull final String str) {
        return this.topicsSubscriberTask.mo37734r(new InterfaceC15268i() { // from class: com.google.firebase.messaging.u
            @Override // i10.InterfaceC15268i
            public final Task then(Object obj) {
                return ((TopicsSubscriber) obj).unsubscribeFromTopic(str);
            }
        });
    }

    @NonNull
    @Keep
    public static synchronized FirebaseMessaging getInstance(@NonNull C12096f c12096f) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) c12096f.m43497j(FirebaseMessaging.class);
        AbstractC13910m.m49336m(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public FirebaseMessaging(C12096f c12096f, @Nullable InterfaceC17431a interfaceC17431a, InterfaceC17676b interfaceC17676b, InterfaceC17676b interfaceC17676b2, InterfaceC18858g interfaceC18858g, InterfaceC17676b interfaceC17676b3, InterfaceC15043d interfaceC15043d, Metadata metadata) {
        this(c12096f, interfaceC17431a, interfaceC17676b3, interfaceC15043d, metadata, new GmsRpc(c12096f, metadata, interfaceC17676b, interfaceC17676b2, interfaceC18858g), FcmExecutors.newTaskExecutor(), FcmExecutors.newInitExecutor(), FcmExecutors.newFileIOExecutor());
    }

    public FirebaseMessaging(C12096f c12096f, @Nullable InterfaceC17431a interfaceC17431a, InterfaceC17676b interfaceC17676b, InterfaceC15043d interfaceC15043d, Metadata metadata, GmsRpc gmsRpc, Executor executor, Executor executor2, Executor executor3) {
        this.syncScheduledOrRunning = false;
        transportFactory = interfaceC17676b;
        this.firebaseApp = c12096f;
        this.autoInit = new AutoInit(interfaceC15043d);
        Context contextM43498l = c12096f.m43498l();
        this.context = contextM43498l;
        FcmLifecycleCallbacks fcmLifecycleCallbacks = new FcmLifecycleCallbacks();
        this.lifecycleCallbacks = fcmLifecycleCallbacks;
        this.metadata = metadata;
        this.gmsRpc = gmsRpc;
        this.requestDeduplicator = new RequestDeduplicator(executor);
        this.initExecutor = executor2;
        this.fileExecutor = executor3;
        Context contextM43498l2 = c12096f.m43498l();
        if (contextM43498l2 instanceof Application) {
            ((Application) contextM43498l2).registerActivityLifecycleCallbacks(fcmLifecycleCallbacks);
        } else {
            Objects.toString(contextM43498l2);
        }
        if (interfaceC17431a != null) {
            interfaceC17431a.m56960a(new InterfaceC17431a.a() { // from class: com.google.firebase.messaging.j
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.k
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.m43645c(this.f36580a);
            }
        });
        Task taskCreateInstance = TopicsSubscriber.createInstance(this, metadata, gmsRpc, contextM43498l, FcmExecutors.newTopicsSyncExecutor());
        this.topicsSubscriberTask = taskCreateInstance;
        taskCreateInstance.mo37724h(executor2, new InterfaceC15264g() { // from class: com.google.firebase.messaging.l
            @Override // i10.InterfaceC15264g
            public final void onSuccess(Object obj) {
                FirebaseMessaging.m43653k(this.f36582a, (TopicsSubscriber) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f36583a.initializeProxyNotifications();
            }
        });
    }
}
