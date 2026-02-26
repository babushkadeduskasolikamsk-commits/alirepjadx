package com.alibaba.felin.core.popup;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import p620t9.AbstractC21812e;
import p620t9.AbstractC21813f;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class DroppyMenuSeparatorView extends LinearLayout {
    public DroppyMenuSeparatorView(Context context, AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        super(context, attributeSet, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64715l1, i11, 0);
        Drawable drawable = getResources().getDrawable(AbstractC21813f.f64378f);
        int dimensionPixelSize = getResources().getDimensionPixelSize(AbstractC21812e.f64368v);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(AbstractC21819l.f64729n1, -1);
        int layoutDimension2 = typedArrayObtainStyledAttributes.getLayoutDimension(AbstractC21819l.f64736o1, dimensionPixelSize);
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(layoutDimension, layoutDimension2);
        } else {
            layoutParams.width = layoutDimension;
            layoutParams.height = layoutDimension2;
        }
        setOrientation(0);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64722m1);
        if (drawable2 != null) {
            setBackgroundDrawable(drawable2);
        } else {
            setBackgroundDrawable(drawable);
        }
        setLayoutParams(layoutParams);
        typedArrayObtainStyledAttributes.recycle();
    }
}
