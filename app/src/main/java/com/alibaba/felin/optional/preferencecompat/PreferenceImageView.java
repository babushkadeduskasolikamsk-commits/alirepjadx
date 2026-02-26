package com.alibaba.felin.optional.preferencecompat;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes4.dex */
public class PreferenceImageView extends ImageView {

    /* renamed from: a */
    public int f15915a;

    /* renamed from: b */
    public int f15916b;

    public PreferenceImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15915a = 1073741823;
        this.f15916b = 1073741823;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int size = View.MeasureSpec.getSize(i11);
            int i13 = this.f15915a;
            if (i13 != Integer.MAX_VALUE && (i13 < size || mode == 0)) {
                i11 = View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE);
            }
        }
        int mode2 = View.MeasureSpec.getMode(i12);
        if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            int size2 = View.MeasureSpec.getSize(i12);
            int i14 = this.f15916b;
            if (i14 != Integer.MAX_VALUE && (i14 < size2 || mode2 == 0)) {
                i12 = View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE);
            }
        }
        super.onMeasure(i11, i12);
    }

    @Override // android.widget.ImageView
    public void setMaxHeight(int i11) {
        super.setMaxHeight(i11);
        this.f15916b = i11;
    }

    @Override // android.widget.ImageView
    public void setMaxWidth(int i11) {
        super.setMaxWidth(i11);
        this.f15915a = i11;
    }

    public PreferenceImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15915a = 1073741823;
        this.f15916b = 1073741823;
    }
}
