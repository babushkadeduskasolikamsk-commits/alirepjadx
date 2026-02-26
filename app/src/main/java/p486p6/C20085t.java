package p486p6;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import com.airbnb.lottie.InterfaceC3992m0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.C4025a;
import p509q6.AbstractC20371a;
import p509q6.C20372b;
import p509q6.C20387q;
import p699w6.C22681c;

/* renamed from: p6.t */
/* loaded from: classes3.dex */
public class C20085t extends AbstractC20066a {

    /* renamed from: q */
    public final BaseLayer f58984q;

    /* renamed from: r */
    public final String f58985r;

    /* renamed from: s */
    public final boolean f58986s;

    /* renamed from: t */
    public final AbstractC20371a f58987t;

    /* renamed from: u */
    public AbstractC20371a f58988u;

    public C20085t(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeStroke shapeStroke) {
        super(lottieDrawable, baseLayer, shapeStroke.getCapType().toPaintCap(), shapeStroke.getJoinType().toPaintJoin(), shapeStroke.getMiterLimit(), shapeStroke.getOpacity(), shapeStroke.getWidth(), shapeStroke.getLineDashPattern(), shapeStroke.getDashOffset());
        this.f58984q = baseLayer;
        this.f58985r = shapeStroke.getName();
        this.f58986s = shapeStroke.isHidden();
        AbstractC20371a abstractC20371aCreateAnimation = shapeStroke.getColor().createAnimation();
        this.f58987t = abstractC20371aCreateAnimation;
        abstractC20371aCreateAnimation.m65212a(this);
        baseLayer.addAnimation(abstractC20371aCreateAnimation);
    }

    @Override // p486p6.AbstractC20066a, com.airbnb.lottie.model.KeyPathElement
    public void addValueCallback(Object obj, C22681c c22681c) {
        super.addValueCallback(obj, c22681c);
        if (obj == InterfaceC3992m0.f13493b) {
            this.f58987t.m65226o(c22681c);
            return;
        }
        if (obj == InterfaceC3992m0.f13486K) {
            AbstractC20371a abstractC20371a = this.f58988u;
            if (abstractC20371a != null) {
                this.f58984q.removeAnimation(abstractC20371a);
            }
            if (c22681c == null) {
                this.f58988u = null;
                return;
            }
            C20387q c20387q = new C20387q(c22681c);
            this.f58988u = c20387q;
            c20387q.m65212a(this);
            this.f58984q.addAnimation(this.f58987t);
        }
    }

    @Override // p486p6.AbstractC20066a, p486p6.InterfaceC20070e
    public void draw(Canvas canvas, Matrix matrix, int i11, C4025a c4025a) {
        if (this.f58986s) {
            return;
        }
        this.f58852i.setColor(((C20372b) this.f58987t).m65234r());
        AbstractC20371a abstractC20371a = this.f58988u;
        if (abstractC20371a != null) {
            this.f58852i.setColorFilter((ColorFilter) abstractC20371a.mo65219h());
        }
        super.draw(canvas, matrix, i11, c4025a);
    }

    @Override // p486p6.InterfaceC20068c
    public String getName() {
        return this.f58985r;
    }
}
