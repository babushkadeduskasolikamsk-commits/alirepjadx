package com.alibaba.felin.core.popup;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import p620t9.AbstractC21812e;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class DroppyMenuItemIconView extends AppCompatImageView {
    public DroppyMenuItemIconView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        int dimension = (int) getResources().getDimension(AbstractC21812e.f64359m);
        int dimension2 = (int) getResources().getDimension(AbstractC21812e.f64358l);
        int dimension3 = (int) getResources().getDimension(AbstractC21812e.f64356j);
        int dimension4 = (int) getResources().getDimension(AbstractC21812e.f64357k);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64494D0, i11, 0);
        int dimension5 = (int) typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64535J0, dimension);
        int dimension6 = (int) typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64541K0, dimension2);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(AbstractC21819l.f64508F0, -2);
        int layoutDimension2 = typedArrayObtainStyledAttributes.getLayoutDimension(AbstractC21819l.f64515G0, -2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(layoutDimension, layoutDimension2);
        layoutParams.rightMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64529I0, dimension4);
        layoutParams.leftMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64522H0, dimension3);
        layoutParams.width = layoutDimension;
        layoutParams.height = layoutDimension2;
        layoutParams.weight = typedArrayObtainStyledAttributes.getFloat(AbstractC21819l.f64547L0, 0.0f);
        layoutParams.gravity = typedArrayObtainStyledAttributes.getInteger(AbstractC21819l.f64501E0, 8388627);
        setMaxHeight(dimension5);
        setMaxHeight(dimension6);
        setLayoutParams(layoutParams);
        typedArrayObtainStyledAttributes.recycle();
    }
}
