package com.alibaba.felin.core.viewgroup;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.alibaba.felin.core.foreground.ForegroundRelativeLayout;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class RoundedRelativeLayout extends ForegroundRelativeLayout {

    /* renamed from: c */
    public float[] f15298c;

    /* renamed from: d */
    public Path f15299d;

    /* renamed from: e */
    public Paint f15300e;

    /* renamed from: f */
    public boolean f15301f;

    /* renamed from: g */
    public int f15302g;

    /* renamed from: h */
    public int f15303h;

    /* renamed from: i */
    public Region f15304i;

    /* renamed from: j */
    public int f15305j;

    public RoundedRelativeLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15298c = new float[8];
        this.f15301f = false;
        this.f15305j = 10;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64718l4);
        this.f15301f = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64725m4, false);
        this.f15302g = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64767s4, -1);
        this.f15303h = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64774t4, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64732n4, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64753q4, dimensionPixelSize);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64760r4, dimensionPixelSize);
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64739o4, dimensionPixelSize);
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64746p4, dimensionPixelSize);
        typedArrayObtainStyledAttributes.recycle();
        float[] fArr = this.f15298c;
        float f11 = dimensionPixelSize2;
        fArr[0] = f11;
        fArr[1] = f11;
        float f12 = dimensionPixelSize3;
        fArr[2] = f12;
        fArr[3] = f12;
        float f13 = dimensionPixelSize5;
        fArr[4] = f13;
        fArr[5] = f13;
        float f14 = dimensionPixelSize4;
        fArr[6] = f14;
        fArr[7] = f14;
        this.f15299d = new Path();
        this.f15304i = new Region();
        Paint paint = new Paint();
        this.f15300e = paint;
        paint.setColor(-1);
        this.f15300e.setAntiAlias(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.saveLayer(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), null, 31);
        super.dispatchDraw(canvas);
        if (this.f15303h > 0) {
            this.f15300e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
            this.f15300e.setStrokeWidth(this.f15303h * 2);
            this.f15300e.setColor(this.f15302g);
            this.f15300e.setStyle(Paint.Style.STROKE);
            canvas.drawPath(this.f15299d, this.f15300e);
        }
        this.f15300e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.f15300e.setColor(-1);
        this.f15300e.setStyle(Paint.Style.FILL);
        canvas.drawPath(this.f15299d, this.f15300e);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f15304i.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // com.alibaba.felin.core.foreground.ForegroundRelativeLayout, android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        RectF rectF = new RectF();
        rectF.left = getPaddingLeft();
        rectF.top = getPaddingTop();
        rectF.right = i11 - getPaddingRight();
        rectF.bottom = i12 - getPaddingBottom();
        this.f15299d.reset();
        if (this.f15301f) {
            float fHeight = rectF.width() >= rectF.height() ? rectF.height() : rectF.width();
            PointF pointF = new PointF(i11 / 2, i12 / 2);
            this.f15299d.addCircle(pointF.x, pointF.y, fHeight / 2.0f, Path.Direction.CW);
            Path path = this.f15299d;
            int i15 = this.f15305j;
            path.moveTo(-i15, -i15);
            Path path2 = this.f15299d;
            int i16 = this.f15305j;
            path2.moveTo(i11 + i16, i12 + i16);
        } else {
            this.f15299d.addRoundRect(rectF, this.f15298c, Path.Direction.CW);
        }
        this.f15304i.setPath(this.f15299d, new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
    }
}
