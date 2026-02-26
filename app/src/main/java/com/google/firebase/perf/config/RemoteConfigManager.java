package com.google.firebase.perf.config;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.AbstractC12157n;
import com.google.firebase.C12096f;
import com.google.firebase.perf.util.C12202e;
import com.google.firebase.remoteconfig.C12254k;
import com.google.firebase.remoteconfig.C12264r;
import com.google.firebase.remoteconfig.InterfaceC12260n;
import i10.InterfaceC15262f;
import i10.InterfaceC15264g;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import k40.InterfaceC17676b;
import p315j$.util.concurrent.ConcurrentHashMap;
import w40.C22673a;

@Keep
/* loaded from: classes.dex */
public class RemoteConfigManager {
    private static final long FETCH_NEVER_HAPPENED_TIMESTAMP_MS = 0;
    private static final String FIREPERF_FRC_NAMESPACE_NAME = "fireperf";
    private static final long MIN_APP_START_CONFIG_FETCH_DELAY_MS = 5000;
    private static final int RANDOM_APP_START_CONFIG_FETCH_DELAY_MS = 25000;
    private final ConcurrentHashMap<String, InterfaceC12260n> allRcConfigMap;
    private final long appStartConfigFetchDelayInMs;
    private final long appStartTimeInMs;
    private final C12181w cache;
    private final Executor executor;

    @Nullable
    private C12254k firebaseRemoteConfig;
    private long firebaseRemoteConfigLastFetchTimestampMs;

    @Nullable
    private InterfaceC17676b firebaseRemoteConfigProvider;
    private static final C22673a logger = C22673a.m72213e();
    private static final RemoteConfigManager instance = new RemoteConfigManager();
    private static final long TIME_AFTER_WHICH_A_FETCH_IS_CONSIDERED_STALE_MS = TimeUnit.HOURS.toMillis(12);

    @SuppressLint({"ThreadPoolCreation"})
    private RemoteConfigManager() {
        this(C12181w.m43775e(), new ThreadPoolExecutor(0, 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue()), null, new Random().nextInt(RANDOM_APP_START_CONFIG_FETCH_DELAY_MS) + MIN_APP_START_CONFIG_FETCH_DELAY_MS, getInitialStartupMillis());
    }

    /* renamed from: a */
    public static /* synthetic */ void m43687a(RemoteConfigManager remoteConfigManager, Exception exc) {
        remoteConfigManager.getClass();
        logger.m72223k("Call to Remote Config failed: %s. This may cause a degraded experience with Firebase Performance. Please reach out to Firebase Support https://firebase.google.com/support/", exc);
        remoteConfigManager.firebaseRemoteConfigLastFetchTimestampMs = 0L;
    }

    @VisibleForTesting
    public static long getInitialStartupMillis() {
        AbstractC12157n abstractC12157n;
        try {
            abstractC12157n = (AbstractC12157n) C12096f.m43488m().m43497j(AbstractC12157n.class);
        } catch (IllegalStateException unused) {
            logger.m72214a("Unable to get StartupTime instance.");
            abstractC12157n = null;
        }
        return abstractC12157n != null ? abstractC12157n.mo42931c() : System.currentTimeMillis();
    }

    public static RemoteConfigManager getInstance() {
        return instance;
    }

    private InterfaceC12260n getRemoteConfigValue(String str) {
        triggerRemoteConfigFetchIfNecessary();
        if (!isFirebaseRemoteConfigAvailable() || !this.allRcConfigMap.containsKey(str)) {
            return null;
        }
        InterfaceC12260n interfaceC12260n = this.allRcConfigMap.get(str);
        if (interfaceC12260n.getSource() != 2) {
            return null;
        }
        logger.m72215b("Fetched value: '%s' for key: '%s' from Firebase Remote Config.", interfaceC12260n.mo44308a(), str);
        return interfaceC12260n;
    }

    @VisibleForTesting
    public static int getVersionCode(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    private boolean hasAppStartConfigFetchDelayElapsed(long j11) {
        return j11 - this.appStartTimeInMs >= this.appStartConfigFetchDelayInMs;
    }

    private boolean hasLastFetchBecomeStale(long j11) {
        return j11 - this.firebaseRemoteConfigLastFetchTimestampMs > TIME_AFTER_WHICH_A_FETCH_IS_CONSIDERED_STALE_MS;
    }

    private boolean shouldFetchAndActivateRemoteConfigValues() {
        long currentSystemTimeMillis = getCurrentSystemTimeMillis();
        return hasAppStartConfigFetchDelayElapsed(currentSystemTimeMillis) && hasLastFetchBecomeStale(currentSystemTimeMillis);
    }

    private void triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch() {
        this.firebaseRemoteConfigLastFetchTimestampMs = getCurrentSystemTimeMillis();
        this.firebaseRemoteConfig.m44289k().mo37724h(this.executor, new InterfaceC15264g() { // from class: com.google.firebase.perf.config.x
            @Override // i10.InterfaceC15264g
            public final void onSuccess(Object obj) {
                RemoteConfigManager remoteConfigManager = this.f36641a;
                remoteConfigManager.syncConfigValues(remoteConfigManager.firebaseRemoteConfig.m44290l());
            }
        }).mo37722f(this.executor, new InterfaceC15262f() { // from class: com.google.firebase.perf.config.y
            @Override // i10.InterfaceC15262f
            public final void onFailure(Exception exc) {
                RemoteConfigManager.m43687a(this.f36642a, exc);
            }
        });
    }

    private void triggerRemoteConfigFetchIfNecessary() {
        if (isFirebaseRemoteConfigAvailable()) {
            if (this.allRcConfigMap.isEmpty()) {
                this.allRcConfigMap.putAll(this.firebaseRemoteConfig.m44290l());
            }
            if (shouldFetchAndActivateRemoteConfigValues()) {
                triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch();
            }
        }
    }

    public C12202e getBoolean(String str) {
        if (str == null) {
            logger.m72214a("The key to get Remote Config boolean value is null.");
            return C12202e.m43877a();
        }
        InterfaceC12260n remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return C12202e.m43879e(Boolean.valueOf(remoteConfigValue.mo44311d()));
            } catch (IllegalArgumentException unused) {
                if (!remoteConfigValue.mo44308a().isEmpty()) {
                    logger.m72215b("Could not parse value: '%s' for key: '%s'.", remoteConfigValue.mo44308a(), str);
                }
            }
        }
        return C12202e.m43877a();
    }

    @VisibleForTesting
    public long getCurrentSystemTimeMillis() {
        return System.currentTimeMillis();
    }

    public C12202e getDouble(String str) {
        if (str == null) {
            logger.m72214a("The key to get Remote Config double value is null.");
            return C12202e.m43877a();
        }
        InterfaceC12260n remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return C12202e.m43879e(Double.valueOf(remoteConfigValue.mo44310c()));
            } catch (IllegalArgumentException unused) {
                if (!remoteConfigValue.mo44308a().isEmpty()) {
                    logger.m72215b("Could not parse value: '%s' for key: '%s'.", remoteConfigValue.mo44308a(), str);
                }
            }
        }
        return C12202e.m43877a();
    }

    public C12202e getLong(String str) {
        if (str == null) {
            logger.m72214a("The key to get Remote Config long value is null.");
            return C12202e.m43877a();
        }
        InterfaceC12260n remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return C12202e.m43879e(Long.valueOf(remoteConfigValue.mo44309b()));
            } catch (IllegalArgumentException unused) {
                if (!remoteConfigValue.mo44308a().isEmpty()) {
                    logger.m72215b("Could not parse value: '%s' for key: '%s'.", remoteConfigValue.mo44308a(), str);
                }
            }
        }
        return C12202e.m43877a();
    }

    public <T> T getRemoteConfigValueOrDefault(String str, T t11) {
        InterfaceC12260n remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                if (t11 instanceof Boolean) {
                    return (T) Boolean.valueOf(remoteConfigValue.mo44311d());
                }
                if (t11 instanceof Double) {
                    return (T) Double.valueOf(remoteConfigValue.mo44310c());
                }
                if (!(t11 instanceof Long) && !(t11 instanceof Integer)) {
                    if (t11 instanceof String) {
                        return (T) remoteConfigValue.mo44308a();
                    }
                    T t12 = (T) remoteConfigValue.mo44308a();
                    try {
                        logger.m72215b("No matching type found for the defaultValue: '%s', using String.", t11);
                        return t12;
                    } catch (IllegalArgumentException unused) {
                        t11 = t12;
                        if (!remoteConfigValue.mo44308a().isEmpty()) {
                            logger.m72215b("Could not parse value: '%s' for key: '%s'.", remoteConfigValue.mo44308a(), str);
                        }
                        return t11;
                    }
                }
                return (T) Long.valueOf(remoteConfigValue.mo44309b());
            } catch (IllegalArgumentException unused2) {
            }
        }
        return t11;
    }

    public C12202e getString(String str) {
        if (str == null) {
            logger.m72214a("The key to get Remote Config String value is null.");
            return C12202e.m43877a();
        }
        InterfaceC12260n remoteConfigValue = getRemoteConfigValue(str);
        return remoteConfigValue != null ? C12202e.m43879e(remoteConfigValue.mo44308a()) : C12202e.m43877a();
    }

    public boolean isFirebaseRemoteConfigAvailable() {
        InterfaceC17676b interfaceC17676b;
        C12264r c12264r;
        if (this.firebaseRemoteConfig == null && (interfaceC17676b = this.firebaseRemoteConfigProvider) != null && (c12264r = (C12264r) interfaceC17676b.get()) != null) {
            this.firebaseRemoteConfig = c12264r.m44321e(FIREPERF_FRC_NAMESPACE_NAME);
        }
        return this.firebaseRemoteConfig != null;
    }

    public boolean isLastFetchFailed() {
        C12254k c12254k = this.firebaseRemoteConfig;
        return c12254k == null || c12254k.m44291m().mo44270a() == 1 || this.firebaseRemoteConfig.m44291m().mo44270a() == 2;
    }

    public void setFirebaseRemoteConfigProvider(@Nullable InterfaceC17676b interfaceC17676b) {
        this.firebaseRemoteConfigProvider = interfaceC17676b;
    }

    @VisibleForTesting
    public void syncConfigValues(Map<String, InterfaceC12260n> map) {
        this.allRcConfigMap.putAll(map);
        for (String str : this.allRcConfigMap.keySet()) {
            if (!map.containsKey(str)) {
                this.allRcConfigMap.remove(str);
            }
        }
        C12162d c12162dM43735e = C12162d.m43735e();
        InterfaceC12260n interfaceC12260n = this.allRcConfigMap.get(c12162dM43735e.mo43685c());
        if (interfaceC12260n == null) {
            logger.m72214a("ExperimentTTID remote config flag does not exist.");
            return;
        }
        try {
            this.cache.m43785l(c12162dM43735e.mo43684a(), interfaceC12260n.mo44311d());
        } catch (Exception unused) {
            logger.m72214a("ExperimentTTID remote config flag has invalid value, expected boolean.");
        }
    }

    @VisibleForTesting
    public RemoteConfigManager(C12181w c12181w, Executor executor, C12254k c12254k, long j11, long j12) {
        ConcurrentHashMap<String, InterfaceC12260n> concurrentHashMap;
        this.firebaseRemoteConfigLastFetchTimestampMs = 0L;
        this.cache = c12181w;
        this.executor = executor;
        this.firebaseRemoteConfig = c12254k;
        if (c12254k == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
        } else {
            concurrentHashMap = new ConcurrentHashMap<>((Map<? extends String, ? extends InterfaceC12260n>) c12254k.m44290l());
        }
        this.allRcConfigMap = concurrentHashMap;
        this.appStartTimeInMs = j12;
        this.appStartConfigFetchDelayInMs = j11;
    }
}
