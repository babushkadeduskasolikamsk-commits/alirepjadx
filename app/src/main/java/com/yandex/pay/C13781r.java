package com.yandex.pay;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.pay.r */
/* loaded from: classes4.dex */
public final class C13781r {

    /* renamed from: a */
    public final InterfaceC13752i f41083a;

    /* renamed from: b */
    public final PaymentData f41084b;

    public C13781r(InterfaceC13752i paymentSession, PaymentData paymentData) {
        Intrinsics.checkNotNullParameter(paymentSession, "paymentSession");
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        this.f41083a = paymentSession;
        this.f41084b = paymentData;
    }

    /* renamed from: a */
    public final PaymentData m49001a() {
        return this.f41084b;
    }

    /* renamed from: b */
    public final InterfaceC13752i m49002b() {
        return this.f41083a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13781r)) {
            return false;
        }
        C13781r c13781r = (C13781r) obj;
        return Intrinsics.areEqual(this.f41083a, c13781r.f41083a) && Intrinsics.areEqual(this.f41084b, c13781r.f41084b);
    }

    public int hashCode() {
        return (this.f41083a.hashCode() * 31) + this.f41084b.hashCode();
    }

    public String toString() {
        return "YPayContractParams(paymentSession=" + this.f41083a + ", paymentData=" + this.f41084b + ")";
    }
}
