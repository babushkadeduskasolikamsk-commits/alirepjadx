package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.p125uc.webview.export.extension.UCCore;
import p007a3.C0105y;
import p007a3.InterfaceC0082b0;
import p176e3.C14124c;

/* loaded from: classes5.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.AbstractC1500c {

    /* renamed from: a */
    public C14124c f32789a;

    /* renamed from: b */
    public InterfaceC10796c f32790b;

    /* renamed from: c */
    public boolean f32791c;

    /* renamed from: d */
    public boolean f32792d;

    /* renamed from: f */
    public boolean f32794f;

    /* renamed from: e */
    public float f32793e = 0.0f;

    /* renamed from: g */
    public int f32795g = 2;

    /* renamed from: h */
    public float f32796h = 0.5f;

    /* renamed from: i */
    public float f32797i = 0.0f;

    /* renamed from: j */
    public float f32798j = 0.5f;

    /* renamed from: k */
    public final C14124c.c f32799k = new C10794a();

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$a */
    public class C10794a extends C14124c.c {

        /* renamed from: a */
        public int f32800a;

        /* renamed from: b */
        public int f32801b = -1;

        public C10794a() {
        }

        @Override // p176e3.C14124c.c
        /* renamed from: a */
        public int mo9155a(View view, int i11, int i12) {
            int width;
            int width2;
            int width3;
            boolean z11 = ViewCompat.m7209H(view) == 1;
            int i13 = SwipeDismissBehavior.this.f32795g;
            if (i13 == 0) {
                if (z11) {
                    width = this.f32800a - view.getWidth();
                    width2 = this.f32800a;
                } else {
                    width = this.f32800a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i13 != 1) {
                width = this.f32800a - view.getWidth();
                width2 = view.getWidth() + this.f32800a;
            } else if (z11) {
                width = this.f32800a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f32800a - view.getWidth();
                width2 = this.f32800a;
            }
            return SwipeDismissBehavior.m38035L(width, i11, width2);
        }

        @Override // p176e3.C14124c.c
        /* renamed from: b */
        public int mo9156b(View view, int i11, int i12) {
            return view.getTop();
        }

        @Override // p176e3.C14124c.c
        /* renamed from: d */
        public int mo9157d(View view) {
            return view.getWidth();
        }

        @Override // p176e3.C14124c.c
        /* renamed from: i */
        public void mo9161i(View view, int i11) {
            this.f32801b = i11;
            this.f32800a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f32792d = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f32792d = false;
            }
        }

        @Override // p176e3.C14124c.c
        /* renamed from: j */
        public void mo9162j(int i11) {
            InterfaceC10796c interfaceC10796c = SwipeDismissBehavior.this.f32790b;
            if (interfaceC10796c != null) {
                interfaceC10796c.mo38046b(i11);
            }
        }

        @Override // p176e3.C14124c.c
        /* renamed from: k */
        public void mo9163k(View view, int i11, int i12, int i13, int i14) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f32797i;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f32798j;
            float fAbs = Math.abs(i11 - this.f32800a);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m38034K(0.0f, 1.0f - SwipeDismissBehavior.m38036N(width, width2, fAbs), 1.0f));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
        @Override // p176e3.C14124c.c
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo9164l(android.view.View r3, float r4, float r5) {
            /*
                r2 = this;
                r5 = -1
                r2.f32801b = r5
                int r5 = r3.getWidth()
                boolean r0 = r2.m38044n(r3, r4)
                if (r0 == 0) goto L23
                r0 = 0
                int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r4 < 0) goto L1d
                int r4 = r3.getLeft()
                int r0 = r2.f32800a
                if (r4 >= r0) goto L1b
                goto L1d
            L1b:
                int r0 = r0 + r5
                goto L21
            L1d:
                int r4 = r2.f32800a
                int r0 = r4 - r5
            L21:
                r4 = 1
                goto L26
            L23:
                int r0 = r2.f32800a
                r4 = 0
            L26:
                com.google.android.material.behavior.SwipeDismissBehavior r5 = com.google.android.material.behavior.SwipeDismissBehavior.this
                e3.c r5 = r5.f32789a
                int r1 = r3.getTop()
                boolean r5 = r5.m49970P(r0, r1)
                if (r5 == 0) goto L3f
                com.google.android.material.behavior.SwipeDismissBehavior$d r5 = new com.google.android.material.behavior.SwipeDismissBehavior$d
                com.google.android.material.behavior.SwipeDismissBehavior r0 = com.google.android.material.behavior.SwipeDismissBehavior.this
                r5.<init>(r3, r4)
                androidx.core.view.ViewCompat.m7286q0(r3, r5)
                return
            L3f:
                if (r4 == 0) goto L4a
                com.google.android.material.behavior.SwipeDismissBehavior r4 = com.google.android.material.behavior.SwipeDismissBehavior.this
                com.google.android.material.behavior.SwipeDismissBehavior$c r4 = r4.f32790b
                if (r4 == 0) goto L4a
                r4.mo38045a(r3)
            L4a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.C10794a.mo9164l(android.view.View, float, float):void");
        }

        @Override // p176e3.C14124c.c
        /* renamed from: m */
        public boolean mo9165m(View view, int i11) {
            int i12 = this.f32801b;
            return (i12 == -1 || i12 == i11) && SwipeDismissBehavior.this.mo38037J(view);
        }

        /* renamed from: n */
        public final boolean m38044n(View view, float f11) {
            if (f11 == 0.0f) {
                return Math.abs(view.getLeft() - this.f32800a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f32796h);
            }
            boolean z11 = ViewCompat.m7209H(view) == 1;
            int i11 = SwipeDismissBehavior.this.f32795g;
            if (i11 == 2) {
                return true;
            }
            if (i11 == 0) {
                return z11 ? f11 < 0.0f : f11 > 0.0f;
            }
            if (i11 == 1) {
                if (z11) {
                    return f11 > 0.0f;
                }
                if (f11 < 0.0f) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$b */
    public class C10795b implements InterfaceC0082b0 {
        public C10795b() {
        }

        @Override // p007a3.InterfaceC0082b0
        /* renamed from: a */
        public boolean mo229a(View view, InterfaceC0082b0.a aVar) {
            if (!SwipeDismissBehavior.this.mo38037J(view)) {
                return false;
            }
            boolean z11 = ViewCompat.m7209H(view) == 1;
            int i11 = SwipeDismissBehavior.this.f32795g;
            ViewCompat.m7270i0(view, (!(i11 == 0 && z11) && (i11 != 1 || z11)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            InterfaceC10796c interfaceC10796c = SwipeDismissBehavior.this.f32790b;
            if (interfaceC10796c != null) {
                interfaceC10796c.mo38045a(view);
            }
            return true;
        }
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$c */
    public interface InterfaceC10796c {
        /* renamed from: a */
        void mo38045a(View view);

        /* renamed from: b */
        void mo38046b(int i11);
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$d */
    public class RunnableC10797d implements Runnable {

        /* renamed from: a */
        public final View f32804a;

        /* renamed from: b */
        public final boolean f32805b;

        public RunnableC10797d(View view, boolean z11) {
            this.f32804a = view;
            this.f32805b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC10796c interfaceC10796c;
            C14124c c14124c = SwipeDismissBehavior.this.f32789a;
            if (c14124c != null && c14124c.m49987n(true)) {
                ViewCompat.m7286q0(this.f32804a, this);
            } else {
                if (!this.f32805b || (interfaceC10796c = SwipeDismissBehavior.this.f32790b) == null) {
                    return;
                }
                interfaceC10796c.mo38045a(this.f32804a);
            }
        }
    }

    /* renamed from: K */
    public static float m38034K(float f11, float f12, float f13) {
        return Math.min(Math.max(f11, f12), f13);
    }

    /* renamed from: L */
    public static int m38035L(int i11, int i12, int i13) {
        return Math.min(Math.max(i11, i12), i13);
    }

    /* renamed from: N */
    public static float m38036N(float f11, float f12, float f13) {
        return (f13 - f11) / (f12 - f11);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: H */
    public boolean mo6532H(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f32789a == null) {
            return false;
        }
        if (this.f32792d && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f32789a.m49961G(motionEvent);
        return true;
    }

    /* renamed from: J */
    public boolean mo38037J(View view) {
        return true;
    }

    /* renamed from: M */
    public final void m38038M(ViewGroup viewGroup) {
        if (this.f32789a == null) {
            this.f32789a = this.f32794f ? C14124c.m49953o(viewGroup, this.f32793e, this.f32799k) : C14124c.m49954p(viewGroup, this.f32799k);
        }
    }

    /* renamed from: O */
    public void m38039O(float f11) {
        this.f32798j = m38034K(0.0f, f11, 1.0f);
    }

    /* renamed from: P */
    public void m38040P(InterfaceC10796c interfaceC10796c) {
        this.f32790b = interfaceC10796c;
    }

    /* renamed from: Q */
    public void m38041Q(float f11) {
        this.f32797i = m38034K(0.0f, f11, 1.0f);
    }

    /* renamed from: R */
    public void m38042R(int i11) {
        this.f32795g = i11;
    }

    /* renamed from: S */
    public final void m38043S(View view) {
        ViewCompat.m7290s0(view, UCCore.VERIFY_POLICY_WITH_MD5);
        if (mo38037J(view)) {
            ViewCompat.m7294u0(view, C0105y.a.f195y, null, new C10795b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: o */
    public boolean mo6543o(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zM6486B = this.f32791c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zM6486B = coordinatorLayout.m6486B(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f32791c = zM6486B;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f32791c = false;
        }
        if (zM6486B) {
            m38038M(coordinatorLayout);
            if (!this.f32792d && this.f32789a.m49971Q(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: p */
    public boolean mo6544p(CoordinatorLayout coordinatorLayout, View view, int i11) {
        boolean zMo6544p = super.mo6544p(coordinatorLayout, view, i11);
        if (ViewCompat.m7205F(view) == 0) {
            ViewCompat.m7220M0(view, 1);
            m38043S(view);
        }
        return zMo6544p;
    }
}
