package com.aliexpress.aer.login.data.repositories;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.d0 */
/* loaded from: classes4.dex */
public interface InterfaceC5676d0 {

    /* renamed from: com.aliexpress.aer.login.data.repositories.d0$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.data.repositories.d0$a$a, reason: collision with other inner class name */
        public static final class C23572a extends a {

            /* renamed from: a */
            public final String f19389a;

            public C23572a(String str) {
                super(null);
                this.f19389a = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C23572a) && Intrinsics.areEqual(this.f19389a, ((C23572a) obj).f19389a);
            }

            public int hashCode() {
                String str = this.f19389a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "BusinessError(message=" + this.f19389a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.d0$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final String f19390a;

            public /* synthetic */ b(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : str);
            }

            /* renamed from: a */
            public final String m22908a() {
                return this.f19390a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f19390a, ((b) obj).f19390a);
            }

            public int hashCode() {
                String str = this.f19390a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "ServerError(message=" + this.f19390a + ")";
            }

            public b(String str) {
                super(null);
                this.f19390a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.d0$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public static final c f19391a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return 1709070753;
            }

            public String toString() {
                return "Success";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.d0$a$d */
        public static final class d extends a {

            /* renamed from: a */
            public final String f19392a;

            public /* synthetic */ d(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.areEqual(this.f19392a, ((d) obj).f19392a);
            }

            public int hashCode() {
                String str = this.f19392a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "TechnicalError(message=" + this.f19392a + ")";
            }

            public d(String str) {
                super(null);
                this.f19392a = str;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo22870a(Continuation continuation);
}
