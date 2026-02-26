package p400lw;

import com.fusion.nodes.standard.C8845h;
import com.fusion.nodes.standard.LazyListNode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import p400lw.AbstractC18993g;

/* renamed from: lw.d */
/* loaded from: classes.dex */
public abstract class AbstractC18990d {

    /* renamed from: lw.d$a */
    /* loaded from: classes4.dex */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((C18992f) obj).m60943a().m32879b()), Integer.valueOf(((C18992f) obj2).m60943a().m32879b()));
        }
    }

    /* renamed from: lw.d$b */
    /* loaded from: classes4.dex */
    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((C18992f) obj).m60945c()), Integer.valueOf(((C18992f) obj2).m60945c()));
        }
    }

    /* renamed from: a */
    public static final void m60934a(AbstractC18993g.b... updates) {
        Intrinsics.checkNotNullParameter(updates, "updates");
        ArrayList arrayList = new ArrayList();
        for (AbstractC18993g.b bVar : updates) {
            CollectionsKt.addAll(arrayList, bVar.m60948c());
        }
        m60935b(arrayList);
    }

    /* renamed from: b */
    public static final void m60935b(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            LazyListNode lazyListNodeM60944b = ((C18992f) obj).m60944b();
            Object arrayList = linkedHashMap.get(lazyListNodeM60944b);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lazyListNodeM60944b, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            LazyListNode lazyListNode = (LazyListNode) entry.getKey();
            List<C18992f> listSortedWith = CollectionsKt.sortedWith(CollectionsKt.sortedWith((List) entry.getValue(), new a()), new b());
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
            for (C18992f c18992f : listSortedWith) {
                arrayList2.add(new C8845h(c18992f.m60943a(), c18992f.m60945c()));
            }
            lazyListNode.m33210B(arrayList2, lazyListNode.m33360h());
        }
    }
}
