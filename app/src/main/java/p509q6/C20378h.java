package p509q6;

import com.airbnb.lottie.model.content.Mask;
import java.util.ArrayList;
import java.util.List;

/* renamed from: q6.h */
/* loaded from: classes3.dex */
public class C20378h {

    /* renamed from: a */
    public final List f59996a;

    /* renamed from: b */
    public final List f59997b;

    /* renamed from: c */
    public final List f59998c;

    public C20378h(List list) {
        this.f59998c = list;
        this.f59996a = new ArrayList(list.size());
        this.f59997b = new ArrayList(list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f59996a.add(((Mask) list.get(i11)).getMaskPath().createAnimation());
            this.f59997b.add(((Mask) list.get(i11)).getOpacity().createAnimation());
        }
    }

    /* renamed from: a */
    public List m65251a() {
        return this.f59996a;
    }

    /* renamed from: b */
    public List m65252b() {
        return this.f59998c;
    }

    /* renamed from: c */
    public List m65253c() {
        return this.f59997b;
    }
}
