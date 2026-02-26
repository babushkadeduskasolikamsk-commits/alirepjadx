package com.aliexpress.aer.login.domain;

import com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo;
import com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase;
import com.aliexpress.aer.login.data.repositories.InterfaceC5670a0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5676d0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5698o0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5710y;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import com.aliexpress.aer.login.tools.data.models.ProcessStateResponse;
import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5767l;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p040bl.InterfaceC3414c;
import p301ik.InterfaceC15406a;

/* loaded from: classes4.dex */
public final class ProcessUseCase {

    /* renamed from: a */
    public final C5786a f19656a;

    /* renamed from: b */
    public final InterfaceC5698o0 f19657b;

    /* renamed from: c */
    public final InterfaceC5762g f19658c;

    /* renamed from: d */
    public final InterfaceC5670a0 f19659d;

    /* renamed from: e */
    public final InterfaceC5710y f19660e;

    /* renamed from: f */
    public final InterfaceC5767l f19661f;

    /* renamed from: g */
    public final InterfaceC5676d0 f19662g;

    /* renamed from: h */
    public final SetupAuthorizedUserAdultInfoUseCase f19663h;

    /* renamed from: i */
    public final ExecuteOnAuthSuccess f19664i;

    /* renamed from: j */
    public Credential.Phone f19665j;

    /* renamed from: com.aliexpress.aer.login.domain.ProcessUseCase$a */
    public static abstract class AbstractC5719a {

        /* renamed from: com.aliexpress.aer.login.domain.ProcessUseCase$a$a */
        public static final class a extends AbstractC5719a {

            /* renamed from: a */
            public final List f19666a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List accounts) {
                super(null);
                Intrinsics.checkNotNullParameter(accounts, "accounts");
                this.f19666a = accounts;
            }

            /* renamed from: a */
            public final List m23135a() {
                return this.f19666a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f19666a, ((a) obj).f19666a);
            }

            public int hashCode() {
                return this.f19666a.hashCode();
            }

            public String toString() {
                return "BindRequired(accounts=" + this.f19666a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.ProcessUseCase$a$b */
        public static final class b extends AbstractC5719a {

            /* renamed from: a */
            public final String f19667a;

            public b(String str) {
                super(null);
                this.f19667a = str;
            }

            /* renamed from: a */
            public final String m23136a() {
                return this.f19667a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f19667a, ((b) obj).f19667a);
            }

            public int hashCode() {
                String str = this.f19667a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "BusinessError(message=" + this.f19667a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.ProcessUseCase$a$c */
        public static final class c extends AbstractC5719a {

            /* renamed from: a */
            public static final c f19668a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return 1638860649;
            }

            public String toString() {
                return "Failure";
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.ProcessUseCase$a$d */
        public static final class d extends AbstractC5719a {

            /* renamed from: a */
            public final Function1 f19669a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Function1 navigationCommand) {
                super(null);
                Intrinsics.checkNotNullParameter(navigationCommand, "navigationCommand");
                this.f19669a = navigationCommand;
            }

            /* renamed from: a */
            public final Function1 m23137a() {
                return this.f19669a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.areEqual(this.f19669a, ((d) obj).f19669a);
            }

            public int hashCode() {
                return this.f19669a.hashCode();
            }

            public String toString() {
                return "Login(navigationCommand=" + this.f19669a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.ProcessUseCase$a$e */
        public static final class e extends AbstractC5719a {

            /* renamed from: a */
            public final String f19670a;

            public e(String str) {
                super(null);
                this.f19670a = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof e) && Intrinsics.areEqual(this.f19670a, ((e) obj).f19670a);
            }

            public int hashCode() {
                String str = this.f19670a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "RegisterRequired(phone=" + this.f19670a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.ProcessUseCase$a$f */
        public static final class f extends AbstractC5719a {

            /* renamed from: a */
            public static final f f19671a = new f();

            public f() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof f);
            }

            public int hashCode() {
                return -1331653916;
            }

            public String toString() {
                return "ServerError";
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.ProcessUseCase$a$g */
        public static final class g extends AbstractC5719a {

            /* renamed from: a */
            public final Function1 f19672a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(Function1 navigationCommand) {
                super(null);
                Intrinsics.checkNotNullParameter(navigationCommand, "navigationCommand");
                this.f19672a = navigationCommand;
            }

            /* renamed from: b */
            public static final Unit m23139b(InterfaceC15406a it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Unit.INSTANCE;
            }

            /* renamed from: c */
            public final Function1 m23140c() {
                return this.f19672a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof g) && Intrinsics.areEqual(this.f19672a, ((g) obj).f19672a);
            }

            public int hashCode() {
                return this.f19672a.hashCode();
            }

            public String toString() {
                return "Success(navigationCommand=" + this.f19672a + ")";
            }

            public /* synthetic */ g(Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? new Function1() { // from class: com.aliexpress.aer.login.domain.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProcessUseCase.AbstractC5719a.g.m23139b((InterfaceC15406a) obj);
                    }
                } : function1);
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.ProcessUseCase$a$h */
        public static final class h extends AbstractC5719a {

            /* renamed from: a */
            public final String f19673a;

            /* renamed from: b */
            public final VerificationResendCodeData f19674b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(String phone, VerificationResendCodeData data) {
                super(null);
                Intrinsics.checkNotNullParameter(phone, "phone");
                Intrinsics.checkNotNullParameter(data, "data");
                this.f19673a = phone;
                this.f19674b = data;
            }

            /* renamed from: a */
            public final VerificationResendCodeData m23141a() {
                return this.f19674b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof h)) {
                    return false;
                }
                h hVar = (h) obj;
                return Intrinsics.areEqual(this.f19673a, hVar.f19673a) && Intrinsics.areEqual(this.f19674b, hVar.f19674b);
            }

            public int hashCode() {
                return (this.f19673a.hashCode() * 31) + this.f19674b.hashCode();
            }

            public String toString() {
                return "VerificationData(phone=" + this.f19673a + ", data=" + this.f19674b + ")";
            }
        }

        public /* synthetic */ AbstractC5719a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC5719a() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.domain.ProcessUseCase$b */
    public /* synthetic */ class C5720b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19675a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f19676b;

        static {
            int[] iArr = new int[ProcessStateResponse.Result.ActionType.values().length];
            try {
                iArr[ProcessStateResponse.Result.ActionType.CREATE_SSO_TOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.PHONE_BIND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.SNS_BIND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.SUGGEST_BIND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.SUGGEST_REGISTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.PHONE_REGISTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.PHONE_VERIFICATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.VERIFY_BY_SNS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.IDENTIFY_BY_PASSWORD.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.EMAIL_VERIFICATION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f19675a = iArr;
            int[] iArr2 = new int[ProcessStateRequestBody.ProcessType.values().length];
            try {
                iArr2[ProcessStateRequestBody.ProcessType.RECOVER_PASSWORD.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[ProcessStateRequestBody.ProcessType.LOGIN_BY_EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[ProcessStateRequestBody.ProcessType.RELOGIN_BY_EMAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[ProcessStateRequestBody.ProcessType.ENTRY_BY_SNS.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[ProcessStateRequestBody.ProcessType.RELOGIN_BY_SNS.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[ProcessStateRequestBody.ProcessType.REGISTER_BY_PHONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[ProcessStateRequestBody.ProcessType.LOGIN_BY_PHONE.ordinal()] = 7;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[ProcessStateRequestBody.ProcessType.RELOGIN_BY_PHONE.ordinal()] = 8;
            } catch (NoSuchFieldError unused18) {
            }
            f19676b = iArr2;
        }
    }

    public ProcessUseCase(C5786a saveLocalUserDataUseCase, InterfaceC5698o0 userAuthInfoRepository, InterfaceC5762g processRepository, InterfaceC5670a0 loginByTokenRepository, InterfaceC5710y loginBySocialRepository, InterfaceC5767l verificationByPhoneInitRepository, InterfaceC5676d0 phoneBindRepository, SetupAuthorizedUserAdultInfoUseCase setupAuthorizedUserAdultInfoUseCase, ExecuteOnAuthSuccess executeOnAuthSuccess) {
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(userAuthInfoRepository, "userAuthInfoRepository");
        Intrinsics.checkNotNullParameter(processRepository, "processRepository");
        Intrinsics.checkNotNullParameter(loginByTokenRepository, "loginByTokenRepository");
        Intrinsics.checkNotNullParameter(loginBySocialRepository, "loginBySocialRepository");
        Intrinsics.checkNotNullParameter(verificationByPhoneInitRepository, "verificationByPhoneInitRepository");
        Intrinsics.checkNotNullParameter(phoneBindRepository, "phoneBindRepository");
        Intrinsics.checkNotNullParameter(setupAuthorizedUserAdultInfoUseCase, "setupAuthorizedUserAdultInfoUseCase");
        Intrinsics.checkNotNullParameter(executeOnAuthSuccess, "executeOnAuthSuccess");
        this.f19656a = saveLocalUserDataUseCase;
        this.f19657b = userAuthInfoRepository;
        this.f19658c = processRepository;
        this.f19659d = loginByTokenRepository;
        this.f19660e = loginBySocialRepository;
        this.f19661f = verificationByPhoneInitRepository;
        this.f19662g = phoneBindRepository;
        this.f19663h = setupAuthorizedUserAdultInfoUseCase;
        this.f19664i = executeOnAuthSuccess;
    }

    /* renamed from: l */
    public static final Unit m23120l(InterfaceC3414c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo15266o("", "", "");
        return Unit.INSTANCE;
    }

    /* renamed from: n */
    public static final Unit m23121n(String str, String str2, InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        InterfaceC15406a.a.m53501a(navigator, new Credential.Email(str, str2), false, 2, null);
        return Unit.INSTANCE;
    }

    /* renamed from: r */
    public static final Unit m23122r(String str, InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo53481C(str);
        return Unit.INSTANCE;
    }

    /* renamed from: u */
    public static /* synthetic */ Object m23123u(ProcessUseCase processUseCase, ProcessStateRequestBody.ProcessType processType, String str, String str2, BaseSnsUserInfo baseSnsUserInfo, String str3, String str4, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        if ((i11 & 8) != 0) {
            baseSnsUserInfo = null;
        }
        if ((i11 & 16) != 0) {
            str3 = null;
        }
        if ((i11 & 32) != 0) {
            str4 = null;
        }
        return processUseCase.m23131t(processType, str, str2, baseSnsUserInfo, str3, str4, continuation);
    }

    /* renamed from: w */
    public static /* synthetic */ Object m23124w(ProcessUseCase processUseCase, Credential.Phone phone, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            phone = null;
        }
        return processUseCase.m23132v(phone, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0138, code lost:
    
        if (r14.m19179e(r0) == r1) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23125k(com.aliexpress.aer.login.data.models.TokenDataResult.Result r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.ProcessUseCase.m23125k(com.aliexpress.aer.login.data.models.TokenDataResult$Result, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23126m(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody.ProcessType r12, java.lang.String r13, final java.lang.String r14, kotlin.coroutines.Continuation r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof com.aliexpress.aer.login.domain.ProcessUseCase$handleLoginByEmail$1
            if (r0 == 0) goto L13
            r0 = r15
            com.aliexpress.aer.login.domain.ProcessUseCase$handleLoginByEmail$1 r0 = (com.aliexpress.aer.login.domain.ProcessUseCase$handleLoginByEmail$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.domain.ProcessUseCase$handleLoginByEmail$1 r0 = new com.aliexpress.aer.login.domain.ProcessUseCase$handleLoginByEmail$1
            r0.<init>(r11, r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r12 = r0.L$1
            r14 = r12
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r12 = r0.L$0
            r13 = r12
            java.lang.String r13 = (java.lang.String) r13
            kotlin.ResultKt.throwOnFailure(r15)
            goto L69
        L33:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3b:
            kotlin.ResultKt.throwOnFailure(r15)
            if (r13 != 0) goto L43
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r12 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r12
        L43:
            if (r14 != 0) goto L48
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r12 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r12
        L48:
            com.aliexpress.aer.login.tools.data.repositories.g r15 = r11.f19658c
            com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody r2 = new com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody
            com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessState r4 = new com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessState
            r9 = 12
            r10 = 0
            r7 = 0
            r8 = 0
            r5 = r12
            r6 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r2.<init>(r4)
            r0.L$0 = r6
            r0.L$1 = r14
            r0.label = r3
            java.lang.Object r15 = r15.mo23227a(r2, r0)
            if (r15 != r1) goto L68
            return r1
        L68:
            r13 = r6
        L69:
            com.aliexpress.aer.login.tools.data.repositories.g$a r15 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a) r15
            boolean r12 = r15 instanceof com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a.c
            if (r12 == 0) goto La1
            com.aliexpress.aer.login.tools.data.repositories.g$a$c r15 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a.c) r15
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result r12 = r15.m23248a()
            if (r12 == 0) goto L82
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result$NextAction r12 = r12.getNextAction()
            if (r12 == 0) goto L82
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result$ActionType r12 = r12.getActionType()
            goto L83
        L82:
            r12 = 0
        L83:
            if (r12 != 0) goto L87
            r12 = -1
            goto L8f
        L87:
            int[] r15 = com.aliexpress.aer.login.domain.ProcessUseCase.C5720b.f19675a
            int r12 = r12.ordinal()
            r12 = r15[r12]
        L8f:
            r15 = 9
            if (r12 != r15) goto L9e
            com.aliexpress.aer.login.domain.ProcessUseCase$a$g r12 = new com.aliexpress.aer.login.domain.ProcessUseCase$a$g
            com.aliexpress.aer.login.domain.k r15 = new com.aliexpress.aer.login.domain.k
            r15.<init>()
            r12.<init>(r15)
            return r12
        L9e:
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r12 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r12
        La1:
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r12 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.ProcessUseCase.m23126m(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessType, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ac, code lost:
    
        if (r15 == r1) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23127o(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody.ProcessType r13, java.lang.String r14, kotlin.coroutines.Continuation r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof com.aliexpress.aer.login.domain.ProcessUseCase$handleLoginByPhone$1
            if (r0 == 0) goto L13
            r0 = r15
            com.aliexpress.aer.login.domain.ProcessUseCase$handleLoginByPhone$1 r0 = (com.aliexpress.aer.login.domain.ProcessUseCase$handleLoginByPhone$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.domain.ProcessUseCase$handleLoginByPhone$1 r0 = new com.aliexpress.aer.login.domain.ProcessUseCase$handleLoginByPhone$1
            r0.<init>(r12, r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r13 = r0.L$0
            java.lang.String r13 = (java.lang.String) r13
            kotlin.ResultKt.throwOnFailure(r15)
            goto Laf
        L31:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L39:
            kotlin.ResultKt.throwOnFailure(r15)
            goto L60
        L3d:
            kotlin.ResultKt.throwOnFailure(r15)
            if (r14 != 0) goto L45
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r13 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r13
        L45:
            com.aliexpress.aer.login.tools.data.repositories.g r15 = r12.f19658c
            com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody r2 = new com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody
            com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessState r5 = new com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessState
            r10 = 6
            r11 = 0
            r7 = 0
            r8 = 0
            r6 = r13
            r9 = r14
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r2.<init>(r5)
            r0.label = r4
            java.lang.Object r15 = r15.mo23227a(r2, r0)
            if (r15 != r1) goto L60
            goto Lae
        L60:
            com.aliexpress.aer.login.tools.data.repositories.g$a r15 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a) r15
            boolean r13 = r15 instanceof com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a.c
            if (r13 == 0) goto Lca
            com.aliexpress.aer.login.tools.data.repositories.g$a$c r15 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a.c) r15
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result r13 = r15.m23248a()
            if (r13 == 0) goto L79
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result$NextAction r13 = r13.getNextAction()
            if (r13 == 0) goto L79
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result$ActionType r13 = r13.getActionType()
            goto L7a
        L79:
            r13 = 0
        L7a:
            if (r13 != 0) goto L7e
            r13 = -1
            goto L86
        L7e:
            int[] r14 = com.aliexpress.aer.login.domain.ProcessUseCase.C5720b.f19675a
            int r13 = r13.ordinal()
            r13 = r14[r13]
        L86:
            r14 = 7
            if (r13 != r14) goto Lc7
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result r13 = r15.m23248a()
            if (r13 == 0) goto Lc4
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result$NextAction r13 = r13.getNextAction()
            if (r13 == 0) goto Lc4
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result$ActionState r13 = r13.getActionState()
            if (r13 == 0) goto Lc4
            java.lang.String r13 = r13.getPhone()
            if (r13 != 0) goto La2
            goto Lc4
        La2:
            com.aliexpress.aer.login.tools.data.repositories.l r14 = r12.f19661f
            r0.L$0 = r13
            r0.label = r3
            java.lang.Object r15 = r14.mo23232b(r13, r0)
            if (r15 != r1) goto Laf
        Lae:
            return r1
        Laf:
            com.aliexpress.aer.login.tools.data.repositories.l$a r15 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5767l.a) r15
            boolean r14 = r15 instanceof com.aliexpress.aer.login.tools.data.repositories.InterfaceC5767l.a.b
            if (r14 == 0) goto Lc1
            com.aliexpress.aer.login.domain.ProcessUseCase$a$h r14 = new com.aliexpress.aer.login.domain.ProcessUseCase$a$h
            com.aliexpress.aer.login.tools.data.repositories.l$a$b r15 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5767l.a.b) r15
            com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData r15 = r15.m23257a()
            r14.<init>(r13, r15)
            return r14
        Lc1:
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r13 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r13
        Lc4:
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r13 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r13
        Lc7:
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r13 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r13
        Lca:
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r13 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.ProcessUseCase.m23127o(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessType, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23128p(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody.ProcessType r12, com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo r13, java.lang.String r14, kotlin.coroutines.Continuation r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof com.aliexpress.aer.login.domain.ProcessUseCase$handleLoginBySns$1
            if (r0 == 0) goto L13
            r0 = r15
            com.aliexpress.aer.login.domain.ProcessUseCase$handleLoginBySns$1 r0 = (com.aliexpress.aer.login.domain.ProcessUseCase$handleLoginBySns$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.domain.ProcessUseCase$handleLoginBySns$1 r0 = new com.aliexpress.aer.login.domain.ProcessUseCase$handleLoginBySns$1
            r0.<init>(r11, r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r15)
            goto L5a
        L29:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L31:
            kotlin.ResultKt.throwOnFailure(r15)
            if (r13 != 0) goto L39
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r12 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r12
        L39:
            if (r14 != 0) goto L3e
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r12 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r12
        L3e:
            com.aliexpress.aer.login.tools.data.repositories.g r13 = r11.f19658c
            com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody r15 = new com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody
            com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessState r4 = new com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessState
            r9 = 10
            r10 = 0
            r6 = 0
            r8 = 0
            r5 = r12
            r7 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r15.<init>(r4)
            r0.label = r3
            java.lang.Object r15 = r13.mo23227a(r15, r0)
            if (r15 != r1) goto L5a
            return r1
        L5a:
            com.aliexpress.aer.login.tools.data.repositories.g$a r15 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a) r15
            boolean r12 = r15 instanceof com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a.c
            if (r12 == 0) goto L8e
            com.aliexpress.aer.login.tools.data.repositories.g$a$c r15 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a.c) r15
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result r12 = r15.m23248a()
            r13 = 0
            if (r12 == 0) goto L74
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result$NextAction r12 = r12.getNextAction()
            if (r12 == 0) goto L74
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result$ActionType r12 = r12.getActionType()
            goto L75
        L74:
            r12 = r13
        L75:
            if (r12 != 0) goto L79
            r12 = -1
            goto L81
        L79:
            int[] r14 = com.aliexpress.aer.login.domain.ProcessUseCase.C5720b.f19675a
            int r12 = r12.ordinal()
            r12 = r14[r12]
        L81:
            r14 = 8
            if (r12 != r14) goto L8b
            com.aliexpress.aer.login.domain.ProcessUseCase$a$g r12 = new com.aliexpress.aer.login.domain.ProcessUseCase$a$g
            r12.<init>(r13, r3, r13)
            return r12
        L8b:
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r12 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r12
        L8e:
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r12 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.ProcessUseCase.m23128p(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessType, com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23129q(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody.ProcessType r12, java.lang.String r13, kotlin.coroutines.Continuation r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.aliexpress.aer.login.domain.ProcessUseCase$handleRecoveryPassword$1
            if (r0 == 0) goto L13
            r0 = r14
            com.aliexpress.aer.login.domain.ProcessUseCase$handleRecoveryPassword$1 r0 = (com.aliexpress.aer.login.domain.ProcessUseCase$handleRecoveryPassword$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.domain.ProcessUseCase$handleRecoveryPassword$1 r0 = new com.aliexpress.aer.login.domain.ProcessUseCase$handleRecoveryPassword$1
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r12 = r0.L$0
            r13 = r12
            java.lang.String r13 = (java.lang.String) r13
            kotlin.ResultKt.throwOnFailure(r14)
            goto L5d
        L2e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L36:
            kotlin.ResultKt.throwOnFailure(r14)
            if (r13 != 0) goto L3e
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r12 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r12
        L3e:
            com.aliexpress.aer.login.tools.data.repositories.g r14 = r11.f19658c
            com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody r2 = new com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody
            com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessState r4 = new com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessState
            r9 = 12
            r10 = 0
            r7 = 0
            r8 = 0
            r5 = r12
            r6 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r2.<init>(r4)
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r14 = r14.mo23227a(r2, r0)
            if (r14 != r1) goto L5c
            return r1
        L5c:
            r13 = r6
        L5d:
            com.aliexpress.aer.login.tools.data.repositories.g$a r14 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a) r14
            boolean r12 = r14 instanceof com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a.c
            if (r12 == 0) goto L95
            com.aliexpress.aer.login.tools.data.repositories.g$a$c r14 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a.c) r14
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result r12 = r14.m23248a()
            if (r12 == 0) goto L76
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result$NextAction r12 = r12.getNextAction()
            if (r12 == 0) goto L76
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result$ActionType r12 = r12.getActionType()
            goto L77
        L76:
            r12 = 0
        L77:
            if (r12 != 0) goto L7b
            r12 = -1
            goto L83
        L7b:
            int[] r14 = com.aliexpress.aer.login.domain.ProcessUseCase.C5720b.f19675a
            int r12 = r12.ordinal()
            r12 = r14[r12]
        L83:
            r14 = 10
            if (r12 != r14) goto L92
            com.aliexpress.aer.login.domain.ProcessUseCase$a$g r12 = new com.aliexpress.aer.login.domain.ProcessUseCase$a$g
            com.aliexpress.aer.login.domain.l r14 = new com.aliexpress.aer.login.domain.l
            r14.<init>()
            r12.<init>(r14)
            return r12
        L92:
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r12 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r12
        L95:
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r12 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.ProcessUseCase.m23129q(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessType, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ac, code lost:
    
        if (r15 == r1) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23130s(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody.ProcessType r13, java.lang.String r14, kotlin.coroutines.Continuation r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof com.aliexpress.aer.login.domain.ProcessUseCase$handleRegisterByPhone$1
            if (r0 == 0) goto L13
            r0 = r15
            com.aliexpress.aer.login.domain.ProcessUseCase$handleRegisterByPhone$1 r0 = (com.aliexpress.aer.login.domain.ProcessUseCase$handleRegisterByPhone$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.domain.ProcessUseCase$handleRegisterByPhone$1 r0 = new com.aliexpress.aer.login.domain.ProcessUseCase$handleRegisterByPhone$1
            r0.<init>(r12, r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r13 = r0.L$0
            java.lang.String r13 = (java.lang.String) r13
            kotlin.ResultKt.throwOnFailure(r15)
            goto Laf
        L31:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L39:
            kotlin.ResultKt.throwOnFailure(r15)
            goto L60
        L3d:
            kotlin.ResultKt.throwOnFailure(r15)
            if (r14 != 0) goto L45
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r13 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r13
        L45:
            com.aliexpress.aer.login.tools.data.repositories.g r15 = r12.f19658c
            com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody r2 = new com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody
            com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessState r5 = new com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessState
            r10 = 6
            r11 = 0
            r7 = 0
            r8 = 0
            r6 = r13
            r9 = r14
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r2.<init>(r5)
            r0.label = r4
            java.lang.Object r15 = r15.mo23227a(r2, r0)
            if (r15 != r1) goto L60
            goto Lae
        L60:
            com.aliexpress.aer.login.tools.data.repositories.g$a r15 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a) r15
            boolean r13 = r15 instanceof com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a.c
            if (r13 == 0) goto Lca
            com.aliexpress.aer.login.tools.data.repositories.g$a$c r15 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a.c) r15
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result r13 = r15.m23248a()
            if (r13 == 0) goto L79
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result$NextAction r13 = r13.getNextAction()
            if (r13 == 0) goto L79
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result$ActionType r13 = r13.getActionType()
            goto L7a
        L79:
            r13 = 0
        L7a:
            if (r13 != 0) goto L7e
            r13 = -1
            goto L86
        L7e:
            int[] r14 = com.aliexpress.aer.login.domain.ProcessUseCase.C5720b.f19675a
            int r13 = r13.ordinal()
            r13 = r14[r13]
        L86:
            r14 = 7
            if (r13 != r14) goto Lc7
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result r13 = r15.m23248a()
            if (r13 == 0) goto Lc4
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result$NextAction r13 = r13.getNextAction()
            if (r13 == 0) goto Lc4
            com.aliexpress.aer.login.tools.data.models.ProcessStateResponse$Result$ActionState r13 = r13.getActionState()
            if (r13 == 0) goto Lc4
            java.lang.String r13 = r13.getPhone()
            if (r13 != 0) goto La2
            goto Lc4
        La2:
            com.aliexpress.aer.login.tools.data.repositories.l r14 = r12.f19661f
            r0.L$0 = r13
            r0.label = r3
            java.lang.Object r15 = r14.mo23232b(r13, r0)
            if (r15 != r1) goto Laf
        Lae:
            return r1
        Laf:
            com.aliexpress.aer.login.tools.data.repositories.l$a r15 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5767l.a) r15
            boolean r14 = r15 instanceof com.aliexpress.aer.login.tools.data.repositories.InterfaceC5767l.a.b
            if (r14 == 0) goto Lc1
            com.aliexpress.aer.login.domain.ProcessUseCase$a$h r14 = new com.aliexpress.aer.login.domain.ProcessUseCase$a$h
            com.aliexpress.aer.login.tools.data.repositories.l$a$b r15 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5767l.a.b) r15
            com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData r15 = r15.m23257a()
            r14.<init>(r13, r15)
            return r14
        Lc1:
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r13 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r13
        Lc4:
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r13 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r13
        Lc7:
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r13 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r13
        Lca:
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r13 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.ProcessUseCase.m23130s(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessType, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: t */
    public final Object m23131t(ProcessStateRequestBody.ProcessType processType, String str, String str2, BaseSnsUserInfo baseSnsUserInfo, String str3, String str4, Continuation continuation) {
        switch (C5720b.f19676b[processType.ordinal()]) {
            case 1:
                return m23129q(processType, str != null ? StringsKt.trim((CharSequence) str).toString() : null, continuation);
            case 2:
            case 3:
                return m23126m(processType, str != null ? StringsKt.trim((CharSequence) str).toString() : null, str2, continuation);
            case 4:
            case 5:
                return m23128p(processType, baseSnsUserInfo, str3, continuation);
            case 6:
                return m23130s(processType, str4, continuation);
            case 7:
            case 8:
                return m23127o(processType, str4, continuation);
            default:
                return AbstractC5719a.c.f19668a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0167  */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23132v(com.aliexpress.aer.login.tools.dto.Credential.Phone r6, kotlin.coroutines.Continuation r7) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.ProcessUseCase.m23132v(com.aliexpress.aer.login.tools.dto.Credential$Phone, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23133x(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.login.domain.ProcessUseCase$phoneRegister$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.login.domain.ProcessUseCase$phoneRegister$1 r0 = (com.aliexpress.aer.login.domain.ProcessUseCase$phoneRegister$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.domain.ProcessUseCase$phoneRegister$1 r0 = new com.aliexpress.aer.login.domain.ProcessUseCase$phoneRegister$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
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
            kotlin.ResultKt.throwOnFailure(r6)
            goto L46
        L38:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.login.data.repositories.y r6 = r5.f19660e
            r0.label = r4
            java.lang.Object r6 = r6.mo22857b(r0)
            if (r6 != r1) goto L46
            goto L55
        L46:
            com.aliexpress.aer.login.data.repositories.y$a r6 = (com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a) r6
            boolean r2 = r6 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a.c
            if (r2 == 0) goto L57
            r0.label = r3
            r6 = 0
            java.lang.Object r6 = m23124w(r5, r6, r0, r4, r6)
            if (r6 != r1) goto L56
        L55:
            return r1
        L56:
            return r6
        L57:
            boolean r6 = r6 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a.f
            if (r6 == 0) goto L5e
            com.aliexpress.aer.login.domain.ProcessUseCase$a$f r6 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.f.f19671a
            return r6
        L5e:
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r6 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.ProcessUseCase.m23133x(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23134y(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.login.domain.ProcessUseCase$rollback$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.login.domain.ProcessUseCase$rollback$1 r0 = (com.aliexpress.aer.login.domain.ProcessUseCase$rollback$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.domain.ProcessUseCase$rollback$1 r0 = new com.aliexpress.aer.login.domain.ProcessUseCase$rollback$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L73
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            com.aliexpress.aer.login.tools.utils.b r7 = com.aliexpress.aer.login.tools.utils.C5789b.f19857a
            j$.util.concurrent.ConcurrentHashMap r2 = r7.m23357b()
            java.lang.Boolean r2 = com.aliexpress.aer.login.tools.utils.AbstractC5790c.m23363c(r2, r4, r3, r4)
            r5 = 0
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
            if (r2 != 0) goto L82
            j$.util.concurrent.ConcurrentHashMap r2 = r7.m23360e()
            java.lang.String r2 = com.aliexpress.aer.login.tools.utils.AbstractC5790c.m23364d(r2, r4, r3, r4)
            if (r2 == 0) goto L82
            int r2 = r2.length()
            if (r2 != 0) goto L5b
            goto L82
        L5b:
            com.aliexpress.aer.login.tools.data.repositories.g r2 = r6.f19658c
            com.aliexpress.aer.login.tools.data.models.ProcessIdRequestBody r5 = new com.aliexpress.aer.login.tools.data.models.ProcessIdRequestBody
            j$.util.concurrent.ConcurrentHashMap r7 = r7.m23360e()
            java.lang.String r7 = com.aliexpress.aer.login.tools.utils.AbstractC5790c.m23364d(r7, r4, r3, r4)
            r5.<init>(r7)
            r0.label = r3
            java.lang.Object r7 = r2.mo23228b(r5, r0)
            if (r7 != r1) goto L73
            return r1
        L73:
            com.aliexpress.aer.login.tools.data.repositories.g$a r7 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a) r7
            boolean r7 = r7 instanceof com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a.c
            if (r7 == 0) goto L7f
            com.aliexpress.aer.login.domain.ProcessUseCase$a$g r7 = new com.aliexpress.aer.login.domain.ProcessUseCase$a$g
            r7.<init>(r4, r3, r4)
            return r7
        L7f:
            com.aliexpress.aer.login.domain.ProcessUseCase$a$c r7 = com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.c.f19668a
            return r7
        L82:
            com.aliexpress.aer.login.domain.ProcessUseCase$a$g r7 = new com.aliexpress.aer.login.domain.ProcessUseCase$a$g
            r7.<init>(r4, r3, r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.ProcessUseCase.m23134y(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
