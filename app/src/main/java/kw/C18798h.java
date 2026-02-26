package kw;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import va0.C22471z;

/* renamed from: kw.h */
/* loaded from: classes.dex */
public final class C18798h implements InterfaceC18801k {

    /* renamed from: a */
    public final Map f54429a;

    public C18798h(Map content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.f54429a = content;
    }

    @Override // kw.InterfaceC18801k
    /* renamed from: a */
    public JsonElement mo60470a() {
        C22471z c22471z = new C22471z();
        for (Map.Entry entry : this.f54429a.entrySet()) {
            c22471z.m71746b((String) entry.getKey(), ((InterfaceC18801k) entry.getValue()).mo60470a());
        }
        return c22471z.m71745a();
    }

    @Override // kw.InterfaceC18801k
    /* renamed from: b */
    public Object mo60471b() {
        return m60488d();
    }

    /* renamed from: c */
    public final Map m60487c() {
        return this.f54429a;
    }

    /* renamed from: d */
    public final Map m60488d() {
        Map map = this.f54429a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((InterfaceC18801k) entry.getValue()).mo60471b());
        }
        return linkedHashMap;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C18798h) && Intrinsics.areEqual(this.f54429a, ((C18798h) obj).f54429a);
    }

    public int hashCode() {
        return this.f54429a.hashCode();
    }

    public String toString() {
        return "FusionMap(content=" + this.f54429a + ")";
    }
}
