package p509q6;

import java.util.List;
import p669v6.AbstractC22409b;
import p669v6.AbstractC22416i;
import p699w6.C22679a;
import p699w6.C22681c;

/* renamed from: q6.b */
/* loaded from: classes3.dex */
public class C20372b extends AbstractC20377g {
    public C20372b(List list) {
        super(list);
    }

    /* renamed from: r */
    public int m65234r() {
        return m65235s(m65213b(), m65215d());
    }

    /* renamed from: s */
    public int m65235s(C22679a c22679a, float f11) {
        float f12;
        Float f13;
        if (c22679a.f67420b == null || c22679a.f67421c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C22681c c22681c = this.f59975e;
        if (c22681c == null || (f13 = c22679a.f67426h) == null) {
            f12 = f11;
        } else {
            f12 = f11;
            Integer num = (Integer) c22681c.m72254b(c22679a.f67425g, f13.floatValue(), (Integer) c22679a.f67420b, (Integer) c22679a.f67421c, f12, m65216e(), m65217f());
            if (num != null) {
                return num.intValue();
            }
        }
        return AbstractC22409b.m71474c(AbstractC22416i.m71509b(f12, 0.0f, 1.0f), ((Integer) c22679a.f67420b).intValue(), ((Integer) c22679a.f67421c).intValue());
    }

    @Override // p509q6.AbstractC20371a
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public Integer mo65220i(C22679a c22679a, float f11) {
        return Integer.valueOf(m65235s(c22679a, f11));
    }
}
