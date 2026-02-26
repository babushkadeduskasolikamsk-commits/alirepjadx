package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.a */
/* loaded from: classes4.dex */
public interface InterfaceC5669a {

    /* renamed from: com.aliexpress.aer.login.data.repositories.a$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.data.repositories.a$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23567a extends a {

            /* renamed from: a */
            public final String f19355a;

            /* renamed from: com.aliexpress.aer.login.data.repositories.a$a$a$a, reason: collision with other inner class name */
            public static final class C23568a extends AbstractC23567a {

                /* renamed from: b */
                public final String f19356b;

                public C23568a(String str) {
                    super(null, 1, 0 == true ? 1 : 0);
                    this.f19356b = str;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C23568a) && Intrinsics.areEqual(this.f19356b, ((C23568a) obj).f19356b);
                }

                public int hashCode() {
                    String str = this.f19356b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "NotAerAccount(message=" + this.f19356b + ")";
                }

                public /* synthetic */ C23568a(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.a$a$a$b */
            public static final class b extends AbstractC23567a {

                /* renamed from: b */
                public final String f19357b;

                public b(String str) {
                    super(null, 1, 0 == true ? 1 : 0);
                    this.f19357b = str;
                }

                /* renamed from: a */
                public String m22878a() {
                    return this.f19357b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19357b, ((b) obj).f19357b);
                }

                public int hashCode() {
                    String str = this.f19357b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "UndefinedError(message=" + this.f19357b + ")";
                }

                public /* synthetic */ b(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.a$a$a$c */
            public static final class c extends AbstractC23567a {

                /* renamed from: b */
                public final String f19358b;

                public c(String str) {
                    super(null, 1, 0 == true ? 1 : 0);
                    this.f19358b = str;
                }

                /* renamed from: a */
                public String m22879a() {
                    return this.f19358b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.areEqual(this.f19358b, ((c) obj).f19358b);
                }

                public int hashCode() {
                    String str = this.f19358b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "WrongEmailFormatError(message=" + this.f19358b + ")";
                }
            }

            public /* synthetic */ AbstractC23567a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            public AbstractC23567a(String str) {
                super(null);
                this.f19355a = str;
            }

            public /* synthetic */ AbstractC23567a(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : str, null);
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.a$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final VerificationResendCodeData f19359a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(VerificationResendCodeData data) {
                super(null);
                Intrinsics.checkNotNullParameter(data, "data");
                this.f19359a = data;
            }

            /* renamed from: a */
            public final VerificationResendCodeData m22880a() {
                return this.f19359a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f19359a, ((b) obj).f19359a);
            }

            public int hashCode() {
                return this.f19359a.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.f19359a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo22824a(String str, Continuation continuation);
}
