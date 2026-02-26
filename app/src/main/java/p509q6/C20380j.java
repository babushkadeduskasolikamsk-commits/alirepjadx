package p509q6;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
import p699w6.C22679a;
import p699w6.C22681c;

/* renamed from: q6.j */
/* loaded from: classes3.dex */
public class C20380j extends AbstractC20377g {

    /* renamed from: i */
    public final PointF f60001i;

    /* renamed from: j */
    public final float[] f60002j;

    /* renamed from: k */
    public final float[] f60003k;

    /* renamed from: l */
    public final PathMeasure f60004l;

    /* renamed from: m */
    public C20379i f60005m;

    public C20380j(List list) {
        super(list);
        this.f60001i = new PointF();
        this.f60002j = new float[2];
        this.f60003k = new float[2];
        this.f60004l = new PathMeasure();
    }

    @Override // p509q6.AbstractC20371a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF mo65220i(C22679a c22679a, float f11) {
        float f12;
        C20379i c20379i = (C20379i) c22679a;
        Path pathM65255k = c20379i.m65255k();
        C22681c c22681c = this.f59975e;
        if (c22681c == null || c22679a.f67426h == null) {
            f12 = f11;
        } else {
            f12 = f11;
            PointF pointF = (PointF) c22681c.m72254b(c20379i.f67425g, c20379i.f67426h.floatValue(), (PointF) c20379i.f67420b, (PointF) c20379i.f67421c, m65216e(), f12, m65217f());
            if (pointF != null) {
                return pointF;
            }
        }
        if (pathM65255k == null) {
            return (PointF) c22679a.f67420b;
        }
        if (this.f60005m != c20379i) {
            this.f60004l.setPath(pathM65255k, false);
            this.f60005m = c20379i;
        }
        float length = this.f60004l.getLength();
        float f13 = f12 * length;
        this.f60004l.getPosTan(f13, this.f60002j, this.f60003k);
        PointF pointF2 = this.f60001i;
        float[] fArr = this.f60002j;
        pointF2.set(fArr[0], fArr[1]);
        if (f13 < 0.0f) {
            PointF pointF3 = this.f60001i;
            float[] fArr2 = this.f60003k;
            pointF3.offset(fArr2[0] * f13, fArr2[1] * f13);
        } else if (f13 > length) {
            PointF pointF4 = this.f60001i;
            float[] fArr3 = this.f60003k;
            float f14 = f13 - length;
            pointF4.offset(fArr3[0] * f14, fArr3[1] * f14);
        }
        return this.f60001i;
    }
}
