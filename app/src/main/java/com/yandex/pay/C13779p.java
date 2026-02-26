package com.yandex.pay;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.pay.p */
/* loaded from: classes4.dex */
public final class C13779p {

    /* renamed from: a */
    public final C13440b f41081a;

    /* renamed from: b */
    public final YPayApiEnvironment f41082b;

    public C13779p(C13440b merchantData, YPayApiEnvironment environment) {
        Intrinsics.checkNotNullParameter(merchantData, "merchantData");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.f41081a = merchantData;
        this.f41082b = environment;
    }

    /* renamed from: a */
    public final YPayApiEnvironment m48997a() {
        return this.f41082b;
    }

    /* renamed from: b */
    public final C13440b m48998b() {
        return this.f41081a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13779p)) {
            return false;
        }
        C13779p c13779p = (C13779p) obj;
        return Intrinsics.areEqual(this.f41081a, c13779p.f41081a) && this.f41082b == c13779p.f41082b;
    }

    public int hashCode() {
        return (this.f41081a.hashCode() * 31) + this.f41082b.hashCode();
    }

    public String toString() {
        return "YPayConfig(merchantData=" + this.f41081a + ", environment=" + this.f41082b + ")";
    }
}
