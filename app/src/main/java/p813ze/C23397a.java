package p813ze;

import com.aliexpress.aer.core.analytics.network.aer.request.MonetizationNewRequest;
import com.aliexpress.aer.core.analytics.network.aer.request.MonetizationRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p645ue.AbstractC22211b;
import pe.C20166c;

/* renamed from: ze.a */
/* loaded from: classes.dex */
public final class C23397a {
    /* renamed from: a */
    public final MonetizationRequest.Body m74058a(List events) {
        Intrinsics.checkNotNullParameter(events, "events");
        List list = events;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m74059b((C20166c) it.next()));
        }
        return new MonetizationRequest.Body(arrayList);
    }

    /* renamed from: b */
    public final Map m74059b(C20166c c20166c) {
        return AbstractC22211b.m70842a(c20166c.getParams());
    }

    /* renamed from: c */
    public final MonetizationNewRequest.Body m74060c(List events) {
        Intrinsics.checkNotNullParameter(events, "events");
        List list = events;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m74059b((C20166c) it.next()));
        }
        return new MonetizationNewRequest.Body(arrayList);
    }
}
