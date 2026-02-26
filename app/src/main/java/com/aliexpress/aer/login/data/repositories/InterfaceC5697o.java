package com.aliexpress.aer.login.data.repositories;

import androidx.paging.AbstractC2394o;
import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.o */
/* loaded from: classes4.dex */
public interface InterfaceC5697o {

    /* renamed from: com.aliexpress.aer.login.data.repositories.o$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.data.repositories.o$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23597a extends a {

            /* renamed from: a */
            public final String f19471a;

            /* renamed from: com.aliexpress.aer.login.data.repositories.o$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23598a extends AbstractC23597a {

                /* renamed from: b */
                public final String f19472b;

                /* renamed from: com.aliexpress.aer.login.data.repositories.o$a$a$a$a, reason: collision with other inner class name */
                public static final class C23599a extends AbstractC23598a {

                    /* renamed from: c */
                    public final String f19473c;

                    public C23599a(String str) {
                        super(str, null);
                        this.f19473c = str;
                    }

                    /* renamed from: a */
                    public String m22975a() {
                        return this.f19473c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23599a) && Intrinsics.areEqual(this.f19473c, ((C23599a) obj).f19473c);
                    }

                    public int hashCode() {
                        String str = this.f19473c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "FlowStateExpired(message=" + this.f19473c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.o$a$a$a$b */
                public static final class b extends AbstractC23598a {

                    /* renamed from: c */
                    public final String f19474c;

                    public b(String str) {
                        super(str, null);
                        this.f19474c = str;
                    }

                    /* renamed from: a */
                    public String m22976a() {
                        return this.f19474c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof b) && Intrinsics.areEqual(this.f19474c, ((b) obj).f19474c);
                    }

                    public int hashCode() {
                        String str = this.f19474c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "IncorrectCode(message=" + this.f19474c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.o$a$a$a$c */
                public static final class c extends AbstractC23598a {

                    /* renamed from: c */
                    public final String f19475c;

                    public c(String str) {
                        super(str, null);
                        this.f19475c = str;
                    }

                    /* renamed from: a */
                    public String m22977a() {
                        return this.f19475c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof c) && Intrinsics.areEqual(this.f19475c, ((c) obj).f19475c);
                    }

                    public int hashCode() {
                        String str = this.f19475c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "InvalidAccount(message=" + this.f19475c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.o$a$a$a$d */
                public static final class d extends AbstractC23598a {

                    /* renamed from: c */
                    public final String f19476c;

                    public d(String str) {
                        super(str, null);
                        this.f19476c = str;
                    }

                    /* renamed from: a */
                    public String m22978a() {
                        return this.f19476c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof d) && Intrinsics.areEqual(this.f19476c, ((d) obj).f19476c);
                    }

                    public int hashCode() {
                        String str = this.f19476c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "InvalidCode(message=" + this.f19476c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.o$a$a$a$e */
                public static final class e extends AbstractC23598a {

                    /* renamed from: c */
                    public final String f19477c;

                    public e(String str) {
                        super(str, null);
                        this.f19477c = str;
                    }

                    /* renamed from: a */
                    public String m22979a() {
                        return this.f19477c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof e) && Intrinsics.areEqual(this.f19477c, ((e) obj).f19477c);
                    }

                    public int hashCode() {
                        String str = this.f19477c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "SessionExpired(message=" + this.f19477c + ")";
                    }
                }

                public /* synthetic */ AbstractC23598a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                public AbstractC23598a(String str) {
                    super(str, null);
                    this.f19472b = str;
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.o$a$a$b */
            public static final class b extends AbstractC23597a {

                /* renamed from: b */
                public final String f19478b;

                public b(String str) {
                    super(str, null);
                    this.f19478b = str;
                }

                /* renamed from: a */
                public String m22980a() {
                    return this.f19478b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19478b, ((b) obj).f19478b);
                }

                public int hashCode() {
                    String str = this.f19478b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Server(message=" + this.f19478b + ")";
                }

                public /* synthetic */ b(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.o$a$a$c */
            public static final class c extends AbstractC23597a {

                /* renamed from: b */
                public final String f19479b;

                public c(String str) {
                    super(str, null);
                    this.f19479b = str;
                }

                /* renamed from: a */
                public String m22981a() {
                    return this.f19479b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.areEqual(this.f19479b, ((c) obj).f19479b);
                }

                public int hashCode() {
                    String str = this.f19479b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f19479b + ")";
                }

                public /* synthetic */ c(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            public /* synthetic */ AbstractC23597a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            public AbstractC23597a(String str) {
                super(null);
                this.f19471a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.o$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f19480a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 144744746;
            }

            public String toString() {
                return "NextAction";
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.o$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public final boolean f19481a;

            public c(boolean z11) {
                super(null);
                this.f19481a = z11;
            }

            /* renamed from: a */
            public final boolean m22982a() {
                return this.f19481a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && this.f19481a == ((c) obj).f19481a;
            }

            public int hashCode() {
                return AbstractC2394o.m11299a(this.f19481a);
            }

            public String toString() {
                return "Success(accountExists=" + this.f19481a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo22838a(String str, ConfirmCodeParams confirmCodeParams, Continuation continuation);
}
