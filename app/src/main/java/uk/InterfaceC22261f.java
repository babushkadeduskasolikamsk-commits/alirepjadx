package uk;

import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: uk.f */
/* loaded from: classes4.dex */
public interface InterfaceC22261f {

    /* renamed from: uk.f$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ Object m70916a(InterfaceC22261f interfaceC22261f, String str, String str2, String str3, VerificationChannel verificationChannel, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
            }
            if ((i11 & 4) != 0) {
                str3 = null;
            }
            if ((i11 & 8) != 0) {
                verificationChannel = null;
            }
            return interfaceC22261f.mo19465a(str, str2, str3, verificationChannel, continuation);
        }
    }

    /* renamed from: uk.f$b */
    public static abstract class b {

        /* renamed from: uk.f$b$a */
        public static abstract class a extends b {

            /* renamed from: uk.f$b$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23843a extends a {

                /* renamed from: a */
                public final String f65997a;

                /* renamed from: uk.f$b$a$a$a, reason: collision with other inner class name */
                public static final class C23844a extends AbstractC23843a {

                    /* renamed from: b */
                    public final String f65998b;

                    public C23844a(String str) {
                        super(str, null);
                        this.f65998b = str;
                    }

                    @Override // uk.InterfaceC22261f.b.a.AbstractC23843a
                    /* renamed from: a */
                    public String mo70917a() {
                        return this.f65998b;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23844a) && Intrinsics.areEqual(this.f65998b, ((C23844a) obj).f65998b);
                    }

                    public int hashCode() {
                        String str = this.f65998b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "AccountNotFound(message=" + this.f65998b + ")";
                    }
                }

                /* renamed from: uk.f$b$a$a$b, reason: collision with other inner class name */
                public static final class C23845b extends AbstractC23843a {

                    /* renamed from: b */
                    public final String f65999b;

                    public C23845b(String str) {
                        super(str, null);
                        this.f65999b = str;
                    }

                    @Override // uk.InterfaceC22261f.b.a.AbstractC23843a
                    /* renamed from: a */
                    public String mo70917a() {
                        return this.f65999b;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23845b) && Intrinsics.areEqual(this.f65999b, ((C23845b) obj).f65999b);
                    }

                    public int hashCode() {
                        String str = this.f65999b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "AttemptLimit(message=" + this.f65999b + ")";
                    }
                }

                /* renamed from: uk.f$b$a$a$c */
                public static final class c extends AbstractC23843a {

                    /* renamed from: b */
                    public final String f66000b;

                    public c(String str) {
                        super(str, null);
                        this.f66000b = str;
                    }

                    @Override // uk.InterfaceC22261f.b.a.AbstractC23843a
                    /* renamed from: a */
                    public String mo70917a() {
                        return this.f66000b;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof c) && Intrinsics.areEqual(this.f66000b, ((c) obj).f66000b);
                    }

                    public int hashCode() {
                        String str = this.f66000b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "FlowStateExpired(message=" + this.f66000b + ")";
                    }
                }

                /* renamed from: uk.f$b$a$a$d */
                public static final class d extends AbstractC23843a {

                    /* renamed from: b */
                    public final String f66001b;

                    public d(String str) {
                        super(str, null);
                        this.f66001b = str;
                    }

                    @Override // uk.InterfaceC22261f.b.a.AbstractC23843a
                    /* renamed from: a */
                    public String mo70917a() {
                        return this.f66001b;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof d) && Intrinsics.areEqual(this.f66001b, ((d) obj).f66001b);
                    }

                    public int hashCode() {
                        String str = this.f66001b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "IncorrectCode(message=" + this.f66001b + ")";
                    }
                }

                /* renamed from: uk.f$b$a$a$e */
                public static final class e extends AbstractC23843a {

                    /* renamed from: b */
                    public final String f66002b;

                    public e(String str) {
                        super(str, null);
                        this.f66002b = str;
                    }

                    @Override // uk.InterfaceC22261f.b.a.AbstractC23843a
                    /* renamed from: a */
                    public String mo70917a() {
                        return this.f66002b;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof e) && Intrinsics.areEqual(this.f66002b, ((e) obj).f66002b);
                    }

                    public int hashCode() {
                        String str = this.f66002b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "InvalidAccount(message=" + this.f66002b + ")";
                    }
                }

                /* renamed from: uk.f$b$a$a$f */
                public static final class f extends AbstractC23843a {

                    /* renamed from: b */
                    public final String f66003b;

                    public f(String str) {
                        super(str, null);
                        this.f66003b = str;
                    }

                    @Override // uk.InterfaceC22261f.b.a.AbstractC23843a
                    /* renamed from: a */
                    public String mo70917a() {
                        return this.f66003b;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof f) && Intrinsics.areEqual(this.f66003b, ((f) obj).f66003b);
                    }

                    public int hashCode() {
                        String str = this.f66003b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "InvalidCode(message=" + this.f66003b + ")";
                    }
                }

                /* renamed from: uk.f$b$a$a$g */
                public static final class g extends AbstractC23843a {

                    /* renamed from: b */
                    public final String f66004b;

                    public g(String str) {
                        super(str, null);
                        this.f66004b = str;
                    }

                    @Override // uk.InterfaceC22261f.b.a.AbstractC23843a
                    /* renamed from: a */
                    public String mo70917a() {
                        return this.f66004b;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof g) && Intrinsics.areEqual(this.f66004b, ((g) obj).f66004b);
                    }

                    public int hashCode() {
                        String str = this.f66004b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "NotAerAccount(message=" + this.f66004b + ")";
                    }
                }

                /* renamed from: uk.f$b$a$a$h */
                public static final class h extends AbstractC23843a {

                    /* renamed from: b */
                    public final String f66005b;

                    public h(String str) {
                        super(str, null);
                        this.f66005b = str;
                    }

                    @Override // uk.InterfaceC22261f.b.a.AbstractC23843a
                    /* renamed from: a */
                    public String mo70917a() {
                        return this.f66005b;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof h) && Intrinsics.areEqual(this.f66005b, ((h) obj).f66005b);
                    }

                    public int hashCode() {
                        String str = this.f66005b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "NotFound(message=" + this.f66005b + ")";
                    }
                }

                /* renamed from: uk.f$b$a$a$i */
                public static final class i extends AbstractC23843a {

                    /* renamed from: b */
                    public final String f66006b;

                    public i(String str) {
                        super(str, null);
                        this.f66006b = str;
                    }

                    @Override // uk.InterfaceC22261f.b.a.AbstractC23843a
                    /* renamed from: a */
                    public String mo70917a() {
                        return this.f66006b;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof i) && Intrinsics.areEqual(this.f66006b, ((i) obj).f66006b);
                    }

                    public int hashCode() {
                        String str = this.f66006b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "SessionExpired(message=" + this.f66006b + ")";
                    }
                }

                public /* synthetic */ AbstractC23843a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                /* renamed from: a */
                public abstract String mo70917a();

                public AbstractC23843a(String str) {
                    super(null);
                    this.f65997a = str;
                }
            }

            /* renamed from: uk.f$b$a$b, reason: collision with other inner class name */
            public static final class C23846b extends a {

                /* renamed from: a */
                public final String f66007a;

                public C23846b(String str) {
                    super(null);
                    this.f66007a = str;
                }

                /* renamed from: a */
                public final String m70918a() {
                    return this.f66007a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C23846b) && Intrinsics.areEqual(this.f66007a, ((C23846b) obj).f66007a);
                }

                public int hashCode() {
                    String str = this.f66007a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Server(message=" + this.f66007a + ")";
                }

                public /* synthetic */ C23846b(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            /* renamed from: uk.f$b$a$c */
            public static final class c extends a {

                /* renamed from: a */
                public final String f66008a;

                public c(String str) {
                    super(null);
                    this.f66008a = str;
                }

                /* renamed from: a */
                public final String m70919a() {
                    return this.f66008a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.areEqual(this.f66008a, ((c) obj).f66008a);
                }

                public int hashCode() {
                    String str = this.f66008a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f66008a + ")";
                }

                public /* synthetic */ c(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
                super(null);
            }
        }

        /* renamed from: uk.f$b$b, reason: collision with other inner class name */
        public static final class C23847b extends b {

            /* renamed from: a */
            public static final C23847b f66009a = new C23847b();

            public C23847b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23847b);
            }

            public int hashCode() {
                return 562895253;
            }

            public String toString() {
                return "Success";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* renamed from: a */
    Object mo19465a(String str, String str2, String str3, VerificationChannel verificationChannel, Continuation continuation);
}
