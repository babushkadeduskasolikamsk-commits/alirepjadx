package p509q6;

import java.util.List;
import p669v6.AbstractC22416i;
import p699w6.C22679a;
import p699w6.C22681c;

/* renamed from: q6.d */
/* loaded from: classes3.dex */
public class C20374d extends AbstractC20377g {
    public C20374d(List list) {
        super(list);
    }

    /* renamed from: r */
    public float m65245r() {
        return m65246s(m65213b(), m65215d());
    }

    /* renamed from: s */
    public float m65246s(C22679a c22679a, float f11) {
        float f12;
        if (c22679a.f67420b == null || c22679a.f67421c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C22681c c22681c = this.f59975e;
        if (c22681c != null) {
            f12 = f11;
            Float f13 = (Float) c22681c.m72254b(c22679a.f67425g, c22679a.f67426h.floatValue(), (Float) c22679a.f67420b, (Float) c22679a.f67421c, f12, m65216e(), m65217f());
            if (f13 != null) {
                return f13.floatValue();
            }
        } else {
            f12 = f11;
        }
        return AbstractC22416i.m71516i(c22679a.m72243g(), c22679a.m72240d(), f12);
    }

    @Override // p509q6.AbstractC20371a
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public Float mo65220i(C22679a c22679a, float f11) {
        return Float.valueOf(m65246s(c22679a, f11));
    }
}
