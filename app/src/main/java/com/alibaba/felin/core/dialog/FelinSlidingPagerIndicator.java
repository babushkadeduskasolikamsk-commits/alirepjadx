package com.alibaba.felin.core.dialog;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import p620t9.AbstractC21808a;
import p620t9.AbstractC21813f;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class FelinSlidingPagerIndicator extends LinearLayout {

    /* renamed from: a */
    public ViewPager f14617a;

    /* renamed from: b */
    public int f14618b;

    /* renamed from: c */
    public int f14619c;

    /* renamed from: d */
    public int f14620d;

    /* renamed from: e */
    public int f14621e;

    /* renamed from: f */
    public int f14622f;

    /* renamed from: g */
    public int f14623g;

    /* renamed from: h */
    public int f14624h;

    /* renamed from: i */
    public Animator f14625i;

    /* renamed from: j */
    public Animator f14626j;

    /* renamed from: k */
    public Animator f14627k;

    /* renamed from: l */
    public Animator f14628l;

    /* renamed from: m */
    public int f14629m;

    /* renamed from: n */
    public final ViewPager.InterfaceC2847i f14630n;

    /* renamed from: o */
    public DataSetObserver f14631o;

    /* renamed from: com.alibaba.felin.core.dialog.FelinSlidingPagerIndicator$a */
    public class C4271a implements ViewPager.InterfaceC2847i {
        public C4271a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: a */
        public void mo13475a(int i11, float f11, int i12) {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: b */
        public void mo13476b(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: c */
        public void mo13477c(int i11) {
            FelinSlidingPagerIndicator felinSlidingPagerIndicator;
            View childAt;
            if (FelinSlidingPagerIndicator.this.f14617a.getAdapter() == null || FelinSlidingPagerIndicator.this.f14617a.getAdapter().mo17375f() <= 0) {
                return;
            }
            if (FelinSlidingPagerIndicator.this.f14626j.isRunning()) {
                FelinSlidingPagerIndicator.this.f14626j.end();
                FelinSlidingPagerIndicator.this.f14626j.cancel();
            }
            if (FelinSlidingPagerIndicator.this.f14625i.isRunning()) {
                FelinSlidingPagerIndicator.this.f14625i.end();
                FelinSlidingPagerIndicator.this.f14625i.cancel();
            }
            if (FelinSlidingPagerIndicator.this.f14629m >= 0 && (childAt = (felinSlidingPagerIndicator = FelinSlidingPagerIndicator.this).getChildAt(felinSlidingPagerIndicator.f14629m)) != null) {
                childAt.setBackgroundResource(FelinSlidingPagerIndicator.this.f14624h);
                FelinSlidingPagerIndicator.this.f14626j.setTarget(childAt);
                FelinSlidingPagerIndicator.this.f14626j.start();
            }
            View childAt2 = FelinSlidingPagerIndicator.this.getChildAt(i11);
            if (childAt2 != null) {
                childAt2.setBackgroundResource(FelinSlidingPagerIndicator.this.f14623g);
                FelinSlidingPagerIndicator.this.f14625i.setTarget(childAt2);
                FelinSlidingPagerIndicator.this.f14625i.start();
            }
            FelinSlidingPagerIndicator.this.f14629m = i11;
        }
    }

    /* renamed from: com.alibaba.felin.core.dialog.FelinSlidingPagerIndicator$b */
    public class C4272b extends DataSetObserver {
        public C4272b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            int iMo17375f;
            super.onChanged();
            if (FelinSlidingPagerIndicator.this.f14617a == null || (iMo17375f = FelinSlidingPagerIndicator.this.f14617a.getAdapter().mo17375f()) == FelinSlidingPagerIndicator.this.getChildCount()) {
                return;
            }
            if (FelinSlidingPagerIndicator.this.f14629m < iMo17375f) {
                FelinSlidingPagerIndicator felinSlidingPagerIndicator = FelinSlidingPagerIndicator.this;
                felinSlidingPagerIndicator.f14629m = felinSlidingPagerIndicator.f14617a.getCurrentItem();
            } else {
                FelinSlidingPagerIndicator.this.f14629m = -1;
            }
            FelinSlidingPagerIndicator.this.m18050m();
        }
    }

    /* renamed from: com.alibaba.felin.core.dialog.FelinSlidingPagerIndicator$c */
    public class InterpolatorC4273c implements Interpolator {
        public InterpolatorC4273c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            return Math.abs(1.0f - f11);
        }

        public /* synthetic */ InterpolatorC4273c(FelinSlidingPagerIndicator felinSlidingPagerIndicator, C4271a c4271a) {
            this();
        }
    }

    public FelinSlidingPagerIndicator(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f14618b = -1;
        this.f14619c = -1;
        this.f14620d = -1;
        this.f14621e = AbstractC21808a.f64339a;
        this.f14622f = 0;
        int i11 = AbstractC21813f.f64383k;
        this.f14623g = i11;
        this.f14624h = i11;
        this.f14629m = -1;
        this.f14630n = new C4271a();
        this.f14631o = new C4272b();
        m18053p(context, attributeSet);
    }

    public DataSetObserver getDataSetObserver() {
        return this.f14631o;
    }

    /* renamed from: i */
    public final void m18046i(int i11, int i12, Animator animator) {
        if (animator.isRunning()) {
            animator.end();
            animator.cancel();
        }
        View view = new View(getContext());
        view.setBackgroundResource(i12);
        addView(view, this.f14619c, this.f14620d);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (i11 == 0) {
            int i13 = this.f14618b;
            layoutParams.leftMargin = i13;
            layoutParams.rightMargin = i13;
        } else {
            int i14 = this.f14618b;
            layoutParams.topMargin = i14;
            layoutParams.bottomMargin = i14;
        }
        view.setLayoutParams(layoutParams);
        animator.setTarget(view);
        animator.start();
    }

    /* renamed from: j */
    public final void m18047j(Context context) throws Resources.NotFoundException {
        int iM18051n = this.f14619c;
        if (iM18051n < 0) {
            iM18051n = m18051n(5.0f);
        }
        this.f14619c = iM18051n;
        int iM18051n2 = this.f14620d;
        if (iM18051n2 < 0) {
            iM18051n2 = m18051n(5.0f);
        }
        this.f14620d = iM18051n2;
        int iM18051n3 = this.f14618b;
        if (iM18051n3 < 0) {
            iM18051n3 = m18051n(5.0f);
        }
        this.f14618b = iM18051n3;
        int i11 = this.f14621e;
        if (i11 == 0) {
            i11 = AbstractC21808a.f64339a;
        }
        this.f14621e = i11;
        this.f14625i = m18049l(context);
        Animator animatorM18049l = m18049l(context);
        this.f14627k = animatorM18049l;
        animatorM18049l.setDuration(0L);
        this.f14626j = m18048k(context);
        Animator animatorM18048k = m18048k(context);
        this.f14628l = animatorM18048k;
        animatorM18048k.setDuration(0L);
        int i12 = this.f14623g;
        if (i12 == 0) {
            i12 = AbstractC21813f.f64383k;
        }
        this.f14623g = i12;
        int i13 = this.f14624h;
        if (i13 != 0) {
            i12 = i13;
        }
        this.f14624h = i12;
    }

    /* renamed from: k */
    public final Animator m18048k(Context context) throws Resources.NotFoundException {
        int i11 = this.f14622f;
        if (i11 != 0) {
            return AnimatorInflater.loadAnimator(context, i11);
        }
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, this.f14621e);
        animatorLoadAnimator.setInterpolator(new InterpolatorC4273c(this, null));
        return animatorLoadAnimator;
    }

    /* renamed from: l */
    public final Animator m18049l(Context context) {
        return AnimatorInflater.loadAnimator(context, this.f14621e);
    }

    /* renamed from: m */
    public final void m18050m() {
        removeAllViews();
        int iMo17375f = this.f14617a.getAdapter().mo17375f();
        if (iMo17375f <= 0) {
            return;
        }
        int currentItem = this.f14617a.getCurrentItem();
        int orientation = getOrientation();
        for (int i11 = 0; i11 < iMo17375f; i11++) {
            if (currentItem == i11) {
                m18046i(orientation, this.f14623g, this.f14627k);
            } else {
                m18046i(orientation, this.f14624h, this.f14628l);
            }
        }
    }

    /* renamed from: n */
    public int m18051n(float f11) {
        return (int) ((f11 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: o */
    public final void m18052o(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64758r2);
        this.f14619c = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64475A2, -1);
        this.f14620d = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64800x2, -1);
        this.f14618b = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64807y2, -1);
        this.f14621e = typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64765s2, AbstractC21808a.f64339a);
        this.f14622f = typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64772t2, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64779u2, AbstractC21813f.f64383k);
        this.f14623g = resourceId;
        this.f14624h = typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64786v2, resourceId);
        setOrientation(typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64814z2, -1) == 1 ? 1 : 0);
        int i11 = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64793w2, -1);
        if (i11 < 0) {
            i11 = 17;
        }
        setGravity(i11);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: p */
    public final void m18053p(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        m18052o(context, attributeSet);
        m18047j(context);
    }

    public void setViewPager(ViewPager viewPager) {
        this.f14617a = viewPager;
        if (viewPager == null || viewPager.getAdapter() == null) {
            return;
        }
        this.f14629m = -1;
        m18050m();
        this.f14617a.m13433J(this.f14630n);
        this.f14617a.m13446c(this.f14630n);
        this.f14630n.mo13477c(this.f14617a.getCurrentItem());
    }

    public FelinSlidingPagerIndicator(Context context, AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        super(context, attributeSet, i11);
        this.f14618b = -1;
        this.f14619c = -1;
        this.f14620d = -1;
        this.f14621e = AbstractC21808a.f64339a;
        this.f14622f = 0;
        int i12 = AbstractC21813f.f64383k;
        this.f14623g = i12;
        this.f14624h = i12;
        this.f14629m = -1;
        this.f14630n = new C4271a();
        this.f14631o = new C4272b();
        m18053p(context, attributeSet);
    }
}
