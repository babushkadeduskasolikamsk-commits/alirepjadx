package com.alibaba.felin.core.expanel;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class FepMaxHeightNestedScrollView extends NestedScrollView {

    /* renamed from: E */
    public int f14702E;

    public FepMaxHeightNestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m18111a0(context, attributeSet);
    }

    /* renamed from: a0 */
    private void m18111a0(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64621X2);
            this.f14702E = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64627Y2, 200);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, View.MeasureSpec.makeMeasureSpec(this.f14702E, Integer.MIN_VALUE));
    }

    public FepMaxHeightNestedScrollView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m18111a0(context, attributeSet);
    }
}
