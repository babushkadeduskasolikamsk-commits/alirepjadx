package p486p6;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.AbstractC3973d;
import com.airbnb.lottie.InterfaceC3992m0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.ShapeFill;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.C4025a;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinVersion;
import p450o6.C19577a;
import p509q6.AbstractC20371a;
import p509q6.C20372b;
import p509q6.C20374d;
import p509q6.C20387q;
import p669v6.AbstractC22416i;
import p699w6.C22681c;

/* renamed from: p6.g */
/* loaded from: classes3.dex */
public class C20072g implements InterfaceC20070e, AbstractC20371a.b, InterfaceC20076k {

    /* renamed from: a */
    public final Path f58883a;

    /* renamed from: b */
    public final Paint f58884b;

    /* renamed from: c */
    public final BaseLayer f58885c;

    /* renamed from: d */
    public final String f58886d;

    /* renamed from: e */
    public final boolean f58887e;

    /* renamed from: f */
    public final List f58888f;

    /* renamed from: g */
    public final AbstractC20371a f58889g;

    /* renamed from: h */
    public final AbstractC20371a f58890h;

    /* renamed from: i */
    public AbstractC20371a f58891i;

    /* renamed from: j */
    public final LottieDrawable f58892j;

    /* renamed from: k */
    public AbstractC20371a f58893k;

    /* renamed from: l */
    public float f58894l;

    public C20072g(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeFill shapeFill) {
        Path path = new Path();
        this.f58883a = path;
        this.f58884b = new C19577a(1);
        this.f58888f = new ArrayList();
        this.f58885c = baseLayer;
        this.f58886d = shapeFill.getName();
        this.f58887e = shapeFill.isHidden();
        this.f58892j = lottieDrawable;
        if (baseLayer.getBlurEffect() != null) {
            C20374d c20374dCreateAnimation = baseLayer.getBlurEffect().getBlurriness().createAnimation();
            this.f58893k = c20374dCreateAnimation;
            c20374dCreateAnimation.m65212a(this);
            baseLayer.addAnimation(this.f58893k);
        }
        if (shapeFill.getColor() == null || shapeFill.getOpacity() == null) {
            this.f58889g = null;
            this.f58890h = null;
            return;
        }
        path.setFillType(shapeFill.getFillType());
        AbstractC20371a abstractC20371aCreateAnimation = shapeFill.getColor().createAnimation();
        this.f58889g = abstractC20371aCreateAnimation;
        abstractC20371aCreateAnimation.m65212a(this);
        baseLayer.addAnimation(abstractC20371aCreateAnimation);
        AbstractC20371a abstractC20371aCreateAnimation2 = shapeFill.getOpacity().createAnimation();
        this.f58890h = abstractC20371aCreateAnimation2;
        abstractC20371aCreateAnimation2.m65212a(this);
        baseLayer.addAnimation(abstractC20371aCreateAnimation2);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void addValueCallback(Object obj, C22681c c22681c) {
        if (obj == InterfaceC3992m0.f13492a) {
            this.f58889g.m65226o(c22681c);
            return;
        }
        if (obj == InterfaceC3992m0.f13495d) {
            this.f58890h.m65226o(c22681c);
            return;
        }
        if (obj == InterfaceC3992m0.f13486K) {
            AbstractC20371a abstractC20371a = this.f58891i;
            if (abstractC20371a != null) {
                this.f58885c.removeAnimation(abstractC20371a);
            }
            if (c22681c == null) {
                this.f58891i = null;
                return;
            }
            C20387q c20387q = new C20387q(c22681c);
            this.f58891i = c20387q;
            c20387q.m65212a(this);
            this.f58885c.addAnimation(this.f58891i);
            return;
        }
        if (obj == InterfaceC3992m0.f13501j) {
            AbstractC20371a abstractC20371a2 = this.f58893k;
            if (abstractC20371a2 != null) {
                abstractC20371a2.m65226o(c22681c);
                return;
            }
            C20387q c20387q2 = new C20387q(c22681c);
            this.f58893k = c20387q2;
            c20387q2.m65212a(this);
            this.f58885c.addAnimation(this.f58893k);
        }
    }

    @Override // p486p6.InterfaceC20070e
    public void draw(Canvas canvas, Matrix matrix, int i11, C4025a c4025a) {
        if (this.f58887e) {
            return;
        }
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("FillContent#draw");
        }
        float fIntValue = ((Integer) this.f58890h.mo65219h()).intValue() / 100.0f;
        this.f58884b.setColor((AbstractC22416i.m71510c((int) (i11 * fIntValue), 0, KotlinVersion.MAX_COMPONENT_VALUE) << 24) | (((C20372b) this.f58889g).m65234r() & 16777215));
        AbstractC20371a abstractC20371a = this.f58891i;
        if (abstractC20371a != null) {
            this.f58884b.setColorFilter((ColorFilter) abstractC20371a.mo65219h());
        }
        AbstractC20371a abstractC20371a2 = this.f58893k;
        if (abstractC20371a2 != null) {
            float fFloatValue = ((Float) abstractC20371a2.mo65219h()).floatValue();
            if (fFloatValue == 0.0f) {
                this.f58884b.setMaskFilter(null);
            } else if (fFloatValue != this.f58894l) {
                this.f58884b.setMaskFilter(this.f58885c.getBlurMaskFilter(fFloatValue));
            }
            this.f58894l = fFloatValue;
        }
        if (c4025a != null) {
            c4025a.m16834c((int) (fIntValue * 255.0f), this.f58884b);
        } else {
            this.f58884b.clearShadowLayer();
        }
        this.f58883a.reset();
        for (int i12 = 0; i12 < this.f58888f.size(); i12++) {
            this.f58883a.addPath(((InterfaceC20078m) this.f58888f.get(i12)).getPath(), matrix);
        }
        canvas.drawPath(this.f58883a, this.f58884b);
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("FillContent#draw");
        }
    }

    @Override // p486p6.InterfaceC20070e
    public void getBounds(RectF rectF, Matrix matrix, boolean z11) {
        this.f58883a.reset();
        for (int i11 = 0; i11 < this.f58888f.size(); i11++) {
            this.f58883a.addPath(((InterfaceC20078m) this.f58888f.get(i11)).getPath(), matrix);
        }
        this.f58883a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p486p6.InterfaceC20068c
    public String getName() {
        return this.f58886d;
    }

    @Override // p509q6.AbstractC20371a.b
    public void onValueChanged() {
        this.f58892j.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i11, List list, KeyPath keyPath2) {
        AbstractC22416i.m71518k(keyPath, i11, list, keyPath2, this);
    }

    @Override // p486p6.InterfaceC20068c
    public void setContents(List list, List list2) {
        for (int i11 = 0; i11 < list2.size(); i11++) {
            InterfaceC20068c interfaceC20068c = (InterfaceC20068c) list2.get(i11);
            if (interfaceC20068c instanceof InterfaceC20078m) {
                this.f58888f.add((InterfaceC20078m) interfaceC20068c);
            }
        }
    }
}
