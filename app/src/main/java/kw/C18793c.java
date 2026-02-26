package kw;

import androidx.paging.AbstractC2394o;
import kotlinx.serialization.json.JsonElement;
import va0.AbstractC22454i;

/* renamed from: kw.c */
/* loaded from: classes.dex */
public final class C18793c implements InterfaceC18801k {

    /* renamed from: a */
    public final boolean f54422a;

    public C18793c(boolean z11) {
        this.f54422a = z11;
    }

    @Override // kw.InterfaceC18801k
    /* renamed from: a */
    public JsonElement mo60470a() {
        return AbstractC22454i.m71698a(Boolean.valueOf(this.f54422a));
    }

    @Override // kw.InterfaceC18801k
    /* renamed from: b */
    public Object mo60471b() {
        return Boolean.valueOf(this.f54422a);
    }

    /* renamed from: c */
    public final boolean m60472c() {
        return this.f54422a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C18793c) && this.f54422a == ((C18793c) obj).f54422a;
    }

    public int hashCode() {
        return AbstractC2394o.m11299a(this.f54422a);
    }

    public String toString() {
        return "FusionBool(content=" + this.f54422a + ")";
    }
}
