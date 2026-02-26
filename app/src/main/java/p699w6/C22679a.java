package p699w6;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.C3983i;

/* renamed from: w6.a */
/* loaded from: classes3.dex */
public class C22679a {

    /* renamed from: a */
    public final C3983i f67419a;

    /* renamed from: b */
    public final Object f67420b;

    /* renamed from: c */
    public Object f67421c;

    /* renamed from: d */
    public final Interpolator f67422d;

    /* renamed from: e */
    public final Interpolator f67423e;

    /* renamed from: f */
    public final Interpolator f67424f;

    /* renamed from: g */
    public final float f67425g;

    /* renamed from: h */
    public Float f67426h;

    /* renamed from: i */
    public float f67427i;

    /* renamed from: j */
    public float f67428j;

    /* renamed from: k */
    public int f67429k;

    /* renamed from: l */
    public int f67430l;

    /* renamed from: m */
    public float f67431m;

    /* renamed from: n */
    public float f67432n;

    /* renamed from: o */
    public PointF f67433o;

    /* renamed from: p */
    public PointF f67434p;

    public C22679a(C3983i c3983i, Object obj, Object obj2, Interpolator interpolator, float f11, Float f12) {
        this.f67427i = -3987645.8f;
        this.f67428j = -3987645.8f;
        this.f67429k = 784923401;
        this.f67430l = 784923401;
        this.f67431m = Float.MIN_VALUE;
        this.f67432n = Float.MIN_VALUE;
        this.f67433o = null;
        this.f67434p = null;
        this.f67419a = c3983i;
        this.f67420b = obj;
        this.f67421c = obj2;
        this.f67422d = interpolator;
        this.f67423e = null;
        this.f67424f = null;
        this.f67425g = f11;
        this.f67426h = f12;
    }

    /* renamed from: a */
    public boolean m72237a(float f11) {
        return f11 >= m72242f() && f11 < m72239c();
    }

    /* renamed from: b */
    public C22679a m72238b(Object obj, Object obj2) {
        return new C22679a(obj, obj2);
    }

    /* renamed from: c */
    public float m72239c() {
        if (this.f67419a == null) {
            return 1.0f;
        }
        if (this.f67432n == Float.MIN_VALUE) {
            if (this.f67426h == null) {
                this.f67432n = 1.0f;
            } else {
                this.f67432n = (float) (m72242f() + ((this.f67426h.floatValue() - this.f67425g) / this.f67419a.m16688e()));
            }
        }
        return this.f67432n;
    }

    /* renamed from: d */
    public float m72240d() {
        if (this.f67428j == -3987645.8f) {
            this.f67428j = ((Float) this.f67421c).floatValue();
        }
        return this.f67428j;
    }

    /* renamed from: e */
    public int m72241e() {
        if (this.f67430l == 784923401) {
            this.f67430l = ((Integer) this.f67421c).intValue();
        }
        return this.f67430l;
    }

    /* renamed from: f */
    public float m72242f() {
        C3983i c3983i = this.f67419a;
        if (c3983i == null) {
            return 0.0f;
        }
        if (this.f67431m == Float.MIN_VALUE) {
            this.f67431m = (this.f67425g - c3983i.m16699p()) / this.f67419a.m16688e();
        }
        return this.f67431m;
    }

    /* renamed from: g */
    public float m72243g() {
        if (this.f67427i == -3987645.8f) {
            this.f67427i = ((Float) this.f67420b).floatValue();
        }
        return this.f67427i;
    }

    /* renamed from: h */
    public int m72244h() {
        if (this.f67429k == 784923401) {
            this.f67429k = ((Integer) this.f67420b).intValue();
        }
        return this.f67429k;
    }

    /* renamed from: i */
    public boolean m72245i() {
        return this.f67422d == null && this.f67423e == null && this.f67424f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f67420b + ", endValue=" + this.f67421c + ", startFrame=" + this.f67425g + ", endFrame=" + this.f67426h + ", interpolator=" + this.f67422d + '}';
    }

    public C22679a(C3983i c3983i, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, float f11, Float f12) {
        this.f67427i = -3987645.8f;
        this.f67428j = -3987645.8f;
        this.f67429k = 784923401;
        this.f67430l = 784923401;
        this.f67431m = Float.MIN_VALUE;
        this.f67432n = Float.MIN_VALUE;
        this.f67433o = null;
        this.f67434p = null;
        this.f67419a = c3983i;
        this.f67420b = obj;
        this.f67421c = obj2;
        this.f67422d = null;
        this.f67423e = interpolator;
        this.f67424f = interpolator2;
        this.f67425g = f11;
        this.f67426h = f12;
    }

    public C22679a(C3983i c3983i, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f11, Float f12) {
        this.f67427i = -3987645.8f;
        this.f67428j = -3987645.8f;
        this.f67429k = 784923401;
        this.f67430l = 784923401;
        this.f67431m = Float.MIN_VALUE;
        this.f67432n = Float.MIN_VALUE;
        this.f67433o = null;
        this.f67434p = null;
        this.f67419a = c3983i;
        this.f67420b = obj;
        this.f67421c = obj2;
        this.f67422d = interpolator;
        this.f67423e = interpolator2;
        this.f67424f = interpolator3;
        this.f67425g = f11;
        this.f67426h = f12;
    }

    public C22679a(Object obj) {
        this.f67427i = -3987645.8f;
        this.f67428j = -3987645.8f;
        this.f67429k = 784923401;
        this.f67430l = 784923401;
        this.f67431m = Float.MIN_VALUE;
        this.f67432n = Float.MIN_VALUE;
        this.f67433o = null;
        this.f67434p = null;
        this.f67419a = null;
        this.f67420b = obj;
        this.f67421c = obj;
        this.f67422d = null;
        this.f67423e = null;
        this.f67424f = null;
        this.f67425g = Float.MIN_VALUE;
        this.f67426h = Float.valueOf(Float.MAX_VALUE);
    }

    public C22679a(Object obj, Object obj2) {
        this.f67427i = -3987645.8f;
        this.f67428j = -3987645.8f;
        this.f67429k = 784923401;
        this.f67430l = 784923401;
        this.f67431m = Float.MIN_VALUE;
        this.f67432n = Float.MIN_VALUE;
        this.f67433o = null;
        this.f67434p = null;
        this.f67419a = null;
        this.f67420b = obj;
        this.f67421c = obj2;
        this.f67422d = null;
        this.f67423e = null;
        this.f67424f = null;
        this.f67425g = Float.MIN_VALUE;
        this.f67426h = Float.valueOf(Float.MAX_VALUE);
    }
}
