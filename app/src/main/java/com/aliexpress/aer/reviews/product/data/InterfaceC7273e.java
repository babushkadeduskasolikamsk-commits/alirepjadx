package com.aliexpress.aer.reviews.product.data;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.reviews.product.data.e */
/* loaded from: classes4.dex */
public interface InterfaceC7273e {

    /* renamed from: com.aliexpress.aer.reviews.product.data.e$a */
    public static final class a implements InterfaceC7273e {

        /* renamed from: a */
        public final String f22758a;

        /* renamed from: b */
        public final Exception f22759b;

        public a(String str, Exception exc) {
            this.f22758a = str;
            this.f22759b = exc;
        }

        /* renamed from: a */
        public final Exception m27628a() {
            return this.f22759b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f22758a, aVar.f22758a) && Intrinsics.areEqual(this.f22759b, aVar.f22759b);
        }

        public int hashCode() {
            String str = this.f22758a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Exception exc = this.f22759b;
            return iHashCode + (exc != null ? exc.hashCode() : 0);
        }

        public String toString() {
            return "Failed(message=" + this.f22758a + ", exception=" + this.f22759b + ")";
        }

        public /* synthetic */ a(String str, Exception exc, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : exc);
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.product.data.e$b */
    public static final class b implements InterfaceC7273e {

        /* renamed from: a */
        public final Object f22760a;

        public b(Object obj) {
            this.f22760a = obj;
        }

        /* renamed from: a */
        public final Object m27629a() {
            return this.f22760a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f22760a, ((b) obj).f22760a);
        }

        public int hashCode() {
            Object obj = this.f22760a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public String toString() {
            return "Success(data=" + this.f22760a + ")";
        }
    }
}
