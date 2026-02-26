package com.alibaba.felin.core.step.vertical;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* loaded from: classes4.dex */
public class ClipOvalFrameLayout extends FrameLayout {

    /* renamed from: a */
    public Path f15079a;

    public ClipOvalFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15079a = new Path();
        m18313a();
    }

    /* renamed from: b */
    public static boolean m18312b() {
        return false;
    }

    /* renamed from: a */
    public final void m18313a() {
        if (m18312b()) {
            return;
        }
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!m18312b()) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.f15079a);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (m18312b()) {
            float f11 = i11 / 2.0f;
            float f12 = i12 / 2.0f;
            this.f15079a.reset();
            this.f15079a.addCircle(f11, f12, Math.min(f11, f12), Path.Direction.CW);
            this.f15079a.close();
        }
    }

    public ClipOvalFrameLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15079a = new Path();
        m18313a();
    }
}
