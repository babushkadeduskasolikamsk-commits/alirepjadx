package p509q6;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.InterfaceC3992m0;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.Collections;
import p509q6.AbstractC20371a;
import p699w6.C22679a;
import p699w6.C22681c;
import p699w6.C22682d;

/* renamed from: q6.p */
/* loaded from: classes3.dex */
public class C20386p {

    /* renamed from: a */
    public final Matrix f60023a = new Matrix();

    /* renamed from: b */
    public final Matrix f60024b;

    /* renamed from: c */
    public final Matrix f60025c;

    /* renamed from: d */
    public final Matrix f60026d;

    /* renamed from: e */
    public final float[] f60027e;

    /* renamed from: f */
    public AbstractC20371a f60028f;

    /* renamed from: g */
    public AbstractC20371a f60029g;

    /* renamed from: h */
    public AbstractC20371a f60030h;

    /* renamed from: i */
    public AbstractC20371a f60031i;

    /* renamed from: j */
    public AbstractC20371a f60032j;

    /* renamed from: k */
    public C20374d f60033k;

    /* renamed from: l */
    public C20374d f60034l;

    /* renamed from: m */
    public AbstractC20371a f60035m;

    /* renamed from: n */
    public AbstractC20371a f60036n;

    /* renamed from: o */
    public final boolean f60037o;

    public C20386p(AnimatableTransform animatableTransform) {
        this.f60028f = animatableTransform.getAnchorPoint() == null ? null : animatableTransform.getAnchorPoint().createAnimation();
        this.f60029g = animatableTransform.getPosition() == null ? null : animatableTransform.getPosition().createAnimation();
        this.f60030h = animatableTransform.getScale() == null ? null : animatableTransform.getScale().createAnimation();
        this.f60031i = animatableTransform.getRotation() == null ? null : animatableTransform.getRotation().createAnimation();
        this.f60033k = animatableTransform.getSkew() == null ? null : animatableTransform.getSkew().createAnimation();
        this.f60037o = animatableTransform.isAutoOrient();
        if (this.f60033k != null) {
            this.f60024b = new Matrix();
            this.f60025c = new Matrix();
            this.f60026d = new Matrix();
            this.f60027e = new float[9];
        } else {
            this.f60024b = null;
            this.f60025c = null;
            this.f60026d = null;
            this.f60027e = null;
        }
        this.f60034l = animatableTransform.getSkewAngle() == null ? null : animatableTransform.getSkewAngle().createAnimation();
        if (animatableTransform.getOpacity() != null) {
            this.f60032j = animatableTransform.getOpacity().createAnimation();
        }
        if (animatableTransform.getStartOpacity() != null) {
            this.f60035m = animatableTransform.getStartOpacity().createAnimation();
        } else {
            this.f60035m = null;
        }
        if (animatableTransform.getEndOpacity() != null) {
            this.f60036n = animatableTransform.getEndOpacity().createAnimation();
        } else {
            this.f60036n = null;
        }
    }

    /* renamed from: a */
    public void m65269a(BaseLayer baseLayer) {
        baseLayer.addAnimation(this.f60032j);
        baseLayer.addAnimation(this.f60035m);
        baseLayer.addAnimation(this.f60036n);
        baseLayer.addAnimation(this.f60028f);
        baseLayer.addAnimation(this.f60029g);
        baseLayer.addAnimation(this.f60030h);
        baseLayer.addAnimation(this.f60031i);
        baseLayer.addAnimation(this.f60033k);
        baseLayer.addAnimation(this.f60034l);
    }

    /* renamed from: b */
    public void m65270b(AbstractC20371a.b bVar) {
        AbstractC20371a abstractC20371a = this.f60032j;
        if (abstractC20371a != null) {
            abstractC20371a.m65212a(bVar);
        }
        AbstractC20371a abstractC20371a2 = this.f60035m;
        if (abstractC20371a2 != null) {
            abstractC20371a2.m65212a(bVar);
        }
        AbstractC20371a abstractC20371a3 = this.f60036n;
        if (abstractC20371a3 != null) {
            abstractC20371a3.m65212a(bVar);
        }
        AbstractC20371a abstractC20371a4 = this.f60028f;
        if (abstractC20371a4 != null) {
            abstractC20371a4.m65212a(bVar);
        }
        AbstractC20371a abstractC20371a5 = this.f60029g;
        if (abstractC20371a5 != null) {
            abstractC20371a5.m65212a(bVar);
        }
        AbstractC20371a abstractC20371a6 = this.f60030h;
        if (abstractC20371a6 != null) {
            abstractC20371a6.m65212a(bVar);
        }
        AbstractC20371a abstractC20371a7 = this.f60031i;
        if (abstractC20371a7 != null) {
            abstractC20371a7.m65212a(bVar);
        }
        C20374d c20374d = this.f60033k;
        if (c20374d != null) {
            c20374d.m65212a(bVar);
        }
        C20374d c20374d2 = this.f60034l;
        if (c20374d2 != null) {
            c20374d2.m65212a(bVar);
        }
    }

    /* renamed from: c */
    public boolean m65271c(Object obj, C22681c c22681c) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (obj == InterfaceC3992m0.f13497f) {
            AbstractC20371a abstractC20371a = this.f60028f;
            if (abstractC20371a == null) {
                this.f60028f = new C20387q(c22681c, new PointF());
                return true;
            }
            abstractC20371a.m65226o(c22681c);
            return true;
        }
        if (obj == InterfaceC3992m0.f13498g) {
            AbstractC20371a abstractC20371a2 = this.f60029g;
            if (abstractC20371a2 == null) {
                this.f60029g = new C20387q(c22681c, new PointF());
                return true;
            }
            abstractC20371a2.m65226o(c22681c);
            return true;
        }
        if (obj == InterfaceC3992m0.f13499h) {
            AbstractC20371a abstractC20371a3 = this.f60029g;
            if (abstractC20371a3 instanceof C20384n) {
                ((C20384n) abstractC20371a3).m65264t(c22681c);
                return true;
            }
        }
        if (obj == InterfaceC3992m0.f13500i) {
            AbstractC20371a abstractC20371a4 = this.f60029g;
            if (abstractC20371a4 instanceof C20384n) {
                ((C20384n) abstractC20371a4).m65265u(c22681c);
                return true;
            }
        }
        if (obj == InterfaceC3992m0.f13506o) {
            AbstractC20371a abstractC20371a5 = this.f60030h;
            if (abstractC20371a5 == null) {
                this.f60030h = new C20387q(c22681c, new C22682d());
                return true;
            }
            abstractC20371a5.m65226o(c22681c);
            return true;
        }
        if (obj == InterfaceC3992m0.f13507p) {
            AbstractC20371a abstractC20371a6 = this.f60031i;
            if (abstractC20371a6 == null) {
                this.f60031i = new C20387q(c22681c, fValueOf2);
                return true;
            }
            abstractC20371a6.m65226o(c22681c);
            return true;
        }
        if (obj == InterfaceC3992m0.f13494c) {
            AbstractC20371a abstractC20371a7 = this.f60032j;
            if (abstractC20371a7 == null) {
                this.f60032j = new C20387q(c22681c, 100);
                return true;
            }
            abstractC20371a7.m65226o(c22681c);
            return true;
        }
        if (obj == InterfaceC3992m0.f13478C) {
            AbstractC20371a abstractC20371a8 = this.f60035m;
            if (abstractC20371a8 == null) {
                this.f60035m = new C20387q(c22681c, fValueOf);
                return true;
            }
            abstractC20371a8.m65226o(c22681c);
            return true;
        }
        if (obj == InterfaceC3992m0.f13479D) {
            AbstractC20371a abstractC20371a9 = this.f60036n;
            if (abstractC20371a9 == null) {
                this.f60036n = new C20387q(c22681c, fValueOf);
                return true;
            }
            abstractC20371a9.m65226o(c22681c);
            return true;
        }
        if (obj == InterfaceC3992m0.f13508q) {
            if (this.f60033k == null) {
                this.f60033k = new C20374d(Collections.singletonList(new C22679a(fValueOf2)));
            }
            this.f60033k.m65226o(c22681c);
            return true;
        }
        if (obj != InterfaceC3992m0.f13509r) {
            return false;
        }
        if (this.f60034l == null) {
            this.f60034l = new C20374d(Collections.singletonList(new C22679a(fValueOf2)));
        }
        this.f60034l.m65226o(c22681c);
        return true;
    }

    /* renamed from: d */
    public final void m65272d() {
        for (int i11 = 0; i11 < 9; i11++) {
            this.f60027e[i11] = 0.0f;
        }
    }

    /* renamed from: e */
    public AbstractC20371a m65273e() {
        return this.f60036n;
    }

    /* renamed from: f */
    public Matrix m65274f() {
        PointF pointF;
        C22682d c22682d;
        PointF pointF2;
        this.f60023a.reset();
        AbstractC20371a abstractC20371a = this.f60029g;
        if (abstractC20371a != null && (pointF2 = (PointF) abstractC20371a.mo65219h()) != null) {
            float f11 = pointF2.x;
            if (f11 != 0.0f || pointF2.y != 0.0f) {
                this.f60023a.preTranslate(f11, pointF2.y);
            }
        }
        if (!this.f60037o) {
            AbstractC20371a abstractC20371a2 = this.f60031i;
            if (abstractC20371a2 != null) {
                float fFloatValue = abstractC20371a2 instanceof C20387q ? ((Float) abstractC20371a2.mo65219h()).floatValue() : ((C20374d) abstractC20371a2).m65245r();
                if (fFloatValue != 0.0f) {
                    this.f60023a.preRotate(fFloatValue);
                }
            }
        } else if (abstractC20371a != null) {
            float fM65217f = abstractC20371a.m65217f();
            PointF pointF3 = (PointF) abstractC20371a.mo65219h();
            float f12 = pointF3.x;
            float f13 = pointF3.y;
            abstractC20371a.mo65225n(1.0E-4f + fM65217f);
            PointF pointF4 = (PointF) abstractC20371a.mo65219h();
            abstractC20371a.mo65225n(fM65217f);
            this.f60023a.preRotate((float) Math.toDegrees(Math.atan2(pointF4.y - f13, pointF4.x - f12)));
        }
        if (this.f60033k != null) {
            float fCos = this.f60034l == null ? 0.0f : (float) Math.cos(Math.toRadians((-r3.m65245r()) + 90.0f));
            float fSin = this.f60034l == null ? 1.0f : (float) Math.sin(Math.toRadians((-r5.m65245r()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(r0.m65245r()));
            m65272d();
            float[] fArr = this.f60027e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f14 = -fSin;
            fArr[3] = f14;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f60024b.setValues(fArr);
            m65272d();
            float[] fArr2 = this.f60027e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f60025c.setValues(fArr2);
            m65272d();
            float[] fArr3 = this.f60027e;
            fArr3[0] = fCos;
            fArr3[1] = f14;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f60026d.setValues(fArr3);
            this.f60025c.preConcat(this.f60024b);
            this.f60026d.preConcat(this.f60025c);
            this.f60023a.preConcat(this.f60026d);
        }
        AbstractC20371a abstractC20371a3 = this.f60030h;
        if (abstractC20371a3 != null && (c22682d = (C22682d) abstractC20371a3.mo65219h()) != null && (c22682d.m72257b() != 1.0f || c22682d.m72258c() != 1.0f)) {
            this.f60023a.preScale(c22682d.m72257b(), c22682d.m72258c());
        }
        AbstractC20371a abstractC20371a4 = this.f60028f;
        if (abstractC20371a4 != null && (pointF = (PointF) abstractC20371a4.mo65219h()) != null) {
            float f15 = pointF.x;
            if (f15 != 0.0f || pointF.y != 0.0f) {
                this.f60023a.preTranslate(-f15, -pointF.y);
            }
        }
        return this.f60023a;
    }

    /* renamed from: g */
    public Matrix m65275g(float f11) {
        AbstractC20371a abstractC20371a = this.f60029g;
        PointF pointF = abstractC20371a == null ? null : (PointF) abstractC20371a.mo65219h();
        AbstractC20371a abstractC20371a2 = this.f60030h;
        C22682d c22682d = abstractC20371a2 == null ? null : (C22682d) abstractC20371a2.mo65219h();
        this.f60023a.reset();
        if (pointF != null) {
            this.f60023a.preTranslate(pointF.x * f11, pointF.y * f11);
        }
        if (c22682d != null) {
            double d11 = f11;
            this.f60023a.preScale((float) Math.pow(c22682d.m72257b(), d11), (float) Math.pow(c22682d.m72258c(), d11));
        }
        AbstractC20371a abstractC20371a3 = this.f60031i;
        if (abstractC20371a3 != null) {
            float fFloatValue = ((Float) abstractC20371a3.mo65219h()).floatValue();
            AbstractC20371a abstractC20371a4 = this.f60028f;
            PointF pointF2 = abstractC20371a4 != null ? (PointF) abstractC20371a4.mo65219h() : null;
            this.f60023a.preRotate(fFloatValue * f11, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
        }
        return this.f60023a;
    }

    /* renamed from: h */
    public AbstractC20371a m65276h() {
        return this.f60032j;
    }

    /* renamed from: i */
    public AbstractC20371a m65277i() {
        return this.f60035m;
    }

    /* renamed from: j */
    public void m65278j(float f11) {
        AbstractC20371a abstractC20371a = this.f60032j;
        if (abstractC20371a != null) {
            abstractC20371a.mo65225n(f11);
        }
        AbstractC20371a abstractC20371a2 = this.f60035m;
        if (abstractC20371a2 != null) {
            abstractC20371a2.mo65225n(f11);
        }
        AbstractC20371a abstractC20371a3 = this.f60036n;
        if (abstractC20371a3 != null) {
            abstractC20371a3.mo65225n(f11);
        }
        AbstractC20371a abstractC20371a4 = this.f60028f;
        if (abstractC20371a4 != null) {
            abstractC20371a4.mo65225n(f11);
        }
        AbstractC20371a abstractC20371a5 = this.f60029g;
        if (abstractC20371a5 != null) {
            abstractC20371a5.mo65225n(f11);
        }
        AbstractC20371a abstractC20371a6 = this.f60030h;
        if (abstractC20371a6 != null) {
            abstractC20371a6.mo65225n(f11);
        }
        AbstractC20371a abstractC20371a7 = this.f60031i;
        if (abstractC20371a7 != null) {
            abstractC20371a7.mo65225n(f11);
        }
        C20374d c20374d = this.f60033k;
        if (c20374d != null) {
            c20374d.mo65225n(f11);
        }
        C20374d c20374d2 = this.f60034l;
        if (c20374d2 != null) {
            c20374d2.mo65225n(f11);
        }
    }
}
