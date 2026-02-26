package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class Guideline extends View {
    public Guideline(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        setMeasuredDimension(0, 0);
    }

    public void setGuidelineBegin(int i11) {
        ConstraintLayout.C1493b c1493b = (ConstraintLayout.C1493b) getLayoutParams();
        c1493b.f5719a = i11;
        setLayoutParams(c1493b);
    }

    public void setGuidelineEnd(int i11) {
        ConstraintLayout.C1493b c1493b = (ConstraintLayout.C1493b) getLayoutParams();
        c1493b.f5721b = i11;
        setLayoutParams(c1493b);
    }

    public void setGuidelinePercent(float f11) {
        ConstraintLayout.C1493b c1493b = (ConstraintLayout.C1493b) getLayoutParams();
        c1493b.f5723c = f11;
        setLayoutParams(c1493b);
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Guideline(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        super.setVisibility(8);
    }
}
