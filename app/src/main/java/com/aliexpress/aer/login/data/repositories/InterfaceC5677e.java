package com.aliexpress.aer.login.data.repositories;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.e */
/* loaded from: classes4.dex */
public interface InterfaceC5677e {

    /* renamed from: com.aliexpress.aer.login.data.repositories.e$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.data.repositories.e$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23573a extends a {

            /* renamed from: a */
            public final String f19393a;

            /* renamed from: com.aliexpress.aer.login.data.repositories.e$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23574a extends AbstractC23573a {

                /* renamed from: b */
                public final String f19394b;

                /* renamed from: com.aliexpress.aer.login.data.repositories.e$a$a$a$a, reason: collision with other inner class name */
                public static final class C23575a extends AbstractC23574a {

                    /* renamed from: c */
                    public final String f19395c;

                    public C23575a(String str) {
                        super(str, null);
                        this.f19395c = str;
                    }

                    /* renamed from: a */
                    public String m22909a() {
                        return this.f19395c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23575a) && Intrinsics.areEqual(this.f19395c, ((C23575a) obj).f19395c);
                    }

                    public int hashCode() {
                        String str = this.f19395c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "AccountNotFound(message=" + this.f19395c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.e$a$a$a$b */
                public static final class b extends AbstractC23574a {

                    /* renamed from: c */
                    public final String f19396c;

                    public b(String str) {
                        super(str, null);
                        this.f19396c = str;
                    }

                    /* renamed from: a */
                    public String m22910a() {
                        return this.f19396c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof b) && Intrinsics.areEqual(this.f19396c, ((b) obj).f19396c);
                    }

                    public int hashCode() {
                        String str = this.f19396c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "FlowStateExpired(message=" + this.f19396c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.e$a$a$a$c */
                public static final class c extends AbstractC23574a {

                    /* renamed from: c */
                    public final String f19397c;

                    public c(String str) {
                        super(str, null);
                        this.f19397c = str;
                    }

                    /* renamed from: a */
                    public String m22911a() {
                        return this.f19397c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof c) && Intrinsics.areEqual(this.f19397c, ((c) obj).f19397c);
                    }

                    public int hashCode() {
                        String str = this.f19397c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "PhoneNotVerified(message=" + this.f19397c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.e$a$a$a$d */
                public static final class d extends AbstractC23574a {

                    /* renamed from: c */
                    public final String f19398c;

                    public d(String str) {
                        super(str, null);
                        this.f19398c = str;
                    }

                    /* renamed from: a */
                    public String m22912a() {
                        return this.f19398c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof d) && Intrinsics.areEqual(this.f19398c, ((d) obj).f19398c);
                    }

                    public int hashCode() {
                        String str = this.f19398c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "PhoneOccupied(message=" + this.f19398c + ")";
                    }
                }

                public /* synthetic */ AbstractC23574a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                public AbstractC23574a(String str) {
                    super(str, null);
                    this.f19394b = str;
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.e$a$a$b */
            public static final class b extends AbstractC23573a {

                /* renamed from: b */
                public final String f19399b;

                public b(String str) {
                    super(str, null);
                    this.f19399b = str;
                }

                /* renamed from: a */
                public String m22913a() {
                    return this.f19399b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19399b, ((b) obj).f19399b);
                }

                public int hashCode() {
                    String str = this.f19399b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Server(message=" + this.f19399b + ")";
                }

                public /* synthetic */ b(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.e$a$a$c */
            public static final class c extends AbstractC23573a {

                /* renamed from: b */
                public final String f19400b;

                public c(String str) {
                    super(str, null);
                    this.f19400b = str;
                }

                /* renamed from: a */
                public String m22914a() {
                    return this.f19400b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.areEqual(this.f19400b, ((c) obj).f19400b);
                }

                public int hashCode() {
                    String str = this.f19400b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f19400b + ")";
                }

                public /* synthetic */ c(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            public /* synthetic */ AbstractC23573a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            public AbstractC23573a(String str) {
                super(null);
                this.f19393a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.e$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public static final b f19401a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 1545617684;
            }

            public String toString() {
                return "Success";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo22827a(String str, Continuation continuation);
}
