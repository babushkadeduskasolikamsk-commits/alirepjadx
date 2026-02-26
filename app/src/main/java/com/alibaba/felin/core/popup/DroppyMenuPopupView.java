package com.alibaba.felin.core.popup;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ScrollView;
import p620t9.AbstractC21813f;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class DroppyMenuPopupView extends ScrollView {
    public DroppyMenuPopupView(Context context, AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        super(context, attributeSet, i11);
        Drawable drawable = getResources().getDrawable(AbstractC21813f.f64377e);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64687h1, i11, 0);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64694i1);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(AbstractC21819l.f64708k1, -2);
        int layoutDimension2 = typedArrayObtainStyledAttributes.getLayoutDimension(AbstractC21819l.f64701j1, -2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(layoutDimension2, layoutDimension);
        } else {
            layoutParams.width = layoutDimension2;
            layoutParams.height = layoutDimension;
        }
        setLayoutParams(layoutParams);
        if (drawable2 != null) {
            setBackgroundDrawable(drawable2);
        } else {
            setBackgroundDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
