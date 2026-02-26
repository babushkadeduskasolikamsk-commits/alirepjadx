package com.aliexpress.aer.login.data.repositories;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.r */
/* loaded from: classes4.dex */
public interface InterfaceC5703r {

    /* renamed from: com.aliexpress.aer.login.data.repositories.r$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.data.repositories.r$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23602a extends a {

            /* renamed from: a */
            public final String f19495a;

            /* renamed from: com.aliexpress.aer.login.data.repositories.r$a$a$a, reason: collision with other inner class name */
            public static final class C23603a extends AbstractC23602a {

                /* renamed from: b */
                public final String f19496b;

                public C23603a(String str) {
                    super(str, null);
                    this.f19496b = str;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C23603a) && Intrinsics.areEqual(this.f19496b, ((C23603a) obj).f19496b);
                }

                public int hashCode() {
                    String str = this.f19496b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Server(message=" + this.f19496b + ")";
                }

                public /* synthetic */ C23603a(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.r$a$a$b */
            public static final class b extends AbstractC23602a {

                /* renamed from: b */
                public final String f19497b;

                public b(String str) {
                    super(str, null);
                    this.f19497b = str;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19497b, ((b) obj).f19497b);
                }

                public int hashCode() {
                    String str = this.f19497b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f19497b + ")";
                }

                public /* synthetic */ b(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            public /* synthetic */ AbstractC23602a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            public AbstractC23602a(String str) {
                super(null);
                this.f19495a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.r$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final C5674c0 f19498a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C5674c0 result) {
                super(null);
                Intrinsics.checkNotNullParameter(result, "result");
                this.f19498a = result;
            }

            /* renamed from: a */
            public final C5674c0 m22996a() {
                return this.f19498a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f19498a, ((b) obj).f19498a);
            }

            public int hashCode() {
                return this.f19498a.hashCode();
            }

            public String toString() {
                return "Success(result=" + this.f19498a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo22841a(String str, String str2, Continuation continuation);

    /* renamed from: b */
    Object mo22842b(Continuation continuation);

    /* renamed from: c */
    Object mo22843c(String str, Continuation continuation);

    /* renamed from: d */
    Object mo22844d(Continuation continuation);

    /* renamed from: e */
    Object mo22845e(String str, String str2, Continuation continuation);

    /* renamed from: f */
    Object mo22846f(String str, String str2, Continuation continuation);

    /* renamed from: g */
    Object mo22847g(Continuation continuation);

    /* renamed from: h */
    Object mo22848h(String str, Continuation continuation);
}
