package com.aliexpress.aer.login.domain;

import com.aliexpress.aer.login.data.models.EntryByPhoneInitData;
import com.aliexpress.aer.login.data.repositories.InterfaceC5680f0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5685i;
import com.aliexpress.aer.login.tools.EntrySource;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannel;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PhoneInitUseCase {

    /* renamed from: a */
    public final InterfaceC5680f0 f19602a;

    /* renamed from: b */
    public final InterfaceC5685i f19603b;

    /* renamed from: c */
    public final ProcessUseCase f19604c;

    /* renamed from: com.aliexpress.aer.login.domain.PhoneInitUseCase$a */
    public static abstract class AbstractC5717a {

        /* renamed from: com.aliexpress.aer.login.domain.PhoneInitUseCase$a$a */
        public static abstract class a extends AbstractC5717a {

            /* renamed from: a */
            public final String f19605a;

            /* renamed from: com.aliexpress.aer.login.domain.PhoneInitUseCase$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23614a extends a {

                /* renamed from: b */
                public final String f19606b;

                /* renamed from: com.aliexpress.aer.login.domain.PhoneInitUseCase$a$a$a$a, reason: collision with other inner class name */
                public static final class C23615a extends AbstractC23614a {

                    /* renamed from: c */
                    public final String f19607c;

                    public C23615a(String str) {
                        super(str, null);
                        this.f19607c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a, com.aliexpress.aer.login.domain.PhoneInitUseCase.AbstractC5717a.a
                    /* renamed from: a */
                    public String mo23083a() {
                        return this.f19607c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23615a) && Intrinsics.areEqual(this.f19607c, ((C23615a) obj).f19607c);
                    }

                    public int hashCode() {
                        String str = this.f19607c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "AttemptLimit(message=" + this.f19607c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.domain.PhoneInitUseCase$a$a$a$b */
                public static final class b extends AbstractC23614a {

                    /* renamed from: c */
                    public final String f19608c;

                    public b(String str) {
                        super(str, null);
                        this.f19608c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a, com.aliexpress.aer.login.domain.PhoneInitUseCase.AbstractC5717a.a
                    /* renamed from: a */
                    public String mo23083a() {
                        return this.f19608c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof b) && Intrinsics.areEqual(this.f19608c, ((b) obj).f19608c);
                    }

                    public int hashCode() {
                        String str = this.f19608c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "IncorrectPhone(message=" + this.f19608c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.domain.PhoneInitUseCase$a$a$a$c */
                public static final class c extends AbstractC23614a {

                    /* renamed from: c */
                    public final String f19609c;

                    public c(String str) {
                        super(str, null);
                        this.f19609c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a, com.aliexpress.aer.login.domain.PhoneInitUseCase.AbstractC5717a.a
                    /* renamed from: a */
                    public String mo23083a() {
                        return this.f19609c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof c) && Intrinsics.areEqual(this.f19609c, ((c) obj).f19609c);
                    }

                    public int hashCode() {
                        String str = this.f19609c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "InvalidAccount(message=" + this.f19609c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.domain.PhoneInitUseCase$a$a$a$d */
                public static final class d extends AbstractC23614a {

                    /* renamed from: c */
                    public final String f19610c;

                    public d(String str) {
                        super(str, null);
                        this.f19610c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a, com.aliexpress.aer.login.domain.PhoneInitUseCase.AbstractC5717a.a
                    /* renamed from: a */
                    public String mo23083a() {
                        return this.f19610c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof d) && Intrinsics.areEqual(this.f19610c, ((d) obj).f19610c);
                    }

                    public int hashCode() {
                        String str = this.f19610c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "NeedNewJvRegistration(message=" + this.f19610c + ")";
                    }

                    public /* synthetic */ d(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                        this((i11 & 1) != 0 ? null : str);
                    }
                }

                /* renamed from: com.aliexpress.aer.login.domain.PhoneInitUseCase$a$a$a$e */
                public static final class e extends AbstractC23614a {

                    /* renamed from: c */
                    public final String f19611c;

                    public e(String str) {
                        super(str, null);
                        this.f19611c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a, com.aliexpress.aer.login.domain.PhoneInitUseCase.AbstractC5717a.a
                    /* renamed from: a */
                    public String mo23083a() {
                        return this.f19611c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof e) && Intrinsics.areEqual(this.f19611c, ((e) obj).f19611c);
                    }

                    public int hashCode() {
                        String str = this.f19611c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "UnsupportedNumber(message=" + this.f19611c + ")";
                    }
                }

                public /* synthetic */ AbstractC23614a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                @Override // com.aliexpress.aer.login.domain.PhoneInitUseCase.AbstractC5717a.a
                /* renamed from: a */
                public abstract String mo23083a();

                public AbstractC23614a(String str) {
                    super(str, null);
                    this.f19606b = str;
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.PhoneInitUseCase$a$a$b */
            public static final class b extends a {

                /* renamed from: b */
                public final String f19612b;

                public b(String str) {
                    super(str, null);
                    this.f19612b = str;
                }

                @Override // com.aliexpress.aer.login.domain.PhoneInitUseCase.AbstractC5717a.a
                /* renamed from: a */
                public String mo23083a() {
                    return this.f19612b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19612b, ((b) obj).f19612b);
                }

                public int hashCode() {
                    String str = this.f19612b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Server(message=" + this.f19612b + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.PhoneInitUseCase$a$a$c */
            public static final class c extends a {

                /* renamed from: b */
                public final String f19613b;

                public c(String str) {
                    super(str, null);
                    this.f19613b = str;
                }

                @Override // com.aliexpress.aer.login.domain.PhoneInitUseCase.AbstractC5717a.a
                /* renamed from: a */
                public String mo23083a() {
                    return this.f19613b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.areEqual(this.f19613b, ((c) obj).f19613b);
                }

                public int hashCode() {
                    String str = this.f19613b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f19613b + ")";
                }
            }

            public /* synthetic */ a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            /* renamed from: a */
            public abstract String mo23083a();

            public a(String str) {
                super(null);
                this.f19605a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.PhoneInitUseCase$a$b */
        public static final class b extends AbstractC5717a {

            /* renamed from: a */
            public final EntryByPhoneInitData f19614a;

            /* renamed from: b */
            public final LoginVerificationChannel f19615b;

            /* renamed from: c */
            public final int f19616c;

            /* renamed from: d */
            public final List f19617d;

            /* renamed from: e */
            public final String f19618e;

            /* renamed from: f */
            public final int f19619f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(EntryByPhoneInitData data, LoginVerificationChannel verificationChannel, int i11, List resendVerificationChannels, String safeTicket, int i12) {
                super(null);
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(verificationChannel, "verificationChannel");
                Intrinsics.checkNotNullParameter(resendVerificationChannels, "resendVerificationChannels");
                Intrinsics.checkNotNullParameter(safeTicket, "safeTicket");
                this.f19614a = data;
                this.f19615b = verificationChannel;
                this.f19616c = i11;
                this.f19617d = resendVerificationChannels;
                this.f19618e = safeTicket;
                this.f19619f = i12;
            }

            /* renamed from: a */
            public final int m23084a() {
                return this.f19619f;
            }

            /* renamed from: b */
            public final EntryByPhoneInitData m23085b() {
                return this.f19614a;
            }

            /* renamed from: c */
            public final int m23086c() {
                return this.f19616c;
            }

            /* renamed from: d */
            public final List m23087d() {
                return this.f19617d;
            }

            /* renamed from: e */
            public final String m23088e() {
                return this.f19618e;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f19614a, bVar.f19614a) && this.f19615b == bVar.f19615b && this.f19616c == bVar.f19616c && Intrinsics.areEqual(this.f19617d, bVar.f19617d) && Intrinsics.areEqual(this.f19618e, bVar.f19618e) && this.f19619f == bVar.f19619f;
            }

            /* renamed from: f */
            public final LoginVerificationChannel m23089f() {
                return this.f19615b;
            }

            public int hashCode() {
                return (((((((((this.f19614a.hashCode() * 31) + this.f19615b.hashCode()) * 31) + this.f19616c) * 31) + this.f19617d.hashCode()) * 31) + this.f19618e.hashCode()) * 31) + this.f19619f;
            }

            public String toString() {
                return "Success(data=" + this.f19614a + ", verificationChannel=" + this.f19615b + ", resendCodeIntervalSec=" + this.f19616c + ", resendVerificationChannels=" + this.f19617d + ", safeTicket=" + this.f19618e + ", codeLength=" + this.f19619f + ")";
            }
        }

        public /* synthetic */ AbstractC5717a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC5717a() {
        }
    }

    public PhoneInitUseCase(InterfaceC5680f0 preCheckRepository, InterfaceC5685i entryByPhoneInitRepository, ProcessUseCase processUseCase) {
        Intrinsics.checkNotNullParameter(preCheckRepository, "preCheckRepository");
        Intrinsics.checkNotNullParameter(entryByPhoneInitRepository, "entryByPhoneInitRepository");
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        this.f19602a = preCheckRepository;
        this.f19603b = entryByPhoneInitRepository;
        this.f19604c = processUseCase;
    }

    /* renamed from: c */
    public static /* synthetic */ Object m23080c(PhoneInitUseCase phoneInitUseCase, ProcessStateRequestBody.ProcessType processType, String str, String str2, EntrySource entrySource, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            processType = ProcessStateRequestBody.ProcessType.LOGIN_BY_PHONE;
        }
        return phoneInitUseCase.m23081b(processType, str, str2, entrySource, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d6  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23081b(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody.ProcessType r21, java.lang.String r22, java.lang.String r23, com.aliexpress.aer.login.tools.EntrySource r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.PhoneInitUseCase.m23081b(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessType, java.lang.String, java.lang.String, com.aliexpress.aer.login.tools.EntrySource, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
    
        if (r3 == r4) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x012b, code lost:
    
        if (r3 == r4) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23082d(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody.ProcessType r18, java.lang.String r19, java.lang.String r20, com.aliexpress.aer.login.tools.EntrySource r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.PhoneInitUseCase.m23082d(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessType, java.lang.String, java.lang.String, com.aliexpress.aer.login.tools.EntrySource, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
