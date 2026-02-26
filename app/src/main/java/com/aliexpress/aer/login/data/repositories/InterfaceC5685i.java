package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.data.models.EntryByPhoneInitData;
import com.aliexpress.aer.login.tools.EntrySource;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.i */
/* loaded from: classes4.dex */
public interface InterfaceC5685i {

    /* renamed from: com.aliexpress.aer.login.data.repositories.i$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.data.repositories.i$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23584a extends a {

            /* renamed from: a */
            public final String f19426a;

            /* renamed from: com.aliexpress.aer.login.data.repositories.i$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23585a extends AbstractC23584a {

                /* renamed from: b */
                public final String f19427b;

                /* renamed from: com.aliexpress.aer.login.data.repositories.i$a$a$a$a, reason: collision with other inner class name */
                public static final class C23586a extends AbstractC23585a {

                    /* renamed from: c */
                    public final String f19428c;

                    public C23586a(String str) {
                        super(str, null);
                        this.f19428c = str;
                    }

                    /* renamed from: a */
                    public String m22931a() {
                        return this.f19428c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23586a) && Intrinsics.areEqual(this.f19428c, ((C23586a) obj).f19428c);
                    }

                    public int hashCode() {
                        String str = this.f19428c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "AttemptLimit(message=" + this.f19428c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.i$a$a$a$b */
                public static final class b extends AbstractC23585a {

                    /* renamed from: c */
                    public final String f19429c;

                    public b(String str) {
                        super(str, null);
                        this.f19429c = str;
                    }

                    /* renamed from: a */
                    public String m22932a() {
                        return this.f19429c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof b) && Intrinsics.areEqual(this.f19429c, ((b) obj).f19429c);
                    }

                    public int hashCode() {
                        String str = this.f19429c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "IncorrectPhone(message=" + this.f19429c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.i$a$a$a$c */
                public static final class c extends AbstractC23585a {

                    /* renamed from: c */
                    public final String f19430c;

                    public c(String str) {
                        super(str, null);
                        this.f19430c = str;
                    }

                    /* renamed from: a */
                    public String m22933a() {
                        return this.f19430c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof c) && Intrinsics.areEqual(this.f19430c, ((c) obj).f19430c);
                    }

                    public int hashCode() {
                        String str = this.f19430c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "InvalidAccount(message=" + this.f19430c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.i$a$a$a$d */
                public static final class d extends AbstractC23585a {

                    /* renamed from: c */
                    public final String f19431c;

                    public d(String str) {
                        super(str, null);
                        this.f19431c = str;
                    }

                    /* renamed from: a */
                    public String m22934a() {
                        return this.f19431c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof d) && Intrinsics.areEqual(this.f19431c, ((d) obj).f19431c);
                    }

                    public int hashCode() {
                        String str = this.f19431c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "UnsupportedNumber(message=" + this.f19431c + ")";
                    }
                }

                public /* synthetic */ AbstractC23585a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                public AbstractC23585a(String str) {
                    super(str, null);
                    this.f19427b = str;
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.i$a$a$b */
            public static final class b extends AbstractC23584a {

                /* renamed from: b */
                public final String f19432b;

                public b(String str) {
                    super(str, null);
                    this.f19432b = str;
                }

                /* renamed from: a */
                public String m22935a() {
                    return this.f19432b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19432b, ((b) obj).f19432b);
                }

                public int hashCode() {
                    String str = this.f19432b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Server(message=" + this.f19432b + ")";
                }

                public /* synthetic */ b(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.i$a$a$c */
            public static final class c extends AbstractC23584a {

                /* renamed from: b */
                public final String f19433b;

                public c(String str) {
                    super(str, null);
                    this.f19433b = str;
                }

                /* renamed from: a */
                public String m22936a() {
                    return this.f19433b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.areEqual(this.f19433b, ((c) obj).f19433b);
                }

                public int hashCode() {
                    String str = this.f19433b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f19433b + ")";
                }

                public /* synthetic */ c(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            public /* synthetic */ AbstractC23584a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            public AbstractC23584a(String str) {
                super(null);
                this.f19426a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.i$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final EntryByPhoneInitData f19434a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(EntryByPhoneInitData data) {
                super(null);
                Intrinsics.checkNotNullParameter(data, "data");
                this.f19434a = data;
            }

            /* renamed from: a */
            public final EntryByPhoneInitData m22937a() {
                return this.f19434a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f19434a, ((b) obj).f19434a);
            }

            public int hashCode() {
                return this.f19434a.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.f19434a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo22831a(String str, EntrySource entrySource, Continuation continuation);
}
