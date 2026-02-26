package com.aliexpress.aer.login.tools.data.repositories;

import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.tools.data.repositories.l */
/* loaded from: classes4.dex */
public interface InterfaceC5767l {

    /* renamed from: com.aliexpress.aer.login.tools.data.repositories.l$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.tools.data.repositories.l$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23637a extends a {

            /* renamed from: a */
            public final String f19801a;

            /* renamed from: com.aliexpress.aer.login.tools.data.repositories.l$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23638a extends AbstractC23637a {

                /* renamed from: com.aliexpress.aer.login.tools.data.repositories.l$a$a$a$a, reason: collision with other inner class name */
                public static final class C23639a extends AbstractC23638a {

                    /* renamed from: b */
                    public final String f19802b;

                    public C23639a(String str) {
                        super(str, null);
                        this.f19802b = str;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23639a) && Intrinsics.areEqual(this.f19802b, ((C23639a) obj).f19802b);
                    }

                    public int hashCode() {
                        String str = this.f19802b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "AttemptLimit(message=" + this.f19802b + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.tools.data.repositories.l$a$a$a$b */
                public static final class b extends AbstractC23638a {

                    /* renamed from: b */
                    public final String f19803b;

                    public b(String str) {
                        super(str, null);
                        this.f19803b = str;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof b) && Intrinsics.areEqual(this.f19803b, ((b) obj).f19803b);
                    }

                    public int hashCode() {
                        String str = this.f19803b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "CodeAlreadyVerified(message=" + this.f19803b + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.tools.data.repositories.l$a$a$a$c */
                public static final class c extends AbstractC23638a {

                    /* renamed from: b */
                    public final String f19804b;

                    public c(String str) {
                        super(str, null);
                        this.f19804b = str;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof c) && Intrinsics.areEqual(this.f19804b, ((c) obj).f19804b);
                    }

                    public int hashCode() {
                        String str = this.f19804b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "NotFound(message=" + this.f19804b + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.tools.data.repositories.l$a$a$a$d */
                public static final class d extends AbstractC23638a {

                    /* renamed from: b */
                    public final String f19805b;

                    public d(String str) {
                        super(str, null);
                        this.f19805b = str;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof d) && Intrinsics.areEqual(this.f19805b, ((d) obj).f19805b);
                    }

                    public int hashCode() {
                        String str = this.f19805b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "ResendTooEarly(message=" + this.f19805b + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.tools.data.repositories.l$a$a$a$e */
                public static final class e extends AbstractC23638a {

                    /* renamed from: b */
                    public final String f19806b;

                    public e(String str) {
                        super(str, null);
                        this.f19806b = str;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof e) && Intrinsics.areEqual(this.f19806b, ((e) obj).f19806b);
                    }

                    public int hashCode() {
                        String str = this.f19806b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "TooManyResend(message=" + this.f19806b + ")";
                    }
                }

                public /* synthetic */ AbstractC23638a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                public AbstractC23638a(String str) {
                    super(str, null);
                }
            }

            /* renamed from: com.aliexpress.aer.login.tools.data.repositories.l$a$a$b */
            public static final class b extends AbstractC23637a {

                /* renamed from: b */
                public final String f19807b;

                public b(String str) {
                    super(str, null);
                    this.f19807b = str;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19807b, ((b) obj).f19807b);
                }

                public int hashCode() {
                    String str = this.f19807b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Server(message=" + this.f19807b + ")";
                }

                public /* synthetic */ b(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            /* renamed from: com.aliexpress.aer.login.tools.data.repositories.l$a$a$c */
            public static final class c extends AbstractC23637a {

                /* renamed from: b */
                public final String f19808b;

                public c(String str) {
                    super(str, null);
                    this.f19808b = str;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.areEqual(this.f19808b, ((c) obj).f19808b);
                }

                public int hashCode() {
                    String str = this.f19808b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f19808b + ")";
                }

                public /* synthetic */ c(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            public /* synthetic */ AbstractC23637a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            public AbstractC23637a(String str) {
                super(null);
                this.f19801a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.tools.data.repositories.l$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final VerificationResendCodeData f19809a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(VerificationResendCodeData data) {
                super(null);
                Intrinsics.checkNotNullParameter(data, "data");
                this.f19809a = data;
            }

            /* renamed from: a */
            public final VerificationResendCodeData m23257a() {
                return this.f19809a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f19809a, ((b) obj).f19809a);
            }

            public int hashCode() {
                return this.f19809a.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.f19809a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo23231a(Continuation continuation);

    /* renamed from: b */
    Object mo23232b(String str, Continuation continuation);
}
