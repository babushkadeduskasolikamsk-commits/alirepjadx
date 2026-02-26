package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.alibaba.wireless.security.SecExceptionCode;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import k10.AbstractC17639g;
import l10.AbstractC18834a;
import l10.AbstractC18835b;
import l10.C18837d;
import l10.C18840g;
import l10.C18841h;
import l10.C18842i;

@Deprecated
/* loaded from: classes5.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c */
    public final Rect f34746c;

    /* renamed from: d */
    public final RectF f34747d;

    /* renamed from: e */
    public final RectF f34748e;

    /* renamed from: f */
    public final int[] f34749f;

    /* renamed from: g */
    public float f34750g;

    /* renamed from: h */
    public float f34751h;

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$a */
    public class C11121a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ boolean f34752a;

        /* renamed from: b */
        public final /* synthetic */ View f34753b;

        /* renamed from: c */
        public final /* synthetic */ View f34754c;

        public C11121a(boolean z11, View view, View view2) {
            this.f34752a = z11;
            this.f34753b = view;
            this.f34754c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f34752a) {
                return;
            }
            this.f34753b.setVisibility(4);
            this.f34754c.setAlpha(1.0f);
            this.f34754c.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f34752a) {
                this.f34753b.setVisibility(0);
                this.f34754c.setAlpha(0.0f);
                this.f34754c.setVisibility(4);
            }
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$b */
    public static class C11122b {

        /* renamed from: a */
        public C18840g f34756a;

        /* renamed from: b */
        public C18842i f34757b;
    }

    public FabTransformationBehavior() {
        this.f34746c = new Rect();
        this.f34747d = new RectF();
        this.f34748e = new RectF();
        this.f34749f = new int[2];
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /* renamed from: N */
    public AnimatorSet mo40364N(View view, View view2, boolean z11, boolean z12) {
        C11122b c11122bMo40380d0 = mo40380d0(view2.getContext(), z11);
        if (z11) {
            this.f34750g = view.getTranslationX();
            this.f34751h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        m40376Z(view, view2, z11, z12, c11122bMo40380d0, arrayList, arrayList2);
        RectF rectF = this.f34747d;
        m40379c0(view, view2, z11, z12, c11122bMo40380d0, arrayList, arrayList2, rectF);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        m40375Y(view, view2, z11, c11122bMo40380d0, arrayList);
        m40378b0(view, view2, z11, z12, c11122bMo40380d0, arrayList, arrayList2);
        m40377a0(view, view2, z11, z12, c11122bMo40380d0, fWidth, fHeight, arrayList, arrayList2);
        m40374X(view, view2, z11, z12, c11122bMo40380d0, arrayList, arrayList2);
        m40373W(view, view2, z11, z12, c11122bMo40380d0, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        AbstractC18835b.m60537a(animatorSet, arrayList);
        animatorSet.addListener(new C11121a(z11, view2, view));
        int size = arrayList2.size();
        for (int i11 = 0; i11 < size; i11++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList2.get(i11));
        }
        return animatorSet;
    }

    /* renamed from: O */
    public final ViewGroup m40365O(View view) {
        View viewFindViewById = view.findViewById(AbstractC17639g.f51044F);
        return viewFindViewById != null ? m40381e0(viewFindViewById) : m40381e0(view);
    }

    /* renamed from: P */
    public final void m40366P(View view, C11122b c11122b, C18841h c18841h, C18841h c18841h2, float f11, float f12, float f13, float f14, RectF rectF) {
        float fM40371U = m40371U(c11122b, c18841h, f11, f13);
        float fM40371U2 = m40371U(c11122b, c18841h2, f12, f14);
        Rect rect = this.f34746c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f34747d;
        rectF2.set(rect);
        RectF rectF3 = this.f34748e;
        m40372V(view, rectF3);
        rectF3.offset(fM40371U, fM40371U2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    /* renamed from: Q */
    public final void m40367Q(View view, RectF rectF) {
        m40372V(view, rectF);
        rectF.offset(this.f34750g, this.f34751h);
    }

    /* renamed from: R */
    public final Pair m40368R(float f11, float f12, boolean z11, C11122b c11122b) {
        C18841h c18841hM60551h;
        C18841h c18841hM60551h2;
        if (f11 == 0.0f || f12 == 0.0f) {
            c18841hM60551h = c11122b.f34756a.m60551h("translationXLinear");
            c18841hM60551h2 = c11122b.f34756a.m60551h("translationYLinear");
        } else if ((!z11 || f12 >= 0.0f) && (z11 || f12 <= 0.0f)) {
            c18841hM60551h = c11122b.f34756a.m60551h("translationXCurveDownwards");
            c18841hM60551h2 = c11122b.f34756a.m60551h("translationYCurveDownwards");
        } else {
            c18841hM60551h = c11122b.f34756a.m60551h("translationXCurveUpwards");
            c18841hM60551h2 = c11122b.f34756a.m60551h("translationYCurveUpwards");
        }
        return new Pair(c18841hM60551h, c18841hM60551h2);
    }

    /* renamed from: S */
    public final float m40369S(View view, View view2, C18842i c18842i) {
        float fCenterX;
        float fCenterX2;
        float f11;
        RectF rectF = this.f34747d;
        RectF rectF2 = this.f34748e;
        m40367Q(view, rectF);
        m40372V(view2, rectF2);
        int i11 = c18842i.f54931a & 7;
        if (i11 == 1) {
            fCenterX = rectF2.centerX();
            fCenterX2 = rectF.centerX();
        } else if (i11 == 3) {
            fCenterX = rectF2.left;
            fCenterX2 = rectF.left;
        } else {
            if (i11 != 5) {
                f11 = 0.0f;
                return f11 + c18842i.f54932b;
            }
            fCenterX = rectF2.right;
            fCenterX2 = rectF.right;
        }
        f11 = fCenterX - fCenterX2;
        return f11 + c18842i.f54932b;
    }

    /* renamed from: T */
    public final float m40370T(View view, View view2, C18842i c18842i) {
        float fCenterY;
        float fCenterY2;
        float f11;
        RectF rectF = this.f34747d;
        RectF rectF2 = this.f34748e;
        m40367Q(view, rectF);
        m40372V(view2, rectF2);
        int i11 = c18842i.f54931a & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED;
        if (i11 == 16) {
            fCenterY = rectF2.centerY();
            fCenterY2 = rectF.centerY();
        } else if (i11 == 48) {
            fCenterY = rectF2.top;
            fCenterY2 = rectF.top;
        } else {
            if (i11 != 80) {
                f11 = 0.0f;
                return f11 + c18842i.f54933c;
            }
            fCenterY = rectF2.bottom;
            fCenterY2 = rectF.bottom;
        }
        f11 = fCenterY - fCenterY2;
        return f11 + c18842i.f54933c;
    }

    /* renamed from: U */
    public final float m40371U(C11122b c11122b, C18841h c18841h, float f11, float f12) {
        long jM60559c = c18841h.m60559c();
        long jM60560d = c18841h.m60560d();
        C18841h c18841hM60551h = c11122b.f34756a.m60551h("expansion");
        return AbstractC18834a.m60534a(f11, f12, c18841h.m60561e().getInterpolation((((c18841hM60551h.m60559c() + c18841hM60551h.m60560d()) + 17) - jM60559c) / jM60560d));
    }

    /* renamed from: V */
    public final void m40372V(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.f34749f);
        rectF.offsetTo(r0[0], r0[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* renamed from: W */
    public final void m40373W(View view, View view2, boolean z11, boolean z12, C11122b c11122b, List list, List list2) {
        ViewGroup viewGroupM40365O;
        ObjectAnimator objectAnimatorOfFloat;
        if ((view2 instanceof ViewGroup) && (viewGroupM40365O = m40365O(view2)) != null) {
            if (z11) {
                if (!z12) {
                    C18837d.f54919a.set(viewGroupM40365O, Float.valueOf(0.0f));
                }
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupM40365O, (Property<ViewGroup, Float>) C18837d.f54919a, 1.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupM40365O, (Property<ViewGroup, Float>) C18837d.f54919a, 0.0f);
            }
            c11122b.f34756a.m60551h("contentFade").m60558a(objectAnimatorOfFloat);
            list.add(objectAnimatorOfFloat);
        }
    }

    /* renamed from: X */
    public final void m40374X(View view, View view2, boolean z11, boolean z12, C11122b c11122b, List list, List list2) {
    }

    /* renamed from: Y */
    public final void m40375Y(View view, View view2, boolean z11, C11122b c11122b, List list) {
        float fM40369S = m40369S(view, view2, c11122b.f34757b);
        float fM40370T = m40370T(view, view2, c11122b.f34757b);
        Pair pairM40368R = m40368R(fM40369S, fM40370T, z11, c11122b);
        C18841h c18841h = (C18841h) pairM40368R.first;
        C18841h c18841h2 = (C18841h) pairM40368R.second;
        Property property = View.TRANSLATION_X;
        if (!z11) {
            fM40369S = this.f34750g;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fM40369S);
        Property property2 = View.TRANSLATION_Y;
        if (!z11) {
            fM40370T = this.f34751h;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fM40370T);
        c18841h.m60558a(objectAnimatorOfFloat);
        c18841h2.m60558a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    /* renamed from: Z */
    public final void m40376Z(View view, View view2, boolean z11, boolean z12, C11122b c11122b, List list, List list2) {
        ObjectAnimator objectAnimatorOfFloat;
        float fM7197B = ViewCompat.m7197B(view2) - ViewCompat.m7197B(view);
        if (z11) {
            if (!z12) {
                view2.setTranslationZ(-fM7197B);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fM7197B);
        }
        c11122b.f34756a.m60551h("elevation").m60558a(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    /* renamed from: a0 */
    public final void m40377a0(View view, View view2, boolean z11, boolean z12, C11122b c11122b, float f11, float f12, List list, List list2) {
    }

    /* renamed from: b0 */
    public final void m40378b0(View view, View view2, boolean z11, boolean z12, C11122b c11122b, List list, List list2) {
    }

    /* renamed from: c0 */
    public final void m40379c0(View view, View view2, boolean z11, boolean z12, C11122b c11122b, List list, List list2, RectF rectF) {
        C18841h c18841h;
        C18841h c18841h2;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        float fM40369S = m40369S(view, view2, c11122b.f34757b);
        float fM40370T = m40370T(view, view2, c11122b.f34757b);
        Pair pairM40368R = m40368R(fM40369S, fM40370T, z11, c11122b);
        C18841h c18841h3 = (C18841h) pairM40368R.first;
        C18841h c18841h4 = (C18841h) pairM40368R.second;
        if (z11) {
            if (!z12) {
                view2.setTranslationX(-fM40369S);
                view2.setTranslationY(-fM40370T);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            c18841h = c18841h4;
            c18841h2 = c18841h3;
            m40366P(view2, c11122b, c18841h2, c18841h, -fM40369S, -fM40370T, 0.0f, 0.0f, rectF);
        } else {
            c18841h = c18841h4;
            c18841h2 = c18841h3;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fM40369S);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fM40370T);
        }
        c18841h2.m60558a(objectAnimatorOfFloat);
        c18841h.m60558a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    /* renamed from: d0 */
    public abstract C11122b mo40380d0(Context context, boolean z11);

    /* renamed from: e0 */
    public final ViewGroup m40381e0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: i */
    public boolean mo6537i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: k */
    public void mo6539k(CoordinatorLayout.C1502e c1502e) {
        if (c1502e.f5925h == 0) {
            c1502e.f5925h = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34746c = new Rect();
        this.f34747d = new RectF();
        this.f34748e = new RectF();
        this.f34749f = new int[2];
    }
}
