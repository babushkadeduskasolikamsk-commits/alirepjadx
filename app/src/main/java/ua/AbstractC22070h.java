package ua;

import android.graphics.PointF;
import android.view.MotionEvent;

/* renamed from: ua.h */
/* loaded from: classes4.dex */
public abstract class AbstractC22070h {
    /* renamed from: a */
    public static float m70384a(float f11, float f12, float f13, float f14) {
        return (float) Math.atan2(f14 - f12, f13 - f11);
    }

    /* renamed from: b */
    public static float m70385b(PointF pointF, PointF pointF2) {
        return m70384a(pointF.x, pointF.y, pointF2.x, pointF2.y);
    }

    /* renamed from: c */
    public static float m70386c(PointF pointF, PointF pointF2) {
        float f11 = pointF.x - pointF2.x;
        float f12 = pointF.y - pointF2.y;
        return (float) Math.sqrt((f11 * f11) + (f12 * f12));
    }

    /* renamed from: d */
    public static float m70387d(MotionEvent motionEvent) {
        float x11 = motionEvent.getX(0) - motionEvent.getX(1);
        float y11 = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x11 * x11) + (y11 * y11));
    }

    /* renamed from: e */
    public static void m70388e(float f11, float f12, float f13, float f14, PointF pointF) {
        pointF.x = (f11 + f13) / 2.0f;
        pointF.y = (f12 + f14) / 2.0f;
    }

    /* renamed from: f */
    public static void m70389f(MotionEvent motionEvent, PointF pointF) {
        m70388e(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1), pointF);
    }
}
