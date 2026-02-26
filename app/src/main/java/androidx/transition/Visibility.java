package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import androidx.transition.Transition;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p239g4.AbstractC14722f;
import p239g4.AbstractC14731o;
import p239g4.AbstractC14734r;
import p239g4.C14727k;

/* loaded from: classes.dex */
public abstract class Visibility extends Transition {

    /* renamed from: K */
    public static final String[] f10181K = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: J */
    public int f10182J = 3;

    @SuppressLint({"UniqueConstants"})
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface Mode {
    }

    /* renamed from: androidx.transition.Visibility$a */
    /* loaded from: classes3.dex */
    public class C2828a extends AbstractC2834d {

        /* renamed from: a */
        public final /* synthetic */ ViewGroup f10183a;

        /* renamed from: b */
        public final /* synthetic */ View f10184b;

        /* renamed from: c */
        public final /* synthetic */ View f10185c;

        public C2828a(ViewGroup viewGroup, View view, View view2) {
            this.f10183a = viewGroup;
            this.f10184b = view;
            this.f10185c = view2;
        }

        @Override // androidx.transition.AbstractC2834d, androidx.transition.Transition.InterfaceC2827f
        /* renamed from: a */
        public void mo13326a(Transition transition) {
            if (this.f10184b.getParent() == null) {
                AbstractC14731o.m51847a(this.f10183a).mo51845c(this.f10184b);
            } else {
                Visibility.this.cancel();
            }
        }

        @Override // androidx.transition.AbstractC2834d, androidx.transition.Transition.InterfaceC2827f
        /* renamed from: c */
        public void mo13328c(Transition transition) {
            AbstractC14731o.m51847a(this.f10183a).mo51846d(this.f10184b);
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: d */
        public void mo13329d(Transition transition) {
            this.f10185c.setTag(AbstractC14722f.f43586a, null);
            AbstractC14731o.m51847a(this.f10183a).mo51846d(this.f10184b);
            transition.mo13292T(this);
        }
    }

    /* renamed from: androidx.transition.Visibility$b */
    /* loaded from: classes3.dex */
    public static class C2829b extends AnimatorListenerAdapter implements Transition.InterfaceC2827f {

        /* renamed from: a */
        public final View f10187a;

        /* renamed from: b */
        public final int f10188b;

        /* renamed from: c */
        public final ViewGroup f10189c;

        /* renamed from: d */
        public final boolean f10190d;

        /* renamed from: e */
        public boolean f10191e;

        /* renamed from: f */
        public boolean f10192f = false;

        public C2829b(View view, int i11, boolean z11) {
            this.f10187a = view;
            this.f10188b = i11;
            this.f10189c = (ViewGroup) view.getParent();
            this.f10190d = z11;
            m13339g(true);
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: a */
        public void mo13326a(Transition transition) {
            m13339g(true);
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: b */
        public void mo13327b(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: c */
        public void mo13328c(Transition transition) {
            m13339g(false);
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: d */
        public void mo13329d(Transition transition) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            m13338f();
            transition.mo13292T(this);
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: e */
        public void mo13330e(Transition transition) {
        }

        /* renamed from: f */
        public final void m13338f() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            if (!this.f10192f) {
                AbstractC14734r.m51857h(this.f10187a, this.f10188b);
                ViewGroup viewGroup = this.f10189c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m13339g(false);
        }

        /* renamed from: g */
        public final void m13339g(boolean z11) {
            ViewGroup viewGroup;
            if (!this.f10190d || this.f10191e == z11 || (viewGroup = this.f10189c) == null) {
                return;
            }
            this.f10191e = z11;
            AbstractC14731o.m51849c(viewGroup, z11);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f10192f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            m13338f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            if (this.f10192f) {
                return;
            }
            AbstractC14734r.m51857h(this.f10187a, this.f10188b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            if (this.f10192f) {
                return;
            }
            AbstractC14734r.m51857h(this.f10187a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* renamed from: androidx.transition.Visibility$c */
    /* loaded from: classes3.dex */
    public static class C2830c {

        /* renamed from: a */
        public boolean f10193a;

        /* renamed from: b */
        public boolean f10194b;

        /* renamed from: c */
        public int f10195c;

        /* renamed from: d */
        public int f10196d;

        /* renamed from: e */
        public ViewGroup f10197e;

        /* renamed from: f */
        public ViewGroup f10198f;
    }

    /* renamed from: h0 */
    private void m13331h0(C14727k c14727k) {
        c14727k.f43592a.put("android:visibility:visibility", Integer.valueOf(c14727k.f43593b.getVisibility()));
        c14727k.f43592a.put("android:visibility:parent", c14727k.f43593b.getParent());
        int[] iArr = new int[2];
        c14727k.f43593b.getLocationOnScreen(iArr);
        c14727k.f43592a.put("android:visibility:screenLocation", iArr);
    }

    @Override // androidx.transition.Transition
    /* renamed from: H */
    public String[] mo13281H() {
        return f10181K;
    }

    @Override // androidx.transition.Transition
    /* renamed from: J */
    public boolean mo13283J(C14727k c14727k, C14727k c14727k2) {
        if (c14727k == null && c14727k2 == null) {
            return false;
        }
        if (c14727k != null && c14727k2 != null && c14727k2.f43592a.containsKey("android:visibility:visibility") != c14727k.f43592a.containsKey("android:visibility:visibility")) {
            return false;
        }
        C2830c c2830cM13332i0 = m13332i0(c14727k, c14727k2);
        return c2830cM13332i0.f10193a && (c2830cM13332i0.f10195c == 0 || c2830cM13332i0.f10196d == 0);
    }

    @Override // androidx.transition.Transition
    /* renamed from: h */
    public void mo13309h(C14727k c14727k) {
        m13331h0(c14727k);
    }

    /* renamed from: i0 */
    public final C2830c m13332i0(C14727k c14727k, C14727k c14727k2) {
        C2830c c2830c = new C2830c();
        c2830c.f10193a = false;
        c2830c.f10194b = false;
        if (c14727k == null || !c14727k.f43592a.containsKey("android:visibility:visibility")) {
            c2830c.f10195c = -1;
            c2830c.f10197e = null;
        } else {
            c2830c.f10195c = ((Integer) c14727k.f43592a.get("android:visibility:visibility")).intValue();
            c2830c.f10197e = (ViewGroup) c14727k.f43592a.get("android:visibility:parent");
        }
        if (c14727k2 == null || !c14727k2.f43592a.containsKey("android:visibility:visibility")) {
            c2830c.f10196d = -1;
            c2830c.f10198f = null;
        } else {
            c2830c.f10196d = ((Integer) c14727k2.f43592a.get("android:visibility:visibility")).intValue();
            c2830c.f10198f = (ViewGroup) c14727k2.f43592a.get("android:visibility:parent");
        }
        if (c14727k != null && c14727k2 != null) {
            int i11 = c2830c.f10195c;
            int i12 = c2830c.f10196d;
            if (i11 != i12 || c2830c.f10197e != c2830c.f10198f) {
                if (i11 != i12) {
                    if (i11 == 0) {
                        c2830c.f10194b = false;
                        c2830c.f10193a = true;
                        return c2830c;
                    }
                    if (i12 == 0) {
                        c2830c.f10194b = true;
                        c2830c.f10193a = true;
                        return c2830c;
                    }
                } else {
                    if (c2830c.f10198f == null) {
                        c2830c.f10194b = false;
                        c2830c.f10193a = true;
                        return c2830c;
                    }
                    if (c2830c.f10197e == null) {
                        c2830c.f10194b = true;
                        c2830c.f10193a = true;
                        return c2830c;
                    }
                }
            }
        } else {
            if (c14727k == null && c2830c.f10196d == 0) {
                c2830c.f10194b = true;
                c2830c.f10193a = true;
                return c2830c;
            }
            if (c14727k2 == null && c2830c.f10195c == 0) {
                c2830c.f10194b = false;
                c2830c.f10193a = true;
            }
        }
        return c2830c;
    }

    /* renamed from: j0 */
    public abstract Animator mo13333j0(ViewGroup viewGroup, View view, C14727k c14727k, C14727k c14727k2);

    /* renamed from: k0 */
    public Animator m13334k0(ViewGroup viewGroup, C14727k c14727k, int i11, C14727k c14727k2, int i12) {
        if ((this.f10182J & 1) != 1 || c14727k2 == null) {
            return null;
        }
        if (c14727k == null) {
            View view = (View) c14727k2.f43593b.getParent();
            if (m13332i0(m13322x(view, false), m13282I(view, false)).f10193a) {
                return null;
            }
        }
        return mo13333j0(viewGroup, c14727k2.f43593b, c14727k, c14727k2);
    }

    /* renamed from: l0 */
    public abstract Animator mo13335l0(ViewGroup viewGroup, View view, C14727k c14727k, C14727k c14727k2);

    @Override // androidx.transition.Transition
    /* renamed from: m */
    public void mo13312m(C14727k c14727k) {
        m13331h0(c14727k);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069 A[PHI: r2
  0x0069: PHI (r2v3 android.view.View) = 
  (r2v2 android.view.View)
  (r2v2 android.view.View)
  (r2v2 android.view.View)
  (r2v2 android.view.View)
  (r2v2 android.view.View)
  (r2v2 android.view.View)
  (r2v6 android.view.View)
 binds: [B:26:0x003e, B:31:0x004d, B:37:0x0076, B:39:0x0079, B:41:0x007f, B:43:0x0083, B:34:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: m0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator m13336m0(android.view.ViewGroup r10, p239g4.C14727k r11, int r12, p239g4.C14727k r13, int r14) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Visibility.m13336m0(android.view.ViewGroup, g4.k, int, g4.k, int):android.animation.Animator");
    }

    /* renamed from: n0 */
    public void m13337n0(int i11) {
        if ((i11 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f10182J = i11;
    }

    @Override // androidx.transition.Transition
    /* renamed from: q */
    public Animator mo13316q(ViewGroup viewGroup, C14727k c14727k, C14727k c14727k2) {
        C2830c c2830cM13332i0 = m13332i0(c14727k, c14727k2);
        if (!c2830cM13332i0.f10193a) {
            return null;
        }
        if (c2830cM13332i0.f10197e == null && c2830cM13332i0.f10198f == null) {
            return null;
        }
        return c2830cM13332i0.f10194b ? m13334k0(viewGroup, c14727k, c2830cM13332i0.f10195c, c14727k2, c2830cM13332i0.f10196d) : m13336m0(viewGroup, c14727k, c2830cM13332i0.f10195c, c14727k2, c2830cM13332i0.f10196d);
    }
}
