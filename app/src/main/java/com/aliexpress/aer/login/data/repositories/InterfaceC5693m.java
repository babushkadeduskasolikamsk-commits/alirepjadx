package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.data.models.TokenDataResult;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.m */
/* loaded from: classes4.dex */
public interface InterfaceC5693m {

    /* renamed from: com.aliexpress.aer.login.data.repositories.m$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.data.repositories.m$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23593a extends a {

            /* renamed from: a */
            public final String f19454a;

            /* renamed from: com.aliexpress.aer.login.data.repositories.m$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23594a extends AbstractC23593a {

                /* renamed from: b */
                public final String f19455b;

                /* renamed from: com.aliexpress.aer.login.data.repositories.m$a$a$a$a, reason: collision with other inner class name */
                public static final class C23595a extends AbstractC23594a {

                    /* renamed from: c */
                    public final String f19456c;

                    public C23595a(String str) {
                        super(str, null);
                        this.f19456c = str;
                    }

                    /* renamed from: a */
                    public String m22960a() {
                        return this.f19456c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23595a) && Intrinsics.areEqual(this.f19456c, ((C23595a) obj).f19456c);
                    }

                    public int hashCode() {
                        String str = this.f19456c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "AccountNotFound(message=" + this.f19456c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.m$a$a$a$b */
                public static final class b extends AbstractC23594a {

                    /* renamed from: c */
                    public final String f19457c;

                    public b(String str) {
                        super(str, null);
                        this.f19457c = str;
                    }

                    /* renamed from: a */
                    public String m22961a() {
                        return this.f19457c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof b) && Intrinsics.areEqual(this.f19457c, ((b) obj).f19457c);
                    }

                    public int hashCode() {
                        String str = this.f19457c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "FlowStateExpired(message=" + this.f19457c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.m$a$a$a$c */
                public static final class c extends AbstractC23594a {

                    /* renamed from: c */
                    public final String f19458c;

                    public c(String str) {
                        super(str, null);
                        this.f19458c = str;
                    }

                    /* renamed from: a */
                    public String m22962a() {
                        return this.f19458c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof c) && Intrinsics.areEqual(this.f19458c, ((c) obj).f19458c);
                    }

                    public int hashCode() {
                        String str = this.f19458c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "InvalidAccount(message=" + this.f19458c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.m$a$a$a$d */
                public static final class d extends AbstractC23594a {

                    /* renamed from: c */
                    public final String f19459c;

                    public d(String str) {
                        super(str, null);
                        this.f19459c = str;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof d) && Intrinsics.areEqual(this.f19459c, ((d) obj).f19459c);
                    }

                    public int hashCode() {
                        String str = this.f19459c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "NotAerAccount(message=" + this.f19459c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.m$a$a$a$e */
                public static final class e extends AbstractC23594a {

                    /* renamed from: c */
                    public final String f19460c;

                    public e(String str) {
                        super(str, null);
                        this.f19460c = str;
                    }

                    /* renamed from: a */
                    public String m22963a() {
                        return this.f19460c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof e) && Intrinsics.areEqual(this.f19460c, ((e) obj).f19460c);
                    }

                    public int hashCode() {
                        String str = this.f19460c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "PhoneNotVerified(message=" + this.f19460c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.m$a$a$a$f */
                public static final class f extends AbstractC23594a {

                    /* renamed from: c */
                    public final String f19461c;

                    public f(String str) {
                        super(str, null);
                        this.f19461c = str;
                    }

                    /* renamed from: a */
                    public String m22964a() {
                        return this.f19461c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof f) && Intrinsics.areEqual(this.f19461c, ((f) obj).f19461c);
                    }

                    public int hashCode() {
                        String str = this.f19461c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "PhoneOccupied(message=" + this.f19461c + ")";
                    }
                }

                public /* synthetic */ AbstractC23594a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                public AbstractC23594a(String str) {
                    super(str, null);
                    this.f19455b = str;
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.m$a$a$b */
            public static final class b extends AbstractC23593a {

                /* renamed from: b */
                public final String f19462b;

                public b(String str) {
                    super(str, null);
                    this.f19462b = str;
                }

                /* renamed from: a */
                public String m22965a() {
                    return this.f19462b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19462b, ((b) obj).f19462b);
                }

                public int hashCode() {
                    String str = this.f19462b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Server(message=" + this.f19462b + ")";
                }

                public /* synthetic */ b(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.m$a$a$c */
            public static final class c extends AbstractC23593a {

                /* renamed from: b */
                public final String f19463b;

                public c(String str) {
                    super(str, null);
                    this.f19463b = str;
                }

                /* renamed from: a */
                public String m22966a() {
                    return this.f19463b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.areEqual(this.f19463b, ((c) obj).f19463b);
                }

                public int hashCode() {
                    String str = this.f19463b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f19463b + ")";
                }

                public /* synthetic */ c(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            public /* synthetic */ AbstractC23593a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            public AbstractC23593a(String str) {
                super(null);
                this.f19454a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.m$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final TokenDataResult.Result f19464a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(TokenDataResult.Result tokenDataResult) {
                super(null);
                Intrinsics.checkNotNullParameter(tokenDataResult, "tokenDataResult");
                this.f19464a = tokenDataResult;
            }

            /* renamed from: a */
            public final TokenDataResult.Result m22967a() {
                return this.f19464a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f19464a, ((b) obj).f19464a);
            }

            public int hashCode() {
                return this.f19464a.hashCode();
            }

            public String toString() {
                return "Success(tokenDataResult=" + this.f19464a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo22836a(String str, Continuation continuation);
}
