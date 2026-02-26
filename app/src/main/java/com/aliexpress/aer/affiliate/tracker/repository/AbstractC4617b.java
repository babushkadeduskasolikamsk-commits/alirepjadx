package com.aliexpress.aer.affiliate.tracker.repository;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.affiliate.tracker.repository.b */
/* loaded from: classes4.dex */
public abstract class AbstractC4617b {

    /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.b$a */
    public static final class a extends AbstractC4617b {

        /* renamed from: a */
        public final String f16808a;

        /* renamed from: b */
        public final Exception f16809b;

        public a(String str, Exception exc) {
            super(null);
            this.f16808a = str;
            this.f16809b = exc;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f16808a, aVar.f16808a) && Intrinsics.areEqual(this.f16809b, aVar.f16809b);
        }

        public int hashCode() {
            String str = this.f16808a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Exception exc = this.f16809b;
            return iHashCode + (exc != null ? exc.hashCode() : 0);
        }

        public String toString() {
            return "Failed(message=" + this.f16808a + ", exception=" + this.f16809b + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.b$b */
    public static final class b extends AbstractC4617b {

        /* renamed from: a */
        public final Object f16810a;

        public b(Object obj) {
            super(null);
            this.f16810a = obj;
        }

        /* renamed from: a */
        public final Object m19339a() {
            return this.f16810a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f16810a, ((b) obj).f16810a);
        }

        public int hashCode() {
            Object obj = this.f16810a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public String toString() {
            return "Success(data=" + this.f16810a + ")";
        }
    }

    public /* synthetic */ AbstractC4617b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC4617b() {
    }
}
