package androidx.camera.core;

import android.graphics.PointF;
import android.util.Rational;

/* renamed from: androidx.camera.core.h1 */
/* loaded from: classes3.dex */
public abstract class AbstractC0986h1 {

    /* renamed from: a */
    public Rational f3526a;

    public AbstractC0986h1() {
        this(null);
    }

    /* renamed from: d */
    public static float m3862d() {
        return 0.15f;
    }

    /* renamed from: a */
    public abstract PointF mo3863a(float f11, float f12);

    /* renamed from: b */
    public final C0983g1 m3864b(float f11, float f12) {
        return m3865c(f11, f12, m3862d());
    }

    /* renamed from: c */
    public final C0983g1 m3865c(float f11, float f12, float f13) {
        PointF pointFMo3863a = mo3863a(f11, f12);
        return new C0983g1(pointFMo3863a.x, pointFMo3863a.y, f13, this.f3526a);
    }

    /* renamed from: e */
    public void m3866e(Rational rational) {
        this.f3526a = rational;
    }

    public AbstractC0986h1(Rational rational) {
        this.f3526a = rational;
    }
}
