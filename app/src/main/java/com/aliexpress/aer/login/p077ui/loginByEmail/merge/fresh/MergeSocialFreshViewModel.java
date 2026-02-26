package com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh;

import androidx.view.AbstractC2167p0;
import cl.AbstractC3707a;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase;
import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import com.aliexpress.aer.login.data.repositories.InterfaceC5684h0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5698o0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess;
import com.aliexpress.aer.login.domain.LoginByEmailUseCase;
import com.aliexpress.aer.login.domain.LoginBySnsUseCase;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.C6454m;
import com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailFreshViewModel;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.AccountUiModel;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5997d;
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
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p191el.C14268a;
import p191el.C14269b;
import p301ik.InterfaceC15406a;

/* loaded from: classes4.dex */
public final class MergeSocialFreshViewModel extends BaseLoginByEmailFreshViewModel implements InterfaceC6767n {

    /* renamed from: A */
    public LoginMethod f20324A;

    /* renamed from: B */
    public LoginMethod.Social f20325B;

    /* renamed from: C */
    public AccountUiModel[] f20326C;

    /* renamed from: D */
    public String f20327D;

    /* renamed from: E */
    public final Map f20328E;

    /* renamed from: F */
    public final C6454m f20329F;

    /* renamed from: l */
    public final InterfaceC5703r f20330l;

    /* renamed from: m */
    public final InterfaceC5684h0 f20331m;

    /* renamed from: n */
    public final InterfaceC5688j0 f20332n;

    /* renamed from: o */
    public final LoginBySnsUseCase f20333o;

    /* renamed from: p */
    public final PhoneInitUseCase f20334p;

    /* renamed from: q */
    public final InterfaceC5698o0 f20335q;

    /* renamed from: r */
    public final SetupAuthorizedUserAdultInfoUseCase f20336r;

    /* renamed from: s */
    public final ExecuteOnAuthSuccess f20337s;

    /* renamed from: t */
    public final InterfaceC5997d f20338t;

    /* renamed from: u */
    public String f20339u;

    /* renamed from: v */
    public String f20340v;

    /* renamed from: w */
    public Credential.Phone f20341w;

    /* renamed from: x */
    public String f20342x;

    /* renamed from: y */
    public String f20343y;

    /* renamed from: z */
    public String f20344z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MergeSocialFreshViewModel(InterfaceC5703r layoutRepository, InterfaceC5684h0 snsBindRepository, InterfaceC5688j0 socialLocalRepository, LoginBySnsUseCase loginBySnsUseCase, LoginByEmailUseCase loginByEmailUseCase, C5786a saveLocalUserDataUseCase, PhoneInitUseCase phoneInitUseCase, ProcessUseCase processUseCase, InterfaceC5698o0 userAuthInfoRepository, SetupAuthorizedUserAdultInfoUseCase setupAuthorizedUserAdultInfoUseCase, ExecuteOnAuthSuccess executeOnAuthSuccess, InterfaceC5997d analytics) {
        super(processUseCase, loginByEmailUseCase, saveLocalUserDataUseCase, analytics, "Login", null, 32, null);
        Intrinsics.checkNotNullParameter(layoutRepository, "layoutRepository");
        Intrinsics.checkNotNullParameter(snsBindRepository, "snsBindRepository");
        Intrinsics.checkNotNullParameter(socialLocalRepository, "socialLocalRepository");
        Intrinsics.checkNotNullParameter(loginBySnsUseCase, "loginBySnsUseCase");
        Intrinsics.checkNotNullParameter(loginByEmailUseCase, "loginByEmailUseCase");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(phoneInitUseCase, "phoneInitUseCase");
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        Intrinsics.checkNotNullParameter(userAuthInfoRepository, "userAuthInfoRepository");
        Intrinsics.checkNotNullParameter(setupAuthorizedUserAdultInfoUseCase, "setupAuthorizedUserAdultInfoUseCase");
        Intrinsics.checkNotNullParameter(executeOnAuthSuccess, "executeOnAuthSuccess");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f20330l = layoutRepository;
        this.f20331m = snsBindRepository;
        this.f20332n = socialLocalRepository;
        this.f20333o = loginBySnsUseCase;
        this.f20334p = phoneInitUseCase;
        this.f20335q = userAuthInfoRepository;
        this.f20336r = setupAuthorizedUserAdultInfoUseCase;
        this.f20337s = executeOnAuthSuccess;
        this.f20338t = analytics;
        this.f20339u = "";
        this.f20340v = "";
        this.f20342x = "";
        this.f20324A = LoginMethod.Email.f19754a;
        this.f20326C = new AccountUiModel[0];
        this.f20327D = "";
        this.f20328E = new LinkedHashMap();
        this.f20329F = new C6454m(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MergeSocialFreshViewModel.m24127W0(this.f20372a);
            }
        });
    }

    /* renamed from: B0 */
    private final ConfirmCodeParams m24115B0(PhoneInitUseCase.AbstractC5717a.b bVar, Credential.Phone phone) {
        return new ConfirmCodeParams(phone, bVar.m23088e(), bVar.m23089f(), VerificationChannelKt.mapToLoginVerificationChannel(bVar.m23087d()), bVar.m23086c(), EntrySource.LOGIN, bVar.m23084a(), null, this.f20327D, 128, null);
    }

    /* renamed from: C0 */
    private final void m24116C0(Credential.Phone phone) {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new MergeSocialFreshViewModel$executePhoneInit$1(this, phone, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E0 */
    public final void m24117E0(PhoneInitUseCase.AbstractC5717a.b bVar, Credential.Phone phone) {
        this.f20328E.put(phone.getPhoneInfo().getPhoneNumber(), bVar);
        C14269b.f42110a.m50358c(phone.getPhoneInfo().getPhoneNumber(), bVar.m23086c());
        final ConfirmCodeParams confirmCodeParamsM24115B0 = m24115B0(bVar, phone);
        m23518W(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialFreshViewModel.m24118F0(confirmCodeParamsM24115B0, (InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: F0 */
    public static final Unit m24118F0(ConfirmCodeParams confirmCodeParams, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53498w(confirmCodeParams);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G0 */
    public final Object m24119G0(final LoginBySnsUseCase.AbstractC5715a abstractC5715a, Continuation continuation) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Integer resendIntervalSec;
        if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.g) {
            Object objM24122J0 = m24122J0(((LoginBySnsUseCase.AbstractC5715a.g) abstractC5715a).m23076a(), continuation);
            return objM24122J0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM24122J0 : Unit.INSTANCE;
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
            m23518W(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MergeSocialFreshViewModel.m24120H0(abstractC5715a, (InterfaceC15406a) obj);
                }
            });
        } else if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.c) {
            InterfaceC18369w0 interfaceC18369w0M23525d0 = m23525d0();
            do {
                value4 = interfaceC18369w0M23525d0.getValue();
            } while (!interfaceC18369w0M23525d0.mo58754e(value4, LoginByEmailUiState.m23569b((LoginByEmailUiState) value4, null, true, false, null, null, new LoginByEmailUiState.C5860a(((LoginBySnsUseCase.AbstractC5715a.c) abstractC5715a).m23072a(), null, true), null, null, null, 477, null)));
        } else if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.d) {
            m23518W(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MergeSocialFreshViewModel.m24121I0(abstractC5715a, (InterfaceC15406a) obj);
                }
            });
        } else if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.b) {
            InterfaceC18369w0 interfaceC18369w0M23525d02 = m23525d0();
            do {
                value3 = interfaceC18369w0M23525d02.getValue();
            } while (!interfaceC18369w0M23525d02.mo58754e(value3, LoginByEmailUiState.m23569b((LoginByEmailUiState) value3, null, false, false, null, new LoginByEmailUiState.AbstractC5861b.a(((LoginBySnsUseCase.AbstractC5715a.b) abstractC5715a).mo23066a()), null, null, null, null, 495, null)));
        } else if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.f) {
            InterfaceC18369w0 interfaceC18369w0M23525d03 = m23525d0();
            do {
                value2 = interfaceC18369w0M23525d03.getValue();
            } while (!interfaceC18369w0M23525d03.mo58754e(value2, LoginByEmailUiState.m23569b((LoginByEmailUiState) value2, null, false, false, null, new LoginByEmailUiState.AbstractC5861b.a(((LoginBySnsUseCase.AbstractC5715a.f) abstractC5715a).m23075b()), null, null, null, null, 495, null)));
        } else {
            InterfaceC18369w0 interfaceC18369w0M23525d04 = m23525d0();
            do {
                value = interfaceC18369w0M23525d04.getValue();
            } while (!interfaceC18369w0M23525d04.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, false, false, null, new LoginByEmailUiState.AbstractC5861b.a(null), null, null, null, null, 495, null)));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H0 */
    public static final Unit m24120H0(LoginBySnsUseCase.AbstractC5715a abstractC5715a, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LoginBySnsUseCase.AbstractC5715a.h hVar = (LoginBySnsUseCase.AbstractC5715a.h) abstractC5715a;
        it.mo15267y(hVar.m23078b(), hVar.m23077a());
        return Unit.INSTANCE;
    }

    /* renamed from: I0 */
    public static final Unit m24121I0(LoginBySnsUseCase.AbstractC5715a abstractC5715a, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((LoginBySnsUseCase.AbstractC5715a.d) abstractC5715a).m23073a().invoke(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01f7, code lost:
    
        if (r1.m19179e(r2) == r3) goto L116;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: J0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m24122J0(com.aliexpress.aer.login.data.models.TokenDataResult.Result r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh.MergeSocialFreshViewModel.m24122J0(com.aliexpress.aer.login.data.models.TokenDataResult$Result, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: K0 */
    public static final Unit m24123K0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* renamed from: N0 */
    public static final Unit m24124N0(String str, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53500z(str);
        return Unit.INSTANCE;
    }

    /* renamed from: Q0 */
    public static final Unit m24125Q0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* renamed from: S0 */
    public static final Unit m24126S0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: W0 */
    public static final Unit m24127W0(MergeSocialFreshViewModel mergeSocialFreshViewModel) {
        mergeSocialFreshViewModel.f20338t.mo23872h(mergeSocialFreshViewModel.m23519X());
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: D */
    public void mo24029D(final String restoreLink, LoginMethod.Social method) {
        Object value;
        Intrinsics.checkNotNullParameter(restoreLink, "restoreLink");
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20338t.mo24077d(m23519X(), method, null, "Account blocked", this.f20324A);
        InterfaceC18369w0 interfaceC18369w0M23525d0 = m23525d0();
        do {
            value = interfaceC18369w0M23525d0.getValue();
        } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, false, false, null, null, null, null, null, null, 509, null)));
        m23518W(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialFreshViewModel.m24124N0(restoreLink, (InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: F */
    public void mo24030F(C14505a c14505a, LoginMethod.Social method) {
        Object value;
        LoginErrorInfo loginErrorInfoM51050a;
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20338t.mo24077d(m23519X(), method, null, (c14505a == null || (loginErrorInfoM51050a = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a.err_msg, this.f20324A);
        InterfaceC18369w0 interfaceC18369w0M23525d0 = m23525d0();
        do {
            value = interfaceC18369w0M23525d0.getValue();
        } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, false, false, null, new LoginByEmailUiState.AbstractC5861b.a(null), null, null, null, null, 493, null)));
    }

    /* renamed from: L0 */
    public final void m24143L0(Credential.Phone phone, LoginMethod.Social social, AccountUiModel[] accounts, String str, String str2, String flowSessionId) {
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        this.f20341w = phone;
        this.f20343y = str;
        this.f20344z = str2;
        this.f20325B = social;
        this.f20327D = flowSessionId;
        this.f20326C = accounts;
    }

    /* renamed from: M0 */
    public final void m24144M0(String str) {
        Object value;
        if (str == null) {
            return;
        }
        m24151X0(str);
        InterfaceC18369w0 interfaceC18369w0M23525d0 = m23525d0();
        do {
            value = interfaceC18369w0M23525d0.getValue();
        } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, LoginByEmailUiState.ScreenState.LOADING, false, false, null, null, null, null, null, null, 510, null)));
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new MergeSocialFreshViewModel$loadLayout$2(this, str, null), 3, null);
    }

    /* renamed from: O0 */
    public final void m24145O0() {
        Object value;
        Object value2;
        Object value3;
        if (this.f20327D.length() == 0) {
            InterfaceC18369w0 interfaceC18369w0M23525d0 = m23525d0();
            do {
                value3 = interfaceC18369w0M23525d0.getValue();
            } while (!interfaceC18369w0M23525d0.mo58754e(value3, LoginByEmailUiState.m23569b((LoginByEmailUiState) value3, null, true, false, null, null, null, null, null, null, 509, null)));
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new MergeSocialFreshViewModel$onCreateNewAccountClick$2(this, null), 3, null);
            return;
        }
        InterfaceC18369w0 interfaceC18369w0M23525d02 = m23525d0();
        do {
            value = interfaceC18369w0M23525d02.getValue();
        } while (!interfaceC18369w0M23525d02.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, true, false, null, null, null, null, null, null, 509, null)));
        InterfaceC18369w0 interfaceC18369w0M23525d03 = m23525d0();
        do {
            value2 = interfaceC18369w0M23525d03.getValue();
        } while (!interfaceC18369w0M23525d03.mo58754e(value2, LoginByEmailUiState.m23569b((LoginByEmailUiState) value2, null, false, false, null, null, new LoginByEmailUiState.C5860a(this.f20325B, this.f20327D, false, 4, null), null, null, null, 479, null)));
    }

    /* renamed from: P0 */
    public final void m24146P0() {
        this.f20338t.mo23873u(m23519X());
        m23527k0(mo23520Y());
    }

    /* renamed from: R0 */
    public final void m24147R0(String id2, String str, AccountUiModel.Phone phone) {
        Object value;
        Intrinsics.checkNotNullParameter(id2, "id");
        if (this.f20327D.length() == 0) {
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new MergeSocialFreshViewModel$onLoginClick$1(this, id2, null), 3, null);
            return;
        }
        if (phone != null) {
            this.f20324A = LoginMethod.Phone.f19755a;
            if (phone.getCountryCode() == null || phone.getNumber() == null) {
                return;
            }
            m24116C0(new Credential.Phone(new Credential.Phone.PhoneInfo(phone.getCountryCode(), phone.getNumber()), phone.getFormattedPhone()));
            return;
        }
        this.f20324A = LoginMethod.Email.f19754a;
        if (str == null) {
            str = "";
        }
        m24151X0(str);
        this.f20342x = id2;
        this.f20338t.mo23871N(m23519X());
        if (!StringsKt.isBlank(mo23521Z())) {
            m23517V();
            return;
        }
        InterfaceC18369w0 interfaceC18369w0M23525d0 = m23525d0();
        do {
            value = interfaceC18369w0M23525d0.getValue();
        } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, false, false, AbstractC3707a.a.f12635a, null, null, null, null, null, SecExceptionCode.SEC_ERROR_DYN_STORE_GET_SYS_PROPERTIES_FAILED, null)));
    }

    /* renamed from: T0 */
    public final void m24148T0(String password) {
        Object value;
        Intrinsics.checkNotNullParameter(password, "password");
        m24152Y0(password);
        InterfaceC18369w0 interfaceC18369w0M23525d0 = m23525d0();
        do {
            value = interfaceC18369w0M23525d0.getValue();
        } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, false, false, null, null, null, null, null, null, SecExceptionCode.SEC_ERROR_DYN_STORE_GET_SYS_PROPERTIES_FAILED, null)));
        this.f20329F.m25206a(false);
    }

    /* renamed from: U0 */
    public final void m24149U0() {
        this.f20329F.m25206a(true);
    }

    /* renamed from: V0 */
    public final void m24150V0() {
        m24144M0(mo23520Y());
    }

    /* renamed from: X0 */
    public void m24151X0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f20339u = str;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailFreshViewModel
    /* renamed from: Y */
    public String mo23520Y() {
        return this.f20339u;
    }

    /* renamed from: Y0 */
    public void m24152Y0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f20340v = str;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailFreshViewModel
    /* renamed from: Z */
    public String mo23521Z() {
        return this.f20340v;
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: a */
    public void mo24037a() {
        m23518W(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialFreshViewModel.m24126S0((InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: b */
    public void mo24038b() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0M23525d0 = m23525d0();
        do {
            value = interfaceC18369w0M23525d0.getValue();
        } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, true, false, null, null, null, null, null, null, 509, null)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        if (super.mo23526e0(r6, r4, r2) == r3) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailFreshViewModel
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo23526e0(java.lang.String r22, com.aliexpress.aer.login.domain.LoginByEmailUseCase.AbstractC5713a.b r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh.MergeSocialFreshViewModel.mo23526e0(java.lang.String, com.aliexpress.aer.login.domain.LoginByEmailUseCase$a$b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: n */
    public void mo24046n(LoginMethod.Social method) {
        Object value;
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20338t.mo24077d(m23519X(), method, null, "User cancelled sns flow", this.f20324A);
        InterfaceC18369w0 interfaceC18369w0M23525d0 = m23525d0();
        do {
            value = interfaceC18369w0M23525d0.getValue();
        } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, false, false, null, null, null, null, null, null, 509, null)));
    }

    /* renamed from: o */
    public final void m24153o() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new MergeSocialFreshViewModel$onBackClick$1(this, null), 3, null);
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: p */
    public void mo24050p(C14505a c14505a, LoginMethod.Social method) {
        Object value;
        LoginErrorInfo loginErrorInfoM51050a;
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20338t.mo24077d(m23519X(), method, c14505a != null ? c14505a.m51051b() : null, (c14505a == null || (loginErrorInfoM51050a = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a.err_msg, this.f20324A);
        InterfaceC18369w0 interfaceC18369w0M23525d0 = m23525d0();
        do {
            value = interfaceC18369w0M23525d0.getValue();
        } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, false, false, null, new LoginByEmailUiState.AbstractC5861b.a(null), null, null, null, null, 493, null)));
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: q */
    public void mo24051q(C14506b c14506b, LoginMethod.Social method) {
        Object value;
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20338t.mo24078e(m23519X(), method, c14506b != null ? c14506b.m51053b() : null, this.f20324A);
        this.f20332n.mo22944a(method);
        InterfaceC18369w0 interfaceC18369w0M23525d0 = m23525d0();
        do {
            value = interfaceC18369w0M23525d0.getValue();
        } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, false, false, null, null, null, null, null, null, 509, null)));
        m23518W(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MergeSocialFreshViewModel.m24125Q0((InterfaceC15406a) obj);
            }
        });
    }
}
