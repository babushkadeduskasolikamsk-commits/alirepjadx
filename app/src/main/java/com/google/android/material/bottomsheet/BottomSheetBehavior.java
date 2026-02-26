package com.google.android.material.bottomsheet;

import a20.C0074e;
import a20.InterfaceC0071b;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.view.BackEventCompat;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.p125uc.webview.export.extension.UCCore;
import d20.AbstractC13952c;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17643k;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import o10.C19556b;
import p007a3.C0105y;
import p007a3.InterfaceC0082b0;
import p176e3.C14124c;
import p695w2.AbstractC22626a;

/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC1500c implements InterfaceC0071b {

    /* renamed from: x0 */
    public static final int f32869x0 = AbstractC17644l.f51234k;

    /* renamed from: A */
    public boolean f32870A;

    /* renamed from: B */
    public final C10822h f32871B;

    /* renamed from: C */
    public ValueAnimator f32872C;

    /* renamed from: D */
    public int f32873D;

    /* renamed from: E */
    public int f32874E;

    /* renamed from: F */
    public int f32875F;

    /* renamed from: G */
    public float f32876G;

    /* renamed from: H */
    public int f32877H;

    /* renamed from: I */
    public float f32878I;

    /* renamed from: J */
    public boolean f32879J;

    /* renamed from: K */
    public boolean f32880K;

    /* renamed from: L */
    public boolean f32881L;

    /* renamed from: M */
    public int f32882M;

    /* renamed from: N */
    public int f32883N;

    /* renamed from: O */
    public C14124c f32884O;

    /* renamed from: P */
    public boolean f32885P;

    /* renamed from: Q */
    public int f32886Q;

    /* renamed from: R */
    public boolean f32887R;

    /* renamed from: S */
    public float f32888S;

    /* renamed from: V */
    public int f32889V;

    /* renamed from: W */
    public int f32890W;

    /* renamed from: X */
    public int f32891X;

    /* renamed from: Y */
    public WeakReference f32892Y;

    /* renamed from: Z */
    public WeakReference f32893Z;

    /* renamed from: a */
    public int f32894a;

    /* renamed from: b */
    public boolean f32895b;

    /* renamed from: c */
    public boolean f32896c;

    /* renamed from: c0 */
    public WeakReference f32897c0;

    /* renamed from: d */
    public float f32898d;

    /* renamed from: e */
    public int f32899e;

    /* renamed from: f */
    public int f32900f;

    /* renamed from: g */
    public boolean f32901g;

    /* renamed from: h */
    public int f32902h;

    /* renamed from: i */
    public int f32903i;

    /* renamed from: j */
    public MaterialShapeDrawable f32904j;

    /* renamed from: k */
    public ColorStateList f32905k;

    /* renamed from: k0 */
    public final ArrayList f32906k0;

    /* renamed from: l */
    public int f32907l;

    /* renamed from: m */
    public int f32908m;

    /* renamed from: n */
    public int f32909n;

    /* renamed from: o */
    public boolean f32910o;

    /* renamed from: p */
    public boolean f32911p;

    /* renamed from: p0 */
    public VelocityTracker f32912p0;

    /* renamed from: q */
    public boolean f32913q;

    /* renamed from: q0 */
    public C0074e f32914q0;

    /* renamed from: r */
    public boolean f32915r;

    /* renamed from: r0 */
    public int f32916r0;

    /* renamed from: s */
    public boolean f32917s;

    /* renamed from: s0 */
    public int f32918s0;

    /* renamed from: t */
    public boolean f32919t;

    /* renamed from: t0 */
    public boolean f32920t0;

    /* renamed from: u */
    public boolean f32921u;

    /* renamed from: u0 */
    public Map f32922u0;

    /* renamed from: v */
    public boolean f32923v;

    /* renamed from: v0 */
    public final SparseIntArray f32924v0;

    /* renamed from: w */
    public int f32925w;

    /* renamed from: w0 */
    public final C14124c.c f32926w0;

    /* renamed from: x */
    public int f32927x;

    /* renamed from: y */
    public boolean f32928y;

    /* renamed from: z */
    public C11020a f32929z;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes5.dex */
    public @interface SaveFlags {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes5.dex */
    public @interface StableState {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes5.dex */
    public @interface State {
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$a */
    public class RunnableC10815a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ View f32935a;

        /* renamed from: b */
        public final /* synthetic */ int f32936b;

        public RunnableC10815a(View view, int i11) {
            this.f32935a = view;
            this.f32936b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.m38195h1(this.f32935a, this.f32936b, false);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$b */
    /* loaded from: classes5.dex */
    public class C10816b extends AnimatorListenerAdapter {
        public C10816b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomSheetBehavior.this.m38181a1(5);
            WeakReference weakReference = BottomSheetBehavior.this.f32892Y;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            ((View) BottomSheetBehavior.this.f32892Y.get()).requestLayout();
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$c */
    public class C10817c implements ValueAnimator.AnimatorUpdateListener {
        public C10817c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f32904j != null) {
                BottomSheetBehavior.this.f32904j.setInterpolation(fFloatValue);
            }
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$d */
    /* loaded from: classes5.dex */
    public class C10818d implements AbstractC10946e0.d {

        /* renamed from: a */
        public final /* synthetic */ boolean f32940a;

        public C10818d(boolean z11) {
            this.f32940a = z11;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00a3  */
        @Override // com.google.android.material.internal.AbstractC10946e0.d
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public androidx.core.view.WindowInsetsCompat mo38119a(android.view.View r11, androidx.core.view.WindowInsetsCompat r12, com.google.android.material.internal.AbstractC10946e0.e r13) {
            /*
                r10 = this;
                int r0 = androidx.core.view.WindowInsetsCompat.Type.m7483g()
                s2.c r0 = r12.m7460f(r0)
                int r1 = androidx.core.view.WindowInsetsCompat.Type.m7480d()
                s2.c r1 = r12.m7460f(r1)
                com.google.android.material.bottomsheet.BottomSheetBehavior r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r3 = r0.f63317b
                com.google.android.material.bottomsheet.BottomSheetBehavior.m38147T(r2, r3)
                boolean r2 = com.google.android.material.internal.AbstractC10946e0.m39128o(r11)
                int r3 = r11.getPaddingBottom()
                int r4 = r11.getPaddingLeft()
                int r5 = r11.getPaddingRight()
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.m38148U(r6)
                if (r6 == 0) goto L41
                com.google.android.material.bottomsheet.BottomSheetBehavior r3 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r6 = r12.m7463i()
                com.google.android.material.bottomsheet.BottomSheetBehavior.m38150W(r3, r6)
                int r3 = r13.f33753d
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.m38149V(r6)
                int r3 = r3 + r6
            L41:
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.m38151X(r6)
                if (r6 == 0) goto L53
                if (r2 == 0) goto L4e
                int r4 = r13.f33752c
                goto L50
            L4e:
                int r4 = r13.f33750a
            L50:
                int r6 = r0.f63316a
                int r4 = r4 + r6
            L53:
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.m38152Y(r6)
                if (r6 == 0) goto L66
                if (r2 == 0) goto L60
                int r13 = r13.f33750a
                goto L62
            L60:
                int r13 = r13.f33752c
            L62:
                int r2 = r0.f63318c
                int r5 = r13 + r2
            L66:
                android.view.ViewGroup$LayoutParams r13 = r11.getLayoutParams()
                android.view.ViewGroup$MarginLayoutParams r13 = (android.view.ViewGroup.MarginLayoutParams) r13
                com.google.android.material.bottomsheet.BottomSheetBehavior r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.m38153Z(r2)
                r6 = 0
                r7 = 1
                if (r2 == 0) goto L80
                int r2 = r13.leftMargin
                int r8 = r0.f63316a
                if (r2 == r8) goto L80
                r13.leftMargin = r8
                r2 = 1
                goto L81
            L80:
                r2 = 0
            L81:
                com.google.android.material.bottomsheet.BottomSheetBehavior r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.m38154a0(r8)
                if (r8 == 0) goto L92
                int r8 = r13.rightMargin
                int r9 = r0.f63318c
                if (r8 == r9) goto L92
                r13.rightMargin = r9
                r2 = 1
            L92:
                com.google.android.material.bottomsheet.BottomSheetBehavior r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.m38137J(r8)
                if (r8 == 0) goto La3
                int r8 = r13.topMargin
                int r0 = r0.f63317b
                if (r8 == r0) goto La3
                r13.topMargin = r0
                goto La4
            La3:
                r7 = r2
            La4:
                if (r7 == 0) goto La9
                r11.setLayoutParams(r13)
            La9:
                int r13 = r11.getPaddingTop()
                r11.setPadding(r4, r13, r5, r3)
                boolean r11 = r10.f32940a
                if (r11 == 0) goto Lbb
                com.google.android.material.bottomsheet.BottomSheetBehavior r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r13 = r1.f63319d
                com.google.android.material.bottomsheet.BottomSheetBehavior.m38138K(r11, r13)
            Lbb:
                com.google.android.material.bottomsheet.BottomSheetBehavior r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.m38148U(r11)
                if (r11 != 0) goto Lc9
                boolean r11 = r10.f32940a
                if (r11 == 0) goto Lc8
                goto Lc9
            Lc8:
                return r12
            Lc9:
                com.google.android.material.bottomsheet.BottomSheetBehavior r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                com.google.android.material.bottomsheet.BottomSheetBehavior.m38139L(r11, r6)
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.C10818d.mo38119a(android.view.View, androidx.core.view.WindowInsetsCompat, com.google.android.material.internal.e0$e):androidx.core.view.WindowInsetsCompat");
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$e */
    public class C10819e extends C14124c.c {

        /* renamed from: a */
        public long f32942a;

        public C10819e() {
        }

        @Override // p176e3.C14124c.c
        /* renamed from: a */
        public int mo9155a(View view, int i11, int i12) {
            return view.getLeft();
        }

        @Override // p176e3.C14124c.c
        /* renamed from: b */
        public int mo9156b(View view, int i11, int i12) {
            return AbstractC22626a.m72048c(i11, BottomSheetBehavior.this.m38210s0(), mo18080e(view));
        }

        @Override // p176e3.C14124c.c
        /* renamed from: e */
        public int mo18080e(View view) {
            return BottomSheetBehavior.this.m38198j0() ? BottomSheetBehavior.this.f32891X : BottomSheetBehavior.this.f32877H;
        }

        @Override // p176e3.C14124c.c
        /* renamed from: j */
        public void mo9162j(int i11) {
            if (i11 == 1 && BottomSheetBehavior.this.f32881L) {
                BottomSheetBehavior.this.m38181a1(1);
            }
        }

        @Override // p176e3.C14124c.c
        /* renamed from: k */
        public void mo9163k(View view, int i11, int i12, int i13, int i14) {
            BottomSheetBehavior.this.m38207o0(i12);
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x00ae  */
        /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
        @Override // p176e3.C14124c.c
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo9164l(android.view.View r8, float r9, float r10) {
            /*
                Method dump skipped, instructions count: 309
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.C10819e.mo9164l(android.view.View, float, float):void");
        }

        @Override // p176e3.C14124c.c
        /* renamed from: m */
        public boolean mo9165m(View view, int i11) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i12 = bottomSheetBehavior.f32882M;
            if (i12 == 1 || bottomSheetBehavior.f32920t0) {
                return false;
            }
            if (i12 == 3 && bottomSheetBehavior.f32916r0 == i11) {
                WeakReference weakReference = bottomSheetBehavior.f32897c0;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f32942a = System.currentTimeMillis();
            WeakReference weakReference2 = BottomSheetBehavior.this.f32892Y;
            return weakReference2 != null && weakReference2.get() == view;
        }

        /* renamed from: n */
        public final boolean m38221n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f32891X + bottomSheetBehavior.m38210s0()) / 2;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$f */
    public class C10820f implements InterfaceC0082b0 {

        /* renamed from: a */
        public final /* synthetic */ int f32944a;

        public C10820f(int i11) {
            this.f32944a = i11;
        }

        @Override // p007a3.InterfaceC0082b0
        /* renamed from: a */
        public boolean mo229a(View view, InterfaceC0082b0.a aVar) {
            BottomSheetBehavior.this.m38180Z0(this.f32944a);
            return true;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$g */
    public static abstract class AbstractC10821g {
        /* renamed from: a */
        public void mo38222a(View view) {
        }

        /* renamed from: b */
        public abstract void mo28294b(View view, float f11);

        /* renamed from: c */
        public abstract void mo28196c(View view, int i11);
    }

    public BottomSheetBehavior() {
        this.f32894a = 0;
        this.f32895b = true;
        this.f32896c = false;
        this.f32907l = -1;
        this.f32908m = -1;
        this.f32871B = new C10822h(this, null);
        this.f32876G = 0.5f;
        this.f32878I = -1.0f;
        this.f32881L = true;
        this.f32882M = 4;
        this.f32883N = 4;
        this.f32888S = 0.1f;
        this.f32906k0 = new ArrayList();
        this.f32918s0 = -1;
        this.f32924v0 = new SparseIntArray();
        this.f32926w0 = new C10819e();
    }

    /* renamed from: H0 */
    private void m38135H0() {
        this.f32916r0 = -1;
        this.f32918s0 = -1;
        VelocityTracker velocityTracker = this.f32912p0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f32912p0 = null;
        }
    }

    /* renamed from: q0 */
    public static BottomSheetBehavior m38155q0(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.C1502e)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.AbstractC1500c abstractC1500cM6560f = ((CoordinatorLayout.C1502e) layoutParams).m6560f();
        if (abstractC1500cM6560f instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) abstractC1500cM6560f;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    /* renamed from: A0 */
    public boolean m38156A0() {
        return this.f32910o;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: B */
    public void mo6526B(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.mo6526B(coordinatorLayout, view, savedState.m7910a());
        m38163I0(savedState);
        int i11 = savedState.f32930c;
        if (i11 == 1 || i11 == 2) {
            this.f32882M = 4;
            this.f32883N = 4;
        } else {
            this.f32882M = i11;
            this.f32883N = i11;
        }
    }

    /* renamed from: B0 */
    public boolean m38157B0() {
        return this.f32879J;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: C */
    public Parcelable mo6527C(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(super.mo6527C(coordinatorLayout, view), this);
    }

    /* renamed from: C0 */
    public boolean m38158C0() {
        return true;
    }

    /* renamed from: D0 */
    public final boolean m38159D0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && ViewCompat.m7254c0(view);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: E */
    public boolean mo6529E(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i11, int i12) {
        this.f32886Q = 0;
        this.f32887R = false;
        return (i11 & 2) != 0;
    }

    /* renamed from: E0 */
    public boolean m38160E0() {
        return true;
    }

    /* renamed from: F0 */
    public void m38161F0(AbstractC10821g abstractC10821g) {
        this.f32906k0.remove(abstractC10821g);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a9  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo6531G(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.View r5, int r6) {
        /*
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.m38210s0()
            r0 = 3
            if (r3 != r6) goto Lf
            r2.m38181a1(r0)
            return
        Lf:
            boolean r3 = r2.m38160E0()
            if (r3 == 0) goto L24
            java.lang.ref.WeakReference r3 = r2.f32897c0
            if (r3 == 0) goto L23
            java.lang.Object r3 = r3.get()
            if (r5 != r3) goto L23
            boolean r3 = r2.f32887R
            if (r3 != 0) goto L24
        L23:
            return
        L24:
            int r3 = r2.f32886Q
            r5 = 6
            if (r3 <= 0) goto L39
            boolean r3 = r2.f32895b
            if (r3 == 0) goto L2f
            goto Laa
        L2f:
            int r3 = r4.getTop()
            int r6 = r2.f32875F
            if (r3 <= r6) goto Laa
            goto La9
        L39:
            boolean r3 = r2.f32879J
            if (r3 == 0) goto L49
            float r3 = r2.m38214w0()
            boolean r3 = r2.m38189e1(r4, r3)
            if (r3 == 0) goto L49
            r0 = 5
            goto Laa
        L49:
            int r3 = r2.f32886Q
            r6 = 4
            if (r3 != 0) goto L8e
            int r3 = r4.getTop()
            boolean r1 = r2.f32895b
            if (r1 == 0) goto L68
            int r5 = r2.f32874E
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.f32877H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L92
            goto Laa
        L68:
            int r1 = r2.f32875F
            if (r3 >= r1) goto L7e
            int r1 = r2.f32877H
            int r1 = r3 - r1
            int r1 = java.lang.Math.abs(r1)
            if (r3 >= r1) goto L77
            goto Laa
        L77:
            boolean r3 = r2.m38191f1()
            if (r3 == 0) goto La9
            goto L92
        L7e:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f32877H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L92
            goto La9
        L8e:
            boolean r3 = r2.f32895b
            if (r3 == 0) goto L94
        L92:
            r0 = 4
            goto Laa
        L94:
            int r3 = r4.getTop()
            int r0 = r2.f32875F
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f32877H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L92
        La9:
            r0 = 6
        Laa:
            r3 = 0
            r2.m38195h1(r4, r0, r3)
            r2.f32887R = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.mo6531G(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    /* renamed from: G0 */
    public final void m38162G0(View view, C0105y.a aVar, int i11) {
        ViewCompat.m7294u0(view, aVar, null, m38202l0(i11));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: H */
    public boolean mo6532H(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f32882M == 1 && actionMasked == 0) {
            return true;
        }
        if (m38187d1()) {
            this.f32884O.m49961G(motionEvent);
        }
        if (actionMasked == 0) {
            m38135H0();
        }
        if (this.f32912p0 == null) {
            this.f32912p0 = VelocityTracker.obtain();
        }
        this.f32912p0.addMovement(motionEvent);
        if (m38187d1() && actionMasked == 2 && !this.f32885P && Math.abs(this.f32918s0 - motionEvent.getY()) > this.f32884O.m49955A()) {
            this.f32884O.m49976c(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f32885P;
    }

    /* renamed from: I0 */
    public final void m38163I0(SavedState savedState) {
        int i11 = this.f32894a;
        if (i11 == 0) {
            return;
        }
        if (i11 == -1 || (i11 & 1) == 1) {
            this.f32900f = savedState.f32931d;
        }
        if (i11 == -1 || (i11 & 2) == 2) {
            this.f32895b = savedState.f32932e;
        }
        if (i11 == -1 || (i11 & 4) == 4) {
            this.f32879J = savedState.f32933f;
        }
        if (i11 == -1 || (i11 & 8) == 8) {
            this.f32880K = savedState.f32934g;
        }
    }

    /* renamed from: J0 */
    public final void m38164J0(View view, Runnable runnable) {
        if (m38159D0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* renamed from: K0 */
    public void m38165K0(View view) {
        WeakReference weakReference;
        if (view != null || (weakReference = this.f32893Z) == null) {
            this.f32893Z = new WeakReference(view);
            m38199j1(view, 1);
        } else {
            m38200k0((View) weakReference.get(), 1);
            this.f32893Z = null;
        }
    }

    /* renamed from: L0 */
    public void m38166L0(AbstractC10821g abstractC10821g) {
        this.f32906k0.clear();
        if (abstractC10821g != null) {
            this.f32906k0.add(abstractC10821g);
        }
    }

    /* renamed from: M0 */
    public void m38167M0(boolean z11) {
        this.f32881L = z11;
    }

    /* renamed from: N0 */
    public void m38168N0(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f32873D = i11;
        m38201k1(this.f32882M, true);
    }

    /* renamed from: O0 */
    public void m38169O0(boolean z11) {
        if (this.f32895b == z11) {
            return;
        }
        this.f32895b = z11;
        if (this.f32892Y != null) {
            m38186d0();
        }
        m38181a1((this.f32895b && this.f32882M == 6) ? 3 : this.f32882M);
        m38201k1(this.f32882M, true);
        m38197i1();
    }

    /* renamed from: P0 */
    public void m38170P0(boolean z11) {
        this.f32910o = z11;
    }

    /* renamed from: Q0 */
    public void m38171Q0(float f11) {
        if (f11 <= 0.0f || f11 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f32876G = f11;
        if (this.f32892Y != null) {
            m38190f0();
        }
    }

    /* renamed from: R0 */
    public void m38172R0(boolean z11) {
        if (this.f32879J != z11) {
            this.f32879J = z11;
            if (!z11 && this.f32882M == 5) {
                m38180Z0(4);
            }
            m38197i1();
        }
    }

    /* renamed from: S0 */
    public void m38173S0(int i11) {
        this.f32908m = i11;
    }

    /* renamed from: T0 */
    public void m38174T0(int i11) {
        this.f32907l = i11;
    }

    /* renamed from: U0 */
    public void m38175U0(int i11) {
        m38176V0(i11, false);
    }

    /* renamed from: V0 */
    public final void m38176V0(int i11, boolean z11) {
        if (i11 == -1) {
            if (this.f32901g) {
                return;
            } else {
                this.f32901g = true;
            }
        } else {
            if (!this.f32901g && this.f32900f == i11) {
                return;
            }
            this.f32901g = false;
            this.f32900f = Math.max(0, i11);
        }
        m38205m1(z11);
    }

    /* renamed from: W0 */
    public void m38177W0(int i11) {
        this.f32894a = i11;
    }

    /* renamed from: X0 */
    public void m38178X0(int i11) {
        this.f32899e = i11;
    }

    /* renamed from: Y0 */
    public void m38179Y0(boolean z11) {
        this.f32880K = z11;
    }

    /* renamed from: Z0 */
    public void m38180Z0(int i11) {
        if (i11 == 1 || i11 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i11 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (this.f32879J || i11 != 5) {
            int i12 = (i11 == 6 && this.f32895b && m38213v0(i11) <= this.f32874E) ? 3 : i11;
            WeakReference weakReference = this.f32892Y;
            if (weakReference == null || weakReference.get() == null) {
                m38181a1(i11);
            } else {
                View view = (View) this.f32892Y.get();
                m38164J0(view, new RunnableC10815a(view, i12));
            }
        }
    }

    @Override // a20.InterfaceC0071b
    /* renamed from: a */
    public void mo168a() {
        C0074e c0074e = this.f32914q0;
        if (c0074e == null) {
            return;
        }
        c0074e.m182f();
    }

    /* renamed from: a1 */
    public void m38181a1(int i11) {
        View view;
        if (this.f32882M == i11) {
            return;
        }
        this.f32882M = i11;
        if (i11 == 4 || i11 == 3 || i11 == 6 || (this.f32879J && i11 == 5)) {
            this.f32883N = i11;
        }
        WeakReference weakReference = this.f32892Y;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        if (i11 == 3) {
            m38203l1(true);
        } else if (i11 == 6 || i11 == 5 || i11 == 4) {
            m38203l1(false);
        }
        m38201k1(i11, true);
        for (int i12 = 0; i12 < this.f32906k0.size(); i12++) {
            ((AbstractC10821g) this.f32906k0.get(i12)).mo28196c(view, i11);
        }
        m38197i1();
    }

    @Override // a20.InterfaceC0071b
    /* renamed from: b */
    public void mo169b(BackEventCompat backEventCompat) {
        C0074e c0074e = this.f32914q0;
        if (c0074e == null) {
            return;
        }
        c0074e.m186j(backEventCompat);
    }

    /* renamed from: b0 */
    public final int m38182b0(View view, int i11, int i12) {
        return ViewCompat.m7253c(view, view.getResources().getString(i11), m38202l0(i12));
    }

    /* renamed from: b1 */
    public final void m38183b1(View view) {
        boolean z11 = (Build.VERSION.SDK_INT < 29 || m38156A0() || this.f32901g) ? false : true;
        if (this.f32911p || this.f32913q || this.f32915r || this.f32919t || this.f32921u || this.f32923v || z11) {
            AbstractC10946e0.m39119f(view, new C10818d(z11));
        }
    }

    @Override // a20.InterfaceC0071b
    /* renamed from: c */
    public void mo170c(BackEventCompat backEventCompat) {
        C0074e c0074e = this.f32914q0;
        if (c0074e == null) {
            return;
        }
        c0074e.m188l(backEventCompat);
    }

    /* renamed from: c0 */
    public void m38184c0(AbstractC10821g abstractC10821g) {
        if (this.f32906k0.contains(abstractC10821g)) {
            return;
        }
        this.f32906k0.add(abstractC10821g);
    }

    /* renamed from: c1 */
    public boolean m38185c1(long j11, float f11) {
        return false;
    }

    @Override // a20.InterfaceC0071b
    /* renamed from: d */
    public void mo171d() {
        C0074e c0074e = this.f32914q0;
        if (c0074e == null) {
            return;
        }
        BackEventCompat backEventCompatM165c = c0074e.m165c();
        if (backEventCompatM165c == null || Build.VERSION.SDK_INT < 34) {
            m38180Z0(this.f32879J ? 5 : 4);
        } else if (this.f32879J) {
            this.f32914q0.m184h(backEventCompatM165c, new C10816b());
        } else {
            this.f32914q0.m185i(backEventCompatM165c, null);
            m38180Z0(4);
        }
    }

    /* renamed from: d0 */
    public final void m38186d0() {
        int iM38194h0 = m38194h0();
        if (this.f32895b) {
            this.f32877H = Math.max(this.f32891X - iM38194h0, this.f32874E);
        } else {
            this.f32877H = this.f32891X - iM38194h0;
        }
    }

    /* renamed from: d1 */
    public final boolean m38187d1() {
        if (this.f32884O != null) {
            return this.f32881L || this.f32882M == 1;
        }
        return false;
    }

    /* renamed from: e0 */
    public final float m38188e0(float f11, RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > 0.0f && f11 > 0.0f) {
                return radius / f11;
            }
        }
        return 0.0f;
    }

    /* renamed from: e1 */
    public boolean m38189e1(View view, float f11) {
        if (this.f32880K) {
            return true;
        }
        if (m38158C0() && view.getTop() >= this.f32877H) {
            return Math.abs((((float) view.getTop()) + (f11 * this.f32888S)) - ((float) this.f32877H)) / ((float) m38194h0()) > 0.5f;
        }
        return false;
    }

    /* renamed from: f0 */
    public final void m38190f0() {
        this.f32875F = (int) (this.f32891X * (1.0f - this.f32876G));
    }

    /* renamed from: f1 */
    public boolean m38191f1() {
        return false;
    }

    /* renamed from: g0 */
    public final float m38192g0() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        if (this.f32904j == null || (weakReference = this.f32892Y) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return 0.0f;
        }
        View view = (View) this.f32892Y.get();
        if (!m38215x0() || (rootWindowInsets = view.getRootWindowInsets()) == null) {
            return 0.0f;
        }
        return Math.max(m38188e0(this.f32904j.getTopLeftCornerResolvedSize(), rootWindowInsets.getRoundedCorner(0)), m38188e0(this.f32904j.getTopRightCornerResolvedSize(), rootWindowInsets.getRoundedCorner(1)));
    }

    /* renamed from: g1 */
    public boolean m38193g1() {
        return true;
    }

    /* renamed from: h0 */
    public final int m38194h0() {
        int i11;
        return this.f32901g ? Math.min(Math.max(this.f32902h, this.f32891X - ((this.f32890W * 9) / 16)), this.f32889V) + this.f32925w : (this.f32910o || this.f32911p || (i11 = this.f32909n) <= 0) ? this.f32900f + this.f32925w : Math.max(this.f32900f, i11 + this.f32903i);
    }

    /* renamed from: h1 */
    public final void m38195h1(View view, int i11, boolean z11) {
        int iM38213v0 = m38213v0(i11);
        C14124c c14124c = this.f32884O;
        if (c14124c == null || (!z11 ? c14124c.m49972R(view, view.getLeft(), iM38213v0) : c14124c.m49970P(view.getLeft(), iM38213v0))) {
            m38181a1(i11);
            return;
        }
        m38181a1(2);
        m38201k1(i11, true);
        this.f32871B.m38225c(i11);
    }

    /* renamed from: i0 */
    public final float m38196i0(int i11) {
        float f11;
        float fM38210s0;
        int i12 = this.f32877H;
        if (i11 > i12 || i12 == m38210s0()) {
            int i13 = this.f32877H;
            f11 = i13 - i11;
            fM38210s0 = this.f32891X - i13;
        } else {
            int i14 = this.f32877H;
            f11 = i14 - i11;
            fM38210s0 = i14 - m38210s0();
        }
        return f11 / fM38210s0;
    }

    /* renamed from: i1 */
    public final void m38197i1() {
        WeakReference weakReference = this.f32892Y;
        if (weakReference != null) {
            m38199j1((View) weakReference.get(), 0);
        }
        WeakReference weakReference2 = this.f32893Z;
        if (weakReference2 != null) {
            m38199j1((View) weakReference2.get(), 1);
        }
    }

    /* renamed from: j0 */
    public final boolean m38198j0() {
        return m38157B0() && m38158C0();
    }

    /* renamed from: j1 */
    public final void m38199j1(View view, int i11) {
        if (view == null) {
            return;
        }
        m38200k0(view, i11);
        if (!this.f32895b && this.f32882M != 6) {
            this.f32924v0.put(i11, m38182b0(view, AbstractC17643k.f51181c, 6));
        }
        if (this.f32879J && m38158C0() && this.f32882M != 5) {
            m38162G0(view, C0105y.a.f195y, 5);
        }
        int i12 = this.f32882M;
        if (i12 == 3) {
            m38162G0(view, C0105y.a.f194x, this.f32895b ? 4 : 6);
            return;
        }
        if (i12 == 4) {
            m38162G0(view, C0105y.a.f193w, this.f32895b ? 3 : 6);
        } else {
            if (i12 != 6) {
                return;
            }
            m38162G0(view, C0105y.a.f194x, 4);
            m38162G0(view, C0105y.a.f193w, 3);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: k */
    public void mo6539k(CoordinatorLayout.C1502e c1502e) {
        super.mo6539k(c1502e);
        this.f32892Y = null;
        this.f32884O = null;
        this.f32914q0 = null;
    }

    /* renamed from: k0 */
    public final void m38200k0(View view, int i11) {
        if (view == null) {
            return;
        }
        ViewCompat.m7290s0(view, 524288);
        ViewCompat.m7290s0(view, 262144);
        ViewCompat.m7290s0(view, UCCore.VERIFY_POLICY_WITH_MD5);
        int i12 = this.f32924v0.get(i11, -1);
        if (i12 != -1) {
            ViewCompat.m7290s0(view, i12);
            this.f32924v0.delete(i11);
        }
    }

    /* renamed from: k1 */
    public final void m38201k1(int i11, boolean z11) {
        boolean zM38216y0;
        ValueAnimator valueAnimator;
        if (i11 == 2 || this.f32870A == (zM38216y0 = m38216y0()) || this.f32904j == null) {
            return;
        }
        this.f32870A = zM38216y0;
        if (!z11 || (valueAnimator = this.f32872C) == null) {
            ValueAnimator valueAnimator2 = this.f32872C;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f32872C.cancel();
            }
            this.f32904j.setInterpolation(this.f32870A ? m38192g0() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.f32872C.reverse();
        } else {
            this.f32872C.setFloatValues(this.f32904j.getInterpolation(), zM38216y0 ? m38192g0() : 1.0f);
            this.f32872C.start();
        }
    }

    /* renamed from: l0 */
    public final InterfaceC0082b0 m38202l0(int i11) {
        return new C10820f(i11);
    }

    /* renamed from: l1 */
    public final void m38203l1(boolean z11) {
        Map map;
        WeakReference weakReference = this.f32892Y;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z11) {
                if (this.f32922u0 != null) {
                    return;
                } else {
                    this.f32922u0 = new HashMap(childCount);
                }
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = coordinatorLayout.getChildAt(i11);
                if (childAt != this.f32892Y.get()) {
                    if (z11) {
                        this.f32922u0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f32896c) {
                            ViewCompat.m7220M0(childAt, 4);
                        }
                    } else if (this.f32896c && (map = this.f32922u0) != null && map.containsKey(childAt)) {
                        ViewCompat.m7220M0(childAt, ((Integer) this.f32922u0.get(childAt)).intValue());
                    }
                }
            }
            if (!z11) {
                this.f32922u0 = null;
            } else if (this.f32896c) {
                ((View) this.f32892Y.get()).sendAccessibilityEvent(8);
            }
        }
    }

    /* renamed from: m0 */
    public final void m38204m0(Context context) {
        if (this.f32929z == null) {
            return;
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f32929z);
        this.f32904j = materialShapeDrawable;
        materialShapeDrawable.m39485v(context);
        ColorStateList colorStateList = this.f32905k;
        if (colorStateList != null) {
            this.f32904j.setFillColor(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f32904j.setTint(typedValue.data);
    }

    /* renamed from: m1 */
    public final void m38205m1(boolean z11) {
        View view;
        if (this.f32892Y != null) {
            m38186d0();
            if (this.f32882M != 4 || (view = (View) this.f32892Y.get()) == null) {
                return;
            }
            if (z11) {
                m38180Z0(4);
            } else {
                view.requestLayout();
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: n */
    public void mo6542n() {
        super.mo6542n();
        this.f32892Y = null;
        this.f32884O = null;
        this.f32914q0 = null;
    }

    /* renamed from: n0 */
    public final void m38206n0() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m38192g0(), 1.0f);
        this.f32872C = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f32872C.addUpdateListener(new C10817c());
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: o */
    public boolean mo6543o(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i11;
        C14124c c14124c;
        if (!view.isShown() || !this.f32881L) {
            this.f32885P = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m38135H0();
        }
        if (this.f32912p0 == null) {
            this.f32912p0 = VelocityTracker.obtain();
        }
        this.f32912p0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x11 = (int) motionEvent.getX();
            this.f32918s0 = (int) motionEvent.getY();
            if (this.f32882M != 2) {
                WeakReference weakReference = this.f32897c0;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.m6486B(view2, x11, this.f32918s0)) {
                    this.f32916r0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f32920t0 = true;
                }
            }
            this.f32885P = this.f32916r0 == -1 && !coordinatorLayout.m6486B(view, x11, this.f32918s0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f32920t0 = false;
            this.f32916r0 = -1;
            if (this.f32885P) {
                this.f32885P = false;
                return false;
            }
        }
        if (!this.f32885P && (c14124c = this.f32884O) != null && c14124c.m49971Q(motionEvent)) {
            return true;
        }
        WeakReference weakReference2 = this.f32897c0;
        View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
        return (actionMasked != 2 || view3 == null || this.f32885P || this.f32882M == 1 || coordinatorLayout.m6486B(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f32884O == null || (i11 = this.f32918s0) == -1 || Math.abs(((float) i11) - motionEvent.getY()) <= ((float) this.f32884O.m49955A())) ? false : true;
    }

    /* renamed from: o0 */
    public void m38207o0(int i11) {
        View view = (View) this.f32892Y.get();
        if (view == null || this.f32906k0.isEmpty()) {
            return;
        }
        float fM38196i0 = m38196i0(i11);
        for (int i12 = 0; i12 < this.f32906k0.size(); i12++) {
            ((AbstractC10821g) this.f32906k0.get(i12)).mo28294b(view, fM38196i0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: p */
    public boolean mo6544p(CoordinatorLayout coordinatorLayout, View view, int i11) {
        if (ViewCompat.m7203E(coordinatorLayout) && !ViewCompat.m7203E(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.f32892Y == null) {
            this.f32902h = coordinatorLayout.getResources().getDimensionPixelSize(AbstractC17637e.f50988h);
            m38183b1(view);
            ViewCompat.m7252b1(view, new C19556b(view));
            this.f32892Y = new WeakReference(view);
            this.f32914q0 = new C0074e(view);
            MaterialShapeDrawable materialShapeDrawable = this.f32904j;
            if (materialShapeDrawable != null) {
                ViewCompat.m7206F0(view, materialShapeDrawable);
                MaterialShapeDrawable materialShapeDrawable2 = this.f32904j;
                float fM7197B = this.f32878I;
                if (fM7197B == -1.0f) {
                    fM7197B = ViewCompat.m7197B(view);
                }
                materialShapeDrawable2.setElevation(fM7197B);
            } else {
                ColorStateList colorStateList = this.f32905k;
                if (colorStateList != null) {
                    ViewCompat.m7208G0(view, colorStateList);
                }
            }
            m38197i1();
            if (ViewCompat.m7205F(view) == 0) {
                ViewCompat.m7220M0(view, 1);
            }
        }
        if (this.f32884O == null) {
            this.f32884O = C14124c.m49954p(coordinatorLayout, this.f32926w0);
        }
        int top = view.getTop();
        coordinatorLayout.m6493I(view, i11);
        this.f32890W = coordinatorLayout.getWidth();
        this.f32891X = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f32889V = height;
        int iMin = this.f32891X;
        int i12 = iMin - height;
        int i13 = this.f32927x;
        if (i12 < i13) {
            if (this.f32917s) {
                int i14 = this.f32908m;
                if (i14 != -1) {
                    iMin = Math.min(iMin, i14);
                }
                this.f32889V = iMin;
            } else {
                int iMin2 = iMin - i13;
                int i15 = this.f32908m;
                if (i15 != -1) {
                    iMin2 = Math.min(iMin2, i15);
                }
                this.f32889V = iMin2;
            }
        }
        this.f32874E = Math.max(0, this.f32891X - this.f32889V);
        m38190f0();
        m38186d0();
        int i16 = this.f32882M;
        if (i16 == 3) {
            ViewCompat.m7272j0(view, m38210s0());
        } else if (i16 == 6) {
            ViewCompat.m7272j0(view, this.f32875F);
        } else if (this.f32879J && i16 == 5) {
            ViewCompat.m7272j0(view, this.f32891X);
        } else if (i16 == 4) {
            ViewCompat.m7272j0(view, this.f32877H);
        } else if (i16 == 1 || i16 == 2) {
            ViewCompat.m7272j0(view, top - view.getTop());
        }
        m38201k1(this.f32882M, false);
        this.f32897c0 = new WeakReference(m38208p0(view));
        for (int i17 = 0; i17 < this.f32906k0.size(); i17++) {
            ((AbstractC10821g) this.f32906k0.get(i17)).mo38222a(view);
        }
        return true;
    }

    /* renamed from: p0 */
    public View m38208p0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (ViewCompat.m7260e0(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View viewM38208p0 = m38208p0(viewGroup.getChildAt(i11));
                if (viewM38208p0 != null) {
                    return viewM38208p0;
                }
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: q */
    public boolean mo6545q(CoordinatorLayout coordinatorLayout, View view, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m38209r0(i11, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i12, this.f32907l, marginLayoutParams.width), m38209r0(i13, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i14, this.f32908m, marginLayoutParams.height));
        return true;
    }

    /* renamed from: r0 */
    public final int m38209r0(int i11, int i12, int i13, int i14) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, i12, i14);
        if (i13 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i13), UCCore.VERIFY_POLICY_QUICK);
        }
        if (size != 0) {
            i13 = Math.min(size, i13);
        }
        return View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: s */
    public boolean mo6547s(CoordinatorLayout coordinatorLayout, View view, View view2, float f11, float f12) {
        WeakReference weakReference;
        return m38160E0() && (weakReference = this.f32897c0) != null && view2 == weakReference.get() && (this.f32882M != 3 || super.mo6547s(coordinatorLayout, view, view2, f11, f12));
    }

    /* renamed from: s0 */
    public int m38210s0() {
        if (this.f32895b) {
            return this.f32874E;
        }
        return Math.max(this.f32873D, this.f32917s ? 0 : this.f32927x);
    }

    /* renamed from: t0 */
    public MaterialShapeDrawable m38211t0() {
        return this.f32904j;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: u */
    public void mo6549u(CoordinatorLayout coordinatorLayout, View view, View view2, int i11, int i12, int[] iArr, int i13) {
        if (i13 == 1) {
            return;
        }
        WeakReference weakReference = this.f32897c0;
        View view3 = weakReference != null ? (View) weakReference.get() : null;
        if (!m38160E0() || view2 == view3) {
            int top = view.getTop();
            int i14 = top - i12;
            if (i12 > 0) {
                if (i14 < m38210s0()) {
                    int iM38210s0 = top - m38210s0();
                    iArr[1] = iM38210s0;
                    ViewCompat.m7272j0(view, -iM38210s0);
                    m38181a1(3);
                } else {
                    if (!this.f32881L) {
                        return;
                    }
                    iArr[1] = i12;
                    ViewCompat.m7272j0(view, -i12);
                    m38181a1(1);
                }
            } else if (i12 < 0 && !view2.canScrollVertically(-1)) {
                if (i14 > this.f32877H && !m38198j0()) {
                    int i15 = top - this.f32877H;
                    iArr[1] = i15;
                    ViewCompat.m7272j0(view, -i15);
                    m38181a1(4);
                } else {
                    if (!this.f32881L) {
                        return;
                    }
                    iArr[1] = i12;
                    ViewCompat.m7272j0(view, -i12);
                    m38181a1(1);
                }
            }
            m38207o0(view.getTop());
            this.f32886Q = i12;
            this.f32887R = true;
        }
    }

    /* renamed from: u0 */
    public int m38212u0() {
        return this.f32882M;
    }

    /* renamed from: v0 */
    public final int m38213v0(int i11) {
        if (i11 == 3) {
            return m38210s0();
        }
        if (i11 == 4) {
            return this.f32877H;
        }
        if (i11 == 5) {
            return this.f32891X;
        }
        if (i11 == 6) {
            return this.f32875F;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i11);
    }

    /* renamed from: w0 */
    public final float m38214w0() {
        VelocityTracker velocityTracker = this.f32912p0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f32898d);
        return this.f32912p0.getYVelocity(this.f32916r0);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: x */
    public void mo6552x(CoordinatorLayout coordinatorLayout, View view, View view2, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
    }

    /* renamed from: x0 */
    public final boolean m38215x0() {
        WeakReference weakReference = this.f32892Y;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.f32892Y.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: y0 */
    public final boolean m38216y0() {
        if (this.f32882M == 3) {
            return this.f32928y || m38215x0();
        }
        return false;
    }

    /* renamed from: z0 */
    public boolean m38217z0() {
        return this.f32895b;
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$h */
    public class C10822h {

        /* renamed from: a */
        public int f32946a;

        /* renamed from: b */
        public boolean f32947b;

        /* renamed from: c */
        public final Runnable f32948c;

        /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$h$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C10822h.this.f32947b = false;
                C14124c c14124c = BottomSheetBehavior.this.f32884O;
                if (c14124c != null && c14124c.m49987n(true)) {
                    C10822h c10822h = C10822h.this;
                    c10822h.m38225c(c10822h.f32946a);
                    return;
                }
                C10822h c10822h2 = C10822h.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f32882M == 2) {
                    bottomSheetBehavior.m38181a1(c10822h2.f32946a);
                }
            }
        }

        public C10822h() {
            this.f32948c = new a();
        }

        /* renamed from: c */
        public void m38225c(int i11) {
            WeakReference weakReference = BottomSheetBehavior.this.f32892Y;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f32946a = i11;
            if (this.f32947b) {
                return;
            }
            ViewCompat.m7286q0((View) BottomSheetBehavior.this.f32892Y.get(), this.f32948c);
            this.f32947b = true;
        }

        public /* synthetic */ C10822h(BottomSheetBehavior bottomSheetBehavior, RunnableC10815a runnableC10815a) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10814a();

        /* renamed from: c */
        public final int f32930c;

        /* renamed from: d */
        public int f32931d;

        /* renamed from: e */
        public boolean f32932e;

        /* renamed from: f */
        public boolean f32933f;

        /* renamed from: g */
        public boolean f32934g;

        /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState$a */
        public class C10814a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f32930c = parcel.readInt();
            this.f32931d = parcel.readInt();
            this.f32932e = parcel.readInt() == 1;
            this.f32933f = parcel.readInt() == 1;
            this.f32934g = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f32930c);
            parcel.writeInt(this.f32931d);
            parcel.writeInt(this.f32932e ? 1 : 0);
            parcel.writeInt(this.f32933f ? 1 : 0);
            parcel.writeInt(this.f32934g ? 1 : 0);
        }

        public SavedState(Parcelable parcelable, BottomSheetBehavior bottomSheetBehavior) {
            super(parcelable);
            this.f32930c = bottomSheetBehavior.f32882M;
            this.f32931d = bottomSheetBehavior.f32900f;
            this.f32932e = bottomSheetBehavior.f32895b;
            this.f32933f = bottomSheetBehavior.f32879J;
            this.f32934g = bottomSheetBehavior.f32880K;
        }
    }

    public BottomSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        int i11;
        super(context, attributeSet);
        this.f32894a = 0;
        this.f32895b = true;
        this.f32896c = false;
        this.f32907l = -1;
        this.f32908m = -1;
        this.f32871B = new C10822h(this, null);
        this.f32876G = 0.5f;
        this.f32878I = -1.0f;
        this.f32881L = true;
        this.f32882M = 4;
        this.f32883N = 4;
        this.f32888S = 0.1f;
        this.f32906k0 = new ArrayList();
        this.f32918s0 = -1;
        this.f32924v0 = new SparseIntArray();
        this.f32926w0 = new C10819e();
        this.f32903i = context.getResources().getDimensionPixelSize(AbstractC17637e.f50932F0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17645m.f51419M0);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC17645m.f51475Q0)) {
            this.f32905k = AbstractC13952c.m49397a(context, typedArrayObtainStyledAttributes, AbstractC17645m.f51475Q0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC17645m.f51722i1)) {
            this.f32929z = C11020a.m39497e(context, attributeSet, AbstractC17635c.f50868f, f32869x0).m39541m();
        }
        m38204m0(context);
        m38206n0();
        this.f32878I = typedArrayObtainStyledAttributes.getDimension(AbstractC17645m.f51461P0, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC17645m.f51433N0)) {
            m38174T0(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51433N0, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC17645m.f51447O0)) {
            m38173S0(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51447O0, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(AbstractC17645m.f51557W0);
        if (typedValuePeekValue != null && (i11 = typedValuePeekValue.data) == -1) {
            m38175U0(i11);
        } else {
            m38175U0(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51557W0, -1));
        }
        m38172R0(typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51544V0, false));
        m38170P0(typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51610a1, false));
        m38169O0(typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51517T0, true));
        m38179Y0(typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51596Z0, false));
        m38167M0(typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51489R0, true));
        m38177W0(typedArrayObtainStyledAttributes.getInt(AbstractC17645m.f51570X0, 0));
        m38171Q0(typedArrayObtainStyledAttributes.getFloat(AbstractC17645m.f51531U0, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(AbstractC17645m.f51503S0);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            m38168N0(typedValuePeekValue2.data);
        } else {
            m38168N0(typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC17645m.f51503S0, 0));
        }
        m38178X0(typedArrayObtainStyledAttributes.getInt(AbstractC17645m.f51583Y0, 500));
        this.f32911p = typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51666e1, false);
        this.f32913q = typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51680f1, false);
        this.f32915r = typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51694g1, false);
        this.f32917s = typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51708h1, true);
        this.f32919t = typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51624b1, false);
        this.f32921u = typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51638c1, false);
        this.f32923v = typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51652d1, false);
        this.f32928y = typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51736j1, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f32898d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
