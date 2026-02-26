package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.data.models.SuggestedAccount;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.g */
/* loaded from: classes4.dex */
public interface InterfaceC5681g {

    /* renamed from: com.aliexpress.aer.login.data.repositories.g$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.data.repositories.g$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23577a extends a {

            /* renamed from: a */
            public final String f19410a;

            /* renamed from: com.aliexpress.aer.login.data.repositories.g$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23578a extends AbstractC23577a {

                /* renamed from: b */
                public final String f19411b;

                /* renamed from: com.aliexpress.aer.login.data.repositories.g$a$a$a$a, reason: collision with other inner class name */
                public static final class C23579a extends AbstractC23578a {

                    /* renamed from: c */
                    public final String f19412c;

                    public C23579a(String str) {
                        super(str, null);
                        this.f19412c = str;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23579a) && Intrinsics.areEqual(this.f19412c, ((C23579a) obj).f19412c);
                    }

                    public int hashCode() {
                        String str = this.f19412c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "FlowStateExpired(message=" + this.f19412c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.g$a$a$a$b */
                public static final class b extends AbstractC23578a {

                    /* renamed from: c */
                    public final String f19413c;

                    public b(String str) {
                        super(str, null);
                        this.f19413c = str;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof b) && Intrinsics.areEqual(this.f19413c, ((b) obj).f19413c);
                    }

                    public int hashCode() {
                        String str = this.f19413c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "InvalidAccount(message=" + this.f19413c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.data.repositories.g$a$a$a$c */
                public static final class c extends AbstractC23578a {

                    /* renamed from: c */
                    public final String f19414c;

                    public c(String str) {
                        super(str, null);
                        this.f19414c = str;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof c) && Intrinsics.areEqual(this.f19414c, ((c) obj).f19414c);
                    }

                    public int hashCode() {
                        String str = this.f19414c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "PhoneNotVerified(message=" + this.f19414c + ")";
                    }
                }

                public /* synthetic */ AbstractC23578a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                public AbstractC23578a(String str) {
                    super(str, null);
                    this.f19411b = str;
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.g$a$a$b */
            public static final class b extends AbstractC23577a {

                /* renamed from: b */
                public final String f19415b;

                public b(String str) {
                    super(str, null);
                    this.f19415b = str;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19415b, ((b) obj).f19415b);
                }

                public int hashCode() {
                    String str = this.f19415b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Server(message=" + this.f19415b + ")";
                }

                public /* synthetic */ b(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.g$a$a$c */
            public static final class c extends AbstractC23577a {

                /* renamed from: b */
                public final String f19416b;

                public c(String str) {
                    super(str, null);
                    this.f19416b = str;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.areEqual(this.f19416b, ((c) obj).f19416b);
                }

                public int hashCode() {
                    String str = this.f19416b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f19416b + ")";
                }

                public /* synthetic */ c(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            public /* synthetic */ AbstractC23577a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            public AbstractC23577a(String str) {
                super(null);
                this.f19410a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.data.repositories.g$a$b */
        public static abstract class b extends a {

            /* renamed from: com.aliexpress.aer.login.data.repositories.g$a$b$a, reason: collision with other inner class name */
            public static final class C23580a extends b {

                /* renamed from: a */
                public final SuggestedAccount f19417a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C23580a(SuggestedAccount suggestedAccount) {
                    super(null);
                    Intrinsics.checkNotNullParameter(suggestedAccount, "suggestedAccount");
                    this.f19417a = suggestedAccount;
                }

                /* renamed from: a */
                public final SuggestedAccount m22923a() {
                    return this.f19417a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C23580a) && Intrinsics.areEqual(this.f19417a, ((C23580a) obj).f19417a);
                }

                public int hashCode() {
                    return this.f19417a.hashCode();
                }

                public String toString() {
                    return "SuggestedAccountFound(suggestedAccount=" + this.f19417a + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.login.data.repositories.g$a$b$b, reason: collision with other inner class name */
            public static final class C23581b extends b {

                /* renamed from: a */
                public static final C23581b f19418a = new C23581b();

                public C23581b() {
                    super(null);
                }

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof C23581b);
                }

                public int hashCode() {
                    return -449786922;
                }

                public String toString() {
                    return "SuggestedAccountNotFound";
                }
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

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
    Object mo22829a(String str, Continuation continuation);
}
