package com.aliexpress.aer.delivery.address.presentation.p075vm.state;

import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.h */
/* loaded from: classes4.dex */
public interface InterfaceC5472h {

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.h$a */
    public static final class a implements InterfaceC5472h {

        /* renamed from: a */
        public final C5478n f18779a;

        /* renamed from: b */
        public final boolean f18780b;

        /* renamed from: c */
        public final InterfaceC5465a f18781c;

        /* renamed from: d */
        public final boolean f18782d;

        /* renamed from: e */
        public final boolean f18783e;

        /* renamed from: f */
        public final InterfaceC5467c f18784f;

        /* renamed from: g */
        public final InterfaceC5470f f18785g;

        public a(C5478n map, boolean z11, InterfaceC5465a actionButtonType, boolean z12, boolean z13, InterfaceC5467c addressForm, InterfaceC5470f interfaceC5470f) {
            Intrinsics.checkNotNullParameter(map, "map");
            Intrinsics.checkNotNullParameter(actionButtonType, "actionButtonType");
            Intrinsics.checkNotNullParameter(addressForm, "addressForm");
            this.f18779a = map;
            this.f18780b = z11;
            this.f18781c = actionButtonType;
            this.f18782d = z12;
            this.f18783e = z13;
            this.f18784f = addressForm;
            this.f18785g = interfaceC5470f;
        }

        /* renamed from: a */
        public final InterfaceC5465a m22084a() {
            return this.f18781c;
        }

        /* renamed from: b */
        public final InterfaceC5467c m22085b() {
            return this.f18784f;
        }

        /* renamed from: c */
        public final InterfaceC5470f m22086c() {
            return this.f18785g;
        }

        /* renamed from: d */
        public final C5478n m22087d() {
            return this.f18779a;
        }

        /* renamed from: e */
        public final boolean m22088e() {
            return this.f18780b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f18779a, aVar.f18779a) && this.f18780b == aVar.f18780b && Intrinsics.areEqual(this.f18781c, aVar.f18781c) && this.f18782d == aVar.f18782d && this.f18783e == aVar.f18783e && Intrinsics.areEqual(this.f18784f, aVar.f18784f) && Intrinsics.areEqual(this.f18785g, aVar.f18785g);
        }

        /* renamed from: f */
        public final boolean m22089f() {
            return this.f18782d;
        }

        /* renamed from: g */
        public final boolean m22090g() {
            return this.f18783e;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.f18779a.hashCode() * 31) + AbstractC2394o.m11299a(this.f18780b)) * 31) + this.f18781c.hashCode()) * 31) + AbstractC2394o.m11299a(this.f18782d)) * 31) + AbstractC2394o.m11299a(this.f18783e)) * 31) + this.f18784f.hashCode()) * 31;
            InterfaceC5470f interfaceC5470f = this.f18785g;
            return iHashCode + (interfaceC5470f == null ? 0 : interfaceC5470f.hashCode());
        }

        public String toString() {
            return "Default(map=" + this.f18779a + ", isInternationalDeliveryButtonVisible=" + this.f18780b + ", actionButtonType=" + this.f18781c + ", isSaveButtonEnabled=" + this.f18782d + ", isSaveButtonInProgress=" + this.f18783e + ", addressForm=" + this.f18784f + ", dialog=" + this.f18785g + ")";
        }
    }
}
