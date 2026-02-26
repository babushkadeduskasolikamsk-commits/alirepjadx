package p554rg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: rg.c */
/* loaded from: classes.dex */
public final class C20811c implements InterfaceC20810b {

    /* renamed from: a */
    public final List f61575a = new ArrayList();

    /* renamed from: b */
    public final List f61576b = new ArrayList();

    /* renamed from: c */
    public final List f61577c = new ArrayList();

    @Override // p554rg.InterfaceC20810b
    /* renamed from: a */
    public void mo66656a(String... pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        CollectionsKt.addAll(this.f61576b, pattern);
    }

    @Override // p554rg.InterfaceC20810b
    /* renamed from: b */
    public void mo66657b(String... pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        CollectionsKt.addAll(this.f61577c, pattern);
    }

    @Override // p554rg.InterfaceC20810b
    /* renamed from: c */
    public void mo66658c(String... value) {
        Intrinsics.checkNotNullParameter(value, "value");
        CollectionsKt.addAll(this.f61575a, value);
    }

    /* renamed from: d */
    public final C20809a m66659d(List defaultSchemes, List defaultHosts) {
        Intrinsics.checkNotNullParameter(defaultSchemes, "defaultSchemes");
        Intrinsics.checkNotNullParameter(defaultHosts, "defaultHosts");
        List list = CollectionsKt.toList(this.f61575a);
        if (!list.isEmpty()) {
            defaultSchemes = list;
        }
        List list2 = defaultSchemes;
        List list3 = this.f61576b;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(new Regex((String) it.next()));
        }
        if (!arrayList.isEmpty()) {
            defaultHosts = arrayList;
        }
        List list4 = defaultHosts;
        List list5 = this.f61577c;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
        Iterator it2 = list5.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new Regex((String) it2.next()));
        }
        return new C20809a(list2, list4, arrayList2);
    }
}
