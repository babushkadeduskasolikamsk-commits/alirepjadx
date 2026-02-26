package kw;

import kotlinx.serialization.json.JsonElement;
import p005a1.AbstractC0051k;
import va0.AbstractC22454i;

/* renamed from: kw.g */
/* loaded from: classes.dex */
public final class C18797g implements InterfaceC18801k {

    /* renamed from: a */
    public final long f54428a;

    public C18797g(long j11) {
        this.f54428a = j11;
    }

    @Override // kw.InterfaceC18801k
    /* renamed from: a */
    public JsonElement mo60470a() {
        return AbstractC22454i.m71699b(Long.valueOf(this.f54428a));
    }

    @Override // kw.InterfaceC18801k
    /* renamed from: b */
    public Object mo60471b() {
        return Long.valueOf(this.f54428a);
    }

    /* renamed from: c */
    public final long m60486c() {
        return this.f54428a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C18797g) && this.f54428a == ((C18797g) obj).f54428a;
    }

    public int hashCode() {
        return AbstractC0051k.m126a(this.f54428a);
    }

    public String toString() {
        return "FusionLong(content=" + this.f54428a + ")";
    }
}
