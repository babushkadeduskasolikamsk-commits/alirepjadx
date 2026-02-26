package com.alibaba.felin.core.text;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class AutoFitTextView extends CustomTextView {

    /* renamed from: a */
    public float f15242a;

    /* renamed from: b */
    public float f15243b;

    /* renamed from: c */
    public int f15244c;

    public AutoFitTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m18377b(context, attributeSet);
    }

    /* renamed from: a */
    public void m18376a() {
        if (this.f15244c > 0) {
            if (getLineCount() > this.f15244c) {
                setTextSize(this.f15242a);
            } else {
                setTextSize(this.f15243b);
            }
        }
    }

    /* renamed from: b */
    public final void m18377b(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            this.f15242a = 14.0f;
            this.f15243b = 16.0f;
            this.f15244c = 1;
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64783v);
        if (typedArrayObtainStyledAttributes != null) {
            this.f15242a = m18378c(context, typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64804y, 42.0f));
            this.f15243b = m18378c(context, typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64797x, 48.0f));
            this.f15244c = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64790w, 1);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: c */
    public final float m18378c(Context context, float f11) {
        if (context != null) {
            return f11 / context.getResources().getDisplayMetrics().scaledDensity;
        }
        return 0.0f;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i11, int i12) {
        m18376a();
        super.onMeasure(i11, i12);
    }
}
