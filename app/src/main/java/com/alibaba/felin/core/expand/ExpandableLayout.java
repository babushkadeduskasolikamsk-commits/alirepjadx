package com.alibaba.felin.core.expand;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import p620t9.AbstractC21814g;
import p620t9.AbstractC21816i;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class ExpandableLayout extends RelativeLayout {

    /* renamed from: a */
    public Boolean f14670a;

    /* renamed from: b */
    public Boolean f14671b;

    /* renamed from: c */
    public Integer f14672c;

    /* renamed from: d */
    public FrameLayout f14673d;

    /* renamed from: e */
    public Animation.AnimationListener f14674e;

    public ExpandableLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Boolean bool = Boolean.FALSE;
        this.f14670a = bool;
        this.f14671b = bool;
        m18085a(context, attributeSet);
    }

    /* renamed from: a */
    public final void m18085a(Context context, AttributeSet attributeSet) {
        View viewInflate = View.inflate(context, AbstractC21816i.f64447f, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64743p1);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64750q1, -1);
        this.f14673d = (FrameLayout) viewInflate.findViewById(AbstractC21814g.f64413W);
        if (resourceId == -1) {
            throw new IllegalArgumentException("HeaderLayout and ContentLayout cannot be null!");
        }
        if (isInEditMode()) {
            return;
        }
        this.f14672c = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64757r1, getContext().getResources().getInteger(R.integer.config_shortAnimTime)));
        View viewInflate2 = View.inflate(context, resourceId, null);
        viewInflate2.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f14673d.addView(viewInflate2);
        this.f14673d.setVisibility(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public FrameLayout getContentLayout() {
        return this.f14673d;
    }

    @Override // android.view.ViewGroup
    public void setLayoutAnimationListener(Animation.AnimationListener animationListener) {
        this.f14674e = animationListener;
    }
}
