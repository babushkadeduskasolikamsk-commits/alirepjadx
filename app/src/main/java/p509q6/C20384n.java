package p509q6;

import android.graphics.PointF;
import java.util.Collections;
import p509q6.AbstractC20371a;
import p699w6.C22679a;
import p699w6.C22681c;

/* renamed from: q6.n */
/* loaded from: classes3.dex */
public class C20384n extends AbstractC20371a {

    /* renamed from: i */
    public final PointF f60013i;

    /* renamed from: j */
    public final PointF f60014j;

    /* renamed from: k */
    public final AbstractC20371a f60015k;

    /* renamed from: l */
    public final AbstractC20371a f60016l;

    /* renamed from: m */
    public C22681c f60017m;

    /* renamed from: n */
    public C22681c f60018n;

    public C20384n(AbstractC20371a abstractC20371a, AbstractC20371a abstractC20371a2) {
        super(Collections.EMPTY_LIST);
        this.f60013i = new PointF();
        this.f60014j = new PointF();
        this.f60015k = abstractC20371a;
        this.f60016l = abstractC20371a2;
        mo65225n(m65217f());
    }

    @Override // p509q6.AbstractC20371a
    /* renamed from: n */
    public void mo65225n(float f11) {
        this.f60015k.mo65225n(f11);
        this.f60016l.mo65225n(f11);
        this.f60013i.set(((Float) this.f60015k.mo65219h()).floatValue(), ((Float) this.f60016l.mo65219h()).floatValue());
        for (int i11 = 0; i11 < this.f59971a.size(); i11++) {
            ((AbstractC20371a.b) this.f59971a.get(i11)).onValueChanged();
        }
    }

    @Override // p509q6.AbstractC20371a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF mo65219h() {
        return mo65220i(null, 0.0f);
    }

    @Override // p509q6.AbstractC20371a
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public PointF mo65220i(C22679a c22679a, float f11) {
        Float f12;
        C22679a c22679aM65213b;
        C22679a c22679aM65213b2;
        Float f13 = null;
        if (this.f60017m == null || (c22679aM65213b2 = this.f60015k.m65213b()) == null) {
            f12 = null;
        } else {
            Float f14 = c22679aM65213b2.f67426h;
            C22681c c22681c = this.f60017m;
            float f15 = c22679aM65213b2.f67425g;
            f12 = (Float) c22681c.m72254b(f15, f14 == null ? f15 : f14.floatValue(), (Float) c22679aM65213b2.f67420b, (Float) c22679aM65213b2.f67421c, this.f60015k.m65215d(), this.f60015k.m65216e(), this.f60015k.m65217f());
        }
        if (this.f60018n != null && (c22679aM65213b = this.f60016l.m65213b()) != null) {
            Float f16 = c22679aM65213b.f67426h;
            C22681c c22681c2 = this.f60018n;
            float f17 = c22679aM65213b.f67425g;
            f13 = (Float) c22681c2.m72254b(f17, f16 == null ? f17 : f16.floatValue(), (Float) c22679aM65213b.f67420b, (Float) c22679aM65213b.f67421c, this.f60016l.m65215d(), this.f60016l.m65216e(), this.f60016l.m65217f());
        }
        if (f12 == null) {
            this.f60014j.set(this.f60013i.x, 0.0f);
        } else {
            this.f60014j.set(f12.floatValue(), 0.0f);
        }
        if (f13 == null) {
            PointF pointF = this.f60014j;
            pointF.set(pointF.x, this.f60013i.y);
        } else {
            PointF pointF2 = this.f60014j;
            pointF2.set(pointF2.x, f13.floatValue());
        }
        return this.f60014j;
    }

    /* renamed from: t */
    public void m65264t(C22681c c22681c) {
        C22681c c22681c2 = this.f60017m;
        if (c22681c2 != null) {
            c22681c2.m72255c(null);
        }
        this.f60017m = c22681c;
        if (c22681c != null) {
            c22681c.m72255c(this);
        }
    }

    /* renamed from: u */
    public void m65265u(C22681c c22681c) {
        C22681c c22681c2 = this.f60018n;
        if (c22681c2 != null) {
            c22681c2.m72255c(null);
        }
        this.f60018n = c22681c;
        if (c22681c != null) {
            c22681c.m72255c(this);
        }
    }
}
