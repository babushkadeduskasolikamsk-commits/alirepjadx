package com.aliexpress.aer.login.domain;

import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase;
import com.aliexpress.aer.login.data.repositories.InterfaceC5670a0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5676d0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5698o0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5706u;
import com.aliexpress.aer.login.data.repositories.InterfaceC5710y;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import com.aliexpress.aer.login.tools.data.models.ProcessStateResponse;
import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5767l;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LoginByEmailUseCase {

    /* renamed from: a */
    public final InterfaceC5706u f19548a;

    /* renamed from: b */
    public final InterfaceC5698o0 f19549b;

    /* renamed from: c */
    public final InterfaceC5762g f19550c;

    /* renamed from: d */
    public final InterfaceC5670a0 f19551d;

    /* renamed from: e */
    public final InterfaceC5767l f19552e;

    /* renamed from: f */
    public final InterfaceC5676d0 f19553f;

    /* renamed from: g */
    public final InterfaceC5710y f19554g;

    /* renamed from: h */
    public final C5786a f19555h;

    /* renamed from: i */
    public final ProcessUseCase f19556i;

    /* renamed from: j */
    public final SetupAuthorizedUserAdultInfoUseCase f19557j;

    /* renamed from: k */
    public final ExecuteOnAuthSuccess f19558k;

    /* renamed from: com.aliexpress.aer.login.domain.LoginByEmailUseCase$a */
    public static abstract class AbstractC5713a {

        /* renamed from: com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$a */
        public static abstract class a extends AbstractC5713a {

            /* renamed from: a */
            public final String f19559a;

            /* renamed from: com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$a$a, reason: collision with other inner class name */
            public static final class C23611a extends a {

                /* renamed from: b */
                public final Integer f19560b;

                /* renamed from: c */
                public final String f19561c;

                public C23611a(Integer num, String str) {
                    super(str, null);
                    this.f19560b = num;
                    this.f19561c = str;
                }

                @Override // com.aliexpress.aer.login.domain.LoginByEmailUseCase.AbstractC5713a.a
                /* renamed from: a */
                public String mo23043a() {
                    return this.f19561c;
                }

                /* renamed from: b */
                public final Integer m23044b() {
                    return this.f19560b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C23611a)) {
                        return false;
                    }
                    C23611a c23611a = (C23611a) obj;
                    return Intrinsics.areEqual(this.f19560b, c23611a.f19560b) && Intrinsics.areEqual(this.f19561c, c23611a.f19561c);
                }

                public int hashCode() {
                    Integer num = this.f19560b;
                    int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                    String str = this.f19561c;
                    return iHashCode + (str != null ? str.hashCode() : 0);
                }

                public String toString() {
                    return "BusinessError(code=" + this.f19560b + ", message=" + this.f19561c + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$a$b */
            public static final class b extends a {

                /* renamed from: b */
                public static final b f19562b = new b();

                public b() {
                    super(null, 0 == true ? 1 : 0);
                }

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof b);
                }

                public int hashCode() {
                    return -636648351;
                }

                public String toString() {
                    return "NeedNewJvRegistration";
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$a$c */
            public static final class c extends a {

                /* renamed from: b */
                public static final c f19563b = new c();

                public c() {
                    super(null, 0 == true ? 1 : 0);
                }

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof c);
                }

                public int hashCode() {
                    return -1616652836;
                }

                public String toString() {
                    return "NoResultError";
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$a$d */
            public static final class d extends a {

                /* renamed from: b */
                public final String f19564b;

                public /* synthetic */ d(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }

                @Override // com.aliexpress.aer.login.domain.LoginByEmailUseCase.AbstractC5713a.a
                /* renamed from: a */
                public String mo23043a() {
                    return this.f19564b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof d) && Intrinsics.areEqual(this.f19564b, ((d) obj).f19564b);
                }

                public int hashCode() {
                    String str = this.f19564b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "NotAerAccount(message=" + this.f19564b + ")";
                }

                public d(String str) {
                    super(str, null);
                    this.f19564b = str;
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$a$e */
            public static final class e extends a {

                /* renamed from: b */
                public final Integer f19565b;

                /* renamed from: c */
                public final String f19566c;

                public /* synthetic */ e(Integer num, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : str);
                }

                @Override // com.aliexpress.aer.login.domain.LoginByEmailUseCase.AbstractC5713a.a
                /* renamed from: a */
                public String mo23043a() {
                    return this.f19566c;
                }

                /* renamed from: b */
                public final Integer m23045b() {
                    return this.f19565b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof e)) {
                        return false;
                    }
                    e eVar = (e) obj;
                    return Intrinsics.areEqual(this.f19565b, eVar.f19565b) && Intrinsics.areEqual(this.f19566c, eVar.f19566c);
                }

                public int hashCode() {
                    Integer num = this.f19565b;
                    int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                    String str = this.f19566c;
                    return iHashCode + (str != null ? str.hashCode() : 0);
                }

                public String toString() {
                    return "ServerError(code=" + this.f19565b + ", message=" + this.f19566c + ")";
                }

                public e(Integer num, String str) {
                    super(str, null);
                    this.f19565b = num;
                    this.f19566c = str;
                }
            }

            public /* synthetic */ a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            /* renamed from: a */
            public String mo23043a() {
                return this.f19559a;
            }

            public a(String str) {
                super(null);
                this.f19559a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$b */
        public static final class b extends AbstractC5713a {

            /* renamed from: a */
            public final SafeAuthLoginInfo f19567a;

            /* renamed from: b */
            public final String f19568b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(SafeAuthLoginInfo loginInfo, String email) {
                super(null);
                Intrinsics.checkNotNullParameter(loginInfo, "loginInfo");
                Intrinsics.checkNotNullParameter(email, "email");
                this.f19567a = loginInfo;
                this.f19568b = email;
            }

            /* renamed from: a */
            public final String m23046a() {
                return this.f19568b;
            }

            /* renamed from: b */
            public final SafeAuthLoginInfo m23047b() {
                return this.f19567a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f19567a, bVar.f19567a) && Intrinsics.areEqual(this.f19568b, bVar.f19568b);
            }

            public int hashCode() {
                return (this.f19567a.hashCode() * 31) + this.f19568b.hashCode();
            }

            public String toString() {
                return "Success(loginInfo=" + this.f19567a + ", email=" + this.f19568b + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$c */
        public static final class c extends AbstractC5713a {

            /* renamed from: a */
            public final String f19569a;

            /* renamed from: b */
            public final VerificationResendCodeData f19570b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String phone, VerificationResendCodeData data) {
                super(null);
                Intrinsics.checkNotNullParameter(phone, "phone");
                Intrinsics.checkNotNullParameter(data, "data");
                this.f19569a = phone;
                this.f19570b = data;
            }

            /* renamed from: a */
            public final VerificationResendCodeData m23048a() {
                return this.f19570b;
            }

            /* renamed from: b */
            public final String m23049b() {
                return this.f19569a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return Intrinsics.areEqual(this.f19569a, cVar.f19569a) && Intrinsics.areEqual(this.f19570b, cVar.f19570b);
            }

            public int hashCode() {
                return (this.f19569a.hashCode() * 31) + this.f19570b.hashCode();
            }

            public String toString() {
                return "VerificationByPhone(phone=" + this.f19569a + ", data=" + this.f19570b + ")";
            }
        }

        public /* synthetic */ AbstractC5713a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC5713a() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.domain.LoginByEmailUseCase$b */
    public /* synthetic */ class C5714b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19571a;

        static {
            int[] iArr = new int[ProcessStateResponse.Result.ActionType.values().length];
            try {
                iArr[ProcessStateResponse.Result.ActionType.IDENTITY_VERIFICATION_BY_PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.CREATE_SSO_TOKEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.PHONE_BIND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProcessStateResponse.Result.ActionType.SNS_BIND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f19571a = iArr;
        }
    }

    public LoginByEmailUseCase(InterfaceC5706u loginByEmailRepository, InterfaceC5698o0 userAuthInfoRepository, InterfaceC5762g processRepository, InterfaceC5670a0 loginByTokenRepository, InterfaceC5767l verificationByPhoneInitRepository, InterfaceC5676d0 phoneBindRepository, InterfaceC5710y loginBySocialRepository, C5786a saveLocalUserDataUseCase, ProcessUseCase processUseCase, SetupAuthorizedUserAdultInfoUseCase setupAuthorizedUserAdultInfoUseCase, ExecuteOnAuthSuccess executeOnAuthSuccess) {
        Intrinsics.checkNotNullParameter(loginByEmailRepository, "loginByEmailRepository");
        Intrinsics.checkNotNullParameter(userAuthInfoRepository, "userAuthInfoRepository");
        Intrinsics.checkNotNullParameter(processRepository, "processRepository");
        Intrinsics.checkNotNullParameter(loginByTokenRepository, "loginByTokenRepository");
        Intrinsics.checkNotNullParameter(verificationByPhoneInitRepository, "verificationByPhoneInitRepository");
        Intrinsics.checkNotNullParameter(phoneBindRepository, "phoneBindRepository");
        Intrinsics.checkNotNullParameter(loginBySocialRepository, "loginBySocialRepository");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        Intrinsics.checkNotNullParameter(setupAuthorizedUserAdultInfoUseCase, "setupAuthorizedUserAdultInfoUseCase");
        Intrinsics.checkNotNullParameter(executeOnAuthSuccess, "executeOnAuthSuccess");
        this.f19548a = loginByEmailRepository;
        this.f19549b = userAuthInfoRepository;
        this.f19550c = processRepository;
        this.f19551d = loginByTokenRepository;
        this.f19552e = verificationByPhoneInitRepository;
        this.f19553f = phoneBindRepository;
        this.f19554g = loginBySocialRepository;
        this.f19555h = saveLocalUserDataUseCase;
        this.f19556i = processUseCase;
        this.f19557j = setupAuthorizedUserAdultInfoUseCase;
        this.f19558k = executeOnAuthSuccess;
    }

    /* renamed from: g */
    public static /* synthetic */ Object m23038g(LoginByEmailUseCase loginByEmailUseCase, ProcessStateRequestBody.ProcessType processType, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            processType = ProcessStateRequestBody.ProcessType.LOGIN_BY_EMAIL;
        }
        return loginByEmailUseCase.m23042f(processType, str, str2, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x0174, code lost:
    
        if (r9 == r1) goto L97;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014e  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23039c(java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.LoginByEmailUseCase.m23039c(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23040d(com.aliexpress.aer.login.data.models.TokenDataResult.Result r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.LoginByEmailUseCase.m23040d(com.aliexpress.aer.login.data.models.TokenDataResult$Result, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23041e(java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.login.domain.LoginByEmailUseCase$identify$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.login.domain.LoginByEmailUseCase$identify$1 r0 = (com.aliexpress.aer.login.domain.LoginByEmailUseCase$identify$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.domain.LoginByEmailUseCase$identify$1 r0 = new com.aliexpress.aer.login.domain.LoginByEmailUseCase$identify$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L3b
            r6 = 2
            if (r2 == r6) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.throwOnFailure(r8)
            return r8
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            kotlin.ResultKt.throwOnFailure(r8)
            return r8
        L3b:
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L53
        L43:
            kotlin.ResultKt.throwOnFailure(r8)
            com.aliexpress.aer.login.data.repositories.u r8 = r5.f19548a
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r8 = r8.mo22850a(r6, r7, r0)
            if (r8 != r1) goto L53
            goto L64
        L53:
            com.aliexpress.aer.login.data.repositories.w r8 = (com.aliexpress.aer.login.data.repositories.AbstractC5708w) r8
            boolean r7 = r8 instanceof com.aliexpress.aer.login.data.repositories.AbstractC5708w.c
            r2 = 0
            if (r7 == 0) goto L66
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r6 = r5.m23039c(r6, r0)
            if (r6 != r1) goto L65
        L64:
            return r1
        L65:
            return r6
        L66:
            boolean r6 = r8 instanceof com.aliexpress.aer.login.data.repositories.AbstractC5708w.a
            if (r6 == 0) goto L7a
            com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$a$a r6 = new com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$a$a
            com.aliexpress.aer.login.data.repositories.w$a r8 = (com.aliexpress.aer.login.data.repositories.AbstractC5708w.a) r8
            java.lang.Integer r7 = r8.m23009a()
            java.lang.String r8 = r8.m23010b()
            r6.<init>(r7, r8)
            return r6
        L7a:
            boolean r6 = r8 instanceof com.aliexpress.aer.login.data.repositories.AbstractC5708w.f
            if (r6 == 0) goto L8e
            com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$a$e r6 = new com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$a$e
            com.aliexpress.aer.login.data.repositories.w$f r8 = (com.aliexpress.aer.login.data.repositories.AbstractC5708w.f) r8
            java.lang.Integer r7 = r8.m23011a()
            java.lang.String r8 = r8.m23012b()
            r6.<init>(r7, r8)
            return r6
        L8e:
            boolean r6 = r8 instanceof com.aliexpress.aer.login.data.repositories.AbstractC5708w.e
            if (r6 == 0) goto L98
            com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$a$d r6 = new com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$a$d
            r6.<init>(r2, r4, r2)
            return r6
        L98:
            boolean r6 = r8 instanceof com.aliexpress.aer.login.data.repositories.AbstractC5708w.d
            if (r6 == 0) goto L9f
            com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$a$c r6 = com.aliexpress.aer.login.domain.LoginByEmailUseCase.AbstractC5713a.a.c.f19563b
            return r6
        L9f:
            boolean r6 = r8 instanceof com.aliexpress.aer.login.data.repositories.AbstractC5708w.b
            if (r6 == 0) goto La6
            com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$a$b r6 = com.aliexpress.aer.login.domain.LoginByEmailUseCase.AbstractC5713a.a.b.f19562b
            return r6
        La6:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.LoginByEmailUseCase.m23041e(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23042f(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody.ProcessType r14, java.lang.String r15, java.lang.String r16, kotlin.coroutines.Continuation r17) {
        /*
            r13 = this;
            r0 = r17
            boolean r1 = r0 instanceof com.aliexpress.aer.login.domain.LoginByEmailUseCase$initProcess$1
            if (r1 == 0) goto L16
            r1 = r0
            com.aliexpress.aer.login.domain.LoginByEmailUseCase$initProcess$1 r1 = (com.aliexpress.aer.login.domain.LoginByEmailUseCase$initProcess$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
        L14:
            r9 = r1
            goto L1c
        L16:
            com.aliexpress.aer.login.domain.LoginByEmailUseCase$initProcess$1 r1 = new com.aliexpress.aer.login.domain.LoginByEmailUseCase$initProcess$1
            r1.<init>(r13, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r9.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r9.label
            r12 = 2
            r3 = 1
            if (r2 == 0) goto L44
            if (r2 == r3) goto L38
            if (r2 != r12) goto L30
            kotlin.ResultKt.throwOnFailure(r0)
            return r0
        L30:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L38:
            java.lang.Object r14 = r9.L$1
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r15 = r9.L$0
            java.lang.String r15 = (java.lang.String) r15
            kotlin.ResultKt.throwOnFailure(r0)
            goto L62
        L44:
            kotlin.ResultKt.throwOnFailure(r0)
            com.aliexpress.aer.login.domain.ProcessUseCase r2 = r13.f19556i
            r9.L$0 = r15
            r5 = r16
            r9.L$1 = r5
            r9.label = r3
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = 56
            r11 = 0
            r3 = r14
            r4 = r15
            java.lang.Object r0 = com.aliexpress.aer.login.domain.ProcessUseCase.m23123u(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r0 != r1) goto L60
            goto L75
        L60:
            r14 = r16
        L62:
            com.aliexpress.aer.login.domain.ProcessUseCase$a r0 = (com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a) r0
            boolean r2 = r0 instanceof com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.g
            r3 = 0
            if (r2 == 0) goto L77
            r9.L$0 = r3
            r9.L$1 = r3
            r9.label = r12
            java.lang.Object r14 = r13.m23041e(r15, r14, r9)
            if (r14 != r1) goto L76
        L75:
            return r1
        L76:
            return r14
        L77:
            boolean r14 = r0 instanceof com.aliexpress.aer.login.domain.ProcessUseCase.AbstractC5719a.f
            if (r14 == 0) goto L82
            com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$a$e r14 = new com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$a$e
            r15 = 3
            r14.<init>(r3, r3, r15, r3)
            return r14
        L82:
            com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$a$c r14 = com.aliexpress.aer.login.domain.LoginByEmailUseCase.AbstractC5713a.a.c.f19563b
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.LoginByEmailUseCase.m23042f(com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessType, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
