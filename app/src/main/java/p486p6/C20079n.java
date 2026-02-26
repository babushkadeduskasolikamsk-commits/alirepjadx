package p486p6;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.InterfaceC3992m0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.List;
import p509q6.AbstractC20371a;
import p509q6.C20374d;
import p669v6.AbstractC22416i;
import p699w6.C22681c;

/* renamed from: p6.n */
/* loaded from: classes3.dex */
public class C20079n implements InterfaceC20078m, AbstractC20371a.b, InterfaceC20076k {

    /* renamed from: e */
    public final String f58937e;

    /* renamed from: f */
    public final LottieDrawable f58938f;

    /* renamed from: g */
    public final PolystarShape.Type f58939g;

    /* renamed from: h */
    public final boolean f58940h;

    /* renamed from: i */
    public final boolean f58941i;

    /* renamed from: j */
    public final AbstractC20371a f58942j;

    /* renamed from: k */
    public final AbstractC20371a f58943k;

    /* renamed from: l */
    public final AbstractC20371a f58944l;

    /* renamed from: m */
    public final AbstractC20371a f58945m;

    /* renamed from: n */
    public final AbstractC20371a f58946n;

    /* renamed from: o */
    public final AbstractC20371a f58947o;

    /* renamed from: p */
    public final AbstractC20371a f58948p;

    /* renamed from: r */
    public boolean f58950r;

    /* renamed from: a */
    public final Path f58933a = new Path();

    /* renamed from: b */
    public final Path f58934b = new Path();

    /* renamed from: c */
    public final PathMeasure f58935c = new PathMeasure();

    /* renamed from: d */
    public final float[] f58936d = new float[2];

    /* renamed from: q */
    public final C20067b f58949q = new C20067b();

    /* renamed from: p6.n$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f58951a;

        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            f58951a = iArr;
            try {
                iArr[PolystarShape.Type.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58951a[PolystarShape.Type.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C20079n(LottieDrawable lottieDrawable, BaseLayer baseLayer, PolystarShape polystarShape) {
        this.f58938f = lottieDrawable;
        this.f58937e = polystarShape.getName();
        PolystarShape.Type type = polystarShape.getType();
        this.f58939g = type;
        this.f58940h = polystarShape.isHidden();
        this.f58941i = polystarShape.isReversed();
        C20374d c20374dCreateAnimation = polystarShape.getPoints().createAnimation();
        this.f58942j = c20374dCreateAnimation;
        AbstractC20371a abstractC20371aCreateAnimation = polystarShape.getPosition().createAnimation();
        this.f58943k = abstractC20371aCreateAnimation;
        C20374d c20374dCreateAnimation2 = polystarShape.getRotation().createAnimation();
        this.f58944l = c20374dCreateAnimation2;
        C20374d c20374dCreateAnimation3 = polystarShape.getOuterRadius().createAnimation();
        this.f58946n = c20374dCreateAnimation3;
        C20374d c20374dCreateAnimation4 = polystarShape.getOuterRoundedness().createAnimation();
        this.f58948p = c20374dCreateAnimation4;
        PolystarShape.Type type2 = PolystarShape.Type.STAR;
        if (type == type2) {
            this.f58945m = polystarShape.getInnerRadius().createAnimation();
            this.f58947o = polystarShape.getInnerRoundedness().createAnimation();
        } else {
            this.f58945m = null;
            this.f58947o = null;
        }
        baseLayer.addAnimation(c20374dCreateAnimation);
        baseLayer.addAnimation(abstractC20371aCreateAnimation);
        baseLayer.addAnimation(c20374dCreateAnimation2);
        baseLayer.addAnimation(c20374dCreateAnimation3);
        baseLayer.addAnimation(c20374dCreateAnimation4);
        if (type == type2) {
            baseLayer.addAnimation(this.f58945m);
            baseLayer.addAnimation(this.f58947o);
        }
        c20374dCreateAnimation.m65212a(this);
        abstractC20371aCreateAnimation.m65212a(this);
        c20374dCreateAnimation2.m65212a(this);
        c20374dCreateAnimation3.m65212a(this);
        c20374dCreateAnimation4.m65212a(this);
        if (type == type2) {
            this.f58945m.m65212a(this);
            this.f58947o.m65212a(this);
        }
    }

    /* renamed from: e */
    private void m64413e() {
        this.f58950r = false;
        this.f58938f.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void addValueCallback(Object obj, C22681c c22681c) {
        AbstractC20371a abstractC20371a;
        AbstractC20371a abstractC20371a2;
        if (obj == InterfaceC3992m0.f13514w) {
            this.f58942j.m65226o(c22681c);
            return;
        }
        if (obj == InterfaceC3992m0.f13515x) {
            this.f58944l.m65226o(c22681c);
            return;
        }
        if (obj == InterfaceC3992m0.f13505n) {
            this.f58943k.m65226o(c22681c);
            return;
        }
        if (obj == InterfaceC3992m0.f13516y && (abstractC20371a2 = this.f58945m) != null) {
            abstractC20371a2.m65226o(c22681c);
            return;
        }
        if (obj == InterfaceC3992m0.f13517z) {
            this.f58946n.m65226o(c22681c);
            return;
        }
        if (obj == InterfaceC3992m0.f13476A && (abstractC20371a = this.f58947o) != null) {
            abstractC20371a.m65226o(c22681c);
        } else if (obj == InterfaceC3992m0.f13477B) {
            this.f58948p.m65226o(c22681c);
        }
    }

    /* renamed from: c */
    public final void m64414c() {
        double d11;
        float f11;
        float f12;
        float f13;
        int iFloor = (int) Math.floor(((Float) this.f58942j.mo65219h()).floatValue());
        double radians = Math.toRadians((this.f58944l == null ? 0.0d : ((Float) r2.mo65219h()).floatValue()) - 90.0d);
        double d12 = iFloor;
        float fFloatValue = ((Float) this.f58948p.mo65219h()).floatValue() / 100.0f;
        float fFloatValue2 = ((Float) this.f58946n.mo65219h()).floatValue();
        double d13 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d13);
        float fSin = (float) (Math.sin(radians) * d13);
        this.f58933a.moveTo(fCos, fSin);
        double d14 = (float) (6.283185307179586d / d12);
        double dCeil = Math.ceil(d12);
        double d15 = radians + d14;
        int i11 = 0;
        while (true) {
            double d16 = i11;
            if (d16 >= dCeil) {
                PointF pointF = (PointF) this.f58943k.mo65219h();
                this.f58933a.offset(pointF.x, pointF.y);
                this.f58933a.close();
                return;
            }
            float fCos2 = (float) (d13 * Math.cos(d15));
            float fSin2 = (float) (Math.sin(d15) * d13);
            if (fFloatValue != 0.0f) {
                d11 = dCeil;
                f11 = fFloatValue;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f14 = fFloatValue2 * f11 * 0.25f;
                float f15 = f14 * fCos3;
                float f16 = f14 * fSin3;
                float fCos4 = ((float) Math.cos(dAtan22)) * f14;
                float fSin4 = f14 * ((float) Math.sin(dAtan22));
                if (d16 == d11 - 1.0d) {
                    this.f58934b.reset();
                    this.f58934b.moveTo(fCos, fSin);
                    float f17 = fCos - f15;
                    float f18 = fSin - f16;
                    float f19 = fCos2 + fCos4;
                    float f21 = fSin2 + fSin4;
                    f12 = fCos2;
                    f13 = fSin2;
                    this.f58934b.cubicTo(f17, f18, f19, f21, f12, f13);
                    this.f58935c.setPath(this.f58934b, false);
                    PathMeasure pathMeasure = this.f58935c;
                    pathMeasure.getPosTan(pathMeasure.getLength() * 0.9999f, this.f58936d, null);
                    Path path = this.f58933a;
                    float[] fArr = this.f58936d;
                    path.cubicTo(f17, f18, f19, f21, fArr[0], fArr[1]);
                } else {
                    f12 = fCos2;
                    f13 = fSin2;
                    this.f58933a.cubicTo(fCos - f15, fSin - f16, f12 + fCos4, f13 + fSin4, f12, f13);
                }
                fCos = f12;
                fSin = f13;
            } else {
                fCos = fCos2;
                fSin = fSin2;
                d11 = dCeil;
                f11 = fFloatValue;
                if (d16 == d11 - 1.0d) {
                    i11++;
                    dCeil = d11;
                    fFloatValue = f11;
                } else {
                    this.f58933a.lineTo(fCos, fSin);
                }
            }
            d15 += d14;
            i11++;
            dCeil = d11;
            fFloatValue = f11;
        }
    }

    /* renamed from: d */
    public final void m64415d() {
        int i11;
        float f11;
        float f12;
        float fCos;
        float fSin;
        float f13;
        float f14;
        double d11;
        float f15;
        int i12;
        float f16;
        double d12;
        float f17;
        float f18;
        double d13;
        float f19;
        float f21;
        float fFloatValue = ((Float) this.f58942j.mo65219h()).floatValue();
        double radians = Math.toRadians((this.f58944l == null ? 0.0d : ((Float) r2.mo65219h()).floatValue()) - 90.0d);
        double d14 = fFloatValue;
        float f22 = (float) (6.283185307179586d / d14);
        if (this.f58941i) {
            f22 *= -1.0f;
        }
        float f23 = f22 / 2.0f;
        float f24 = fFloatValue - ((int) fFloatValue);
        int i13 = (f24 > 0.0f ? 1 : (f24 == 0.0f ? 0 : -1));
        if (i13 != 0) {
            radians += (1.0f - f24) * f23;
        }
        float fFloatValue2 = ((Float) this.f58946n.mo65219h()).floatValue();
        float fFloatValue3 = ((Float) this.f58945m.mo65219h()).floatValue();
        AbstractC20371a abstractC20371a = this.f58947o;
        float fFloatValue4 = abstractC20371a != null ? ((Float) abstractC20371a.mo65219h()).floatValue() / 100.0f : 0.0f;
        AbstractC20371a abstractC20371a2 = this.f58948p;
        float fFloatValue5 = abstractC20371a2 != null ? ((Float) abstractC20371a2.mo65219h()).floatValue() / 100.0f : 0.0f;
        if (i13 != 0) {
            f15 = ((fFloatValue2 - fFloatValue3) * f24) + fFloatValue3;
            i11 = i13;
            f11 = 0.0f;
            double d15 = f15;
            f12 = 2.0f;
            float fCos2 = (float) (d15 * Math.cos(radians));
            fSin = (float) (d15 * Math.sin(radians));
            this.f58933a.moveTo(fCos2, fSin);
            d11 = radians + ((f22 * f24) / 2.0f);
            f13 = f24;
            fCos = fCos2;
            f14 = f23;
        } else {
            i11 = i13;
            f11 = 0.0f;
            f12 = 2.0f;
            double d16 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d16);
            fSin = (float) (d16 * Math.sin(radians));
            this.f58933a.moveTo(fCos, fSin);
            f13 = f24;
            f14 = f23;
            d11 = radians + f14;
            f15 = 0.0f;
        }
        double dCeil = Math.ceil(d14) * 2.0d;
        int i14 = 0;
        boolean z11 = false;
        double d17 = d11;
        float f25 = fSin;
        float f26 = fCos;
        double d18 = d17;
        while (true) {
            double d19 = i14;
            if (d19 >= dCeil) {
                PointF pointF = (PointF) this.f58943k.mo65219h();
                this.f58933a.offset(pointF.x, pointF.y);
                this.f58933a.close();
                return;
            }
            float f27 = z11 ? fFloatValue2 : fFloatValue3;
            if (f15 == f11 || d19 != dCeil - 2.0d) {
                i12 = i14;
                f16 = f14;
            } else {
                i12 = i14;
                f16 = (f22 * f13) / f12;
            }
            if (f15 == f11 || d19 != dCeil - 1.0d) {
                d12 = d19;
                f17 = f27;
            } else {
                d12 = d19;
                f17 = f15;
            }
            double d21 = f17;
            float fCos3 = (float) (d21 * Math.cos(d18));
            float f28 = f22;
            float fSin2 = (float) (d21 * Math.sin(d18));
            if (fFloatValue4 == f11 && fFloatValue5 == f11) {
                this.f58933a.lineTo(fCos3, fSin2);
                f21 = fCos3;
                f19 = fSin2;
                f18 = f14;
                d13 = d18;
            } else {
                f18 = f14;
                d13 = d18;
                double dAtan2 = (float) (Math.atan2(f25, f26) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                float f29 = f26;
                float f31 = f25;
                f19 = fSin2;
                double dAtan22 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan22);
                float fSin4 = (float) Math.sin(dAtan22);
                float f32 = z11 ? fFloatValue4 : fFloatValue5;
                float f33 = z11 ? fFloatValue5 : fFloatValue4;
                float f34 = (z11 ? fFloatValue3 : fFloatValue2) * f32 * 0.47829f;
                float f35 = fCos4 * f34;
                float f36 = f34 * fSin3;
                float f37 = (z11 ? fFloatValue2 : fFloatValue3) * f33 * 0.47829f;
                float f38 = fCos5 * f37;
                float f39 = f37 * fSin4;
                if (i11 != 0) {
                    if (i12 == 0) {
                        f35 *= f13;
                        f36 *= f13;
                    } else if (d12 == dCeil - 1.0d) {
                        f38 *= f13;
                        f39 *= f13;
                    }
                }
                f21 = fCos3;
                this.f58933a.cubicTo(f29 - f35, f31 - f36, fCos3 + f38, f19 + f39, f21, f19);
            }
            d18 = d13 + f16;
            z11 = !z11;
            i14 = i12 + 1;
            f14 = f18;
            f26 = f21;
            f25 = f19;
            f22 = f28;
        }
    }

    @Override // p486p6.InterfaceC20068c
    public String getName() {
        return this.f58937e;
    }

    @Override // p486p6.InterfaceC20078m
    public Path getPath() {
        if (this.f58950r) {
            return this.f58933a;
        }
        this.f58933a.reset();
        if (this.f58940h) {
            this.f58950r = true;
            return this.f58933a;
        }
        int i11 = a.f58951a[this.f58939g.ordinal()];
        if (i11 == 1) {
            m64415d();
        } else if (i11 == 2) {
            m64414c();
        }
        this.f58933a.close();
        this.f58949q.m64394b(this.f58933a);
        this.f58950r = true;
        return this.f58933a;
    }

    @Override // p509q6.AbstractC20371a.b
    public void onValueChanged() {
        m64413e();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i11, List list, KeyPath keyPath2) {
        AbstractC22416i.m71518k(keyPath, i11, list, keyPath2, this);
    }

    @Override // p486p6.InterfaceC20068c
    public void setContents(List list, List list2) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            InterfaceC20068c interfaceC20068c = (InterfaceC20068c) list.get(i11);
            if (interfaceC20068c instanceof C20086u) {
                C20086u c20086u = (C20086u) interfaceC20068c;
                if (c20086u.m64428g() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f58949q.m64393a(c20086u);
                    c20086u.m64424c(this);
                }
            }
        }
    }
}
