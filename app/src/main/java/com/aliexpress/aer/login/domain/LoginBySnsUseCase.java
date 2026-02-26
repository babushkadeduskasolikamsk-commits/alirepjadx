package com.aliexpress.aer.login.domain;

import com.aliexpress.aer.login.data.models.SnsVerifyResponse;
import com.aliexpress.aer.login.data.models.TokenDataResult;
import com.aliexpress.aer.login.data.repositories.InterfaceC5670a0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5676d0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5694m0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5710y;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.aer.login.tools.data.models.ProcessStateResponse;
import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5767l;
import com.aliexpress.aer.login.tools.dto.Credential;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p190ek.AbstractC14267a;
import p301ik.InterfaceC15406a;

/* loaded from: classes4.dex */
public final class LoginBySnsUseCase {

    /* renamed from: a */
    public final InterfaceC5710y f19572a;

    /* renamed from: b */
    public final InterfaceC5762g f19573b;

    /* renamed from: c */
    public final InterfaceC5670a0 f19574c;

    /* renamed from: d */
    public final InterfaceC5767l f19575d;

    /* renamed from: e */
    public final InterfaceC5676d0 f19576e;

    /* renamed from: f */
    public final InterfaceC5694m0 f19577f;

    /* renamed from: g */
    public final ProcessUseCase f19578g;

    /* renamed from: com.aliexpress.aer.login.domain.LoginBySnsUseCase$a */
    public static abstract class AbstractC5715a {

        /* renamed from: com.aliexpress.aer.login.domain.LoginBySnsUseCase$a$a */
        public static abstract class a extends AbstractC5715a {

            /* renamed from: com.aliexpress.aer.login.domain.LoginBySnsUseCase$a$a$a, reason: collision with other inner class name */
            public static final class C23612a extends a {

                /* renamed from: a */
                public final String f19579a;

                public C23612a(String str) {
                    super(null);
                    this.f19579a = str;
                }

                @Override // com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a.a
                /* renamed from: a */
                public String mo23065a() {
                    return this.f19579a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C23612a) && Intrinsics.areEqual(this.f19579a, ((C23612a) obj).f19579a);
                }

                public int hashCode() {
                    String str = this.f19579a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "RubbishAccount(restoredLink=" + this.f19579a + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.LoginBySnsUseCase$a$a$b */
            public static final class b extends a {

                /* renamed from: a */
                public final String f19580a;

                public b(String str) {
                    super(null);
                    this.f19580a = str;
                }

                @Override // com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a.a
                /* renamed from: a */
                public String mo23065a() {
                    return this.f19580a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19580a, ((b) obj).f19580a);
                }

                public int hashCode() {
                    String str = this.f19580a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "StolenAccount(restoredLink=" + this.f19580a + ")";
                }
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public abstract String mo23065a();

            public a() {
                super(null);
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.LoginBySnsUseCase$a$b */
        public static abstract class b extends AbstractC5715a {

            /* renamed from: com.aliexpress.aer.login.domain.LoginBySnsUseCase$a$b$a */
            public static final class a extends b {

                /* renamed from: a */
                public final int f19581a;

                /* renamed from: b */
                public final String f19582b;

                public a(int i11, String str) {
                    super(null);
                    this.f19581a = i11;
                    this.f19582b = str;
                }

                @Override // com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a.b
                /* renamed from: a */
                public String mo23066a() {
                    return this.f19582b;
                }

                /* renamed from: b */
                public int m23067b() {
                    return this.f19581a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof a)) {
                        return false;
                    }
                    a aVar = (a) obj;
                    return this.f19581a == aVar.f19581a && Intrinsics.areEqual(this.f19582b, aVar.f19582b);
                }

                public int hashCode() {
                    int i11 = this.f19581a * 31;
                    String str = this.f19582b;
                    return i11 + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "InvalidSnsToken(code=" + this.f19581a + ", message=" + this.f19582b + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.LoginBySnsUseCase$a$b$b, reason: collision with other inner class name */
            public static final class C23613b extends b {

                /* renamed from: a */
                public final int f19583a;

                /* renamed from: b */
                public final String f19584b;

                public C23613b(int i11, String str) {
                    super(null);
                    this.f19583a = i11;
                    this.f19584b = str;
                }

                @Override // com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a.b
                /* renamed from: a */
                public String mo23066a() {
                    return this.f19584b;
                }

                /* renamed from: b */
                public int m23068b() {
                    return this.f19583a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C23613b)) {
                        return false;
                    }
                    C23613b c23613b = (C23613b) obj;
                    return this.f19583a == c23613b.f19583a && Intrinsics.areEqual(this.f19584b, c23613b.f19584b);
                }

                public int hashCode() {
                    int i11 = this.f19583a * 31;
                    String str = this.f19584b;
                    return i11 + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "InvalidSnsUserId(code=" + this.f19583a + ", message=" + this.f19584b + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.LoginBySnsUseCase$a$b$c */
            public static final class c extends b {

                /* renamed from: a */
                public final int f19585a;

                /* renamed from: b */
                public final String f19586b;

                public c(int i11, String str) {
                    super(null);
                    this.f19585a = i11;
                    this.f19586b = str;
                }

                @Override // com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a.b
                /* renamed from: a */
                public String mo23066a() {
                    return this.f19586b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof c)) {
                        return false;
                    }
                    c cVar = (c) obj;
                    return this.f19585a == cVar.f19585a && Intrinsics.areEqual(this.f19586b, cVar.f19586b);
                }

                public int hashCode() {
                    int i11 = this.f19585a * 31;
                    String str = this.f19586b;
                    return i11 + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "NotAerAccount(code=" + this.f19585a + ", message=" + this.f19586b + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.LoginBySnsUseCase$a$b$d */
            public static final class d extends b {

                /* renamed from: a */
                public final int f19587a;

                /* renamed from: b */
                public final String f19588b;

                /* renamed from: c */
                public final String f19589c;

                /* renamed from: d */
                public final List f19590d;

                public /* synthetic */ d(int i11, String str, String str2, List list, int i12, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i12 & 1) != 0 ? 0 : i11, (i12 & 2) != 0 ? null : str, (i12 & 4) != 0 ? null : str2, list);
                }

                @Override // com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a.b
                /* renamed from: a */
                public String mo23066a() {
                    return this.f19588b;
                }

                /* renamed from: b */
                public final List m23069b() {
                    return this.f19590d;
                }

                /* renamed from: c */
                public final String m23070c() {
                    return this.f19589c;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof d)) {
                        return false;
                    }
                    d dVar = (d) obj;
                    return this.f19587a == dVar.f19587a && Intrinsics.areEqual(this.f19588b, dVar.f19588b) && Intrinsics.areEqual(this.f19589c, dVar.f19589c) && Intrinsics.areEqual(this.f19590d, dVar.f19590d);
                }

                public int hashCode() {
                    int i11 = this.f19587a * 31;
                    String str = this.f19588b;
                    int iHashCode = (i11 + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.f19589c;
                    return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f19590d.hashCode();
                }

                public String toString() {
                    return "SnsBindRequired(code=" + this.f19587a + ", message=" + this.f19588b + ", flowSessionId=" + this.f19589c + ", accounts=" + this.f19590d + ")";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(int i11, String str, String str2, List accounts) {
                    super(null);
                    Intrinsics.checkNotNullParameter(accounts, "accounts");
                    this.f19587a = i11;
                    this.f19588b = str;
                    this.f19589c = str2;
                    this.f19590d = accounts;
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.LoginBySnsUseCase$a$b$e */
            public static final class e extends b {

                /* renamed from: a */
                public final int f19591a;

                /* renamed from: b */
                public final String f19592b;

                public e(int i11, String str) {
                    super(null);
                    this.f19591a = i11;
                    this.f19592b = str;
                }

                @Override // com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a.b
                /* renamed from: a */
                public String mo23066a() {
                    return this.f19592b;
                }

                /* renamed from: b */
                public int m23071b() {
                    return this.f19591a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof e)) {
                        return false;
                    }
                    e eVar = (e) obj;
                    return this.f19591a == eVar.f19591a && Intrinsics.areEqual(this.f19592b, eVar.f19592b);
                }

                public int hashCode() {
                    int i11 = this.f19591a * 31;
                    String str = this.f19592b;
                    return i11 + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "UndefinedError(code=" + this.f19591a + ", message=" + this.f19592b + ")";
                }
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public abstract String mo23066a();

            public b() {
                super(null);
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.LoginBySnsUseCase$a$c */
        public static final class c extends AbstractC5715a {

            /* renamed from: a */
            public final LoginMethod.Social f19593a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(LoginMethod.Social method) {
                super(null);
                Intrinsics.checkNotNullParameter(method, "method");
                this.f19593a = method;
            }

            /* renamed from: a */
            public final LoginMethod.Social m23072a() {
                return this.f19593a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.areEqual(this.f19593a, ((c) obj).f19593a);
            }

            public int hashCode() {
                return this.f19593a.hashCode();
            }

            public String toString() {
                return "LoginBySocial(method=" + this.f19593a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.LoginBySnsUseCase$a$d */
        public static final class d extends AbstractC5715a {

            /* renamed from: a */
            public final Function1 f19594a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Function1 navigationCommand) {
                super(null);
                Intrinsics.checkNotNullParameter(navigationCommand, "navigationCommand");
                this.f19594a = navigationCommand;
            }

            /* renamed from: a */
            public final Function1 m23073a() {
                return this.f19594a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.areEqual(this.f19594a, ((d) obj).f19594a);
            }

            public int hashCode() {
                return this.f19594a.hashCode();
            }

            public String toString() {
                return "Navigation(navigationCommand=" + this.f19594a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.LoginBySnsUseCase$a$e */
        public static final class e extends AbstractC5715a {

            /* renamed from: a */
            public static final e f19595a = new e();

            public e() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof e);
            }

            public int hashCode() {
                return 741047998;
            }

            public String toString() {
                return "NoResultError";
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.LoginBySnsUseCase$a$f */
        public static final class f extends AbstractC5715a {

            /* renamed from: a */
            public final Integer f19596a;

            /* renamed from: b */
            public final String f19597b;

            public f(Integer num, String str) {
                super(null);
                this.f19596a = num;
                this.f19597b = str;
            }

            /* renamed from: a */
            public final Integer m23074a() {
                return this.f19596a;
            }

            /* renamed from: b */
            public final String m23075b() {
                return this.f19597b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof f)) {
                    return false;
                }
                f fVar = (f) obj;
                return Intrinsics.areEqual(this.f19596a, fVar.f19596a) && Intrinsics.areEqual(this.f19597b, fVar.f19597b);
            }

            public int hashCode() {
                Integer num = this.f19596a;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.f19597b;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                return "ServerError(code=" + this.f19596a + ", message=" + this.f19597b + ")";
            }

            public /* synthetic */ f(Integer num, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : str);
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.LoginBySnsUseCase$a$g */
        public static final class g extends AbstractC5715a {

            /* renamed from: a */
            public final TokenDataResult.Result f19598a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(TokenDataResult.Result result) {
                super(null);
                Intrinsics.checkNotNullParameter(result, "result");
                this.f19598a = result;
            }

            /* renamed from: a */
            public final TokenDataResult.Result m23076a() {
                return this.f19598a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof g) && Intrinsics.areEqual(this.f19598a, ((g) obj).f19598a);
            }

            public int hashCode() {
                return this.f19598a.hashCode();
            }

            public String toString() {
                return "Success(result=" + this.f19598a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.LoginBySnsUseCase$a$h */
        public static final class h extends AbstractC5715a {

            /* renamed from: a */
            public final String f19599a;

            /* renamed from: b */
            public final VerificationResendCodeData f19600b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(String phone, VerificationResendCodeData data) {
                super(null);
                Intrinsics.checkNotNullParameter(phone, "phone");
                Intrinsics.checkNotNullParameter(data, "data");
                this.f19599a = phone;
                this.f19600b = data;
            }

            /* renamed from: a */
            public final VerificationResendCodeData m23077a() {
                return this.f19600b;
            }

            /* renamed from: b */
            public final String m23078b() {
                return this.f19599a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof h)) {
                    return false;
                }
                h hVar = (h) obj;
                return Intrinsics.areEqual(this.f19599a, hVar.f19599a) && Intrinsics.areEqual(this.f19600b, hVar.f19600b);
            }

            public int hashCode() {
                return (this.f19599a.hashCode() * 31) + this.f19600b.hashCode();
            }

            public String toString() {
                return "VerificationByPhone(phone=" + this.f19599a + ", data=" + this.f19600b + ")";
            }
        }

        public /* synthetic */ AbstractC5715a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC5715a() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.domain.LoginBySnsUseCase$b */
    public /* synthetic */ class C5716b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19601a;

        static {
            int[] iArr = new int[ProcessStateResponse.Result.ActionType.values().length];
            try {
                iArr[ProcessStateResponse.Result.ActionType.CREATE_SSO_TOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.SNS_REGISTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.PHONE_REGISTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.VERIFY_BY_SNS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.SUGGEST_BIND.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.SUGGEST_REGISTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.PHONE_BIND.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.IDENTITY_VERIFICATION_BY_PHONE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.IDENTIFY_BY_PASSWORD.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f19601a = iArr;
        }
    }

    public LoginBySnsUseCase(InterfaceC5710y loginBySocialRepository, InterfaceC5762g processRepository, InterfaceC5670a0 loginByTokenRepository, InterfaceC5767l verificationByPhoneInitRepository, InterfaceC5676d0 phoneBindRepository, InterfaceC5694m0 suggestRegisterRepository, ProcessUseCase processUseCase) {
        Intrinsics.checkNotNullParameter(loginBySocialRepository, "loginBySocialRepository");
        Intrinsics.checkNotNullParameter(processRepository, "processRepository");
        Intrinsics.checkNotNullParameter(loginByTokenRepository, "loginByTokenRepository");
        Intrinsics.checkNotNullParameter(verificationByPhoneInitRepository, "verificationByPhoneInitRepository");
        Intrinsics.checkNotNullParameter(phoneBindRepository, "phoneBindRepository");
        Intrinsics.checkNotNullParameter(suggestRegisterRepository, "suggestRegisterRepository");
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        this.f19572a = loginBySocialRepository;
        this.f19573b = processRepository;
        this.f19574c = loginByTokenRepository;
        this.f19575d = verificationByPhoneInitRepository;
        this.f19576e = phoneBindRepository;
        this.f19577f = suggestRegisterRepository;
        this.f19578g = processUseCase;
    }

    /* renamed from: i */
    public static final Unit m23054i(String str, InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo53492j(new Credential.Email(str, ""), true);
        return Unit.INSTANCE;
    }

    /* renamed from: l */
    public static final Unit m23055l(InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo53483E();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23056e(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.login.domain.LoginBySnsUseCase$bindSkip$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$bindSkip$1 r0 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase$bindSkip$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$bindSkip$1 r0 = new com.aliexpress.aer.login.domain.LoginBySnsUseCase$bindSkip$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            return r6
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            java.lang.Object r2 = r0.L$0
            com.aliexpress.aer.login.domain.LoginBySnsUseCase r2 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4d
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.login.data.repositories.y r6 = r5.f19572a
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r6.mo22860e(r0)
            if (r6 != r1) goto L4c
            goto L5a
        L4c:
            r2 = r5
        L4d:
            com.aliexpress.aer.login.data.repositories.y$a r6 = (com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a) r6
            r4 = 0
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r6 = r2.m23061k(r6, r0)
            if (r6 != r1) goto L5b
        L5a:
            return r1
        L5b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.LoginBySnsUseCase.m23056e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23057f(long r6, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.login.domain.LoginBySnsUseCase$bindSuggest$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$bindSuggest$1 r0 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase$bindSuggest$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$bindSuggest$1 r0 = new com.aliexpress.aer.login.domain.LoginBySnsUseCase$bindSuggest$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r8)
            return r8
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.L$0
            com.aliexpress.aer.login.domain.LoginBySnsUseCase r6 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4d
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            com.aliexpress.aer.login.data.repositories.y r8 = r5.f19572a
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r8 = r8.mo22861f(r6, r0)
            if (r8 != r1) goto L4c
            goto L5a
        L4c:
            r6 = r5
        L4d:
            com.aliexpress.aer.login.data.repositories.y$a r8 = (com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a) r8
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.m23061k(r8, r0)
            if (r6 != r1) goto L5b
        L5a:
            return r1
        L5b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.LoginBySnsUseCase.m23057f(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23058g(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody.ProcessType r13, com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo r14, java.lang.String r15, kotlin.coroutines.Continuation r16) {
        /*
            r12 = this;
            r5 = r15
            r0 = r16
            boolean r1 = r0 instanceof com.aliexpress.aer.login.domain.LoginBySnsUseCase$execute$1
            if (r1 == 0) goto L17
            r1 = r0
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$execute$1 r1 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase$execute$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r2 & r3
            if (r6 == 0) goto L17
            int r2 = r2 - r3
            r1.label = r2
        L15:
            r7 = r1
            goto L1d
        L17:
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$execute$1 r1 = new com.aliexpress.aer.login.domain.LoginBySnsUseCase$execute$1
            r1.<init>(r12, r0)
            goto L15
        L1d:
            java.lang.Object r0 = r7.result
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r11 = 2
            r3 = 1
            if (r1 == 0) goto L4c
            if (r1 == r3) goto L40
            if (r1 == r11) goto L3c
            if (r1 != r2) goto L34
            kotlin.ResultKt.throwOnFailure(r0)
            return r0
        L34:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3c:
            kotlin.ResultKt.throwOnFailure(r0)
            return r0
        L40:
            java.lang.Object r1 = r7.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r7.L$0
            com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo r2 = (com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo) r2
            kotlin.ResultKt.throwOnFailure(r0)
            goto L6e
        L4c:
            kotlin.ResultKt.throwOnFailure(r0)
            boolean r0 = p364kf.C17759a.m57811H()
            if (r0 == 0) goto L86
            com.aliexpress.aer.login.domain.ProcessUseCase r0 = r12.f19578g
            r7.L$0 = r14
            r7.L$1 = r5
            r7.label = r3
            r2 = 0
            r3 = 0
            r6 = 0
            r8 = 38
            r9 = 0
            r1 = r13
            r4 = r14
            java.lang.Object r0 = com.aliexpress.aer.login.domain.ProcessUseCase.m23123u(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r0 != r10) goto L6c
            goto L8e
        L6c:
            r2 = r14
            r1 = r5
        L6e:
            com.aliexpress.aer.login.domain.ProcessUseCase$a r0 = (com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a) r0
            boolean r0 = r0 instanceof com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.g
            if (r0 == 0) goto L83
            r0 = 0
            r7.L$0 = r0
            r7.L$1 = r0
            r7.label = r11
            java.lang.Object r0 = r12.m23060j(r2, r1, r7)
            if (r0 != r10) goto L82
            goto L8e
        L82:
            return r0
        L83:
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$a$e r0 = com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a.e.f19595a
            return r0
        L86:
            r7.label = r2
            java.lang.Object r0 = r12.m23060j(r14, r15, r7)
            if (r0 != r10) goto L8f
        L8e:
            return r10
        L8f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.LoginBySnsUseCase.m23058g(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessType, com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:144:0x0214, code lost:
    
        if (r10 == r1) goto L145;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015f  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Integer, java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23059h(kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.LoginBySnsUseCase.m23059h(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23060j(com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.login.domain.LoginBySnsUseCase$loginBySns$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$loginBySns$1 r0 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase$loginBySns$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$loginBySns$1 r0 = new com.aliexpress.aer.login.domain.LoginBySnsUseCase$loginBySns$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r8)
            return r8
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.L$0
            com.aliexpress.aer.login.domain.LoginBySnsUseCase r6 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4d
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            com.aliexpress.aer.login.data.repositories.y r8 = r5.f19572a
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r8 = r8.mo22856a(r6, r7, r0)
            if (r8 != r1) goto L4c
            goto L5a
        L4c:
            r6 = r5
        L4d:
            com.aliexpress.aer.login.data.repositories.y$a r8 = (com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a) r8
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.m23061k(r8, r0)
            if (r6 != r1) goto L5b
        L5a:
            return r1
        L5b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.LoginBySnsUseCase.m23060j(com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: k */
    public final Object m23061k(InterfaceC5710y.a aVar, Continuation continuation) {
        List listEmptyList;
        if (aVar instanceof InterfaceC5710y.a.g) {
            return new AbstractC5715a.g(((InterfaceC5710y.a.g) aVar).m23029a());
        }
        if (aVar instanceof InterfaceC5710y.a.c) {
            return m23059h(continuation);
        }
        if (aVar instanceof InterfaceC5710y.a.e) {
            return new AbstractC5715a.d(new Function1() { // from class: com.aliexpress.aer.login.domain.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginBySnsUseCase.m23055l((InterfaceC15406a) obj);
                }
            });
        }
        if (aVar instanceof InterfaceC5710y.a.AbstractC23605a.C23606a) {
            return new AbstractC5715a.a.C23612a(((InterfaceC5710y.a.AbstractC23605a.C23606a) aVar).m23015a());
        }
        if (aVar instanceof InterfaceC5710y.a.AbstractC23605a.b) {
            return new AbstractC5715a.a.b(((InterfaceC5710y.a.AbstractC23605a.b) aVar).m23016a());
        }
        if (aVar instanceof InterfaceC5710y.a.b.c) {
            InterfaceC5710y.a.b.c cVar = (InterfaceC5710y.a.b.c) aVar;
            return new AbstractC5715a.b.c(cVar.m23021a(), cVar.m23022b());
        }
        if (aVar instanceof InterfaceC5710y.a.b.C23607a) {
            InterfaceC5710y.a.b.C23607a c23607a = (InterfaceC5710y.a.b.C23607a) aVar;
            return new AbstractC5715a.b.a(c23607a.m23017a(), c23607a.m23018b());
        }
        if (aVar instanceof InterfaceC5710y.a.b.C23608b) {
            InterfaceC5710y.a.b.C23608b c23608b = (InterfaceC5710y.a.b.C23608b) aVar;
            return new AbstractC5715a.b.C23613b(c23608b.m23019a(), c23608b.m23020b());
        }
        if (!(aVar instanceof InterfaceC5710y.a.b.d)) {
            if (aVar instanceof InterfaceC5710y.a.b.e) {
                InterfaceC5710y.a.b.e eVar = (InterfaceC5710y.a.b.e) aVar;
                return new AbstractC5715a.b.e(eVar.m23025a(), eVar.m23026b());
            }
            if (aVar instanceof InterfaceC5710y.a.f) {
                InterfaceC5710y.a.f fVar = (InterfaceC5710y.a.f) aVar;
                return new AbstractC5715a.f(fVar.m23027a(), fVar.m23028b());
            }
            if (aVar instanceof InterfaceC5710y.a.d) {
                return AbstractC5715a.e.f19595a;
            }
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC5710y.a.b.d dVar = (InterfaceC5710y.a.b.d) aVar;
        String strM23024b = dVar.m23024b();
        List listM23023a = dVar.m23023a();
        if (listM23023a != null) {
            List list = listM23023a;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                listEmptyList.add(AbstractC14267a.m50349c((SnsVerifyResponse.Account) it.next()));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new AbstractC5715a.b.d(0, null, strM23024b, listEmptyList, 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23062m(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.login.domain.LoginBySnsUseCase$phoneRegister$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$phoneRegister$1 r0 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase$phoneRegister$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$phoneRegister$1 r0 = new com.aliexpress.aer.login.domain.LoginBySnsUseCase$phoneRegister$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            return r6
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            java.lang.Object r2 = r0.L$0
            com.aliexpress.aer.login.domain.LoginBySnsUseCase r2 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4d
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.login.data.repositories.y r6 = r5.f19572a
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r6.mo22857b(r0)
            if (r6 != r1) goto L4c
            goto L5a
        L4c:
            r2 = r5
        L4d:
            com.aliexpress.aer.login.data.repositories.y$a r6 = (com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a) r6
            r4 = 0
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r6 = r2.m23061k(r6, r0)
            if (r6 != r1) goto L5b
        L5a:
            return r1
        L5b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.LoginBySnsUseCase.m23062m(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23063n(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.login.domain.LoginBySnsUseCase$register$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$register$1 r0 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase$register$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$register$1 r0 = new com.aliexpress.aer.login.domain.LoginBySnsUseCase$register$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            return r7
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.L$0
            com.aliexpress.aer.login.domain.LoginBySnsUseCase r6 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4d
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            com.aliexpress.aer.login.data.repositories.y r7 = r5.f19572a
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r7 = r7.mo22859d(r6, r0)
            if (r7 != r1) goto L4c
            goto L5a
        L4c:
            r6 = r5
        L4d:
            com.aliexpress.aer.login.data.repositories.y$a r7 = (com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a) r7
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r6 = r6.m23061k(r7, r0)
            if (r6 != r1) goto L5b
        L5a:
            return r1
        L5b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.LoginBySnsUseCase.m23063n(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23064o(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.login.domain.LoginBySnsUseCase$register$2
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$register$2 r0 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase$register$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$register$2 r0 = new com.aliexpress.aer.login.domain.LoginBySnsUseCase$register$2
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            return r6
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            java.lang.Object r2 = r0.L$0
            com.aliexpress.aer.login.domain.LoginBySnsUseCase r2 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4d
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.login.data.repositories.y r6 = r5.f19572a
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r6.mo22858c(r0)
            if (r6 != r1) goto L4c
            goto L5a
        L4c:
            r2 = r5
        L4d:
            com.aliexpress.aer.login.data.repositories.y$a r6 = (com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a) r6
            r4 = 0
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r6 = r2.m23061k(r6, r0)
            if (r6 != r1) goto L5b
        L5a:
            return r1
        L5b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.LoginBySnsUseCase.m23064o(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
