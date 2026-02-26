package kw;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import va0.C22445b;

/* renamed from: kw.f */
/* loaded from: classes.dex */
public final class C18796f implements InterfaceC18801k {

    /* renamed from: a */
    public final List f54427a;

    public C18796f(List content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.f54427a = content;
    }

    @Override // kw.InterfaceC18801k
    /* renamed from: a */
    public JsonElement mo60470a() {
        C22445b c22445b = new C22445b();
        Iterator it = this.f54427a.iterator();
        while (it.hasNext()) {
            c22445b.m71664a(((InterfaceC18801k) it.next()).mo60470a());
        }
        return c22445b.m71665b();
    }

    @Override // kw.InterfaceC18801k
    /* renamed from: b */
    public Object mo60471b() {
        return m60485d();
    }

    /* renamed from: c */
    public final List m60484c() {
        return this.f54427a;
    }

    /* renamed from: d */
    public final List m60485d() {
        List list = this.f54427a;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC18801k) it.next()).mo60471b());
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C18796f) && Intrinsics.areEqual(this.f54427a, ((C18796f) obj).f54427a);
    }

    public int hashCode() {
        return this.f54427a.hashCode();
    }

    public String toString() {
        return "FusionList(content=" + this.f54427a + ")";
    }
}
