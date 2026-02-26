package p668v5;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import anet.channel.util.ALog;
import anetwork.channel.aidl.InterfaceC3066b;
import anetwork.channel.aidl.NetworkService;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p733x5.AbstractC22916b;

/* renamed from: v5.h */
/* loaded from: classes3.dex */
public abstract class AbstractC22401h {

    /* renamed from: a */
    public static volatile InterfaceC3066b f66564a = null;

    /* renamed from: b */
    public static volatile boolean f66565b = false;

    /* renamed from: c */
    public static volatile boolean f66566c = false;

    /* renamed from: d */
    public static volatile CountDownLatch f66567d;

    /* renamed from: e */
    public static Handler f66568e = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    public static ServiceConnection f66569f = new a();

    /* renamed from: v5.h$a */
    public static class a implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (ALog.m14361g(2)) {
                ALog.m14360f("anet.RemoteGetter", "[onServiceConnected]ANet_Service start success. ANet run with service mode", null, new Object[0]);
            }
            synchronized (AbstractC22401h.class) {
                try {
                    AbstractC22401h.f66564a = InterfaceC3066b.a.m14415u(iBinder);
                    if (AbstractC22401h.f66567d != null) {
                        AbstractC22401h.f66567d.countDown();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            AbstractC22401h.f66565b = false;
            AbstractC22401h.f66566c = false;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (ALog.m14361g(2)) {
                ALog.m14360f("anet.RemoteGetter", "ANet_Service Disconnected", null, new Object[0]);
            }
            AbstractC22401h.f66564a = null;
            AbstractC22401h.f66566c = false;
            if (AbstractC22401h.f66567d != null) {
                AbstractC22401h.f66567d.countDown();
            }
        }
    }

    /* renamed from: v5.h$b */
    public static class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC22401h.f66566c) {
                AbstractC22401h.f66566c = false;
                ALog.m14365k("anet.RemoteGetter", "binding service timeout. reset status!", null, new Object[0]);
            }
        }
    }

    /* renamed from: a */
    public static void m71397a(Context context) {
        if (ALog.m14361g(2)) {
            ALog.m14360f("anet.RemoteGetter", "[asyncBindService] mContext:" + context + " bBindFailed:" + f66565b + " bBinding:" + f66566c, null, new Object[0]);
        }
        if (context == null || f66565b || f66566c) {
            return;
        }
        f66566c = true;
        Intent intent = new Intent(context, (Class<?>) NetworkService.class);
        intent.setAction(InterfaceC3066b.class.getName());
        intent.addCategory("android.intent.category.DEFAULT");
        f66565b = !context.bindService(intent, f66569f, 1);
        if (f66565b) {
            f66566c = false;
            ALog.m14365k("anet.RemoteGetter", "[asyncBindService]ANet_Service start not success. ANet run with local mode!", null, new Object[0]);
        }
        f66568e.postDelayed(new b(), 10000L);
    }

    /* renamed from: b */
    public static InterfaceC3066b m71398b() {
        return f66564a;
    }

    /* renamed from: c */
    public static void m71399c(Context context, boolean z11) {
        if (f66564a == null && !f66565b) {
            m71397a(context);
            if (f66565b || !z11) {
                return;
            }
            try {
                synchronized (AbstractC22401h.class) {
                    try {
                        if (f66564a != null) {
                            return;
                        }
                        if (f66567d == null) {
                            f66567d = new CountDownLatch(1);
                        }
                        ALog.m14360f("anet.RemoteGetter", "[initRemoteGetterAndWait]begin to wait", null, new Object[0]);
                        if (f66567d.await(AbstractC22916b.m72604c(), TimeUnit.SECONDS)) {
                            ALog.m14360f("anet.RemoteGetter", "mServiceBindLock count down to 0", null, new Object[0]);
                        } else {
                            ALog.m14360f("anet.RemoteGetter", "mServiceBindLock wait timeout", null, new Object[0]);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (InterruptedException unused) {
                ALog.m14359e("anet.RemoteGetter", "mServiceBindLock wait interrupt", null, new Object[0]);
            }
        }
    }
}
