package kw;

import kotlinx.serialization.json.JsonElement;
import p780yg.AbstractC23211a;
import va0.AbstractC22454i;

/* renamed from: kw.e */
/* loaded from: classes.dex */
public final class C18795e implements InterfaceC18801k {

    /* renamed from: a */
    public final double f54426a;

    public C18795e(double d11) {
        this.f54426a = d11;
    }

    @Override // kw.InterfaceC18801k
    /* renamed from: a */
    public JsonElement mo60470a() {
        return AbstractC22454i.m71699b(Double.valueOf(this.f54426a));
    }

    @Override // kw.InterfaceC18801k
    /* renamed from: b */
    public Object mo60471b() {
        return Double.valueOf(this.f54426a);
    }

    /* renamed from: c */
    public final double m60483c() {
        return this.f54426a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C18795e) && Double.compare(this.f54426a, ((C18795e) obj).f54426a) == 0;
    }

    public int hashCode() {
        return AbstractC23211a.m73543a(this.f54426a);
    }

    public String toString() {
        return "FusionDouble(content=" + this.f54426a + ")";
    }
}
