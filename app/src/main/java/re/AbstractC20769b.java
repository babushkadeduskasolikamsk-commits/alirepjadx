package re;

import com.aliexpress.aer.core.analytics.aer.p069db.EventEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import pe.AbstractC20164a;

/* renamed from: re.b */
/* loaded from: classes.dex */
public abstract class AbstractC20769b {
    /* renamed from: a */
    public static final List m66505a(InterfaceC20768a interfaceC20768a, List entities) {
        Intrinsics.checkNotNullParameter(interfaceC20768a, "<this>");
        Intrinsics.checkNotNullParameter(entities, "entities");
        List list = entities;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(interfaceC20768a.mo66504b((EventEntity) it.next()));
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final List m66506b(InterfaceC20768a interfaceC20768a, List events) {
        Intrinsics.checkNotNullParameter(interfaceC20768a, "<this>");
        Intrinsics.checkNotNullParameter(events, "events");
        List list = events;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(interfaceC20768a.mo66503a((AbstractC20164a) it.next()));
        }
        return arrayList;
    }
}
