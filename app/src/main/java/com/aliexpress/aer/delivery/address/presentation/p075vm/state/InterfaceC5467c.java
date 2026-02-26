package com.aliexpress.aer.delivery.address.presentation.p075vm.state;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.c */
/* loaded from: classes4.dex */
public interface InterfaceC5467c {

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.c$a */
    public static final class a implements InterfaceC5467c {

        /* renamed from: a */
        public final String f18759a;

        /* renamed from: b */
        public final FieldErrorType f18760b;

        /* renamed from: c */
        public final C5466b f18761c;

        public a(String str, FieldErrorType fieldErrorType, C5466b c5466b) {
            this.f18759a = str;
            this.f18760b = fieldErrorType;
            this.f18761c = c5466b;
        }

        /* renamed from: a */
        public final String m22075a() {
            return this.f18759a;
        }

        /* renamed from: b */
        public final C5466b m22076b() {
            return this.f18761c;
        }

        /* renamed from: c */
        public final FieldErrorType m22077c() {
            return this.f18760b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f18759a, aVar.f18759a) && this.f18760b == aVar.f18760b && Intrinsics.areEqual(this.f18761c, aVar.f18761c);
        }

        public int hashCode() {
            String str = this.f18759a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            FieldErrorType fieldErrorType = this.f18760b;
            int iHashCode2 = (iHashCode + (fieldErrorType == null ? 0 : fieldErrorType.hashCode())) * 31;
            C5466b c5466b = this.f18761c;
            return iHashCode2 + (c5466b != null ? c5466b.hashCode() : 0);
        }

        public String toString() {
            return "Content(address=" + this.f18759a + ", addressError=" + this.f18760b + ", addressDetails=" + this.f18761c + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.c$b */
    public static final class b implements InterfaceC5467c {

        /* renamed from: a */
        public static final b f18762a = new b();
    }

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.c$c */
    public static final class c implements InterfaceC5467c {

        /* renamed from: a */
        public static final c f18763a = new c();
    }
}
