package d00;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.Executor;

/* renamed from: d00.f */
/* loaded from: classes.dex */
public abstract class AbstractC13889f {

    /* renamed from: a */
    public static final Object f41297a = new Object();

    /* renamed from: b */
    public static int f41298b = 9;

    /* renamed from: c */
    public static C13906k1 f41299c = null;

    /* renamed from: d */
    public static HandlerThread f41300d = null;

    /* renamed from: e */
    public static Executor f41301e = null;

    /* renamed from: f */
    public static boolean f41302f = false;

    /* renamed from: b */
    public static AbstractC13889f m49275b(Context context) {
        synchronized (f41297a) {
            try {
                if (f41299c == null) {
                    f41299c = new C13906k1(context.getApplicationContext(), f41302f ? m49276c().getLooper() : context.getMainLooper(), f41301e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f41299c;
    }

    /* renamed from: c */
    public static HandlerThread m49276c() {
        synchronized (f41297a) {
            try {
                HandlerThread handlerThread = f41300d;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", f41298b);
                f41300d = handlerThread2;
                handlerThread2.start();
                return f41300d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public boolean m49277a(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        return mo49279e(new C13897h1(componentName, 4225), serviceConnection, str, null).m33989x0();
    }

    /* renamed from: d */
    public void m49278d(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        mo49281g(new C13897h1(componentName, 4225), serviceConnection, str);
    }

    /* renamed from: e */
    public abstract ConnectionResult mo49279e(C13897h1 c13897h1, ServiceConnection serviceConnection, String str, Executor executor);

    /* renamed from: f */
    public final void m49280f(String str, String str2, int i11, ServiceConnection serviceConnection, String str3, boolean z11) {
        mo49281g(new C13897h1(str, str2, 4225, z11), serviceConnection, str3);
    }

    /* renamed from: g */
    public abstract void mo49281g(C13897h1 c13897h1, ServiceConnection serviceConnection, String str);
}
