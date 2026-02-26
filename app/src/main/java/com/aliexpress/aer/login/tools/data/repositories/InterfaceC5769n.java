package com.aliexpress.aer.login.tools.data.repositories;

import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.tools.data.repositories.n */
/* loaded from: classes4.dex */
public interface InterfaceC5769n {

    /* renamed from: com.aliexpress.aer.login.tools.data.repositories.n$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.aer.login.tools.data.repositories.n$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC23640a extends a {

            /* renamed from: a */
            public final String f19811a;

            /* renamed from: com.aliexpress.aer.login.tools.data.repositories.n$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23641a extends AbstractC23640a {

                /* renamed from: com.aliexpress.aer.login.tools.data.repositories.n$a$a$a$a, reason: collision with other inner class name */
                public static final class C23642a extends AbstractC23641a {

                    /* renamed from: b */
                    public final String f19812b;

                    public C23642a(String str) {
                        super(str, null);
                        this.f19812b = str;
                    }

                    @Override // com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n.a.AbstractC23640a
                    /* renamed from: a */
                    public String mo23261a() {
                        return this.f19812b;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23642a) && Intrinsics.areEqual(this.f19812b, ((C23642a) obj).f19812b);
                    }

                    public int hashCode() {
                        String str = this.f19812b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "AttemptLimit(message=" + this.f19812b + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.tools.data.repositories.n$a$a$a$b */
                public static final class b extends AbstractC23641a {

                    /* renamed from: b */
                    public final String f19813b;

                    public b(String str) {
                        super(str, null);
                        this.f19813b = str;
                    }

                    @Override // com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n.a.AbstractC23640a
                    /* renamed from: a */
                    public String mo23261a() {
                        return this.f19813b;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof b) && Intrinsics.areEqual(this.f19813b, ((b) obj).f19813b);
                    }

                    public int hashCode() {
                        String str = this.f19813b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "CodeAlreadyVerified(message=" + this.f19813b + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.tools.data.repositories.n$a$a$a$c */
                public static final class c extends AbstractC23641a {

                    /* renamed from: b */
                    public final String f19814b;

                    public c(String str) {
                        super(str, null);
                        this.f19814b = str;
                    }

                    @Override // com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n.a.AbstractC23640a
                    /* renamed from: a */
                    public String mo23261a() {
                        return this.f19814b;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof c) && Intrinsics.areEqual(this.f19814b, ((c) obj).f19814b);
                    }

                    public int hashCode() {
                        String str = this.f19814b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "NotFound(message=" + this.f19814b + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.tools.data.repositories.n$a$a$a$d */
                public static final class d extends AbstractC23641a {

                    /* renamed from: b */
                    public final String f19815b;

                    public d(String str) {
                        super(str, null);
                        this.f19815b = str;
                    }

                    @Override // com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n.a.AbstractC23640a
                    /* renamed from: a */
                    public String mo23261a() {
                        return this.f19815b;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof d) && Intrinsics.areEqual(this.f19815b, ((d) obj).f19815b);
                    }

                    public int hashCode() {
                        String str = this.f19815b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "ResendTooEarly(message=" + this.f19815b + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.tools.data.repositories.n$a$a$a$e */
                public static final class e extends AbstractC23641a {

                    /* renamed from: b */
                    public final String f19816b;

                    public e(String str) {
                        super(str, null);
                        this.f19816b = str;
                    }

                    @Override // com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n.a.AbstractC23640a
                    /* renamed from: a */
                    public String mo23261a() {
                        return this.f19816b;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof e) && Intrinsics.areEqual(this.f19816b, ((e) obj).f19816b);
                    }

                    public int hashCode() {
                        String str = this.f19816b;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "TooManyResend(message=" + this.f19816b + ")";
                    }
                }

                public /* synthetic */ AbstractC23641a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                public AbstractC23641a(String str) {
                    super(str, null);
                }
            }

            /* renamed from: com.aliexpress.aer.login.tools.data.repositories.n$a$a$b */
            public static final class b extends AbstractC23640a {

                /* renamed from: b */
                public final String f19817b;

                public b(String str) {
                    super(str, null);
                    this.f19817b = str;
                }

                @Override // com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n.a.AbstractC23640a
                /* renamed from: a */
                public String mo23261a() {
                    return this.f19817b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19817b, ((b) obj).f19817b);
                }

                public int hashCode() {
                    String str = this.f19817b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Server(message=" + this.f19817b + ")";
                }

                public /* synthetic */ b(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            /* renamed from: com.aliexpress.aer.login.tools.data.repositories.n$a$a$c */
            public static final class c extends AbstractC23640a {

                /* renamed from: b */
                public final String f19818b;

                public c(String str) {
                    super(str, null);
                    this.f19818b = str;
                }

                @Override // com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n.a.AbstractC23640a
                /* renamed from: a */
                public String mo23261a() {
                    return this.f19818b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.areEqual(this.f19818b, ((c) obj).f19818b);
                }

                public int hashCode() {
                    String str = this.f19818b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f19818b + ")";
                }

                public /* synthetic */ c(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            public /* synthetic */ AbstractC23640a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            /* renamed from: a */
            public abstract String mo23261a();

            public AbstractC23640a(String str) {
                super(null);
                this.f19811a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.tools.data.repositories.n$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final VerificationResendCodeData f19819a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(VerificationResendCodeData data) {
                super(null);
                Intrinsics.checkNotNullParameter(data, "data");
                this.f19819a = data;
            }

            /* renamed from: a */
            public final VerificationResendCodeData m23262a() {
                return this.f19819a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f19819a, ((b) obj).f19819a);
            }

            public int hashCode() {
                return this.f19819a.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.f19819a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo23234a(String str, VerificationChannel verificationChannel, Continuation continuation);
}
