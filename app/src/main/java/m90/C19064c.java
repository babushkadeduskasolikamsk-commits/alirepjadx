package m90;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;

/* renamed from: m90.c */
/* loaded from: classes4.dex */
public final class C19064c {

    /* renamed from: a */
    public final List f55532a;

    public C19064c(List selectedProperties, int i11, long j11) {
        Object objM60518m;
        String string;
        Intrinsics.checkNotNullParameter(selectedProperties, "selectedProperties");
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        for (Object obj : selectedProperties) {
            int i13 = i12 + 1;
            if (i12 == i11) {
                string = String.valueOf(j11);
            } else {
                if (obj == null || (objM60518m = AbstractC18807q.m60518m(obj)) == null || (string = objM60518m.toString()) == null) {
                }
                i12 = i13;
            }
            arrayList.add(TuplesKt.m57998to(Integer.valueOf(i12), string));
            i12 = i13;
        }
        this.f55532a = arrayList;
    }

    /* renamed from: a */
    public final boolean m61153a(List skuKey) {
        Object next;
        Intrinsics.checkNotNullParameter(skuKey, "skuKey");
        Iterator it = this.f55532a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Pair pair = (Pair) next;
            if (!Intrinsics.areEqual(CollectionsKt.getOrNull(skuKey, ((Number) pair.getFirst()).intValue()), pair.getSecond())) {
                break;
            }
        }
        return next == null;
    }

    public String toString() {
        return this.f55532a.toString();
    }
}
