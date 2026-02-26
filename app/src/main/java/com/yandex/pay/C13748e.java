package com.yandex.pay;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.pay.e */
/* loaded from: classes4.dex */
public final class C13748e {

    /* renamed from: a */
    public final String f41008a;

    public C13748e(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f41008a = value;
    }

    /* renamed from: a */
    public final String m48899a() {
        return this.f41008a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13748e) && Intrinsics.areEqual(this.f41008a, ((C13748e) obj).f41008a);
    }

    public int hashCode() {
        return this.f41008a.hashCode();
    }

    public String toString() {
        return "MerchantUrl(value=" + this.f41008a + ")";
    }
}
