package com.aliexpress.framework.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import p563rq.AbstractC20863h;

/* loaded from: classes4.dex */
public class GradientTextView extends AppCompatTextView {

    /* renamed from: h */
    public int f24559h;

    /* renamed from: i */
    public int f24560i;

    /* renamed from: j */
    public Shader f24561j;

    public GradientTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        if (isInEditMode()) {
            return;
        }
        m29993r(context, attributeSet, i11);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        m29992q();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
    }

    /* renamed from: q */
    public void m29992q() {
        if (this.f24559h == 0 || this.f24560i == 0) {
            return;
        }
        this.f24561j = new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{this.f24559h, this.f24560i}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        getPaint().setShader(this.f24561j);
    }

    /* renamed from: r */
    public void m29993r(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC20863h.f61797f, i11, 0);
        try {
            this.f24559h = typedArrayObtainStyledAttributes.getInt(AbstractC20863h.f61799h, 0);
            this.f24560i = typedArrayObtainStyledAttributes.getInt(AbstractC20863h.f61798g, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
