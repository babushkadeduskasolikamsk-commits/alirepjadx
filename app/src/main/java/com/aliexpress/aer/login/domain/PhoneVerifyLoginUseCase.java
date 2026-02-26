package com.aliexpress.aer.login.domain;

import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase;
import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.models.SuggestedAccount;
import com.aliexpress.aer.login.data.repositories.InterfaceC5681g;
import com.aliexpress.aer.login.data.repositories.InterfaceC5689k;
import com.aliexpress.aer.login.data.repositories.InterfaceC5697o;
import com.aliexpress.aer.login.data.repositories.InterfaceC5698o0;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.AccountUiModel;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannelKt;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mk.C19186a;
import mk.C19187b;
import p301ik.InterfaceC15406a;

/* loaded from: classes4.dex */
public final class PhoneVerifyLoginUseCase {

    /* renamed from: a */
    public final InterfaceC5697o f19620a;

    /* renamed from: b */
    public final InterfaceC5689k f19621b;

    /* renamed from: c */
    public final InterfaceC5681g f19622c;

    /* renamed from: d */
    public final InterfaceC5698o0 f19623d;

    /* renamed from: e */
    public final C5786a f19624e;

    /* renamed from: f */
    public final ProcessUseCase f19625f;

    /* renamed from: g */
    public final SetupAuthorizedUserAdultInfoUseCase f19626g;

    /* renamed from: h */
    public final ExecuteOnAuthSuccess f19627h;

    /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a */
    public static abstract class AbstractC5718a {

        /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a */
        public static abstract class a extends AbstractC5718a {

            /* renamed from: a */
            public final String f19628a;

            /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23616a extends a {

                /* renamed from: b */
                public final String f19629b;

                /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$a$a, reason: collision with other inner class name */
                public static final class C23617a extends AbstractC23616a {

                    /* renamed from: c */
                    public final String f19630c;

                    public C23617a(String str) {
                        super(str, null);
                        this.f19630c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a.AbstractC23616a
                    /* renamed from: b */
                    public String mo23106b() {
                        return this.f19630c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23617a) && Intrinsics.areEqual(this.f19630c, ((C23617a) obj).f19630c);
                    }

                    public int hashCode() {
                        String str = this.f19630c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "Garbage(restoreUrl=" + this.f19630c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$a$b */
                public static final class b extends AbstractC23616a {

                    /* renamed from: c */
                    public final String f19631c;

                    public b(String str) {
                        super(str, null);
                        this.f19631c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a.AbstractC23616a
                    /* renamed from: b */
                    public String mo23106b() {
                        return this.f19631c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof b) && Intrinsics.areEqual(this.f19631c, ((b) obj).f19631c);
                    }

                    public int hashCode() {
                        String str = this.f19631c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "Stolen(restoreUrl=" + this.f19631c + ")";
                    }
                }

                public /* synthetic */ AbstractC23616a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                /* renamed from: b */
                public abstract String mo23106b();

                public AbstractC23616a(String str) {
                    super(null, 0 == true ? 1 : 0);
                    this.f19629b = str;
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$b */
            public static abstract class b extends a {

                /* renamed from: b */
                public final String f19632b;

                /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$b$a, reason: collision with other inner class name */
                public static abstract class AbstractC23618a extends b {

                    /* renamed from: c */
                    public final String f19633c;

                    /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$b$a$a, reason: collision with other inner class name */
                    public static final class C23619a extends AbstractC23618a {

                        /* renamed from: d */
                        public final int f19634d;

                        /* renamed from: e */
                        public final String f19635e;

                        public C23619a(int i11, String str) {
                            super(str, null);
                            this.f19634d = i11;
                            this.f19635e = str;
                        }

                        @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a.b, com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a
                        /* renamed from: a */
                        public String mo23105a() {
                            return this.f19635e;
                        }

                        public boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof C23619a)) {
                                return false;
                            }
                            C23619a c23619a = (C23619a) obj;
                            return this.f19634d == c23619a.f19634d && Intrinsics.areEqual(this.f19635e, c23619a.f19635e);
                        }

                        public int hashCode() {
                            int i11 = this.f19634d * 31;
                            String str = this.f19635e;
                            return i11 + (str == null ? 0 : str.hashCode());
                        }

                        public String toString() {
                            return "Auth(code=" + this.f19634d + ", message=" + this.f19635e + ")";
                        }
                    }

                    /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$b$a$b, reason: collision with other inner class name */
                    public static final class C23620b extends AbstractC23618a {

                        /* renamed from: d */
                        public final String f19636d;

                        public C23620b(String str) {
                            super(str, null);
                            this.f19636d = str;
                        }

                        @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a.b, com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a
                        /* renamed from: a */
                        public String mo23105a() {
                            return this.f19636d;
                        }

                        public boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof C23620b) && Intrinsics.areEqual(this.f19636d, ((C23620b) obj).f19636d);
                        }

                        public int hashCode() {
                            String str = this.f19636d;
                            if (str == null) {
                                return 0;
                            }
                            return str.hashCode();
                        }

                        public String toString() {
                            return "FlowStateExpired(message=" + this.f19636d + ")";
                        }
                    }

                    /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$b$a$c */
                    public static final class c extends AbstractC23618a {

                        /* renamed from: d */
                        public final String f19637d;

                        public c(String str) {
                            super(str, null);
                            this.f19637d = str;
                        }

                        @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a.b, com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a
                        /* renamed from: a */
                        public String mo23105a() {
                            return this.f19637d;
                        }

                        public boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof c) && Intrinsics.areEqual(this.f19637d, ((c) obj).f19637d);
                        }

                        public int hashCode() {
                            String str = this.f19637d;
                            if (str == null) {
                                return 0;
                            }
                            return str.hashCode();
                        }

                        public String toString() {
                            return "InvalidAccount(message=" + this.f19637d + ")";
                        }
                    }

                    /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$b$a$d */
                    public static final class d extends AbstractC23618a {

                        /* renamed from: d */
                        public final String f19638d;

                        public d(String str) {
                            super(str, null);
                            this.f19638d = str;
                        }

                        @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a.b, com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a
                        /* renamed from: a */
                        public String mo23105a() {
                            return this.f19638d;
                        }

                        public boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof d) && Intrinsics.areEqual(this.f19638d, ((d) obj).f19638d);
                        }

                        public int hashCode() {
                            String str = this.f19638d;
                            if (str == null) {
                                return 0;
                            }
                            return str.hashCode();
                        }

                        public String toString() {
                            return "NotAerAccount(message=" + this.f19638d + ")";
                        }
                    }

                    /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$b$a$e */
                    public static final class e extends AbstractC23618a {

                        /* renamed from: d */
                        public final String f19639d;

                        public e(String str) {
                            super(str, null);
                            this.f19639d = str;
                        }

                        @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a.b, com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a
                        /* renamed from: a */
                        public String mo23105a() {
                            return this.f19639d;
                        }

                        public boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof e) && Intrinsics.areEqual(this.f19639d, ((e) obj).f19639d);
                        }

                        public int hashCode() {
                            String str = this.f19639d;
                            if (str == null) {
                                return 0;
                            }
                            return str.hashCode();
                        }

                        public String toString() {
                            return "PhoneNotVerified(message=" + this.f19639d + ")";
                        }
                    }

                    public /* synthetic */ AbstractC23618a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                        this(str);
                    }

                    public AbstractC23618a(String str) {
                        super(str, null);
                        this.f19633c = str;
                    }
                }

                /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$b$b, reason: collision with other inner class name */
                public static final class C23621b extends b {

                    /* renamed from: c */
                    public static final C23621b f19640c = new C23621b();

                    public C23621b() {
                        super(null, 0 == true ? 1 : 0);
                    }

                    public boolean equals(Object obj) {
                        return this == obj || (obj instanceof C23621b);
                    }

                    public int hashCode() {
                        return -209392861;
                    }

                    public String toString() {
                        return "EmptyResult";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$b$c */
                public static final class c extends b {

                    /* renamed from: c */
                    public final String f19641c;

                    public c(String str) {
                        super(str, null);
                        this.f19641c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a.b, com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a
                    /* renamed from: a */
                    public String mo23105a() {
                        return this.f19641c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof c) && Intrinsics.areEqual(this.f19641c, ((c) obj).f19641c);
                    }

                    public int hashCode() {
                        String str = this.f19641c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "Server(message=" + this.f19641c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$b$d */
                public static final class d extends b {

                    /* renamed from: c */
                    public final String f19642c;

                    public d(String str) {
                        super(str, null);
                        this.f19642c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a.b, com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a
                    /* renamed from: a */
                    public String mo23105a() {
                        return this.f19642c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof d) && Intrinsics.areEqual(this.f19642c, ((d) obj).f19642c);
                    }

                    public int hashCode() {
                        String str = this.f19642c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "Undefined(message=" + this.f19642c + ")";
                    }

                    public /* synthetic */ d(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                        this((i11 & 1) != 0 ? null : str);
                    }
                }

                public /* synthetic */ b(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a
                /* renamed from: a */
                public String mo23105a() {
                    return this.f19632b;
                }

                public b(String str) {
                    super(str, null);
                    this.f19632b = str;
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$c */
            public static abstract class c extends a {

                /* renamed from: b */
                public final String f19643b;

                /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$c$a, reason: collision with other inner class name */
                public static abstract class AbstractC23622a extends c {

                    /* renamed from: c */
                    public final String f19644c;

                    /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$c$a$a, reason: collision with other inner class name */
                    public static final class C23623a extends AbstractC23622a {

                        /* renamed from: d */
                        public final String f19645d;

                        public C23623a(String str) {
                            super(str, null);
                            this.f19645d = str;
                        }

                        @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a.c.AbstractC23622a, com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a
                        /* renamed from: a */
                        public String mo23105a() {
                            return this.f19645d;
                        }

                        public boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof C23623a) && Intrinsics.areEqual(this.f19645d, ((C23623a) obj).f19645d);
                        }

                        public int hashCode() {
                            String str = this.f19645d;
                            if (str == null) {
                                return 0;
                            }
                            return str.hashCode();
                        }

                        public String toString() {
                            return "FlowStateExpired(message=" + this.f19645d + ")";
                        }
                    }

                    /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$c$a$b */
                    public static final class b extends AbstractC23622a {

                        /* renamed from: d */
                        public final String f19646d;

                        public b(String str) {
                            super(str, null);
                            this.f19646d = str;
                        }

                        @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a.c.AbstractC23622a, com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a
                        /* renamed from: a */
                        public String mo23105a() {
                            return this.f19646d;
                        }

                        public boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof b) && Intrinsics.areEqual(this.f19646d, ((b) obj).f19646d);
                        }

                        public int hashCode() {
                            String str = this.f19646d;
                            if (str == null) {
                                return 0;
                            }
                            return str.hashCode();
                        }

                        public String toString() {
                            return "IncorrectCode(message=" + this.f19646d + ")";
                        }
                    }

                    /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$c$a$c, reason: collision with other inner class name */
                    public static final class C23624c extends AbstractC23622a {

                        /* renamed from: d */
                        public final String f19647d;

                        public C23624c(String str) {
                            super(str, null);
                            this.f19647d = str;
                        }

                        @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a.c.AbstractC23622a, com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a
                        /* renamed from: a */
                        public String mo23105a() {
                            return this.f19647d;
                        }

                        public boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof C23624c) && Intrinsics.areEqual(this.f19647d, ((C23624c) obj).f19647d);
                        }

                        public int hashCode() {
                            String str = this.f19647d;
                            if (str == null) {
                                return 0;
                            }
                            return str.hashCode();
                        }

                        public String toString() {
                            return "InvalidAccount(message=" + this.f19647d + ")";
                        }
                    }

                    /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$c$a$d */
                    public static final class d extends AbstractC23622a {

                        /* renamed from: d */
                        public final String f19648d;

                        public d(String str) {
                            super(str, null);
                            this.f19648d = str;
                        }

                        @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a.c.AbstractC23622a, com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a
                        /* renamed from: a */
                        public String mo23105a() {
                            return this.f19648d;
                        }

                        public boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof d) && Intrinsics.areEqual(this.f19648d, ((d) obj).f19648d);
                        }

                        public int hashCode() {
                            String str = this.f19648d;
                            if (str == null) {
                                return 0;
                            }
                            return str.hashCode();
                        }

                        public String toString() {
                            return "InvalidCode(message=" + this.f19648d + ")";
                        }
                    }

                    /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$c$a$e */
                    public static final class e extends AbstractC23622a {

                        /* renamed from: d */
                        public final String f19649d;

                        public e(String str) {
                            super(str, null);
                            this.f19649d = str;
                        }

                        @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a.c.AbstractC23622a, com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a
                        /* renamed from: a */
                        public String mo23105a() {
                            return this.f19649d;
                        }

                        public boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof e) && Intrinsics.areEqual(this.f19649d, ((e) obj).f19649d);
                        }

                        public int hashCode() {
                            String str = this.f19649d;
                            if (str == null) {
                                return 0;
                            }
                            return str.hashCode();
                        }

                        public String toString() {
                            return "SessionExpired(message=" + this.f19649d + ")";
                        }
                    }

                    public /* synthetic */ AbstractC23622a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                        this(str);
                    }

                    @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a
                    /* renamed from: a */
                    public abstract String mo23105a();

                    public AbstractC23622a(String str) {
                        super(str, null);
                        this.f19644c = str;
                    }
                }

                /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$c$b */
                public static final class b extends c {

                    /* renamed from: c */
                    public final String f19650c;

                    public b(String str) {
                        super(str, null);
                        this.f19650c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a
                    /* renamed from: a */
                    public String mo23105a() {
                        return this.f19650c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof b) && Intrinsics.areEqual(this.f19650c, ((b) obj).f19650c);
                    }

                    public int hashCode() {
                        String str = this.f19650c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "Server(message=" + this.f19650c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a$c$c, reason: collision with other inner class name */
                public static final class C23625c extends c {

                    /* renamed from: c */
                    public final String f19651c;

                    public C23625c(String str) {
                        super(str, null);
                        this.f19651c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a
                    /* renamed from: a */
                    public String mo23105a() {
                        return this.f19651c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23625c) && Intrinsics.areEqual(this.f19651c, ((C23625c) obj).f19651c);
                    }

                    public int hashCode() {
                        String str = this.f19651c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "Undefined(message=" + this.f19651c + ")";
                    }
                }

                public /* synthetic */ c(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                public c(String str) {
                    super(str, null);
                    this.f19643b = str;
                }
            }

            public /* synthetic */ a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            /* renamed from: a */
            public String mo23105a() {
                return this.f19628a;
            }

            public a(String str) {
                super(null);
                this.f19628a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$b */
        public static final class b extends AbstractC5718a {

            /* renamed from: a */
            public final Function1 f19652a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Function1 navigationCommand) {
                super(null);
                Intrinsics.checkNotNullParameter(navigationCommand, "navigationCommand");
                this.f19652a = navigationCommand;
            }

            /* renamed from: a */
            public final Function1 m23107a() {
                return this.f19652a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f19652a, ((b) obj).f19652a);
            }

            public int hashCode() {
                return this.f19652a.hashCode();
            }

            public String toString() {
                return "Navigation(navigationCommand=" + this.f19652a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$c */
        public static abstract class c extends AbstractC5718a {

            /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$c$a */
            public static final class a extends c {

                /* renamed from: a */
                public final SafeAuthLoginInfo f19653a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(SafeAuthLoginInfo loginInfo) {
                    super(null);
                    Intrinsics.checkNotNullParameter(loginInfo, "loginInfo");
                    this.f19653a = loginInfo;
                }

                /* renamed from: a */
                public final SafeAuthLoginInfo m23108a() {
                    return this.f19653a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof a) && Intrinsics.areEqual(this.f19653a, ((a) obj).f19653a);
                }

                public int hashCode() {
                    return this.f19653a.hashCode();
                }

                public String toString() {
                    return "Login(loginInfo=" + this.f19653a + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$c$b */
            public static final class b extends c {

                /* renamed from: a */
                public final SuggestedAccount f19654a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(SuggestedAccount suggestedAccount) {
                    super(null);
                    Intrinsics.checkNotNullParameter(suggestedAccount, "suggestedAccount");
                    this.f19654a = suggestedAccount;
                }

                /* renamed from: a */
                public final SuggestedAccount m23109a() {
                    return this.f19654a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19654a, ((b) obj).f19654a);
                }

                public int hashCode() {
                    return this.f19654a.hashCode();
                }

                public String toString() {
                    return "SuggestedAccountFound(suggestedAccount=" + this.f19654a + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$c$c, reason: collision with other inner class name */
            public static final class C23626c extends c {

                /* renamed from: a */
                public static final C23626c f19655a = new C23626c();

                public C23626c() {
                    super(null);
                }

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof C23626c);
                }

                public int hashCode() {
                    return -1299591482;
                }

                public String toString() {
                    return "SuggestedAccountNotFound";
                }
            }

            public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public c() {
                super(null);
            }
        }

        public /* synthetic */ AbstractC5718a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC5718a() {
        }
    }

    public PhoneVerifyLoginUseCase(InterfaceC5697o entryByPhoneVerifyRepository, InterfaceC5689k entryByPhoneLoginRepository, InterfaceC5681g entryByPhoneGetSuggestedAccountRepository, InterfaceC5698o0 userAuthInfoRepository, C5786a saveLocalUserDataUseCase, ProcessUseCase processUseCase, SetupAuthorizedUserAdultInfoUseCase setupAuthorizedUserAdultInfoUseCase, ExecuteOnAuthSuccess executeOnAuthSuccess) {
        Intrinsics.checkNotNullParameter(entryByPhoneVerifyRepository, "entryByPhoneVerifyRepository");
        Intrinsics.checkNotNullParameter(entryByPhoneLoginRepository, "entryByPhoneLoginRepository");
        Intrinsics.checkNotNullParameter(entryByPhoneGetSuggestedAccountRepository, "entryByPhoneGetSuggestedAccountRepository");
        Intrinsics.checkNotNullParameter(userAuthInfoRepository, "userAuthInfoRepository");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        Intrinsics.checkNotNullParameter(setupAuthorizedUserAdultInfoUseCase, "setupAuthorizedUserAdultInfoUseCase");
        Intrinsics.checkNotNullParameter(executeOnAuthSuccess, "executeOnAuthSuccess");
        this.f19620a = entryByPhoneVerifyRepository;
        this.f19621b = entryByPhoneLoginRepository;
        this.f19622c = entryByPhoneGetSuggestedAccountRepository;
        this.f19623d = userAuthInfoRepository;
        this.f19624e = saveLocalUserDataUseCase;
        this.f19625f = processUseCase;
        this.f19626g = setupAuthorizedUserAdultInfoUseCase;
        this.f19627h = executeOnAuthSuccess;
    }

    /* renamed from: i */
    public static final Unit m23097i(ConfirmCodeParams confirmCodeParams, ProcessUseCase.AbstractC5719a abstractC5719a, InterfaceC15406a navigator) {
        String strM61502a;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Credential.Phone phone = confirmCodeParams.getPhone();
        List<C19186a> listM23135a = ((ProcessUseCase.AbstractC5719a.a) abstractC5719a).m23135a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM23135a, 10));
        for (C19186a c19186a : listM23135a) {
            String strValueOf = String.valueOf(c19186a.m61494a());
            String strM61497d = c19186a.m61497d();
            String strM61498e = c19186a.m61498e();
            String strM61495b = c19186a.m61495b();
            C19187b c19187bM61499f = c19186a.m61499f();
            if (c19187bM61499f == null || (strM61502a = c19187bM61499f.m61502a()) == null) {
                strM61502a = "";
            }
            C19187b c19187bM61499f2 = c19186a.m61499f();
            if (c19187bM61499f2 == null || (listEmptyList = c19187bM61499f2.m61503b()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            arrayList.add(new AccountUiModel(strValueOf, strM61497d, strM61498e, strM61495b, null, null, "", new AccountUiModel.LastOrderUiModel(strM61502a, listEmptyList)));
        }
        InterfaceC15406a.a.m53502b(navigator, phone, null, null, null, null, arrayList, 30, null);
        return Unit.INSTANCE;
    }

    /* renamed from: j */
    public static final Unit m23098j(ConfirmCodeParams confirmCodeParams, InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo53490h(new RegistrationParams(confirmCodeParams.getPhone(), confirmCodeParams.getSafeTicket(), LoginVerificationChannelKt.toVerificationChannel(confirmCodeParams.getChannel())));
        return Unit.INSTANCE;
    }

    /* renamed from: k */
    public static final Unit m23099k(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23100h(java.lang.String r9, com.aliexpress.aer.login.data.models.ConfirmCodeParams r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.m23100h(java.lang.String, com.aliexpress.aer.login.data.models.ConfirmCodeParams, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: l */
    public final Object m23101l(String str, ConfirmCodeParams confirmCodeParams, Continuation continuation) {
        return m23100h(str, confirmCodeParams, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23102m(com.aliexpress.aer.login.data.models.ConfirmCodeParams r6, kotlin.coroutines.Continuation r7) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.m23102m(com.aliexpress.aer.login.data.models.ConfirmCodeParams, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23103n(java.lang.String r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$executeSuggestedAccountGet$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$executeSuggestedAccountGet$1 r0 = (com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$executeSuggestedAccountGet$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$executeSuggestedAccountGet$1 r0 = new com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$executeSuggestedAccountGet$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3f
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.login.data.repositories.g r6 = r4.f19622c
            r0.label = r3
            java.lang.Object r6 = r6.mo22829a(r5, r0)
            if (r6 != r1) goto L3f
            return r1
        L3f:
            com.aliexpress.aer.login.data.repositories.g$a r6 = (com.aliexpress.aer.login.data.repositories.InterfaceC5681g.a) r6
            boolean r5 = r6 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5681g.a.b.C23580a
            if (r5 == 0) goto L51
            com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$c$b r5 = new com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$c$b
            com.aliexpress.aer.login.data.repositories.g$a$b$a r6 = (com.aliexpress.aer.login.data.repositories.InterfaceC5681g.a.b.C23580a) r6
            com.aliexpress.aer.login.data.models.SuggestedAccount r6 = r6.m22923a()
            r5.<init>(r6)
            return r5
        L51:
            boolean r5 = r6 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5681g.a.b.C23581b
            if (r5 == 0) goto L58
            com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$c$c r5 = com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.c.C23626c.f19655a
            return r5
        L58:
            boolean r5 = r6 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5681g.a.AbstractC23577a
            if (r5 == 0) goto L5f
            com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$c$c r5 = com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.c.C23626c.f19655a
            return r5
        L5f:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.m23103n(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23104o(com.aliexpress.aer.login.data.repositories.InterfaceC5689k.a.c r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.m23104o(com.aliexpress.aer.login.data.repositories.k$a$c, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
