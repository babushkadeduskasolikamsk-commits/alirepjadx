package com.google.firebase.messaging;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.AnyThread;
import androidx.annotation.VisibleForTesting;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC2452e;
import com.google.android.gms.tasks.Task;
import com.google.firebase.C12096f;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import e50.InterfaceC14163i;
import i10.AbstractC15274l;
import i10.InterfaceC15256c;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import k40.InterfaceC17676b;
import l40.AbstractC18862k;
import l40.InterfaceC18858g;
import p832zz.C23459a;

/* loaded from: classes.dex */
class GmsRpc {
    static final String CMD_RST = "RST";
    static final String CMD_RST_FULL = "RST_FULL";
    static final String CMD_SYNC = "SYNC";
    static final String ERROR_INSTANCE_ID_RESET = "INSTANCE_ID_RESET";
    static final String ERROR_INTERNAL_SERVER_ERROR = "INTERNAL_SERVER_ERROR";
    static final String ERROR_INTERNAL_SERVER_ERROR_ALT = "InternalServerError";
    static final String ERROR_SERVICE_NOT_AVAILABLE = "SERVICE_NOT_AVAILABLE";
    private static final String EXTRA_DELETE = "delete";
    private static final String EXTRA_ERROR = "error";
    private static final String EXTRA_IID_OPERATION = "iid-operation";
    private static final String EXTRA_REGISTRATION_ID = "registration_id";
    private static final String EXTRA_SCOPE = "scope";
    private static final String EXTRA_SENDER = "sender";
    private static final String EXTRA_SUBTYPE = "subtype";
    private static final String EXTRA_TOPIC = "gcm.topic";
    private static final String EXTRA_UNREGISTERED = "unregistered";
    static final String FIREBASE_IID_HEARTBEAT_TAG = "fire-iid";
    private static final String PARAM_APP_VER_CODE = "app_ver";
    private static final String PARAM_APP_VER_NAME = "app_ver_name";
    private static final String PARAM_CLIENT_VER = "cliv";
    private static final String PARAM_FIREBASE_APP_NAME_HASH = "firebase-app-name-hash";
    private static final String PARAM_FIS_AUTH_TOKEN = "Goog-Firebase-Installations-Auth";
    private static final String PARAM_GMP_APP_ID = "gmp_app_id";
    private static final String PARAM_GMS_VER = "gmsv";
    private static final String PARAM_HEARTBEAT_CODE = "Firebase-Client-Log-Type";
    private static final String PARAM_INSTANCE_ID = "appid";
    private static final String PARAM_OS_VER = "osv";
    private static final String PARAM_USER_AGENT = "Firebase-Client";
    private static final String SCOPE_ALL = "*";
    static final String TAG = "FirebaseMessaging";
    static final String TOO_MANY_SUBSCRIBERS = "TOO_MANY_SUBSCRIBERS";
    private static final String TOPIC_PREFIX = "/topics/";
    private final C12096f app;
    private final InterfaceC18858g firebaseInstallations;
    private final InterfaceC17676b heartbeatInfo;
    private final Metadata metadata;
    private final C23459a rpc;
    private final InterfaceC17676b userAgentPublisher;

    public GmsRpc(C12096f c12096f, Metadata metadata, InterfaceC17676b interfaceC17676b, InterfaceC17676b interfaceC17676b2, InterfaceC18858g interfaceC18858g) {
        this(c12096f, metadata, new C23459a(c12096f.m43498l()), interfaceC17676b, interfaceC17676b2, interfaceC18858g);
    }

    /* renamed from: a */
    public static /* synthetic */ String m43658a(GmsRpc gmsRpc, Task task) {
        gmsRpc.getClass();
        return gmsRpc.handleResponse((Bundle) task.mo37730n(IOException.class));
    }

    private static String base64UrlSafe(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private Task extractResponseWhenComplete(Task task) {
        return task.mo37725i(new ExecutorC2452e(), new InterfaceC15256c() { // from class: com.google.firebase.messaging.z
            @Override // i10.InterfaceC15256c
            /* renamed from: a */
            public final Object mo34356a(Task task2) {
                return GmsRpc.m43658a(this.f36599a, task2);
            }
        });
    }

    private String getHashedFirebaseAppName() {
        try {
            return base64UrlSafe(MessageDigest.getInstance("SHA-1").digest(this.app.m43499o().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    @AnyThread
    private String handleResponse(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException(ERROR_SERVICE_NOT_AVAILABLE);
        }
        String string = bundle.getString(EXTRA_REGISTRATION_ID);
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString(EXTRA_UNREGISTERED);
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if (CMD_RST.equals(string3)) {
            throw new IOException(ERROR_INSTANCE_ID_RESET);
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        bundle.toString();
        new Throwable();
        throw new IOException(ERROR_SERVICE_NOT_AVAILABLE);
    }

    public static boolean isErrorMessageForRetryableError(String str) {
        return ERROR_SERVICE_NOT_AVAILABLE.equals(str) || ERROR_INTERNAL_SERVER_ERROR.equals(str) || ERROR_INTERNAL_SERVER_ERROR_ALT.equals(str);
    }

    private void setDefaultAttributesToBundle(String str, String str2, Bundle bundle) throws ExecutionException, InterruptedException {
        HeartBeatInfo.HeartBeat heartBeatMo43512b;
        bundle.putString(EXTRA_SCOPE, str2);
        bundle.putString(EXTRA_SENDER, str);
        bundle.putString(EXTRA_SUBTYPE, str);
        bundle.putString(PARAM_GMP_APP_ID, this.app.m43500p().m43628c());
        bundle.putString(PARAM_GMS_VER, Integer.toString(this.metadata.getGmsVersionCode()));
        bundle.putString(PARAM_OS_VER, Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.metadata.getAppVersionCode());
        bundle.putString(PARAM_APP_VER_NAME, this.metadata.getAppVersionName());
        bundle.putString(PARAM_FIREBASE_APP_NAME_HASH, getHashedFirebaseAppName());
        try {
            String strMo60579b = ((AbstractC18862k) AbstractC15274l.m53182a(this.firebaseInstallations.mo43530a(false))).mo60579b();
            if (!TextUtils.isEmpty(strMo60579b)) {
                bundle.putString(PARAM_FIS_AUTH_TOKEN, strMo60579b);
            }
        } catch (InterruptedException | ExecutionException e11) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e11);
        }
        bundle.putString(PARAM_INSTANCE_ID, (String) AbstractC15274l.m53182a(this.firebaseInstallations.getId()));
        bundle.putString(PARAM_CLIENT_VER, "fcm-" + BuildConfig.VERSION_NAME);
        HeartBeatInfo heartBeatInfo = (HeartBeatInfo) this.heartbeatInfo.get();
        InterfaceC14163i interfaceC14163i = (InterfaceC14163i) this.userAgentPublisher.get();
        if (heartBeatInfo == null || interfaceC14163i == null || (heartBeatMo43512b = heartBeatInfo.mo43512b(FIREBASE_IID_HEARTBEAT_TAG)) == HeartBeatInfo.HeartBeat.NONE) {
            return;
        }
        bundle.putString(PARAM_HEARTBEAT_CODE, Integer.toString(heartBeatMo43512b.getCode()));
        bundle.putString(PARAM_USER_AGENT, interfaceC14163i.getUserAgent());
    }

    private Task startRpc(String str, String str2, Bundle bundle) {
        try {
            setDefaultAttributesToBundle(str, str2, bundle);
            return this.rpc.m74236c(bundle);
        } catch (InterruptedException | ExecutionException e11) {
            return AbstractC15274l.m53185d(e11);
        }
    }

    public Task deleteToken() {
        Bundle bundle = new Bundle();
        bundle.putString(EXTRA_DELETE, "1");
        return extractResponseWhenComplete(startRpc(Metadata.getDefaultSenderId(this.app), SCOPE_ALL, bundle));
    }

    public Task getProxyNotificationData() {
        return this.rpc.m74234a();
    }

    public Task getToken() {
        return extractResponseWhenComplete(startRpc(Metadata.getDefaultSenderId(this.app), SCOPE_ALL, new Bundle()));
    }

    public Task setRetainProxiedNotifications(boolean z11) {
        return this.rpc.m74237d(z11);
    }

    public Task subscribeToTopic(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(EXTRA_TOPIC, TOPIC_PREFIX + str2);
        return extractResponseWhenComplete(startRpc(str, TOPIC_PREFIX + str2, bundle));
    }

    public Task unsubscribeFromTopic(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(EXTRA_TOPIC, TOPIC_PREFIX + str2);
        bundle.putString(EXTRA_DELETE, "1");
        return extractResponseWhenComplete(startRpc(str, TOPIC_PREFIX + str2, bundle));
    }

    @VisibleForTesting
    public GmsRpc(C12096f c12096f, Metadata metadata, C23459a c23459a, InterfaceC17676b interfaceC17676b, InterfaceC17676b interfaceC17676b2, InterfaceC18858g interfaceC18858g) {
        this.app = c12096f;
        this.metadata = metadata;
        this.rpc = c23459a;
        this.userAgentPublisher = interfaceC17676b;
        this.heartbeatInfo = interfaceC17676b2;
        this.firebaseInstallations = interfaceC18858g;
    }
}
