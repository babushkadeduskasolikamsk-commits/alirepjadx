package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.data.models.TokenDataResult;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.a0 */
/* loaded from: classes4.dex */
public interface InterfaceC5670a0 {

    /* renamed from: com.aliexpress.aer.login.data.repositories.a0$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.data.repositories.a0$a$a, reason: collision with other inner class name */
        public static final class C23569a extends a {

            /* renamed from: a */
            public final String f19360a;

            public C23569a(String str) {
                super(null);
                this.f19360a = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C23569a) && Intrinsics.areEqual(this.f19360a, ((C23569a) obj).f19360a);
            }

            public int hashCode() {
                String str = this.f19360a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "BusinessError(message=" + this.f19360a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.a0$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f19361a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return -1504473586;
            }

            public String toString() {
                return "Failure";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.a0$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public static final c f19362a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return 1822899977;
            }

            public String toString() {
                return "ServerError";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.a0$a$d */
        public static final class d extends a {

            /* renamed from: a */
            public final TokenDataResult.Result f19363a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(TokenDataResult.Result result) {
                super(null);
                Intrinsics.checkNotNullParameter(result, "result");
                this.f19363a = result;
            }

            /* renamed from: a */
            public final TokenDataResult.Result m22881a() {
                return this.f19363a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.areEqual(this.f19363a, ((d) obj).f19363a);
            }

            public int hashCode() {
                return this.f19363a.hashCode();
            }

            public String toString() {
                return "Success(result=" + this.f19363a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo22867a(String str, Continuation continuation);
}
