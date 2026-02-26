package ua;

import android.graphics.PointF;
import android.view.MotionEvent;

/* renamed from: ua.k */
/* loaded from: classes4.dex */
public class C22073k {

    /* renamed from: a */
    public float f65640a;

    /* renamed from: b */
    public float f65641b;

    /* renamed from: c */
    public final PointF f65642c = new PointF();

    /* renamed from: d */
    public final PointF f65643d = new PointF();

    /* renamed from: a */
    public float m70391a() {
        float fM70385b = AbstractC22070h.m70385b(this.f65642c, this.f65643d);
        this.f65640a = fM70385b;
        return fM70385b;
    }

    /* renamed from: b */
    public void m70392b() {
        this.f65643d.x = (float) ((Math.cos(this.f65640a) * this.f65641b) + this.f65642c.x);
        this.f65643d.y = (float) ((Math.sin(this.f65640a) * this.f65641b) + this.f65642c.y);
    }

    /* renamed from: c */
    public float m70393c() {
        float fM70386c = AbstractC22070h.m70386c(this.f65642c, this.f65643d);
        this.f65641b = fM70386c;
        return fM70386c;
    }

    /* renamed from: d */
    public void m70394d(MotionEvent motionEvent) {
        this.f65642c.x = motionEvent.getX(0);
        this.f65642c.y = motionEvent.getY(0);
        this.f65643d.x = motionEvent.getX(1);
        this.f65643d.y = motionEvent.getY(1);
    }

    /* renamed from: e */
    public void m70395e(PointF pointF) {
        PointF pointF2 = this.f65643d;
        pointF2.x = pointF.x;
        pointF2.y = pointF.y;
    }

    /* renamed from: f */
    public void m70396f(PointF pointF) {
        PointF pointF2 = this.f65642c;
        pointF2.x = pointF.x;
        pointF2.y = pointF.y;
    }
}
