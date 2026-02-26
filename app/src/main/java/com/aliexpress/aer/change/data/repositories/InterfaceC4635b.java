package com.aliexpress.aer.change.data.repositories;

import com.aliexpress.aer.login.p077ui.tools.data.models.RequestCodeResult;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.change.data.repositories.b */
/* loaded from: classes4.dex */
public interface InterfaceC4635b {

    /* renamed from: com.aliexpress.aer.change.data.repositories.b$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.change.data.repositories.b$a$a, reason: collision with other inner class name */
        public static final class C23542a extends a {

            /* renamed from: a */
            public final String f16869a;

            public C23542a(String str) {
                super(null);
                this.f16869a = str;
            }

            /* renamed from: a */
            public final String m19487a() {
                return this.f16869a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C23542a) && Intrinsics.areEqual(this.f16869a, ((C23542a) obj).f16869a);
            }

            public int hashCode() {
                String str = this.f16869a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "Blocked(message=" + this.f16869a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.change.data.repositories.b$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final Exception f16870a;

            public b(Exception exc) {
                super(null);
                this.f16870a = exc;
            }

            /* renamed from: a */
            public final Exception m19488a() {
                return this.f16870a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f16870a, ((b) obj).f16870a);
            }

            public int hashCode() {
                Exception exc = this.f16870a;
                if (exc == null) {
                    return 0;
                }
                return exc.hashCode();
            }

            public String toString() {
                return "RequestFailed(exception=" + this.f16870a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.change.data.repositories.b$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public final RequestCodeResult f16871a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(RequestCodeResult response) {
                super(null);
                Intrinsics.checkNotNullParameter(response, "response");
                this.f16871a = response;
            }

            /* renamed from: a */
            public final RequestCodeResult m19489a() {
                return this.f16871a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.areEqual(this.f16871a, ((c) obj).f16871a);
            }

            public int hashCode() {
                return this.f16871a.hashCode();
            }

            public String toString() {
                return "Success(response=" + this.f16871a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.change.data.repositories.b$a$d */
        public static final class d extends a {

            /* renamed from: a */
            public final String f16872a;

            public d(String str) {
                super(null);
                this.f16872a = str;
            }

            /* renamed from: a */
            public final String m19490a() {
                return this.f16872a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.areEqual(this.f16872a, ((d) obj).f16872a);
            }

            public int hashCode() {
                String str = this.f16872a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "Undefined(message=" + this.f16872a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo19469a(VerificationChannel verificationChannel, Continuation continuation);
}
