package com.aliexpress.aer.login.data.repositories;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.m0 */
/* loaded from: classes4.dex */
public interface InterfaceC5694m0 {

    /* renamed from: com.aliexpress.aer.login.data.repositories.m0$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.data.repositories.m0$a$a, reason: collision with other inner class name */
        public static final class C23596a extends a {

            /* renamed from: a */
            public final String f19465a;

            public C23596a(String str) {
                super(null);
                this.f19465a = str;
            }

            /* renamed from: a */
            public final String m22968a() {
                return this.f19465a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C23596a) && Intrinsics.areEqual(this.f19465a, ((C23596a) obj).f19465a);
            }

            public int hashCode() {
                String str = this.f19465a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "BusinessError(message=" + this.f19465a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.m0$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f19466a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 1682499244;
            }

            public String toString() {
                return "Failure";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.m0$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public static final c f19467a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return 149100711;
            }

            public String toString() {
                return "ServerError";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.m0$a$d */
        public static final class d extends a {

            /* renamed from: a */
            public static final d f19468a = new d();

            public d() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof d);
            }

            public int hashCode() {
                return 901903653;
            }

            public String toString() {
                return "Success";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo22876a(String str, Continuation continuation);

    /* renamed from: b */
    Object mo22877b(String str, Continuation continuation);
}
