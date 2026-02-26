package w30;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import t30.C21734g;

/* renamed from: w30.k */
/* loaded from: classes5.dex */
public class C22641k {

    /* renamed from: a */
    public final List f67317a = new ArrayList();

    /* renamed from: b */
    public final int f67318b;

    public C22641k(int i11) {
        this.f67318b = i11;
    }

    /* renamed from: a */
    public List m72136a() {
        List listM72137b = m72137b();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < listM72137b.size(); i11++) {
            arrayList.add(((AbstractC22640j) listM72137b.get(i11)).m72135h());
        }
        return arrayList;
    }

    /* renamed from: b */
    public synchronized List m72137b() {
        return Collections.unmodifiableList(new ArrayList(this.f67317a));
    }

    /* renamed from: c */
    public synchronized boolean m72138c(List list) {
        this.f67317a.clear();
        if (list.size() <= this.f67318b) {
            return this.f67317a.addAll(list);
        }
        C21734g.m69545f().m69555k("Ignored 0 entries when adding rollout assignments. Maximum allowable: " + this.f67318b);
        return this.f67317a.addAll(list.subList(0, this.f67318b));
    }
}
