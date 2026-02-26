package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.data.models.SMSLoginPhoneResult;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannel;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.x */
/* loaded from: classes4.dex */
public interface InterfaceC5709x {

    /* renamed from: com.aliexpress.aer.login.data.repositories.x$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.data.repositories.x$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f19512a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 144442073;
            }

            public String toString() {
                return "NoResultError";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.x$a$d */
        public static final class d extends a {

            /* renamed from: a */
            public final SMSLoginPhoneResult f19515a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(SMSLoginPhoneResult result) {
                super(null);
                Intrinsics.checkNotNullParameter(result, "result");
                this.f19515a = result;
            }

            /* renamed from: a */
            public final SMSLoginPhoneResult m23014a() {
                return this.f19515a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.areEqual(this.f19515a, ((d) obj).f19515a);
            }

            public int hashCode() {
                return this.f19515a.hashCode();
            }

            public String toString() {
                return "Success(result=" + this.f19515a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.x$a$a, reason: collision with other inner class name */
        public static final class C23604a extends a {

            /* renamed from: a */
            public final Integer f19510a;

            /* renamed from: b */
            public final String f19511b;

            public /* synthetic */ C23604a(Integer num, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? 0 : num, (i11 & 2) != 0 ? null : str);
            }

            /* renamed from: a */
            public final String m23013a() {
                return this.f19511b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23604a)) {
                    return false;
                }
                C23604a c23604a = (C23604a) obj;
                return Intrinsics.areEqual(this.f19510a, c23604a.f19510a) && Intrinsics.areEqual(this.f19511b, c23604a.f19511b);
            }

            public int hashCode() {
                Integer num = this.f19510a;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.f19511b;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                return "BusinessException(code=" + this.f19510a + ", message=" + this.f19511b + ")";
            }

            public C23604a(Integer num, String str) {
                super(null);
                this.f19510a = num;
                this.f19511b = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.x$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public final Integer f19513a;

            /* renamed from: b */
            public final String f19514b;

            public /* synthetic */ c(Integer num, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? 0 : num, (i11 & 2) != 0 ? null : str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return Intrinsics.areEqual(this.f19513a, cVar.f19513a) && Intrinsics.areEqual(this.f19514b, cVar.f19514b);
            }

            public int hashCode() {
                Integer num = this.f19513a;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.f19514b;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                return "ServerError(code=" + this.f19513a + ", message=" + this.f19514b + ")";
            }

            public c(Integer num, String str) {
                super(null);
                this.f19513a = num;
                this.f19514b = str;
            }
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo22853a(String str, String str2, String str3, LoginVerificationChannel loginVerificationChannel, Continuation continuation);
}
