package uk;

import com.aliexpress.aer.login.p077ui.tools.data.models.BindingVerifyAttemptData;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: uk.a */
/* loaded from: classes4.dex */
public interface InterfaceC22256a {

    /* renamed from: uk.a$a */
    public static abstract class a {

        /* renamed from: uk.a$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23832a extends a {

            /* renamed from: a */
            public final String f65974a;

            /* renamed from: uk.a$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23833a extends AbstractC23832a {

                /* renamed from: b */
                public final String f65975b;

                /* renamed from: uk.a$a$a$a$a, reason: collision with other inner class name */
                public static final class C23834a extends AbstractC23833a {

                    /* renamed from: c */
                    public final String f65976c;

                    public C23834a(String str) {
                        super(str, null);
                        this.f65976c = str;
                    }

                    @Override // uk.InterfaceC22256a.a.AbstractC23832a.AbstractC23833a
                    /* renamed from: a */
                    public String mo70905a() {
                        return this.f65976c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23834a) && Intrinsics.areEqual(this.f65976c, ((C23834a) obj).f65976c);
                    }

                    public int hashCode() {
                        String str = this.f65976c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "AttemptLimit(message=" + this.f65976c + ")";
                    }
                }

                /* renamed from: uk.a$a$a$a$b */
                public static final class b extends AbstractC23833a {

                    /* renamed from: c */
                    public final String f65977c;

                    public b(String str) {
                        super(str, null);
                        this.f65977c = str;
                    }

                    @Override // uk.InterfaceC22256a.a.AbstractC23832a.AbstractC23833a
                    /* renamed from: a */
                    public String mo70905a() {
                        return this.f65977c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof b) && Intrinsics.areEqual(this.f65977c, ((b) obj).f65977c);
                    }

                    public int hashCode() {
                        String str = this.f65977c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "EmailOccupied(message=" + this.f65977c + ")";
                    }
                }

                /* renamed from: uk.a$a$a$a$c */
                public static final class c extends AbstractC23833a {

                    /* renamed from: c */
                    public final String f65978c;

                    public c(String str) {
                        super(str, null);
                        this.f65978c = str;
                    }

                    @Override // uk.InterfaceC22256a.a.AbstractC23832a.AbstractC23833a
                    /* renamed from: a */
                    public String mo70905a() {
                        return this.f65978c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof c) && Intrinsics.areEqual(this.f65978c, ((c) obj).f65978c);
                    }

                    public int hashCode() {
                        String str = this.f65978c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "IncorrectCode(message=" + this.f65978c + ")";
                    }
                }

                /* renamed from: uk.a$a$a$a$d */
                public static final class d extends AbstractC23833a {

                    /* renamed from: c */
                    public final String f65979c;

                    public d(String str) {
                        super(str, null);
                        this.f65979c = str;
                    }

                    @Override // uk.InterfaceC22256a.a.AbstractC23832a.AbstractC23833a
                    /* renamed from: a */
                    public String mo70905a() {
                        return this.f65979c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof d) && Intrinsics.areEqual(this.f65979c, ((d) obj).f65979c);
                    }

                    public int hashCode() {
                        String str = this.f65979c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "InvalidAccount(message=" + this.f65979c + ")";
                    }
                }

                /* renamed from: uk.a$a$a$a$e */
                public static final class e extends AbstractC23833a {

                    /* renamed from: c */
                    public final String f65980c;

                    public e(String str) {
                        super(str, null);
                        this.f65980c = str;
                    }

                    @Override // uk.InterfaceC22256a.a.AbstractC23832a.AbstractC23833a
                    /* renamed from: a */
                    public String mo70905a() {
                        return this.f65980c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof e) && Intrinsics.areEqual(this.f65980c, ((e) obj).f65980c);
                    }

                    public int hashCode() {
                        String str = this.f65980c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "PhoneOccupied(message=" + this.f65980c + ")";
                    }
                }

                /* renamed from: uk.a$a$a$a$f */
                public static final class f extends AbstractC23833a {

                    /* renamed from: c */
                    public final String f65981c;

                    public f(String str) {
                        super(str, null);
                        this.f65981c = str;
                    }

                    @Override // uk.InterfaceC22256a.a.AbstractC23832a.AbstractC23833a
                    /* renamed from: a */
                    public String mo70905a() {
                        return this.f65981c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof f) && Intrinsics.areEqual(this.f65981c, ((f) obj).f65981c);
                    }

                    public int hashCode() {
                        String str = this.f65981c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "SessionExpired(message=" + this.f65981c + ")";
                    }
                }

                public /* synthetic */ AbstractC23833a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                /* renamed from: a */
                public abstract String mo70905a();

                public AbstractC23833a(String str) {
                    super(str, null);
                    this.f65975b = str;
                }
            }

            /* renamed from: uk.a$a$a$b */
            public static final class b extends AbstractC23832a {

                /* renamed from: b */
                public final String f65982b;

                public b(String str) {
                    super(str, null);
                    this.f65982b = str;
                }

                /* renamed from: a */
                public String m70906a() {
                    return this.f65982b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f65982b, ((b) obj).f65982b);
                }

                public int hashCode() {
                    String str = this.f65982b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Server(message=" + this.f65982b + ")";
                }
            }

            /* renamed from: uk.a$a$a$c */
            public static final class c extends AbstractC23832a {

                /* renamed from: b */
                public final String f65983b;

                public c(String str) {
                    super(str, null);
                    this.f65983b = str;
                }

                /* renamed from: a */
                public String m70907a() {
                    return this.f65983b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.areEqual(this.f65983b, ((c) obj).f65983b);
                }

                public int hashCode() {
                    String str = this.f65983b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f65983b + ")";
                }

                public /* synthetic */ c(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            public /* synthetic */ AbstractC23832a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            public AbstractC23832a(String str) {
                super(null);
                this.f65974a = str;
            }
        }

        /* renamed from: uk.a$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final BindingVerifyAttemptData f65984a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(BindingVerifyAttemptData data) {
                super(null);
                Intrinsics.checkNotNullParameter(data, "data");
                this.f65984a = data;
            }

            /* renamed from: a */
            public final BindingVerifyAttemptData m70908a() {
                return this.f65984a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f65984a, ((b) obj).f65984a);
            }

            public int hashCode() {
                return this.f65984a.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.f65984a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo19408a(String str, String str2, Continuation continuation);
}
