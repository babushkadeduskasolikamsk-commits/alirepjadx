package com.aliexpress.aer.module.reviews.gallery.data.repository;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.module.reviews.gallery.data.repository.a */
/* loaded from: classes4.dex */
public abstract class AbstractC7056a {

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.data.repository.a$a */
    public static final class a extends AbstractC7056a {

        /* renamed from: a */
        public final String f22217a;

        /* renamed from: b */
        public final Exception f22218b;

        public a(String str, Exception exc) {
            super(null);
            this.f22217a = str;
            this.f22218b = exc;
        }

        /* renamed from: a */
        public final Exception m26925a() {
            return this.f22218b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f22217a, aVar.f22217a) && Intrinsics.areEqual(this.f22218b, aVar.f22218b);
        }

        public int hashCode() {
            String str = this.f22217a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Exception exc = this.f22218b;
            return iHashCode + (exc != null ? exc.hashCode() : 0);
        }

        public String toString() {
            return "Failed(message=" + this.f22217a + ", exception=" + this.f22218b + ")";
        }

        public /* synthetic */ a(String str, Exception exc, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : exc);
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.data.repository.a$b */
    public static final class b extends AbstractC7056a {

        /* renamed from: a */
        public final Object f22219a;

        public b(Object obj) {
            super(null);
            this.f22219a = obj;
        }

        /* renamed from: a */
        public final Object m26926a() {
            return this.f22219a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f22219a, ((b) obj).f22219a);
        }

        public int hashCode() {
            Object obj = this.f22219a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public String toString() {
            return "Success(data=" + this.f22219a + ")";
        }
    }

    public /* synthetic */ AbstractC7056a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC7056a() {
    }
}
