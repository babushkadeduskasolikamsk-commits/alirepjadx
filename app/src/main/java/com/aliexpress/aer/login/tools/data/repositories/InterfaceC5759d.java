package com.aliexpress.aer.login.tools.data.repositories;

import com.aliexpress.aer.login.tools.data.models.LoginConfig;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.tools.data.repositories.d */
/* loaded from: classes4.dex */
public interface InterfaceC5759d {

    /* renamed from: com.aliexpress.aer.login.tools.data.repositories.d$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.tools.data.repositories.d$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23632a extends a {

            /* renamed from: a */
            public final String f19784a;

            /* renamed from: com.aliexpress.aer.login.tools.data.repositories.d$a$a$a, reason: collision with other inner class name */
            public static final class C23633a extends AbstractC23632a {

                /* renamed from: b */
                public final String f19785b;

                public C23633a(String str) {
                    super(str, null);
                    this.f19785b = str;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C23633a) && Intrinsics.areEqual(this.f19785b, ((C23633a) obj).f19785b);
                }

                public int hashCode() {
                    String str = this.f19785b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Server(message=" + this.f19785b + ")";
                }

                public /* synthetic */ C23633a(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            /* renamed from: com.aliexpress.aer.login.tools.data.repositories.d$a$a$b */
            public static final class b extends AbstractC23632a {

                /* renamed from: b */
                public final String f19786b;

                public b(String str) {
                    super(str, null);
                    this.f19786b = str;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19786b, ((b) obj).f19786b);
                }

                public int hashCode() {
                    String str = this.f19786b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f19786b + ")";
                }

                public /* synthetic */ b(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            public /* synthetic */ AbstractC23632a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            public AbstractC23632a(String str) {
                super(null);
                this.f19784a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.tools.data.repositories.d$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final LoginConfig f19787a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(LoginConfig loginConfig) {
                super(null);
                Intrinsics.checkNotNullParameter(loginConfig, "loginConfig");
                this.f19787a = loginConfig;
            }

            /* renamed from: a */
            public final LoginConfig m23242a() {
                return this.f19787a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f19787a, ((b) obj).f19787a);
            }

            public int hashCode() {
                return this.f19787a.hashCode();
            }

            public String toString() {
                return "Success(loginConfig=" + this.f19787a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo23223a(Continuation continuation);
}
