package com.yandex.pay;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.pay.d */
/* loaded from: classes4.dex */
public final class C13712d {

    /* renamed from: a */
    public final String f40908a;

    public C13712d(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f40908a = value;
    }

    /* renamed from: a */
    public final String m48769a() {
        return this.f40908a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13712d) && Intrinsics.areEqual(this.f40908a, ((C13712d) obj).f40908a);
    }

    public int hashCode() {
        return this.f40908a.hashCode();
    }

    public String toString() {
        return "MerchantName(value=" + this.f40908a + ")";
    }
}
