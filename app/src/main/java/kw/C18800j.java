package kw;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import va0.AbstractC22454i;

/* renamed from: kw.j */
/* loaded from: classes.dex */
public final class C18800j implements InterfaceC18801k {

    /* renamed from: a */
    public final String f54432a;

    public C18800j(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.f54432a = content;
    }

    @Override // kw.InterfaceC18801k
    /* renamed from: a */
    public JsonElement mo60470a() {
        return AbstractC22454i.m71700c(this.f54432a);
    }

    @Override // kw.InterfaceC18801k
    /* renamed from: b */
    public Object mo60471b() {
        return this.f54432a;
    }

    /* renamed from: c */
    public final String m60492c() {
        return this.f54432a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C18800j) && Intrinsics.areEqual(this.f54432a, ((C18800j) obj).f54432a);
    }

    public int hashCode() {
        return this.f54432a.hashCode();
    }

    public String toString() {
        return "FusionString(content=" + this.f54432a + ")";
    }
}
