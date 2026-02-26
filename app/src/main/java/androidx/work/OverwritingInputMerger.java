package androidx.work;

import androidx.work.C2926e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class OverwritingInputMerger extends AbstractC2930i {
    @Override // androidx.work.AbstractC2930i
    /* renamed from: b */
    public C2926e mo13701b(List list) {
        C2926e.a aVar = new C2926e.a();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            map.putAll(((C2926e) it.next()).m13781i());
        }
        aVar.m13788d(map);
        return aVar.m13785a();
    }
}
