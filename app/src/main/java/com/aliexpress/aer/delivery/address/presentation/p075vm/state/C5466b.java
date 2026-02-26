package com.aliexpress.aer.delivery.address.presentation.p075vm.state;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.b */
/* loaded from: classes4.dex */
public final class C5466b {

    /* renamed from: a */
    public final String f18756a;

    /* renamed from: b */
    public final FieldErrorType f18757b;

    /* renamed from: c */
    public final String f18758c;

    public C5466b(String str, FieldErrorType fieldErrorType, String str2) {
        this.f18756a = str;
        this.f18757b = fieldErrorType;
        this.f18758c = str2;
    }

    /* renamed from: a */
    public final String m22072a() {
        return this.f18758c;
    }

    /* renamed from: b */
    public final String m22073b() {
        return this.f18756a;
    }

    /* renamed from: c */
    public final FieldErrorType m22074c() {
        return this.f18757b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5466b)) {
            return false;
        }
        C5466b c5466b = (C5466b) obj;
        return Intrinsics.areEqual(this.f18756a, c5466b.f18756a) && this.f18757b == c5466b.f18757b && Intrinsics.areEqual(this.f18758c, c5466b.f18758c);
    }

    public int hashCode() {
        String str = this.f18756a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        FieldErrorType fieldErrorType = this.f18757b;
        int iHashCode2 = (iHashCode + (fieldErrorType == null ? 0 : fieldErrorType.hashCode())) * 31;
        String str2 = this.f18758c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "AddressDetailsState(zipCode=" + this.f18756a + ", zipCodeError=" + this.f18757b + ", apartment=" + this.f18758c + ")";
    }
}
