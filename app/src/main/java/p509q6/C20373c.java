package p509q6;

import android.graphics.Color;
import android.graphics.Matrix;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.C4025a;
import p509q6.AbstractC20371a;
import p638u6.C22024j;
import p699w6.C22680b;
import p699w6.C22681c;

/* renamed from: q6.c */
/* loaded from: classes3.dex */
public class C20373c implements AbstractC20371a.b {

    /* renamed from: a */
    public final BaseLayer f59985a;

    /* renamed from: b */
    public final AbstractC20371a.b f59986b;

    /* renamed from: c */
    public final AbstractC20371a f59987c;

    /* renamed from: d */
    public final C20374d f59988d;

    /* renamed from: e */
    public final C20374d f59989e;

    /* renamed from: f */
    public final C20374d f59990f;

    /* renamed from: g */
    public final C20374d f59991g;

    /* renamed from: h */
    public Matrix f59992h;

    /* renamed from: q6.c$a */
    public class a extends C22681c {

        /* renamed from: d */
        public final /* synthetic */ C22681c f59993d;

        public a(C22681c c22681c) {
            this.f59993d = c22681c;
        }

        @Override // p699w6.C22681c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Float mo65243a(C22680b c22680b) {
            Float f11 = (Float) this.f59993d.mo65243a(c22680b);
            if (f11 == null) {
                return null;
            }
            return Float.valueOf(f11.floatValue() * 2.55f);
        }
    }

    public C20373c(AbstractC20371a.b bVar, BaseLayer baseLayer, C22024j c22024j) {
        this.f59986b = bVar;
        this.f59985a = baseLayer;
        AbstractC20371a abstractC20371aCreateAnimation = c22024j.m70238a().createAnimation();
        this.f59987c = abstractC20371aCreateAnimation;
        abstractC20371aCreateAnimation.m65212a(this);
        baseLayer.addAnimation(abstractC20371aCreateAnimation);
        C20374d c20374dCreateAnimation = c22024j.m70241d().createAnimation();
        this.f59988d = c20374dCreateAnimation;
        c20374dCreateAnimation.m65212a(this);
        baseLayer.addAnimation(c20374dCreateAnimation);
        C20374d c20374dCreateAnimation2 = c22024j.m70239b().createAnimation();
        this.f59989e = c20374dCreateAnimation2;
        c20374dCreateAnimation2.m65212a(this);
        baseLayer.addAnimation(c20374dCreateAnimation2);
        C20374d c20374dCreateAnimation3 = c22024j.m70240c().createAnimation();
        this.f59990f = c20374dCreateAnimation3;
        c20374dCreateAnimation3.m65212a(this);
        baseLayer.addAnimation(c20374dCreateAnimation3);
        C20374d c20374dCreateAnimation4 = c22024j.m70242e().createAnimation();
        this.f59991g = c20374dCreateAnimation4;
        c20374dCreateAnimation4.m65212a(this);
        baseLayer.addAnimation(c20374dCreateAnimation4);
    }

    /* renamed from: a */
    public C4025a m65237a(Matrix matrix, int i11) {
        float fM65245r = this.f59989e.m65245r() * 0.017453292f;
        float fFloatValue = ((Float) this.f59990f.mo65219h()).floatValue();
        double d11 = fM65245r;
        float fSin = ((float) Math.sin(d11)) * fFloatValue;
        float fCos = ((float) Math.cos(d11 + 3.141592653589793d)) * fFloatValue;
        float fFloatValue2 = ((Float) this.f59991g.mo65219h()).floatValue();
        int iIntValue = ((Integer) this.f59987c.mo65219h()).intValue();
        C4025a c4025a = new C4025a(fFloatValue2 * 0.33f, fSin, fCos, Color.argb(Math.round((((Float) this.f59988d.mo65219h()).floatValue() * i11) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        c4025a.m16842k(matrix);
        if (this.f59992h == null) {
            this.f59992h = new Matrix();
        }
        this.f59985a.transform.m65274f().invert(this.f59992h);
        c4025a.m16842k(this.f59992h);
        return c4025a;
    }

    /* renamed from: b */
    public void m65238b(C22681c c22681c) {
        this.f59987c.m65226o(c22681c);
    }

    /* renamed from: c */
    public void m65239c(C22681c c22681c) {
        this.f59989e.m65226o(c22681c);
    }

    /* renamed from: d */
    public void m65240d(C22681c c22681c) {
        this.f59990f.m65226o(c22681c);
    }

    /* renamed from: e */
    public void m65241e(C22681c c22681c) {
        if (c22681c == null) {
            this.f59988d.m65226o(null);
        } else {
            this.f59988d.m65226o(new a(c22681c));
        }
    }

    /* renamed from: f */
    public void m65242f(C22681c c22681c) {
        this.f59991g.m65226o(c22681c);
    }

    @Override // p509q6.AbstractC20371a.b
    public void onValueChanged() {
        this.f59986b.onValueChanged();
    }
}
