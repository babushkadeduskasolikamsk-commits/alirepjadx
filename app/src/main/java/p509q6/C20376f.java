package p509q6;

import java.util.List;
import p669v6.AbstractC22416i;
import p699w6.C22679a;
import p699w6.C22681c;

/* renamed from: q6.f */
/* loaded from: classes3.dex */
public class C20376f extends AbstractC20377g {
    public C20376f(List list) {
        super(list);
    }

    /* renamed from: r */
    public int m65249r(C22679a c22679a, float f11) {
        float f12;
        if (c22679a.f67420b == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        int iM72244h = c22679a.f67421c == null ? c22679a.m72244h() : c22679a.m72241e();
        C22681c c22681c = this.f59975e;
        if (c22681c != null) {
            f12 = f11;
            Integer num = (Integer) c22681c.m72254b(c22679a.f67425g, c22679a.f67426h.floatValue(), (Integer) c22679a.f67420b, Integer.valueOf(iM72244h), f12, m65216e(), m65217f());
            if (num != null) {
                return num.intValue();
            }
        } else {
            f12 = f11;
        }
        return AbstractC22416i.m71517j(c22679a.m72244h(), iM72244h, f12);
    }

    @Override // p509q6.AbstractC20371a
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Integer mo65220i(C22679a c22679a, float f11) {
        return Integer.valueOf(m65249r(c22679a, f11));
    }
}
