package com.alibaba.felin.core.badge;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes4.dex */
public class FelinLabelView extends View {

    /* renamed from: a */
    public FelinLabelViewHelper f14497a;

    public FelinLabelView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14497a = new FelinLabelViewHelper(context, attributeSet);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f14497a.m17988b(this, canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int iM17990d = (int) (this.f14497a.m17990d() * Math.sqrt(2.0d));
        setMeasuredDimension(iM17990d, iM17990d);
    }

    public void setLabelBackGroundColor(int i11) {
        this.f14497a.m17993g(i11);
        invalidate();
    }

    public void setTextContent(String str) {
        this.f14497a.m17994h(str);
        invalidate();
    }

    public void setTextTitle(String str) {
        this.f14497a.m17995i(str);
        invalidate();
    }
}
