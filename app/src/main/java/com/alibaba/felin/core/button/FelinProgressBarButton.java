package com.alibaba.felin.core.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import p620t9.AbstractC21814g;
import p620t9.AbstractC21816i;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class FelinProgressBarButton extends FrameLayout {

    /* renamed from: a */
    public TextView f14556a;

    /* renamed from: b */
    public ProgressBar f14557b;

    public FelinProgressBarButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m18010a(context, attributeSet, 0, 0);
    }

    /* renamed from: a */
    public final void m18010a(Context context, AttributeSet attributeSet, int i11, int i12) {
        View.inflate(getContext(), AbstractC21816i.f64449h, this);
        this.f14556a = (TextView) findViewById(AbstractC21814g.f64410T);
        this.f14557b = (ProgressBar) findViewById(AbstractC21814g.f64394D);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64716l2, i11, i12);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64737o2, m18011b(context, 14.0f));
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(AbstractC21819l.f64730n2);
        CharSequence text = typedArrayObtainStyledAttributes.getText(AbstractC21819l.f64723m2);
        typedArrayObtainStyledAttributes.recycle();
        if (text != null) {
            this.f14556a.setText(text);
        }
        this.f14556a.setTextSize(0, dimensionPixelSize);
        this.f14556a.setTextColor(colorStateList);
    }

    /* renamed from: b */
    public final int m18011b(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        if (z11) {
            this.f14557b.setVisibility(8);
            this.f14556a.setVisibility(0);
        } else {
            this.f14557b.setVisibility(0);
            this.f14556a.setVisibility(4);
        }
        super.setEnabled(z11);
    }

    public void setText(int i11) {
        this.f14556a.setText(i11);
    }

    public void setText(String str) {
        this.f14556a.setText(str);
    }
}
