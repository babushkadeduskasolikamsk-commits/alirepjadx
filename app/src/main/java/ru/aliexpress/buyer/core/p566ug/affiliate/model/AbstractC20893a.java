package ru.aliexpress.buyer.core.p566ug.affiliate.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ru.aliexpress.buyer.core.ug.affiliate.model.a */
/* loaded from: classes6.dex */
public abstract class AbstractC20893a {

    /* renamed from: ru.aliexpress.buyer.core.ug.affiliate.model.a$a */
    public static final class a extends AbstractC20893a {

        /* renamed from: a */
        public final String f61951a;

        /* renamed from: b */
        public final Exception f61952b;

        public /* synthetic */ a(String str, Exception exc, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : exc);
        }

        /* renamed from: a */
        public final Exception m66868a() {
            return this.f61952b;
        }

        /* renamed from: b */
        public final String m66869b() {
            return this.f61951a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f61951a, aVar.f61951a) && Intrinsics.areEqual(this.f61952b, aVar.f61952b);
        }

        public int hashCode() {
            String str = this.f61951a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Exception exc = this.f61952b;
            return iHashCode + (exc != null ? exc.hashCode() : 0);
        }

        public String toString() {
            return "Failed(message=" + this.f61951a + ", exception=" + this.f61952b + ")";
        }

        public a(String str, Exception exc) {
            super(null);
            this.f61951a = str;
            this.f61952b = exc;
        }
    }

    /* renamed from: ru.aliexpress.buyer.core.ug.affiliate.model.a$b */
    public static final class b extends AbstractC20893a {

        /* renamed from: a */
        public final Object f61953a;

        public b(Object obj) {
            super(null);
            this.f61953a = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f61953a, ((b) obj).f61953a);
        }

        public int hashCode() {
            Object obj = this.f61953a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public String toString() {
            return "Success(data=" + this.f61953a + ")";
        }
    }

    public /* synthetic */ AbstractC20893a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC20893a() {
    }
}
