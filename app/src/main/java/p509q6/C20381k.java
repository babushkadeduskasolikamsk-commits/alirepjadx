package p509q6;

import android.graphics.PointF;
import java.util.List;
import p699w6.C22679a;
import p699w6.C22681c;

/* renamed from: q6.k */
/* loaded from: classes3.dex */
public class C20381k extends AbstractC20377g {

    /* renamed from: i */
    public final PointF f60006i;

    public C20381k(List list) {
        super(list);
        this.f60006i = new PointF();
    }

    @Override // p509q6.AbstractC20371a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF mo65220i(C22679a c22679a, float f11) {
        return mo65221j(c22679a, f11, f11, f11);
    }

    @Override // p509q6.AbstractC20371a
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public PointF mo65221j(C22679a c22679a, float f11, float f12, float f13) {
        Object obj;
        PointF pointF;
        Object obj2 = c22679a.f67420b;
        if (obj2 == null || (obj = c22679a.f67421c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF2 = (PointF) obj2;
        PointF pointF3 = (PointF) obj;
        C22681c c22681c = this.f59975e;
        if (c22681c != null && (pointF = (PointF) c22681c.m72254b(c22679a.f67425g, c22679a.f67426h.floatValue(), pointF2, pointF3, f11, m65216e(), m65217f())) != null) {
            return pointF;
        }
        PointF pointF4 = this.f60006i;
        float f14 = pointF2.x;
        float f15 = f14 + (f12 * (pointF3.x - f14));
        float f16 = pointF2.y;
        pointF4.set(f15, f16 + (f13 * (pointF3.y - f16)));
        return this.f60006i;
    }
}
