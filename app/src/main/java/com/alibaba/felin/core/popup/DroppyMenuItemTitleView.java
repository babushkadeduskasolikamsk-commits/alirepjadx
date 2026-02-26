package com.alibaba.felin.core.popup;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import p620t9.AbstractC21811d;
import p620t9.AbstractC21812e;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class DroppyMenuItemTitleView extends AppCompatTextView {
    public DroppyMenuItemTitleView(Context context, AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        super(context, attributeSet, i11);
        int dimension = (int) getResources().getDimension(AbstractC21812e.f64367u);
        int dimension2 = (int) getResources().getDimension(AbstractC21812e.f64366t);
        int color = getResources().getColor(AbstractC21811d.f64345b);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64553M0, i11, 0);
        int dimension3 = (int) typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64589S0, dimension);
        int dimension4 = (int) typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64595T0, dimension2);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(AbstractC21819l.f64577Q0, -1);
        int layoutDimension2 = typedArrayObtainStyledAttributes.getLayoutDimension(AbstractC21819l.f64583R0, -2);
        int color2 = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64559N0, color);
        setGravity(typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64565O0, 16));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(layoutDimension, layoutDimension2);
        layoutParams.width = layoutDimension;
        layoutParams.height = layoutDimension2;
        layoutParams.weight = typedArrayObtainStyledAttributes.getFloat(AbstractC21819l.f64601U0, 1.0f);
        layoutParams.gravity = typedArrayObtainStyledAttributes.getInteger(AbstractC21819l.f64571P0, 8388629);
        setLayoutParams(layoutParams);
        setMinHeight(dimension3);
        setMinHeight(dimension4);
        setTextColor(color2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
