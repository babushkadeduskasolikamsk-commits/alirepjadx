package com.alibaba.felin.core.progress;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import p620t9.AbstractC21814g;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class FelinMarkProgressBar extends ProgressBar {

    /* renamed from: a */
    public Drawable f14916a;

    /* renamed from: b */
    public int f14917b;

    /* renamed from: com.alibaba.felin.core.progress.FelinMarkProgressBar$a */
    public interface InterfaceC4329a {
    }

    public FelinMarkProgressBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14917b = 5;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64602U1, i11, 0);
        if (typedArrayObtainStyledAttributes != null) {
            this.f14917b = (int) typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64608V1, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private int getIndicatorHeight() {
        Drawable drawable = this.f14916a;
        if (drawable == null) {
            return 0;
        }
        return drawable.copyBounds().height();
    }

    private int getIndicatorWidth() {
        Drawable drawable = this.f14916a;
        if (drawable == null) {
            return 0;
        }
        return drawable.copyBounds().width();
    }

    /* renamed from: a */
    public final float m18237a(int i11) {
        if (getMax() > 0) {
            return i11 / getMax();
        }
        return 0.0f;
    }

    /* renamed from: b */
    public final void m18238b() {
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable == null || !(progressDrawable instanceof LayerDrawable)) {
            return;
        }
        LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
        float fM18237a = m18237a(getProgress());
        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(AbstractC21814g.f64394D);
        int i11 = layerDrawable.getBounds().right - layerDrawable.getBounds().left;
        if (drawableFindDrawableByLayerId != null) {
            Rect bounds = drawableFindDrawableByLayerId.getBounds();
            bounds.right = bounds.left + ((int) ((i11 * fM18237a) + 0.5f));
            drawableFindDrawableByLayerId.setBounds(bounds);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        try {
            Drawable progressDrawable = getProgressDrawable();
            int i11 = 0;
            if (this.f14916a != null) {
                if (progressDrawable != null && (progressDrawable instanceof LayerDrawable)) {
                    LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
                    for (int i12 = 0; i12 < layerDrawable.getNumberOfLayers(); i12++) {
                        layerDrawable.getDrawable(i12).getBounds().top = getIndicatorHeight();
                        layerDrawable.getDrawable(i12).getBounds().bottom = layerDrawable.getDrawable(i12).getBounds().height() + getIndicatorHeight();
                    }
                } else if (progressDrawable != null) {
                    progressDrawable.getBounds().top = this.f14916a.getIntrinsicHeight();
                    progressDrawable.getBounds().bottom = progressDrawable.getBounds().height() + getIndicatorHeight();
                }
            }
            m18238b();
            super.onDraw(canvas);
            if (this.f14916a != null) {
                canvas.save();
                if (progressDrawable != null && (progressDrawable instanceof LayerDrawable)) {
                    i11 = ((LayerDrawable) progressDrawable).findDrawableByLayerId(AbstractC21814g.f64394D).getBounds().right;
                } else if (progressDrawable != null) {
                    i11 = progressDrawable.getBounds().right;
                }
                canvas.translate(((i11 - (getIndicatorWidth() / 2)) - this.f14917b) + getPaddingLeft(), 0.0f);
                this.f14916a.draw(canvas);
                canvas.restore();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (this.f14916a != null) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight() + getIndicatorHeight());
        }
    }

    public void setOffset(int i11) {
        this.f14917b = i11;
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i11) {
        super.setProgress(i11);
        invalidate();
    }

    public void setProgressIndicator(Drawable drawable) {
        this.f14916a = drawable;
    }

    public void setTextFormatter(InterfaceC4329a interfaceC4329a) {
    }
}
