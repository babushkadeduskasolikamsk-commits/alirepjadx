package com.alibaba.felin.core.progress.horizontal;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* renamed from: com.alibaba.felin.core.progress.horizontal.m */
/* loaded from: classes4.dex */
public class C4344m extends AbstractC4342k {

    /* renamed from: m */
    public static final RectF f14961m = new RectF(-180.0f, -1.0f, 180.0f, 1.0f);

    /* renamed from: n */
    public static final RectF f14962n = new RectF(-180.0f, -5.0f, 180.0f, 5.0f);

    /* renamed from: i */
    public int f14963i;

    /* renamed from: j */
    public int f14964j;

    /* renamed from: k */
    public boolean f14965k;

    /* renamed from: l */
    public float f14966l;

    public C4344m(Context context) {
        super(context);
        this.f14965k = true;
        float f11 = context.getResources().getDisplayMetrics().density;
        this.f14963i = Math.round(3.2f * f11);
        this.f14964j = Math.round(f11 * 16.0f);
        this.f14966l = AbstractC4345n.m18258b(R.attr.disabledAlpha, context);
    }

    /* renamed from: f */
    private static void m18255f(Canvas canvas, Paint paint) {
        canvas.drawRect(f14961m, paint);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4342k
    /* renamed from: c */
    public void mo18246c(Canvas canvas, int i11, int i12, Paint paint) {
        if (this.f14953a) {
            RectF rectF = f14962n;
            canvas.scale(i11 / rectF.width(), i12 / rectF.height());
            canvas.translate(rectF.width() / 2.0f, rectF.height() / 2.0f);
        } else {
            RectF rectF2 = f14961m;
            canvas.scale(i11 / rectF2.width(), i12 / rectF2.height());
            canvas.translate(rectF2.width() / 2.0f, rectF2.height() / 2.0f);
        }
        if (this.f14965k) {
            paint.setAlpha(Math.round(this.f14955c * this.f14966l));
            m18255f(canvas, paint);
            paint.setAlpha(this.f14955c);
        }
        m18256e(canvas, paint);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4342k
    /* renamed from: d */
    public void mo18247d(Paint paint) {
        paint.setStyle(Paint.Style.FILL);
    }

    /* renamed from: e */
    public final void m18256e(Canvas canvas, Paint paint) {
        int level = getLevel();
        if (level == 0) {
            return;
        }
        int iSave = canvas.save();
        RectF rectF = f14961m;
        canvas.scale(level / 10000.0f, 1.0f, rectF.left, 0.0f);
        canvas.drawRect(rectF, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f14953a ? this.f14964j : this.f14963i;
    }

    public boolean getShowTrack() {
        return this.f14965k;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i11) {
        invalidateSelf();
        return true;
    }

    public void setShowTrack(boolean z11) {
        if (this.f14965k != z11) {
            this.f14965k = z11;
            invalidateSelf();
        }
    }
}
