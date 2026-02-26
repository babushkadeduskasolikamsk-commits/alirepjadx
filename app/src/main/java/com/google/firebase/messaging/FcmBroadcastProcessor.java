package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC2452e;
import com.alibaba.wireless.security.SecExceptionCode;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import i10.AbstractC15274l;
import i10.InterfaceC15256c;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import n00.AbstractC19281o;

@KeepForSdk
/* loaded from: classes.dex */
public class FcmBroadcastProcessor {
    private static final String EXTRA_BINARY_DATA = "rawData";
    private static final String EXTRA_BINARY_DATA_BASE_64 = "gcm.rawData64";

    @GuardedBy
    private static WithinAppServiceConnection fcmServiceConn;
    private static final Object lock = new Object();
    private final Context context;
    private final Executor executor;

    public FcmBroadcastProcessor(Context context) {
        this.context = context;
        this.executor = new ExecutorC2452e();
    }

    /* renamed from: a */
    public static /* synthetic */ Task m43638a(Context context, Intent intent, boolean z11, Task task) {
        return (AbstractC19281o.m61936e() && ((Integer) task.mo37729m()).intValue() == 402) ? bindToMessagingService(context, intent, z11).mo37725i(new ExecutorC2452e(), new InterfaceC15256c() { // from class: com.google.firebase.messaging.d
            @Override // i10.InterfaceC15256c
            /* renamed from: a */
            public final Object mo34356a(Task task2) {
                return Integer.valueOf(SecExceptionCode.SEC_ERROR_DYN_ENC_GET_SYS_PROPERTIES_FAILED);
            }
        }) : task;
    }

    private static Task bindToMessagingService(Context context, Intent intent, boolean z11) {
        Log.isLoggable(Constants.TAG, 3);
        WithinAppServiceConnection serviceConnection = getServiceConnection(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z11) {
            return serviceConnection.sendIntent(intent).mo37725i(new ExecutorC2452e(), new InterfaceC15256c() { // from class: com.google.firebase.messaging.g
                @Override // i10.InterfaceC15256c
                /* renamed from: a */
                public final Object mo34356a(Task task) {
                    return FcmBroadcastProcessor.m43640c(task);
                }
            });
        }
        if (ServiceStarter.getInstance().hasWakeLockPermission(context)) {
            WakeLockHolder.sendWakefulServiceIntent(context, serviceConnection, intent);
        } else {
            serviceConnection.sendIntent(intent);
        }
        return AbstractC15274l.m53186e(-1);
    }

    /* renamed from: c */
    public static /* synthetic */ Integer m43640c(Task task) {
        return -1;
    }

    private static WithinAppServiceConnection getServiceConnection(Context context, String str) {
        WithinAppServiceConnection withinAppServiceConnection;
        synchronized (lock) {
            try {
                if (fcmServiceConn == null) {
                    fcmServiceConn = new WithinAppServiceConnection(context, str);
                }
                withinAppServiceConnection = fcmServiceConn;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return withinAppServiceConnection;
    }

    @VisibleForTesting
    public static void reset() {
        synchronized (lock) {
            fcmServiceConn = null;
        }
    }

    @VisibleForTesting
    public static void setServiceConnection(WithinAppServiceConnection withinAppServiceConnection) {
        synchronized (lock) {
            fcmServiceConn = withinAppServiceConnection;
        }
    }

    @KeepForSdk
    public Task process(Intent intent) {
        String stringExtra = intent.getStringExtra(EXTRA_BINARY_DATA_BASE_64);
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra(EXTRA_BINARY_DATA_BASE_64);
        }
        return startMessagingService(this.context, intent);
    }

    @SuppressLint({"InlinedApi"})
    public Task startMessagingService(final Context context, final Intent intent) {
        boolean z11 = AbstractC19281o.m61936e() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z12 = (intent.getFlags() & 268435456) != 0;
        return (!z11 || z12) ? AbstractC15274l.m53184c(this.executor, new Callable() { // from class: com.google.firebase.messaging.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(ServiceStarter.getInstance().startMessagingService(context, intent));
            }
        }).mo37727k(this.executor, new InterfaceC15256c() { // from class: com.google.firebase.messaging.f
            @Override // i10.InterfaceC15256c
            /* renamed from: a */
            public final Object mo34356a(Task task) {
                return FcmBroadcastProcessor.m43638a(context, intent, z12, task);
            }
        }) : bindToMessagingService(context, intent, z12);
    }

    public FcmBroadcastProcessor(Context context, ExecutorService executorService) {
        this.context = context;
        this.executor = executorService;
    }
}
