package com.aliexpress.aer.geo.repository;

import com.aliexpress.aer.geo.dto.AccountGeo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.geo.repository.c */
/* loaded from: classes.dex */
public interface InterfaceC5501c {

    /* renamed from: com.aliexpress.aer.geo.repository.c$a */
    public static abstract class a implements InterfaceC5501c {

        /* renamed from: com.aliexpress.aer.geo.repository.c$a$a, reason: collision with other inner class name */
        public static final class C23565a extends a {

            /* renamed from: a */
            public final String f18886a;

            public C23565a(String str) {
                super(null);
                this.f18886a = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C23565a) && Intrinsics.areEqual(this.f18886a, ((C23565a) obj).f18886a);
            }

            public int hashCode() {
                String str = this.f18886a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "Business(message=" + this.f18886a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.geo.repository.c$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final String f18887a;

            public b(String str) {
                super(null);
                this.f18887a = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f18887a, ((b) obj).f18887a);
            }

            public int hashCode() {
                String str = this.f18887a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "RequestFailed(message=" + this.f18887a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.geo.repository.c$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public final String f18888a;

            public c(String str) {
                super(null);
                this.f18888a = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.areEqual(this.f18888a, ((c) obj).f18888a);
            }

            public int hashCode() {
                String str = this.f18888a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "Undefined(message=" + this.f18888a + ")";
            }

            public /* synthetic */ c(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : str);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: com.aliexpress.aer.geo.repository.c$b */
    public static final class b implements InterfaceC5501c {

        /* renamed from: a */
        public final AccountGeo f18889a;

        public b(AccountGeo data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.f18889a = data;
        }

        /* renamed from: a */
        public final AccountGeo m22190a() {
            return this.f18889a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f18889a, ((b) obj).f18889a);
        }

        public int hashCode() {
            return this.f18889a.hashCode();
        }

        public String toString() {
            return "Success(data=" + this.f18889a + ")";
        }
    }
}
