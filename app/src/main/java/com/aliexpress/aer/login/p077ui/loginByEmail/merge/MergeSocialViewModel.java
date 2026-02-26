package com.aliexpress.aer.login.p077ui.loginByEmail.merge;

import androidx.view.AbstractC2167p0;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase;
import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import com.aliexpress.aer.login.data.repositories.InterfaceC5684h0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5698o0;
import com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess;
import com.aliexpress.aer.login.domain.LoginByEmailUseCase;
import com.aliexpress.aer.login.domain.LoginBySnsUseCase;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.C6454m;
import com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.AccountUiModel;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5996c0;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6767n;
import com.aliexpress.aer.login.tools.EntrySource;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.dto.ResendCodeData;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.aer.login.tools.dto.VerificationChannelKt;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import fk.C14505a;
import fk.C14506b;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import p191el.C14268a;
import p191el.C14269b;
import p301ik.InterfaceC15406a;

/* loaded from: classes4.dex */
public final class MergeSocialViewModel extends BaseLoginByEmailViewModel implements InterfaceC6767n {

    /* renamed from: A */
    public String f20256A;

    /* renamed from: B */
    public Credential.Phone f20257B;

    /* renamed from: C */
    public String f20258C;

    /* renamed from: D */
    public String f20259D;

    /* renamed from: E */
    public String f20260E;

    /* renamed from: F */
    public LoginMethod f20261F;

    /* renamed from: G */
    public LoginMethod.Social f20262G;

    /* renamed from: H */
    public AccountUiModel[] f20263H;

    /* renamed from: I */
    public String f20264I;

    /* renamed from: J */
    public final Map f20265J;

    /* renamed from: K */
    public final List f20266K;

    /* renamed from: p */
    public final InterfaceC5684h0 f20267p;

    /* renamed from: q */
    public final InterfaceC5688j0 f20268q;

    /* renamed from: r */
    public final LoginBySnsUseCase f20269r;

    /* renamed from: s */
    public final PhoneInitUseCase f20270s;

    /* renamed from: t */
    public final InterfaceC5698o0 f20271t;

    /* renamed from: u */
    public final SetupAuthorizedUserAdultInfoUseCase f20272u;

    /* renamed from: v */
    public final ExecuteOnAuthSuccess f20273v;

    /* renamed from: w */
    public final InterfaceC5997d f20274w;

    /* renamed from: x */
    public final InterfaceC5996c0 f20275x;

    /* renamed from: y */
    public final C6454m f20276y;

    /* renamed from: z */
    public String f20277z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MergeSocialViewModel(InterfaceC5684h0 snsBindRepository, LoginByEmailUseCase loginByEmailUseCase, InterfaceC5688j0 socialLocalRepository, LoginBySnsUseCase loginBySnsUseCase, C5786a saveLocalUserDataUseCase, PhoneInitUseCase phoneInitUseCase, ProcessUseCase processUseCase, InterfaceC5698o0 userAuthInfoRepository, SetupAuthorizedUserAdultInfoUseCase setupAuthorizedUserAdultInfoUseCase, ExecuteOnAuthSuccess executeOnAuthSuccess, InterfaceC5997d analytics) {
        super(processUseCase, loginByEmailUseCase, saveLocalUserDataUseCase, analytics, "Login", null, 32, null);
        Intrinsics.checkNotNullParameter(snsBindRepository, "snsBindRepository");
        Intrinsics.checkNotNullParameter(loginByEmailUseCase, "loginByEmailUseCase");
        Intrinsics.checkNotNullParameter(socialLocalRepository, "socialLocalRepository");
        Intrinsics.checkNotNullParameter(loginBySnsUseCase, "loginBySnsUseCase");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(phoneInitUseCase, "phoneInitUseCase");
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        Intrinsics.checkNotNullParameter(userAuthInfoRepository, "userAuthInfoRepository");
        Intrinsics.checkNotNullParameter(setupAuthorizedUserAdultInfoUseCase, "setupAuthorizedUserAdultInfoUseCase");
        Intrinsics.checkNotNullParameter(executeOnAuthSuccess, "executeOnAuthSuccess");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f20267p = snsBindRepository;
        this.f20268q = socialLocalRepository;
        this.f20269r = loginBySnsUseCase;
        this.f20270s = phoneInitUseCase;
        this.f20271t = userAuthInfoRepository;
        this.f20272u = setupAuthorizedUserAdultInfoUseCase;
        this.f20273v = executeOnAuthSuccess;
        this.f20274w = analytics;
        this.f20275x = new MergeSocialViewModel$viewProxy$1(this);
        this.f20276y = new C6454m(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.h0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MergeSocialViewModel.m24026p1(this.f20388a);
            }
        });
        this.f20277z = "";
        this.f20256A = "";
        this.f20258C = "";
        this.f20261F = LoginMethod.Email.f19754a;
        this.f20263H = new AccountUiModel[0];
        this.f20264I = "";
        this.f20265J = new LinkedHashMap();
        this.f20266K = CollectionsKt.listOf((Object[]) new String[]{"bx_moduleLogin_mergeSocial_passwordHint", "bx_moduleLogin_mergeSocial_forgotPassword", "bx_moduleLogin_mergeSocial_createNewAccount", "bx_moduleLogin_mergeSocial_facebook", "bx_moduleLogin_mergeSocial_google", "bx_moduleLogin_mergeSocial_mailRu", "bx_moduleLogin_mergeSocial_ok", "bx_moduleLogin_mergeSocial_tikTok", "bx_moduleLogin_mergeSocial_vk", "bx_moduleLogin_mergeSocial_yandex", "bx_moduleLogin_mergeSocial_loginButtonFormat", "bx_moduleLogin_snsBinding_phoneTitle", "bx_moduleLogin_snsBinding_emailTitle", "bx_moduleLogin_snsBinding_multiAccountTitle", "bx_moduleLogin_snsBinding_description_Android", "bx_moduleLogin_byEmail_errorPasswordIsBlank", "bx_moduleLogin_byEmail_errorPasswordIsWrong", "bx_moduleLogin_byEmail_passwordInputScreenTitle", "bx_moduleLogin_byEmail_loginButton", "bx_moduleLogin_byEmail_passwordInputScreenSubtitle"});
    }

    /* renamed from: Y0 */
    public static final Unit m24019Y0(ConfirmCodeParams confirmCodeParams, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53498w(confirmCodeParams);
        return Unit.INSTANCE;
    }

    /* renamed from: a1 */
    public static final Unit m24020a1(LoginBySnsUseCase.AbstractC5715a abstractC5715a, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LoginBySnsUseCase.AbstractC5715a.h hVar = (LoginBySnsUseCase.AbstractC5715a.h) abstractC5715a;
        it.mo15267y(hVar.m23078b(), hVar.m23077a());
        return Unit.INSTANCE;
    }

    /* renamed from: b1 */
    public static final Unit m24021b1(LoginBySnsUseCase.AbstractC5715a abstractC5715a, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((LoginBySnsUseCase.AbstractC5715a.d) abstractC5715a).m23073a().invoke(it);
        return Unit.INSTANCE;
    }

    /* renamed from: d1 */
    public static final Unit m24022d1(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* renamed from: g1 */
    public static final Unit m24023g1(String str, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53500z(str);
        return Unit.INSTANCE;
    }

    /* renamed from: j1 */
    public static final Unit m24024j1(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* renamed from: l1 */
    public static final Unit m24025l1(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: p1 */
    public static final Unit m24026p1(MergeSocialViewModel mergeSocialViewModel) {
        mergeSocialViewModel.f20274w.mo23872h(mergeSocialViewModel.m23541h0());
        return Unit.INSTANCE;
    }

    /* renamed from: s1 */
    private final void m24027s1(String str) {
        m24053r1(str);
        if (mo19562h().mo23562J() != null) {
            m23553y0();
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: D */
    public void mo24029D(final String restoreLink, LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(restoreLink, "restoreLink");
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20274w.mo24077d(m23541h0(), method, null, "Account blocked", this.f20261F);
        mo19562h().setLoading(false);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.j0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialViewModel.m24023g1(restoreLink, (InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: F */
    public void mo24030F(C14505a c14505a, LoginMethod.Social method) {
        LoginErrorInfo loginErrorInfoM51050a;
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20274w.mo24077d(m23541h0(), method, null, (c14505a == null || (loginErrorInfoM51050a = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a.err_msg, this.f20261F);
        mo19562h().setLoading(false);
        mo19562h().getDisplayUndefinedError().invoke();
    }

    /* renamed from: T0 */
    public final ConfirmCodeParams m24031T0(PhoneInitUseCase.AbstractC5717a.b bVar, Credential.Phone phone) {
        return new ConfirmCodeParams(phone, bVar.m23088e(), bVar.m23089f(), VerificationChannelKt.mapToLoginVerificationChannel(bVar.m23087d()), bVar.m23086c(), EntrySource.LOGIN, bVar.m23084a(), null, this.f20264I, 128, null);
    }

    /* renamed from: U0 */
    public final void m24032U0(Credential.Phone phone) {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new MergeSocialViewModel$executePhoneInit$1(this, phone, null), 3, null);
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public InterfaceC5996c0 mo19562h() {
        return this.f20275x;
    }

    /* renamed from: W0 */
    public final void m24034W0(PhoneInitUseCase.AbstractC5717a.a aVar) {
        mo19562h().getShowToastError().invoke(aVar.mo23083a());
    }

    /* renamed from: X0 */
    public final void m24035X0(PhoneInitUseCase.AbstractC5717a.b bVar, Credential.Phone phone) {
        this.f20265J.put(phone.getPhoneInfo().getPhoneNumber(), bVar);
        C14269b.f42110a.m50358c(phone.getPhoneInfo().getPhoneNumber(), bVar.m23086c());
        final ConfirmCodeParams confirmCodeParamsM24031T0 = m24031T0(bVar, phone);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialViewModel.m24019Y0(confirmCodeParamsM24031T0, (InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: Z0 */
    public final Object m24036Z0(final LoginBySnsUseCase.AbstractC5715a abstractC5715a, Continuation continuation) {
        Integer resendIntervalSec;
        if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.g) {
            Object objM24039c1 = m24039c1(((LoginBySnsUseCase.AbstractC5715a.g) abstractC5715a).m23076a(), continuation);
            return objM24039c1 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM24039c1 : Unit.INSTANCE;
        }
        if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.h) {
            C14268a c14268a = C14268a.f42108a;
            LoginBySnsUseCase.AbstractC5715a.h hVar = (LoginBySnsUseCase.AbstractC5715a.h) abstractC5715a;
            String strM23078b = hVar.m23078b();
            VerificationChannel channel = hVar.m23077a().getChannel();
            if (channel == null) {
                channel = VerificationChannel.CALL;
            }
            ResendCodeData resendCodeData = hVar.m23077a().getResendCodeData();
            c14268a.m50355e(strM23078b, channel, (resendCodeData == null || (resendIntervalSec = resendCodeData.getResendIntervalSec()) == null) ? 30 : resendIntervalSec.intValue());
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.e0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MergeSocialViewModel.m24020a1(abstractC5715a, (InterfaceC15406a) obj);
                }
            });
        } else if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.c) {
            mo19562h().setLoading(true);
            mo19562h().getExecuteLoginBySocial().invoke(((LoginBySnsUseCase.AbstractC5715a.c) abstractC5715a).m23072a(), null, Boxing.boxBoolean(true));
        } else if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.d) {
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.f0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MergeSocialViewModel.m24021b1(abstractC5715a, (InterfaceC15406a) obj);
                }
            });
        } else if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.b) {
            mo19562h().getShowToastError().invoke(((LoginBySnsUseCase.AbstractC5715a.b) abstractC5715a).mo23066a());
        } else {
            mo19562h().getDisplayUndefinedError().invoke();
        }
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: a */
    public void mo24037a() {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.k0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialViewModel.m24025l1((InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: b */
    public void mo24038b() {
        mo19562h().setLoading(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x01f7, code lost:
    
        if (r1.m19179e(r2) == r3) goto L116;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: c1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m24039c1(com.aliexpress.aer.login.data.models.TokenDataResult.Result r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByEmail.merge.MergeSocialViewModel.m24039c1(com.aliexpress.aer.login.data.models.TokenDataResult$Result, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: e1 */
    public final void m24040e1(Credential.Phone phone, LoginMethod.Social social, AccountUiModel[] accounts, String str, String str2, String flowSessionId) {
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        this.f20257B = phone;
        this.f20259D = str;
        this.f20260E = str2;
        this.f20262G = social;
        this.f20264I = flowSessionId;
        this.f20263H = accounts;
        m24041f1();
    }

    /* renamed from: f1 */
    public final void m24041f1() {
        mo19562h().mo23995S1(InterfaceC5996c0.a.b.f20301a);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new MergeSocialViewModel$loadTranslations$1(this, null), 3, null);
    }

    /* renamed from: h1 */
    public final void m24042h1() {
        if (this.f20264I.length() == 0) {
            mo19562h().setLoading(true);
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new MergeSocialViewModel$onCreateNewAccountClick$1(this, null), 3, null);
        } else {
            mo19562h().setLoading(true);
            mo19562h().getExecuteLoginBySocial().invoke(this.f20262G, this.f20264I, Boolean.FALSE);
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel
    /* renamed from: i0 */
    public String mo23542i0() {
        return this.f20277z;
    }

    /* renamed from: i1 */
    public final void m24043i1() {
        this.f20274w.mo23873u(m23541h0());
        m23552x0(mo23542i0());
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel
    /* renamed from: j0 */
    public String mo23543j0() {
        return this.f20256A;
    }

    /* renamed from: k1 */
    public final void m24044k1(String id2, String str, AccountUiModel.Phone phone) {
        Intrinsics.checkNotNullParameter(id2, "id");
        if (this.f20264I.length() == 0) {
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new MergeSocialViewModel$onLoginClick$1(this, id2, null), 3, null);
            return;
        }
        if (phone != null) {
            this.f20261F = LoginMethod.Phone.f19755a;
            if (phone.getCountryCode() == null || phone.getNumber() == null) {
                return;
            }
            m24032U0(new Credential.Phone(new Credential.Phone.PhoneInfo(phone.getCountryCode(), phone.getNumber()), phone.getFormattedPhone()));
            return;
        }
        this.f20261F = LoginMethod.Email.f19754a;
        if (str == null) {
            str = "";
        }
        m24052q1(str);
        this.f20258C = id2;
        this.f20274w.mo23871N(m23541h0());
        if (m23553y0()) {
            m23540g0();
        }
    }

    /* renamed from: m1 */
    public final void m24045m1(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        this.f20276y.m25206a(false);
        m23551w0();
        m24027s1(password);
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: n */
    public void mo24046n(LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20274w.mo24077d(m23541h0(), method, null, "User cancelled sns flow", this.f20261F);
        mo19562h().setLoading(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0066, code lost:
    
        if (super.mo23547n0(r6, r7, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel
    /* renamed from: n0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo23547n0(java.lang.String r6, com.aliexpress.aer.login.domain.LoginByEmailUseCase.AbstractC5713a.b r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.login.p077ui.loginByEmail.merge.MergeSocialViewModel$handleSuccess$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.login.ui.loginByEmail.merge.MergeSocialViewModel$handleSuccess$1 r0 = (com.aliexpress.aer.login.p077ui.loginByEmail.merge.MergeSocialViewModel$handleSuccess$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.loginByEmail.merge.MergeSocialViewModel$handleSuccess$1 r0 = new com.aliexpress.aer.login.ui.loginByEmail.merge.MergeSocialViewModel$handleSuccess$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r8)
            goto L69
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.L$1
            r7 = r6
            com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$b r7 = (com.aliexpress.aer.login.domain.LoginByEmailUseCase.AbstractC5713a.b) r7
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L55
        L41:
            kotlin.ResultKt.throwOnFailure(r8)
            com.aliexpress.aer.login.data.repositories.h0 r8 = r5.f20267p
            java.lang.String r2 = r5.f20264I
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = r8.mo22874a(r2, r0)
            if (r8 != r1) goto L55
            goto L68
        L55:
            com.aliexpress.aer.login.data.repositories.h0$a r8 = (com.aliexpress.aer.login.data.repositories.InterfaceC5684h0.a) r8
            boolean r2 = r8 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5684h0.a.b
            if (r2 == 0) goto L6c
            r8 = 0
            r0.L$0 = r8
            r0.L$1 = r8
            r0.label = r3
            java.lang.Object r6 = super.mo23547n0(r6, r7, r0)
            if (r6 != r1) goto L69
        L68:
            return r1
        L69:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L6c:
            boolean r6 = r8 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5684h0.a.AbstractC23582a.C23583a
            if (r6 == 0) goto L82
            com.aliexpress.aer.login.ui.loginByEmail.merge.c0 r6 = r5.mo19562h()
            kotlin.jvm.functions.Function1 r6 = r6.getShowToastError()
            com.aliexpress.aer.login.data.repositories.h0$a$a$a r8 = (com.aliexpress.aer.login.data.repositories.InterfaceC5684h0.a.AbstractC23582a.C23583a) r8
            java.lang.String r7 = r8.m22930a()
            r6.invoke(r7)
            goto L91
        L82:
            boolean r6 = r8 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5684h0.a.AbstractC23582a.b
            if (r6 == 0) goto L94
            com.aliexpress.aer.login.ui.loginByEmail.merge.c0 r6 = r5.mo19562h()
            kotlin.jvm.functions.Function0 r6 = r6.getDisplayUndefinedError()
            r6.invoke()
        L91:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L94:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByEmail.merge.MergeSocialViewModel.mo23547n0(java.lang.String, com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: n1 */
    public final void m24047n1() {
        this.f20276y.m25206a(true);
    }

    /* renamed from: o */
    public final void m24048o() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new MergeSocialViewModel$onBackClick$1(this, null), 3, null);
    }

    /* renamed from: o1 */
    public final void m24049o1() {
        m24041f1();
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: p */
    public void mo24050p(C14505a c14505a, LoginMethod.Social method) {
        LoginErrorInfo loginErrorInfoM51050a;
        Intrinsics.checkNotNullParameter(method, "method");
        InterfaceC5997d interfaceC5997d = this.f20274w;
        String strM23541h0 = m23541h0();
        String str = null;
        Boolean boolM51051b = c14505a != null ? c14505a.m51051b() : null;
        if (c14505a != null && (loginErrorInfoM51050a = c14505a.m51050a()) != null) {
            str = loginErrorInfoM51050a.err_msg;
        }
        interfaceC5997d.mo24077d(strM23541h0, method, boolM51051b, str, this.f20261F);
        mo19562h().setLoading(false);
        mo19562h().getDisplayUndefinedError().invoke();
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: q */
    public void mo24051q(C14506b c14506b, LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20274w.mo24078e(m23541h0(), method, c14506b != null ? c14506b.m51053b() : null, this.f20261F);
        this.f20268q.mo22944a(method);
        mo19562h().setLoading(false);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialViewModel.m24024j1((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: q1 */
    public void m24052q1(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f20277z = str;
    }

    /* renamed from: r1 */
    public void m24053r1(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f20256A = str;
    }
}
