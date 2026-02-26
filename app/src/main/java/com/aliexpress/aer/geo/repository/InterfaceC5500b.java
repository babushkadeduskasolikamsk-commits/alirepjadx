package com.aliexpress.aer.geo.repository;

import com.aliexpress.aer.geo.dto.GeoSettingsDto;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.geo.repository.b */
/* loaded from: classes4.dex */
public interface InterfaceC5500b {

    /* renamed from: com.aliexpress.aer.geo.repository.b$a */
    public interface a {

        /* renamed from: com.aliexpress.aer.geo.repository.b$a$a, reason: collision with other inner class name */
        public static final class C23564a implements a {

            /* renamed from: a */
            public static final C23564a f18883a = new C23564a();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23564a);
            }

            public int hashCode() {
                return 2038654942;
            }

            public String toString() {
                return "Error";
            }
        }

        /* renamed from: com.aliexpress.aer.geo.repository.b$a$b */
        public static final class b implements a {

            /* renamed from: a */
            public static final b f18884a = new b();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return -1405855015;
            }

            public String toString() {
                return "NotFound";
            }
        }

        /* renamed from: com.aliexpress.aer.geo.repository.b$a$c */
        public static final class c implements a {

            /* renamed from: a */
            public final GeoSettingsDto f18885a;

            public c(GeoSettingsDto data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.f18885a = data;
            }

            /* renamed from: a */
            public final GeoSettingsDto m22189a() {
                return this.f18885a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.areEqual(this.f18885a, ((c) obj).f18885a);
            }

            public int hashCode() {
                return this.f18885a.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.f18885a + ")";
            }
        }
    }

    /* renamed from: a */
    Object mo22178a(Continuation continuation);
}
