package androidx.work;

import android.util.Log;

/* renamed from: androidx.work.m */
/* loaded from: classes.dex */
public abstract class AbstractC2995m {

    /* renamed from: a */
    public static final Object f10876a = new Object();

    /* renamed from: b */
    public static volatile AbstractC2995m f10877b = null;

    /* renamed from: c */
    public static final int f10878c = 20;

    /* renamed from: androidx.work.m$a */
    public static class a extends AbstractC2995m {

        /* renamed from: d */
        public final int f10879d;

        public a(int i11) {
            super(i11);
            this.f10879d = i11;
        }

        @Override // androidx.work.AbstractC2995m
        /* renamed from: a */
        public void mo14050a(String str, String str2) {
        }

        @Override // androidx.work.AbstractC2995m
        /* renamed from: b */
        public void mo14051b(String str, String str2, Throwable th2) {
        }

        @Override // androidx.work.AbstractC2995m
        /* renamed from: c */
        public void mo14052c(String str, String str2) {
            if (this.f10879d <= 6) {
                Log.e(str, str2);
            }
        }

        @Override // androidx.work.AbstractC2995m
        /* renamed from: d */
        public void mo14053d(String str, String str2, Throwable th2) {
            if (this.f10879d <= 6) {
                Log.e(str, str2, th2);
            }
        }

        @Override // androidx.work.AbstractC2995m
        /* renamed from: f */
        public void mo14054f(String str, String str2) {
        }

        @Override // androidx.work.AbstractC2995m
        /* renamed from: g */
        public void mo14055g(String str, String str2, Throwable th2) {
        }

        @Override // androidx.work.AbstractC2995m
        /* renamed from: j */
        public void mo14056j(String str, String str2) {
        }

        @Override // androidx.work.AbstractC2995m
        /* renamed from: k */
        public void mo14057k(String str, String str2) {
        }

        @Override // androidx.work.AbstractC2995m
        /* renamed from: l */
        public void mo14058l(String str, String str2, Throwable th2) {
        }
    }

    public AbstractC2995m(int i11) {
    }

    /* renamed from: e */
    public static AbstractC2995m m14047e() {
        AbstractC2995m abstractC2995m;
        synchronized (f10876a) {
            try {
                if (f10877b == null) {
                    f10877b = new a(3);
                }
                abstractC2995m = f10877b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC2995m;
    }

    /* renamed from: h */
    public static void m14048h(AbstractC2995m abstractC2995m) {
        synchronized (f10876a) {
            f10877b = abstractC2995m;
        }
    }

    /* renamed from: i */
    public static String m14049i(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        int i11 = f10878c;
        if (length >= i11) {
            sb2.append(str.substring(0, i11));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public abstract void mo14050a(String str, String str2);

    /* renamed from: b */
    public abstract void mo14051b(String str, String str2, Throwable th2);

    /* renamed from: c */
    public abstract void mo14052c(String str, String str2);

    /* renamed from: d */
    public abstract void mo14053d(String str, String str2, Throwable th2);

    /* renamed from: f */
    public abstract void mo14054f(String str, String str2);

    /* renamed from: g */
    public abstract void mo14055g(String str, String str2, Throwable th2);

    /* renamed from: j */
    public abstract void mo14056j(String str, String str2);

    /* renamed from: k */
    public abstract void mo14057k(String str, String str2);

    /* renamed from: l */
    public abstract void mo14058l(String str, String str2, Throwable th2);
}
