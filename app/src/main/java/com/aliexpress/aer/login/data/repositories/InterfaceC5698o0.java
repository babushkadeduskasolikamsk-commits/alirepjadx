package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.data.models.UserAuthInfoResponse;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.o0 */
/* loaded from: classes4.dex */
public interface InterfaceC5698o0 {

    /* renamed from: com.aliexpress.aer.login.data.repositories.o0$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.data.repositories.o0$a$a, reason: collision with other inner class name */
        public static final class C23600a extends a {

            /* renamed from: a */
            public final int f19482a;

            /* renamed from: b */
            public final String f19483b;

            public C23600a(int i11, String str) {
                super(null);
                this.f19482a = i11;
                this.f19483b = str;
            }

            /* renamed from: a */
            public final int m22984a() {
                return this.f19482a;
            }

            /* renamed from: b */
            public final String m22985b() {
                return this.f19483b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23600a)) {
                    return false;
                }
                C23600a c23600a = (C23600a) obj;
                return this.f19482a == c23600a.f19482a && Intrinsics.areEqual(this.f19483b, c23600a.f19483b);
            }

            public int hashCode() {
                int i11 = this.f19482a * 31;
                String str = this.f19483b;
                return i11 + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "BusinessError(code=" + this.f19482a + ", message=" + this.f19483b + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.o0$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f19484a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 1879073990;
            }

            public String toString() {
                return "NoResultError";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.o0$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public final int f19485a;

            /* renamed from: b */
            public final String f19486b;

            public c(int i11, String str) {
                super(null);
                this.f19485a = i11;
                this.f19486b = str;
            }

            /* renamed from: a */
            public final int m22986a() {
                return this.f19485a;
            }

            /* renamed from: b */
            public final String m22987b() {
                return this.f19486b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return this.f19485a == cVar.f19485a && Intrinsics.areEqual(this.f19486b, cVar.f19486b);
            }

            public int hashCode() {
                int i11 = this.f19485a * 31;
                String str = this.f19486b;
                return i11 + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "ServerError(code=" + this.f19485a + ", message=" + this.f19486b + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.o0$a$d */
        public static final class d extends a {

            /* renamed from: a */
            public final UserAuthInfoResponse f19487a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(UserAuthInfoResponse response) {
                super(null);
                Intrinsics.checkNotNullParameter(response, "response");
                this.f19487a = response;
            }

            /* renamed from: a */
            public final UserAuthInfoResponse m22988a() {
                return this.f19487a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.areEqual(this.f19487a, ((d) obj).f19487a);
            }

            public int hashCode() {
                return this.f19487a.hashCode();
            }

            public String toString() {
                return "Success(response=" + this.f19487a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo22983a(Continuation continuation);
}
