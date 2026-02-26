package com.yandex.pay;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.pay.c */
/* loaded from: classes4.dex */
public final class C13452c {

    /* renamed from: a */
    public final String f40163a;

    public C13452c(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f40163a = value;
    }

    /* renamed from: a */
    public final String m47970a() {
        return this.f40163a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13452c) && Intrinsics.areEqual(this.f40163a, ((C13452c) obj).f40163a);
    }

    public int hashCode() {
        return this.f40163a.hashCode();
    }

    public String toString() {
        return "MerchantId(value=" + this.f40163a + ")";
    }
}
