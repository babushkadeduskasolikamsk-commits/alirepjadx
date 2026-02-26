package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.data.models.SignInType;
import com.aliexpress.aer.login.data.models.TokenDataResult;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.k */
/* loaded from: classes4.dex */
public interface InterfaceC5689k {

    /* renamed from: com.aliexpress.aer.login.data.repositories.k$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.data.repositories.k$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23587a extends a {

            /* renamed from: a */
            public final String f19438a;

            /* renamed from: com.aliexpress.aer.login.data.repositories.k$a$a$a, reason: collision with other inner class name */
            public static final class C23588a extends AbstractC23587a {

                /* renamed from: b */
                public final String f19439b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C23588a(String restoreLink) {
                    super(restoreLink, null);
                    Intrinsics.checkNotNullParameter(restoreLink, "restoreLink");
                    this.f19439b = restoreLink;
                }

                /* renamed from: a */
                public String m22945a() {
                    return this.f19439b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C23588a) && Intrinsics.areEqual(this.f19439b, ((C23588a) obj).f19439b);
                }

                public int hashCode() {
                    return this.f19439b.hashCode();
                }

                public String toString() {
                    return "RubbishAccount(restoreLink=" + this.f19439b + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.k$a$a$b */
            public static final class b extends AbstractC23587a {

                /* renamed from: b */
                public final String f19440b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(String restoreLink) {
                    super(restoreLink, null);
                    Intrinsics.checkNotNullParameter(restoreLink, "restoreLink");
                    this.f19440b = restoreLink;
                }

                /* renamed from: a */
                public String m22946a() {
                    return this.f19440b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19440b, ((b) obj).f19440b);
                }

                public int hashCode() {
                    return this.f19440b.hashCode();
                }

                public String toString() {
                    return "StolenAccount(restoreLink=" + this.f19440b + ")";
                }
            }

            public /* synthetic */ AbstractC23587a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            public AbstractC23587a(String str) {
                super(null);
                this.f19438a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.k$a$b */
        public static abstract class b extends a {

            /* renamed from: a */
            public final String f19441a;

            /* renamed from: com.aliexpress.aer.login.data.repositories.k$a$b$a, reason: collision with other inner class name */
            public static abstract class AbstractC23589a extends b {

                /* renamed from: b */
                public final String f19442b;

                /* renamed from: com.aliexpress.aer.login.data.repositories.k$a$b$a$a, reason: collision with other inner class name */
                public static final class C23590a extends AbstractC23589a {

                    /* renamed from: c */
                    public final String f19443c;

                    public C23590a(String str) {
                        super(str, null);
                        this.f19443c = str;
                    }

                    /* renamed from: a */
                    public String m22947a() {
                        return this.f19443c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23590a) && Intrinsics.areEqual(this.f19443c, ((C23590a) obj).f19443c);
                    }

                    public int hashCode() {
                        String str = this.f19443c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "FlowStateExpired(message=" + this.f19443c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.k$a$b$a$b, reason: collision with other inner class name */
                public static final class C23591b extends AbstractC23589a {

                    /* renamed from: c */
                    public final String f19444c;

                    public C23591b(String str) {
                        super(str, null);
                        this.f19444c = str;
                    }

                    /* renamed from: a */
                    public String m22948a() {
                        return this.f19444c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23591b) && Intrinsics.areEqual(this.f19444c, ((C23591b) obj).f19444c);
                    }

                    public int hashCode() {
                        String str = this.f19444c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "InvalidAccount(message=" + this.f19444c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.k$a$b$a$c */
                public static final class c extends AbstractC23589a {

                    /* renamed from: c */
                    public final String f19445c;

                    public c(String str) {
                        super(str, null);
                        this.f19445c = str;
                    }

                    /* renamed from: a */
                    public String m22949a() {
                        return this.f19445c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof c) && Intrinsics.areEqual(this.f19445c, ((c) obj).f19445c);
                    }

                    public int hashCode() {
                        String str = this.f19445c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "NotAerAccount(message=" + this.f19445c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.k$a$b$a$d */
                public static final class d extends AbstractC23589a {

                    /* renamed from: c */
                    public final String f19446c;

                    public d(String str) {
                        super(str, null);
                        this.f19446c = str;
                    }

                    /* renamed from: a */
                    public String m22950a() {
                        return this.f19446c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof d) && Intrinsics.areEqual(this.f19446c, ((d) obj).f19446c);
                    }

                    public int hashCode() {
                        String str = this.f19446c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "PhoneNotVerified(message=" + this.f19446c + ")";
                    }
                }

                public /* synthetic */ AbstractC23589a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                public AbstractC23589a(String str) {
                    super(str, null);
                    this.f19442b = str;
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.k$a$b$b, reason: collision with other inner class name */
            public static final class C23592b extends b {

                /* renamed from: b */
                public final String f19447b;

                public C23592b(String str) {
                    super(str, null);
                    this.f19447b = str;
                }

                /* renamed from: a */
                public String m22951a() {
                    return this.f19447b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C23592b) && Intrinsics.areEqual(this.f19447b, ((C23592b) obj).f19447b);
                }

                public int hashCode() {
                    String str = this.f19447b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Server(message=" + this.f19447b + ")";
                }

                public /* synthetic */ C23592b(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.k$a$b$c */
            public static final class c extends b {

                /* renamed from: b */
                public final String f19448b;

                public c(String str) {
                    super(str, null);
                    this.f19448b = str;
                }

                /* renamed from: a */
                public String m22952a() {
                    return this.f19448b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.areEqual(this.f19448b, ((c) obj).f19448b);
                }

                public int hashCode() {
                    String str = this.f19448b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f19448b + ")";
                }

                public /* synthetic */ c(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            public /* synthetic */ b(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            public b(String str) {
                super(null);
                this.f19441a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.k$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public final TokenDataResult.Result f19449a;

            /* renamed from: b */
            public final SignInType f19450b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(TokenDataResult.Result tokenDataResult, SignInType signInType) {
                super(null);
                Intrinsics.checkNotNullParameter(tokenDataResult, "tokenDataResult");
                Intrinsics.checkNotNullParameter(signInType, "signInType");
                this.f19449a = tokenDataResult;
                this.f19450b = signInType;
            }

            /* renamed from: a */
            public final TokenDataResult.Result m22953a() {
                return this.f19449a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return Intrinsics.areEqual(this.f19449a, cVar.f19449a) && this.f19450b == cVar.f19450b;
            }

            public int hashCode() {
                return (this.f19449a.hashCode() * 31) + this.f19450b.hashCode();
            }

            public String toString() {
                return "Success(tokenDataResult=" + this.f19449a + ", signInType=" + this.f19450b + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo22834a(String str, Continuation continuation);
}
