package com.alibaba.felin.core.popup;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import p620t9.AbstractC21810c;
import p620t9.AbstractC21812e;
import p620t9.AbstractC21813f;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class DroppyMenuItemView extends LinearLayout {
    public DroppyMenuItemView(Context context, AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        super(context, attributeSet, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64607V0, i11, 0);
        Drawable drawable = getResources().getDrawable(AbstractC21813f.f64376d);
        float dimension = getResources().getDimension(AbstractC21812e.f64361o);
        float dimension2 = getResources().getDimension(AbstractC21812e.f64360n);
        boolean z11 = getResources().getBoolean(AbstractC21810c.f64343a);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64673f1, dimension);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64680g1, dimension2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        setMinimumWidth((int) dimension3);
        setMinimumHeight((int) dimension4);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(AbstractC21819l.f64659d1, -1);
        int layoutDimension2 = typedArrayObtainStyledAttributes.getLayoutDimension(AbstractC21819l.f64666e1, -2);
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(layoutDimension, layoutDimension2);
        } else {
            layoutParams.width = layoutDimension;
            layoutParams.height = layoutDimension2;
        }
        setClickable(typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64652c1, z11));
        setOrientation(0);
        setGravity(typedArrayObtainStyledAttributes.getInteger(AbstractC21819l.f64613W0, 16));
        setPadding((int) typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64625Y0, (int) getResources().getDimension(AbstractC21812e.f64363q)), (int) typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64631Z0, (int) getResources().getDimension(AbstractC21812e.f64365s)), (int) typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64638a1, (int) getResources().getDimension(AbstractC21812e.f64364r)), (int) typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64645b1, (int) getResources().getDimension(AbstractC21812e.f64362p)));
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64619X0);
        if (drawable2 != null) {
            setBackgroundDrawable(drawable2);
        } else {
            setBackgroundDrawable(drawable);
        }
        setLayoutParams(layoutParams);
        typedArrayObtainStyledAttributes.recycle();
    }
}
