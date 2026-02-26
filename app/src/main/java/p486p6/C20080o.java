package p486p6;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.InterfaceC3992m0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.RectangleShape;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.List;
import p509q6.AbstractC20371a;
import p509q6.C20374d;
import p669v6.AbstractC22416i;
import p699w6.C22681c;

/* renamed from: p6.o */
/* loaded from: classes3.dex */
public class C20080o implements AbstractC20371a.b, InterfaceC20076k, InterfaceC20078m {

    /* renamed from: c */
    public final String f58954c;

    /* renamed from: d */
    public final boolean f58955d;

    /* renamed from: e */
    public final LottieDrawable f58956e;

    /* renamed from: f */
    public final AbstractC20371a f58957f;

    /* renamed from: g */
    public final AbstractC20371a f58958g;

    /* renamed from: h */
    public final AbstractC20371a f58959h;

    /* renamed from: k */
    public boolean f58962k;

    /* renamed from: a */
    public final Path f58952a = new Path();

    /* renamed from: b */
    public final RectF f58953b = new RectF();

    /* renamed from: i */
    public final C20067b f58960i = new C20067b();

    /* renamed from: j */
    public AbstractC20371a f58961j = null;

    public C20080o(LottieDrawable lottieDrawable, BaseLayer baseLayer, RectangleShape rectangleShape) {
        this.f58954c = rectangleShape.getName();
        this.f58955d = rectangleShape.isHidden();
        this.f58956e = lottieDrawable;
        AbstractC20371a abstractC20371aCreateAnimation = rectangleShape.getPosition().createAnimation();
        this.f58957f = abstractC20371aCreateAnimation;
        AbstractC20371a abstractC20371aCreateAnimation2 = rectangleShape.getSize().createAnimation();
        this.f58958g = abstractC20371aCreateAnimation2;
        C20374d c20374dCreateAnimation = rectangleShape.getCornerRadius().createAnimation();
        this.f58959h = c20374dCreateAnimation;
        baseLayer.addAnimation(abstractC20371aCreateAnimation);
        baseLayer.addAnimation(abstractC20371aCreateAnimation2);
        baseLayer.addAnimation(c20374dCreateAnimation);
        abstractC20371aCreateAnimation.m65212a(this);
        abstractC20371aCreateAnimation2.m65212a(this);
        c20374dCreateAnimation.m65212a(this);
    }

    /* renamed from: c */
    private void m64416c() {
        this.f58962k = false;
        this.f58956e.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void addValueCallback(Object obj, C22681c c22681c) {
        if (obj == InterfaceC3992m0.f13503l) {
            this.f58958g.m65226o(c22681c);
        } else if (obj == InterfaceC3992m0.f13505n) {
            this.f58957f.m65226o(c22681c);
        } else if (obj == InterfaceC3992m0.f13504m) {
            this.f58959h.m65226o(c22681c);
        }
    }

    @Override // p486p6.InterfaceC20068c
    public String getName() {
        return this.f58954c;
    }

    @Override // p486p6.InterfaceC20078m
    public Path getPath() {
        AbstractC20371a abstractC20371a;
        if (this.f58962k) {
            return this.f58952a;
        }
        this.f58952a.reset();
        if (this.f58955d) {
            this.f58962k = true;
            return this.f58952a;
        }
        PointF pointF = (PointF) this.f58958g.mo65219h();
        float f11 = pointF.x / 2.0f;
        float f12 = pointF.y / 2.0f;
        AbstractC20371a abstractC20371a2 = this.f58959h;
        float fM65245r = abstractC20371a2 == null ? 0.0f : ((C20374d) abstractC20371a2).m65245r();
        if (fM65245r == 0.0f && (abstractC20371a = this.f58961j) != null) {
            fM65245r = Math.min(((Float) abstractC20371a.mo65219h()).floatValue(), Math.min(f11, f12));
        }
        float fMin = Math.min(f11, f12);
        if (fM65245r > fMin) {
            fM65245r = fMin;
        }
        PointF pointF2 = (PointF) this.f58957f.mo65219h();
        this.f58952a.moveTo(pointF2.x + f11, (pointF2.y - f12) + fM65245r);
        this.f58952a.lineTo(pointF2.x + f11, (pointF2.y + f12) - fM65245r);
        if (fM65245r > 0.0f) {
            RectF rectF = this.f58953b;
            float f13 = pointF2.x;
            float f14 = fM65245r * 2.0f;
            float f15 = pointF2.y;
            rectF.set((f13 + f11) - f14, (f15 + f12) - f14, f13 + f11, f15 + f12);
            this.f58952a.arcTo(this.f58953b, 0.0f, 90.0f, false);
        }
        this.f58952a.lineTo((pointF2.x - f11) + fM65245r, pointF2.y + f12);
        if (fM65245r > 0.0f) {
            RectF rectF2 = this.f58953b;
            float f16 = pointF2.x;
            float f17 = pointF2.y;
            float f18 = fM65245r * 2.0f;
            rectF2.set(f16 - f11, (f17 + f12) - f18, (f16 - f11) + f18, f17 + f12);
            this.f58952a.arcTo(this.f58953b, 90.0f, 90.0f, false);
        }
        this.f58952a.lineTo(pointF2.x - f11, (pointF2.y - f12) + fM65245r);
        if (fM65245r > 0.0f) {
            RectF rectF3 = this.f58953b;
            float f19 = pointF2.x;
            float f21 = pointF2.y;
            float f22 = fM65245r * 2.0f;
            rectF3.set(f19 - f11, f21 - f12, (f19 - f11) + f22, (f21 - f12) + f22);
            this.f58952a.arcTo(this.f58953b, 180.0f, 90.0f, false);
        }
        this.f58952a.lineTo((pointF2.x + f11) - fM65245r, pointF2.y - f12);
        if (fM65245r > 0.0f) {
            RectF rectF4 = this.f58953b;
            float f23 = pointF2.x;
            float f24 = fM65245r * 2.0f;
            float f25 = pointF2.y;
            rectF4.set((f23 + f11) - f24, f25 - f12, f23 + f11, (f25 - f12) + f24);
            this.f58952a.arcTo(this.f58953b, 270.0f, 90.0f, false);
        }
        this.f58952a.close();
        this.f58960i.m64394b(this.f58952a);
        this.f58962k = true;
        return this.f58952a;
    }

    @Override // p509q6.AbstractC20371a.b
    public void onValueChanged() {
        m64416c();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i11, List list, KeyPath keyPath2) {
        AbstractC22416i.m71518k(keyPath, i11, list, keyPath2, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // p486p6.InterfaceC20068c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setContents(java.util.List r5, java.util.List r6) {
        /*
            r4 = this;
            r6 = 0
        L1:
            int r0 = r5.size()
            if (r6 >= r0) goto L34
            java.lang.Object r0 = r5.get(r6)
            p6.c r0 = (p486p6.InterfaceC20068c) r0
            boolean r1 = r0 instanceof p486p6.C20086u
            if (r1 == 0) goto L25
            r1 = r0
            p6.u r1 = (p486p6.C20086u) r1
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r2 = r1.m64428g()
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r3 = com.airbnb.lottie.model.content.ShapeTrimPath.Type.SIMULTANEOUSLY
            if (r2 != r3) goto L25
            p6.b r0 = r4.f58960i
            r0.m64393a(r1)
            r1.m64424c(r4)
            goto L31
        L25:
            boolean r1 = r0 instanceof p486p6.C20082q
            if (r1 == 0) goto L31
            p6.q r0 = (p486p6.C20082q) r0
            q6.a r0 = r0.m64421e()
            r4.f58961j = r0
        L31:
            int r6 = r6 + 1
            goto L1
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p486p6.C20080o.setContents(java.util.List, java.util.List):void");
    }
}
