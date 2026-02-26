package p486p6;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.InterfaceC3992m0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.CircleShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.List;
import p509q6.AbstractC20371a;
import p669v6.AbstractC22416i;
import p699w6.C22681c;

/* renamed from: p6.f */
/* loaded from: classes3.dex */
public class C20071f implements InterfaceC20078m, AbstractC20371a.b, InterfaceC20076k {

    /* renamed from: b */
    public final String f58876b;

    /* renamed from: c */
    public final LottieDrawable f58877c;

    /* renamed from: d */
    public final AbstractC20371a f58878d;

    /* renamed from: e */
    public final AbstractC20371a f58879e;

    /* renamed from: f */
    public final CircleShape f58880f;

    /* renamed from: h */
    public boolean f58882h;

    /* renamed from: a */
    public final Path f58875a = new Path();

    /* renamed from: g */
    public final C20067b f58881g = new C20067b();

    public C20071f(LottieDrawable lottieDrawable, BaseLayer baseLayer, CircleShape circleShape) {
        this.f58876b = circleShape.getName();
        this.f58877c = lottieDrawable;
        AbstractC20371a abstractC20371aCreateAnimation = circleShape.getSize().createAnimation();
        this.f58878d = abstractC20371aCreateAnimation;
        AbstractC20371a abstractC20371aCreateAnimation2 = circleShape.getPosition().createAnimation();
        this.f58879e = abstractC20371aCreateAnimation2;
        this.f58880f = circleShape;
        baseLayer.addAnimation(abstractC20371aCreateAnimation);
        baseLayer.addAnimation(abstractC20371aCreateAnimation2);
        abstractC20371aCreateAnimation.m65212a(this);
        abstractC20371aCreateAnimation2.m65212a(this);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void addValueCallback(Object obj, C22681c c22681c) {
        if (obj == InterfaceC3992m0.f13502k) {
            this.f58878d.m65226o(c22681c);
        } else if (obj == InterfaceC3992m0.f13505n) {
            this.f58879e.m65226o(c22681c);
        }
    }

    /* renamed from: c */
    public final void m64401c() {
        this.f58882h = false;
        this.f58877c.invalidateSelf();
    }

    @Override // p486p6.InterfaceC20068c
    public String getName() {
        return this.f58876b;
    }

    @Override // p486p6.InterfaceC20078m
    public Path getPath() {
        if (this.f58882h) {
            return this.f58875a;
        }
        this.f58875a.reset();
        if (this.f58880f.isHidden()) {
            this.f58882h = true;
            return this.f58875a;
        }
        PointF pointF = (PointF) this.f58878d.mo65219h();
        float f11 = pointF.x / 2.0f;
        float f12 = pointF.y / 2.0f;
        float f13 = f11 * 0.55228f;
        float f14 = 0.55228f * f12;
        this.f58875a.reset();
        if (this.f58880f.isReversed()) {
            float f15 = -f12;
            this.f58875a.moveTo(0.0f, f15);
            float f16 = 0.0f - f13;
            float f17 = -f11;
            float f18 = 0.0f - f14;
            this.f58875a.cubicTo(f16, f15, f17, f18, f17, 0.0f);
            float f19 = f14 + 0.0f;
            this.f58875a.cubicTo(f17, f19, f16, f12, 0.0f, f12);
            float f21 = f13 + 0.0f;
            this.f58875a.cubicTo(f21, f12, f11, f19, f11, 0.0f);
            this.f58875a.cubicTo(f11, f18, f21, f15, 0.0f, f15);
        } else {
            float f22 = -f12;
            this.f58875a.moveTo(0.0f, f22);
            float f23 = f13 + 0.0f;
            float f24 = 0.0f - f14;
            this.f58875a.cubicTo(f23, f22, f11, f24, f11, 0.0f);
            float f25 = f14 + 0.0f;
            this.f58875a.cubicTo(f11, f25, f23, f12, 0.0f, f12);
            float f26 = 0.0f - f13;
            float f27 = -f11;
            this.f58875a.cubicTo(f26, f12, f27, f25, f27, 0.0f);
            this.f58875a.cubicTo(f27, f24, f26, f22, 0.0f, f22);
        }
        PointF pointF2 = (PointF) this.f58879e.mo65219h();
        this.f58875a.offset(pointF2.x, pointF2.y);
        this.f58875a.close();
        this.f58881g.m64394b(this.f58875a);
        this.f58882h = true;
        return this.f58875a;
    }

    @Override // p509q6.AbstractC20371a.b
    public void onValueChanged() {
        m64401c();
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
                    this.f58881g.m64393a(c20086u);
                    c20086u.m64424c(this);
                }
            }
        }
    }
}
