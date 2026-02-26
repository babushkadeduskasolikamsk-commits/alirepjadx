package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.collection.C1390g0;

/* renamed from: androidx.core.view.u0 */
/* loaded from: classes.dex */
public final class C1707u0 {

    /* renamed from: a */
    public final e f6427a;

    /* renamed from: androidx.core.view.u0$a */
    /* loaded from: classes3.dex */
    public static class a extends e {

        /* renamed from: a */
        public final Window f6428a;

        /* renamed from: b */
        public final C1666a0 f6429b;

        public a(Window window, C1666a0 c1666a0) {
            this.f6428a = window;
            this.f6429b = c1666a0;
        }

        @Override // androidx.core.view.C1707u0.e
        /* renamed from: a */
        public int mo7713a() {
            return 0;
        }

        @Override // androidx.core.view.C1707u0.e
        /* renamed from: b */
        public void mo7714b(int i11) {
            for (int i12 = 1; i12 <= 256; i12 <<= 1) {
                if ((i11 & i12) != 0) {
                    m7717h(i12);
                }
            }
        }

        @Override // androidx.core.view.C1707u0.e
        /* renamed from: f */
        public void mo7715f(int i11) {
            if (i11 == 0) {
                m7721l(6144);
                return;
            }
            if (i11 == 1) {
                m7721l(4096);
                m7718i(2048);
            } else {
                if (i11 != 2) {
                    return;
                }
                m7721l(2048);
                m7718i(4096);
            }
        }

        @Override // androidx.core.view.C1707u0.e
        /* renamed from: g */
        public void mo7716g(int i11) {
            for (int i12 = 1; i12 <= 256; i12 <<= 1) {
                if ((i11 & i12) != 0) {
                    m7720k(i12);
                }
            }
        }

        /* renamed from: h */
        public final void m7717h(int i11) {
            if (i11 == 1) {
                m7718i(4);
            } else if (i11 == 2) {
                m7718i(2);
            } else {
                if (i11 != 8) {
                    return;
                }
                this.f6429b.m7540a();
            }
        }

        /* renamed from: i */
        public void m7718i(int i11) {
            View decorView = this.f6428a.getDecorView();
            decorView.setSystemUiVisibility(i11 | decorView.getSystemUiVisibility());
        }

        /* renamed from: j */
        public void m7719j(int i11) {
            this.f6428a.addFlags(i11);
        }

        /* renamed from: k */
        public final void m7720k(int i11) {
            if (i11 == 1) {
                m7721l(4);
                m7722m(1024);
            } else if (i11 == 2) {
                m7721l(2);
            } else {
                if (i11 != 8) {
                    return;
                }
                this.f6429b.m7541b();
            }
        }

        /* renamed from: l */
        public void m7721l(int i11) {
            View decorView = this.f6428a.getDecorView();
            decorView.setSystemUiVisibility((~i11) & decorView.getSystemUiVisibility());
        }

        /* renamed from: m */
        public void m7722m(int i11) {
            this.f6428a.clearFlags(i11);
        }
    }

    /* renamed from: androidx.core.view.u0$b */
    /* loaded from: classes3.dex */
    public static class b extends a {
        public b(Window window, C1666a0 c1666a0) {
            super(window, c1666a0);
        }

        @Override // androidx.core.view.C1707u0.e
        /* renamed from: c */
        public boolean mo7723c() {
            return (this.f6428a.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }

        @Override // androidx.core.view.C1707u0.e
        /* renamed from: e */
        public void mo7724e(boolean z11) {
            if (!z11) {
                m7721l(8192);
                return;
            }
            m7722m(67108864);
            m7719j(Integer.MIN_VALUE);
            m7718i(8192);
        }
    }

    /* renamed from: androidx.core.view.u0$c */
    /* loaded from: classes3.dex */
    public static class c extends b {
        public c(Window window, C1666a0 c1666a0) {
            super(window, c1666a0);
        }

        @Override // androidx.core.view.C1707u0.e
        /* renamed from: d */
        public void mo7725d(boolean z11) {
            if (!z11) {
                m7721l(16);
                return;
            }
            m7722m(134217728);
            m7719j(Integer.MIN_VALUE);
            m7718i(16);
        }
    }

    /* renamed from: androidx.core.view.u0$e */
    public static class e {
        /* renamed from: a */
        public abstract int mo7713a();

        /* renamed from: b */
        public abstract void mo7714b(int i11);

        /* renamed from: c */
        public boolean mo7723c() {
            return false;
        }

        /* renamed from: d */
        public void mo7725d(boolean z11) {
        }

        /* renamed from: e */
        public void mo7724e(boolean z11) {
        }

        /* renamed from: f */
        public abstract void mo7715f(int i11);

        /* renamed from: g */
        public abstract void mo7716g(int i11);
    }

    public C1707u0(WindowInsetsController windowInsetsController) {
        this.f6427a = new d(windowInsetsController, this, new C1666a0(windowInsetsController));
    }

    /* renamed from: h */
    public static C1707u0 m7705h(WindowInsetsController windowInsetsController) {
        return new C1707u0(windowInsetsController);
    }

    /* renamed from: a */
    public int m7706a() {
        return this.f6427a.mo7713a();
    }

    /* renamed from: b */
    public void m7707b(int i11) {
        this.f6427a.mo7714b(i11);
    }

    /* renamed from: c */
    public boolean m7708c() {
        return this.f6427a.mo7723c();
    }

    /* renamed from: d */
    public void m7709d(boolean z11) {
        this.f6427a.mo7725d(z11);
    }

    /* renamed from: e */
    public void m7710e(boolean z11) {
        this.f6427a.mo7724e(z11);
    }

    /* renamed from: f */
    public void m7711f(int i11) {
        this.f6427a.mo7715f(i11);
    }

    /* renamed from: g */
    public void m7712g(int i11) {
        this.f6427a.mo7716g(i11);
    }

    /* renamed from: androidx.core.view.u0$d */
    public static class d extends e {

        /* renamed from: a */
        public final C1707u0 f6430a;

        /* renamed from: b */
        public final WindowInsetsController f6431b;

        /* renamed from: c */
        public final C1666a0 f6432c;

        /* renamed from: d */
        public final C1390g0 f6433d;

        /* renamed from: e */
        public Window f6434e;

        public d(Window window, C1707u0 c1707u0, C1666a0 c1666a0) {
            this(window.getInsetsController(), c1707u0, c1666a0);
            this.f6434e = window;
        }

        @Override // androidx.core.view.C1707u0.e
        /* renamed from: a */
        public int mo7713a() {
            return this.f6431b.getSystemBarsBehavior();
        }

        @Override // androidx.core.view.C1707u0.e
        /* renamed from: b */
        public void mo7714b(int i11) {
            if ((i11 & 8) != 0) {
                this.f6432c.m7540a();
            }
            this.f6431b.hide(i11 & (-9));
        }

        @Override // androidx.core.view.C1707u0.e
        /* renamed from: c */
        public boolean mo7723c() {
            return (this.f6431b.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // androidx.core.view.C1707u0.e
        /* renamed from: d */
        public void mo7725d(boolean z11) {
            if (z11) {
                if (this.f6434e != null) {
                    m7726h(16);
                }
                this.f6431b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f6434e != null) {
                    m7727i(16);
                }
                this.f6431b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // androidx.core.view.C1707u0.e
        /* renamed from: e */
        public void mo7724e(boolean z11) {
            if (z11) {
                if (this.f6434e != null) {
                    m7726h(8192);
                }
                this.f6431b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f6434e != null) {
                    m7727i(8192);
                }
                this.f6431b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // androidx.core.view.C1707u0.e
        /* renamed from: f */
        public void mo7715f(int i11) {
            this.f6431b.setSystemBarsBehavior(i11);
        }

        @Override // androidx.core.view.C1707u0.e
        /* renamed from: g */
        public void mo7716g(int i11) {
            if ((i11 & 8) != 0) {
                this.f6432c.m7541b();
            }
            this.f6431b.show(i11 & (-9));
        }

        /* renamed from: h */
        public void m7726h(int i11) {
            View decorView = this.f6434e.getDecorView();
            decorView.setSystemUiVisibility(i11 | decorView.getSystemUiVisibility());
        }

        /* renamed from: i */
        public void m7727i(int i11) {
            View decorView = this.f6434e.getDecorView();
            decorView.setSystemUiVisibility((~i11) & decorView.getSystemUiVisibility());
        }

        public d(WindowInsetsController windowInsetsController, C1707u0 c1707u0, C1666a0 c1666a0) {
            this.f6433d = new C1390g0();
            this.f6431b = windowInsetsController;
            this.f6430a = c1707u0;
            this.f6432c = c1666a0;
        }
    }

    public C1707u0(Window window, View view) {
        C1666a0 c1666a0 = new C1666a0(view);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 30) {
            this.f6427a = new d(window, this, c1666a0);
            return;
        }
        if (i11 >= 26) {
            this.f6427a = new c(window, c1666a0);
        } else if (i11 >= 23) {
            this.f6427a = new b(window, c1666a0);
        } else {
            this.f6427a = new a(window, c1666a0);
        }
    }
}
