package kh0;

import android.os.Handler;
import android.os.Looper;

/* renamed from: kh0.d */
/* loaded from: classes6.dex */
public abstract class AbstractC17773d {

    /* renamed from: a */
    public static Handler f52773a;

    /* renamed from: a */
    public static final void m57922a(Runnable runnable) {
        if (m57924c()) {
            runnable.run();
        } else {
            m57925d(runnable, 0L);
        }
    }

    /* renamed from: b */
    public static final Handler m57923b() {
        if (f52773a == null) {
            f52773a = new Handler(Looper.getMainLooper());
        }
        return f52773a;
    }

    /* renamed from: c */
    public static final boolean m57924c() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* renamed from: d */
    public static final void m57925d(Runnable runnable, long j11) {
        m57923b().postDelayed(runnable, j11);
    }
}
