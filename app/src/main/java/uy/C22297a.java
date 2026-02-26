package uy;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: uy.a */
/* loaded from: classes.dex */
public final class C22297a {

    /* renamed from: a */
    public final C22298b f66308a;

    /* renamed from: b */
    public final C22300d f66309b;

    /* renamed from: c */
    public final InterfaceC22299c f66310c;

    public C22297a(C22298b c22298b, C22300d c22300d, InterfaceC22299c interfaceC22299c) {
        this.f66308a = c22298b;
        this.f66309b = c22300d;
        this.f66310c = interfaceC22299c;
    }

    /* renamed from: a */
    public final C22298b m71147a() {
        return this.f66308a;
    }

    /* renamed from: b */
    public final InterfaceC22299c m71148b() {
        return this.f66310c;
    }

    /* renamed from: c */
    public final C22300d m71149c() {
        return this.f66309b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22297a)) {
            return false;
        }
        C22297a c22297a = (C22297a) obj;
        return Intrinsics.areEqual(this.f66308a, c22297a.f66308a) && Intrinsics.areEqual(this.f66309b, c22297a.f66309b) && Intrinsics.areEqual(this.f66310c, c22297a.f66310c);
    }

    public int hashCode() {
        C22298b c22298b = this.f66308a;
        int iHashCode = (c22298b == null ? 0 : c22298b.hashCode()) * 31;
        C22300d c22300d = this.f66309b;
        int iHashCode2 = (iHashCode + (c22300d == null ? 0 : c22300d.hashCode())) * 31;
        InterfaceC22299c interfaceC22299c = this.f66310c;
        return iHashCode2 + (interfaceC22299c != null ? interfaceC22299c.hashCode() : 0);
    }

    public String toString() {
        return "FusionBackground(border=" + this.f66308a + ", cornerRadius=" + this.f66309b + ", color=" + this.f66310c + ")";
    }
}
