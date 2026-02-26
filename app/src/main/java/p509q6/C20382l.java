package p509q6;

import java.util.List;
import p669v6.AbstractC22416i;
import p699w6.C22679a;
import p699w6.C22681c;
import p699w6.C22682d;

/* renamed from: q6.l */
/* loaded from: classes3.dex */
public class C20382l extends AbstractC20377g {

    /* renamed from: i */
    public final C22682d f60007i;

    public C20382l(List list) {
        super(list);
        this.f60007i = new C22682d();
    }

    @Override // p509q6.AbstractC20371a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public C22682d mo65220i(C22679a c22679a, float f11) {
        Object obj;
        float f12;
        Object obj2 = c22679a.f67420b;
        if (obj2 == null || (obj = c22679a.f67421c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C22682d c22682d = (C22682d) obj2;
        C22682d c22682d2 = (C22682d) obj;
        C22681c c22681c = this.f59975e;
        if (c22681c != null) {
            f12 = f11;
            C22682d c22682d3 = (C22682d) c22681c.m72254b(c22679a.f67425g, c22679a.f67426h.floatValue(), c22682d, c22682d2, f12, m65216e(), m65217f());
            if (c22682d3 != null) {
                return c22682d3;
            }
        } else {
            f12 = f11;
        }
        this.f60007i.m72259d(AbstractC22416i.m71516i(c22682d.m72257b(), c22682d2.m72257b(), f12), AbstractC22416i.m71516i(c22682d.m72258c(), c22682d2.m72258c(), f12));
        return this.f60007i;
    }
}
