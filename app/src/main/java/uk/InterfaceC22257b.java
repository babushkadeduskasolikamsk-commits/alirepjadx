package uk;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: uk.b */
/* loaded from: classes4.dex */
public interface InterfaceC22257b {

    /* renamed from: uk.b$a */
    public static abstract class a {

        /* renamed from: uk.b$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23835a extends a {

            /* renamed from: uk.b$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23836a extends AbstractC23835a {

                /* renamed from: uk.b$a$a$a$a, reason: collision with other inner class name */
                public static final class C23837a extends AbstractC23836a {

                    /* renamed from: a */
                    public final String f65985a;

                    public C23837a(String str) {
                        super(null);
                        this.f65985a = str;
                    }

                    /* renamed from: a */
                    public final String m70909a() {
                        return this.f65985a;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23837a) && Intrinsics.areEqual(this.f65985a, ((C23837a) obj).f65985a);
                    }

                    public int hashCode() {
                        String str = this.f65985a;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "AttemptLimit(message=" + this.f65985a + ")";
                    }
                }

                /* renamed from: uk.b$a$a$a$b */
                public static final class b extends AbstractC23836a {

                    /* renamed from: a */
                    public final String f65986a;

                    public b(String str) {
                        super(null);
                        this.f65986a = str;
                    }

                    /* renamed from: a */
                    public final String m70910a() {
                        return this.f65986a;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof b) && Intrinsics.areEqual(this.f65986a, ((b) obj).f65986a);
                    }

                    public int hashCode() {
                        String str = this.f65986a;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "IncorrectCode(message=" + this.f65986a + ")";
                    }
                }

                /* renamed from: uk.b$a$a$a$c */
                public static final class c extends AbstractC23836a {

                    /* renamed from: a */
                    public final String f65987a;

                    public c(String str) {
                        super(null);
                        this.f65987a = str;
                    }

                    /* renamed from: a */
                    public final String m70911a() {
                        return this.f65987a;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof c) && Intrinsics.areEqual(this.f65987a, ((c) obj).f65987a);
                    }

                    public int hashCode() {
                        String str = this.f65987a;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "SessionExpired(message=" + this.f65987a + ")";
                    }
                }

                public /* synthetic */ AbstractC23836a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public AbstractC23836a() {
                    super(null);
                }
            }

            /* renamed from: uk.b$a$a$b */
            public static final class b extends AbstractC23835a {

                /* renamed from: a */
                public final String f65988a;

                public b(String str) {
                    super(null);
                    this.f65988a = str;
                }

                /* renamed from: a */
                public final String m70912a() {
                    return this.f65988a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f65988a, ((b) obj).f65988a);
                }

                public int hashCode() {
                    String str = this.f65988a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Server(message=" + this.f65988a + ")";
                }
            }

            /* renamed from: uk.b$a$a$c */
            public static final class c extends AbstractC23835a {

                /* renamed from: a */
                public final String f65989a;

                public c(String str) {
                    super(null);
                    this.f65989a = str;
                }

                /* renamed from: a */
                public final String m70913a() {
                    return this.f65989a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.areEqual(this.f65989a, ((c) obj).f65989a);
                }

                public int hashCode() {
                    String str = this.f65989a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f65989a + ")";
                }

                public /* synthetic */ c(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            public /* synthetic */ AbstractC23835a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public AbstractC23835a() {
                super(null);
            }
        }

        /* renamed from: uk.b$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f65990a = new b();

            public b() {
                super(null);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo19412a(String str, String str2, Continuation continuation);
}
