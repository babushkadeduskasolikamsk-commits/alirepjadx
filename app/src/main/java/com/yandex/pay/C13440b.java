package com.yandex.pay;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.pay.b */
/* loaded from: classes4.dex */
public final class C13440b {

    /* renamed from: a */
    public final C13452c f40147a;

    /* renamed from: b */
    public final C13712d f40148b;

    /* renamed from: c */
    public final C13748e f40149c;

    public C13440b(C13452c id2, C13712d name, C13748e c13748e) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f40147a = id2;
        this.f40148b = name;
        this.f40149c = c13748e;
    }

    /* renamed from: a */
    public final C13452c m47924a() {
        return this.f40147a;
    }

    /* renamed from: b */
    public final C13712d m47925b() {
        return this.f40148b;
    }

    /* renamed from: c */
    public final C13748e m47926c() {
        return this.f40149c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13440b)) {
            return false;
        }
        C13440b c13440b = (C13440b) obj;
        return Intrinsics.areEqual(this.f40147a, c13440b.f40147a) && Intrinsics.areEqual(this.f40148b, c13440b.f40148b) && Intrinsics.areEqual(this.f40149c, c13440b.f40149c);
    }

    public int hashCode() {
        int iHashCode = ((this.f40147a.hashCode() * 31) + this.f40148b.hashCode()) * 31;
        C13748e c13748e = this.f40149c;
        return iHashCode + (c13748e == null ? 0 : c13748e.hashCode());
    }

    public String toString() {
        return "MerchantData(id=" + this.f40147a + ", name=" + this.f40148b + ", url=" + this.f40149c + ")";
    }
}
