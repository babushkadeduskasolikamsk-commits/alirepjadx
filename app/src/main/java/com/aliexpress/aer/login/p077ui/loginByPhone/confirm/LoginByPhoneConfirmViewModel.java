package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import com.alibaba.aliexpress.masonry.track.InterfaceC4085d;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.models.SignInType;
import com.aliexpress.aer.login.data.models.SnsProfile;
import com.aliexpress.aer.login.data.models.SuggestedAccount;
import com.aliexpress.aer.login.data.repositories.C5700p0;
import com.aliexpress.aer.login.data.repositories.EntryByPhoneGetSuggestedAccountRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.EntryByPhoneLoginRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.EntryByPhoneRegisterRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.EntryByPhoneVerifyRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.InterfaceC5684h0;
import com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.PhoneBindRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.SnsBindRepositoryImpl;
import com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess;
import com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.domain.RegisterPhoneUseCase;
import com.aliexpress.aer.login.p077ui.login.LoginActivity;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.AbstractC6289a;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.AbstractC6327m1;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainGroup;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.EntrySource;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import com.aliexpress.aer.login.tools.data.repositories.ProcessRepositoryImpl;
import com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl;
import com.aliexpress.aer.login.tools.data.repositories.VerificationResendCodeRepositoryImpl;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannel;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannelKt;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.aer.login.tools.dto.VerificationChannelKt;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import p191el.C14269b;
import p301ik.InterfaceC15406a;
import p334ji.AbstractC17521a;
import p483p3.AbstractC20042a;
import p811zc.C23389d;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.controls.VerificationController;

/* loaded from: classes4.dex */
public final class LoginByPhoneConfirmViewModel extends AbstractC17521a {

    /* renamed from: u */
    public static final C6285a f20805u = new C6285a(null);

    /* renamed from: v */
    public static final List f20806v = CollectionsKt.listOf("There is something wrong with the upstream services!");

    /* renamed from: i */
    public final PhoneVerifyLoginUseCase f20807i;

    /* renamed from: j */
    public final InterfaceC5769n f20808j;

    /* renamed from: k */
    public final InterfaceC5684h0 f20809k;

    /* renamed from: l */
    public final RegisterPhoneUseCase f20810l;

    /* renamed from: m */
    public final InterfaceC6292b f20811m;

    /* renamed from: n */
    public final C5786a f20812n;

    /* renamed from: o */
    public final VerificationController f20813o;

    /* renamed from: p */
    public final InterfaceC6335q0 f20814p;

    /* renamed from: q */
    public CharSequence f20815q;

    /* renamed from: r */
    public LoginVerificationChannel f20816r;

    /* renamed from: s */
    public final List f20817s;

    /* renamed from: t */
    public ConfirmCodeParams f20818t;

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$a */
    public static final class C6285a {
        public /* synthetic */ C6285a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C6285a() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$b */
    public static final class C6286b implements C2169q0.b {

        /* renamed from: a */
        public final LoginActivity f20819a;

        /* renamed from: b */
        public final InterfaceC6292b f20820b;

        public C6286b(LoginActivity activity, InterfaceC6292b analytics) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.f20819a = activity;
            this.f20820b = analytics;
        }

        @Override // androidx.view.C2169q0.b
        public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
            return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
        }

        @Override // androidx.view.C2169q0.b
        public AbstractC2165o0 create(Class modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            C4603d.a aVar = C4603d.f16735t;
            EntryByPhoneVerifyRepositoryImpl entryByPhoneVerifyRepositoryImpl = new EntryByPhoneVerifyRepositoryImpl(aVar.m19293p());
            EntryByPhoneLoginRepositoryImpl entryByPhoneLoginRepositoryImpl = new EntryByPhoneLoginRepositoryImpl(aVar.m19293p());
            C5700p0 c5700p0 = new C5700p0();
            EntryByPhoneGetSuggestedAccountRepositoryImpl entryByPhoneGetSuggestedAccountRepositoryImpl = new EntryByPhoneGetSuggestedAccountRepositoryImpl(aVar.m19293p());
            C5753d c5753d = C5753d.f19763a;
            C5786a c5786aM23205e = c5753d.m23205e();
            ExecuteOnAuthSuccess executeOnAuthSuccess = new ExecuteOnAuthSuccess();
            ProcessRepositoryImpl processRepositoryImpl = new ProcessRepositoryImpl(aVar.m19293p());
            LoginByTokenRepositoryImpl loginByTokenRepositoryImpl = new LoginByTokenRepositoryImpl(this.f20819a, aVar.m19293p());
            C5700p0 c5700p02 = new C5700p0();
            ExecuteOnAuthSuccess executeOnAuthSuccess2 = new ExecuteOnAuthSuccess();
            C5786a c5786aM23205e2 = c5753d.m23205e();
            LoginBySocialRepositoryImpl loginBySocialRepositoryImpl = new LoginBySocialRepositoryImpl(this.f20819a, aVar.m19293p());
            VerificationByPhoneInitRepositoryImpl verificationByPhoneInitRepositoryImpl = new VerificationByPhoneInitRepositoryImpl(aVar.m19293p());
            PhoneBindRepositoryImpl phoneBindRepositoryImpl = new PhoneBindRepositoryImpl(aVar.m19293p());
            C23389d c23389d = C23389d.f69684a;
            PhoneVerifyLoginUseCase phoneVerifyLoginUseCase = new PhoneVerifyLoginUseCase(entryByPhoneVerifyRepositoryImpl, entryByPhoneLoginRepositoryImpl, entryByPhoneGetSuggestedAccountRepositoryImpl, c5700p0, c5786aM23205e, new ProcessUseCase(c5786aM23205e2, c5700p02, processRepositoryImpl, loginByTokenRepositoryImpl, loginBySocialRepositoryImpl, verificationByPhoneInitRepositoryImpl, phoneBindRepositoryImpl, c23389d.m74026i(), executeOnAuthSuccess2), c23389d.m74026i(), executeOnAuthSuccess);
            VerificationResendCodeRepositoryImpl verificationResendCodeRepositoryImpl = new VerificationResendCodeRepositoryImpl(aVar.m19293p());
            SnsBindRepositoryImpl snsBindRepositoryImpl = new SnsBindRepositoryImpl(aVar.m19293p());
            InterfaceC6292b interfaceC6292b = this.f20820b;
            EntryByPhoneRegisterRepositoryImpl entryByPhoneRegisterRepositoryImpl = new EntryByPhoneRegisterRepositoryImpl(aVar.m19293p());
            C5700p0 c5700p03 = new C5700p0();
            C5786a c5786aM23205e3 = c5753d.m23205e();
            ExecuteOnAuthSuccess executeOnAuthSuccess3 = new ExecuteOnAuthSuccess();
            ProcessRepositoryImpl processRepositoryImpl2 = new ProcessRepositoryImpl(aVar.m19293p());
            LoginByTokenRepositoryImpl loginByTokenRepositoryImpl2 = new LoginByTokenRepositoryImpl(this.f20819a, aVar.m19293p());
            return new LoginByPhoneConfirmViewModel(phoneVerifyLoginUseCase, verificationResendCodeRepositoryImpl, snsBindRepositoryImpl, new RegisterPhoneUseCase(entryByPhoneRegisterRepositoryImpl, c5700p03, c5786aM23205e3, executeOnAuthSuccess3, new ProcessUseCase(c5753d.m23205e(), new C5700p0(), processRepositoryImpl2, loginByTokenRepositoryImpl2, new LoginBySocialRepositoryImpl(this.f20819a, aVar.m19293p()), new VerificationByPhoneInitRepositoryImpl(aVar.m19293p()), new PhoneBindRepositoryImpl(aVar.m19293p()), c23389d.m74026i(), new ExecuteOnAuthSuccess()), c23389d.m74026i()), interfaceC6292b, c5753d.m23205e(), C5753d.m23204h());
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$c */
    public /* synthetic */ class C6287c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20821a;

        static {
            int[] iArr = new int[EntrySource.values().length];
            try {
                iArr[EntrySource.LOGIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntrySource.REGISTRATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f20821a = iArr;
        }
    }

    public LoginByPhoneConfirmViewModel(PhoneVerifyLoginUseCase phoneVerifyLoginUseCase, InterfaceC5769n verificationResendCodeRepository, InterfaceC5684h0 snsBindRepository, RegisterPhoneUseCase registerPhoneUseCase, InterfaceC6292b analytics, C5786a saveLocalUserDataUseCase, VerificationController libverifyController) {
        Intrinsics.checkNotNullParameter(phoneVerifyLoginUseCase, "phoneVerifyLoginUseCase");
        Intrinsics.checkNotNullParameter(verificationResendCodeRepository, "verificationResendCodeRepository");
        Intrinsics.checkNotNullParameter(snsBindRepository, "snsBindRepository");
        Intrinsics.checkNotNullParameter(registerPhoneUseCase, "registerPhoneUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(libverifyController, "libverifyController");
        this.f20807i = phoneVerifyLoginUseCase;
        this.f20808j = verificationResendCodeRepository;
        this.f20809k = snsBindRepository;
        this.f20810l = registerPhoneUseCase;
        this.f20811m = analytics;
        this.f20812n = saveLocalUserDataUseCase;
        this.f20813o = libverifyController;
        this.f20814p = new LoginByPhoneConfirmViewModel$viewProxy$1(this);
        this.f20815q = "";
        this.f20816r = LoginVerificationChannel.CALL;
        this.f20817s = CollectionsKt.listOf((Object[]) new String[]{"bx_moduleLogin_byPhoneConfirmCode_descriptionWithPhone", "bx_moduleLogin_phoneVerification_enterCode", "bx_moduleLogin_phoneVerification_requestCall", "bx_moduleLogin_phoneVerification_requestCallAgainAfter", "bx_moduleLogin_phoneVerification_requestSMS", "bx_moduleLogin_byPhoneConfirmCode_title", "bx_moduleLogin_byPhoneConfirmCode_requestAgain", "bx_moduleLogin_byPhoneConfirmCode_requestAgainAfter", "bx_moduleLogin_phoneVerification_requestCodeByCall", "bx_moduleLogin_errorNetwork", "bx_moduleLogin_byPhoneConfirmCode_title", "bx_moduleLogin_phoneVerification_enterCodeDescription"});
        m24818N0();
    }

    /* renamed from: B0 */
    public static final Unit m24813B0(InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: F0 */
    public static final Unit m24814F0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* renamed from: H0 */
    public static final Unit m24815H0(LoginByPhoneConfirmViewModel loginByPhoneConfirmViewModel, InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        ConfirmCodeParams confirmCodeParams = loginByPhoneConfirmViewModel.f20818t;
        ConfirmCodeParams confirmCodeParams2 = null;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        Credential.Phone phone = confirmCodeParams.getPhone();
        ConfirmCodeParams confirmCodeParams3 = loginByPhoneConfirmViewModel.f20818t;
        if (confirmCodeParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        } else {
            confirmCodeParams2 = confirmCodeParams3;
        }
        navigator.mo53490h(new RegistrationParams(phone, confirmCodeParams2.getSafeTicket(), LoginVerificationChannelKt.toVerificationChannel(loginByPhoneConfirmViewModel.f20816r)));
        return Unit.INSTANCE;
    }

    /* renamed from: J0 */
    public static final Unit m24816J0(LoginByPhoneConfirmViewModel loginByPhoneConfirmViewModel, SuggestedAccount suggestedAccount, RegistrationParams registrationParams, InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        ConfirmCodeParams confirmCodeParams = loginByPhoneConfirmViewModel.f20818t;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        navigator.mo53487e(confirmCodeParams.getSafeTicket(), suggestedAccount, registrationParams);
        return Unit.INSTANCE;
    }

    /* renamed from: K0 */
    public static final Unit m24817K0(SuggestedAccount suggestedAccount, LoginByPhoneConfirmViewModel loginByPhoneConfirmViewModel, RegistrationParams registrationParams, InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        List<SnsProfile> snsProfiles = suggestedAccount.getSnsProfiles();
        ConfirmCodeParams confirmCodeParams = null;
        SnsProfile snsProfile = snsProfiles != null ? (SnsProfile) CollectionsKt.firstOrNull((List) snsProfiles) : null;
        ConfirmCodeParams confirmCodeParams2 = loginByPhoneConfirmViewModel.f20818t;
        if (confirmCodeParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        } else {
            confirmCodeParams = confirmCodeParams2;
        }
        navigator.mo53488f(snsProfile, confirmCodeParams.getSafeTicket(), registrationParams);
        return Unit.INSTANCE;
    }

    /* renamed from: N0 */
    private final void m24818N0() {
        mo19562h().mo24695N(InterfaceC6335q0.a.b.f20884a);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginByPhoneConfirmViewModel$loadTranslations$1(this, null), 3, null);
    }

    /* renamed from: V0 */
    private final void m24819V0() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginByPhoneConfirmViewModel$showKeyboard$1(this, null), 3, null);
    }

    /* renamed from: Y0 */
    public static final Unit m24820Y0(String str, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53500z(str);
        return Unit.INSTANCE;
    }

    /* renamed from: d1 */
    public static final Unit m24824d1(PhoneVerifyLoginUseCase.AbstractC5718a abstractC5718a, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((PhoneVerifyLoginUseCase.AbstractC5718a.b) abstractC5718a).m23107a().invoke(it);
        return Unit.INSTANCE;
    }

    /* renamed from: A0 */
    public final void m24840A0(PhoneVerifyLoginUseCase.AbstractC5718a.a.b bVar) {
        if (bVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b.C23621b) {
            m24863u0(null);
            return;
        }
        if (bVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b.AbstractC23618a.d) {
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.t0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginByPhoneConfirmViewModel.m24813B0((InterfaceC15406a) obj);
                }
            });
            return;
        }
        if (!(bVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b.AbstractC23618a.C23619a) && !(bVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b.AbstractC23618a.C23620b) && !(bVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b.AbstractC23618a.c) && !(bVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b.AbstractC23618a.e) && !(bVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b.c) && !(bVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b.d)) {
            throw new NoWhenBranchMatchedException();
        }
        m24863u0(null);
    }

    /* renamed from: C0 */
    public final void m24841C0(PhoneVerifyLoginUseCase.AbstractC5718a.a.c cVar) {
        if ((cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.c.AbstractC23622a.b) || (cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.c.AbstractC23622a.d)) {
            m24862t0(((PhoneVerifyLoginUseCase.AbstractC5718a.a.c.AbstractC23622a) cVar).mo23105a());
            return;
        }
        if (!(cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.c.AbstractC23622a.C23623a) && !(cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.c.AbstractC23622a.e) && !(cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.c.AbstractC23622a.C23624c) && !(cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.c.b) && !(cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.c.C23625c)) {
            throw new NoWhenBranchMatchedException();
        }
        m24863u0(null);
    }

    /* renamed from: E0 */
    public final void m24842E0(SafeAuthLoginInfo safeAuthLoginInfo, String str, String str2) {
        this.f20812n.m23333b(safeAuthLoginInfo, str, str2);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.r0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmViewModel.m24814F0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: G0 */
    public final Object m24843G0(PhoneVerifyLoginUseCase.AbstractC5718a.c cVar, Continuation continuation) {
        InterfaceC6292b interfaceC6292b = this.f20811m;
        ConfirmCodeParams confirmCodeParams = this.f20818t;
        ConfirmCodeParams confirmCodeParams2 = null;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        SignInType signInTypeM24857Z0 = m24857Z0(confirmCodeParams.getEntrySource());
        ConfirmCodeParams confirmCodeParams3 = this.f20818t;
        if (confirmCodeParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams3 = null;
        }
        interfaceC6292b.mo24896K(signInTypeM24857Z0, confirmCodeParams3.getPhone().getUnformattedPhone());
        if (cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.c.a) {
            ConfirmCodeParams confirmCodeParams4 = this.f20818t;
            if (confirmCodeParams4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
                confirmCodeParams4 = null;
            }
            String strM22688h = confirmCodeParams4.m22688h();
            ConfirmCodeParams confirmCodeParams5 = this.f20818t;
            if (confirmCodeParams5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
            } else {
                confirmCodeParams2 = confirmCodeParams5;
            }
            Object objM24853T0 = m24853T0(strM22688h, confirmCodeParams2.m22691m(), ((PhoneVerifyLoginUseCase.AbstractC5718a.c.a) cVar).m23108a(), continuation);
            return objM24853T0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM24853T0 : Unit.INSTANCE;
        }
        if (cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.c.b) {
            m24844I0(((PhoneVerifyLoginUseCase.AbstractC5718a.c.b) cVar).m23109a());
        } else {
            if (!Intrinsics.areEqual(cVar, PhoneVerifyLoginUseCase.AbstractC5718a.c.C23626c.f19655a)) {
                throw new NoWhenBranchMatchedException();
            }
            ConfirmCodeParams confirmCodeParams6 = this.f20818t;
            if (confirmCodeParams6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
                confirmCodeParams6 = null;
            }
            if (confirmCodeParams6.getEntrySource() == EntrySource.REGISTRATION) {
                ConfirmCodeParams confirmCodeParams7 = this.f20818t;
                if (confirmCodeParams7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("params");
                } else {
                    confirmCodeParams2 = confirmCodeParams7;
                }
                m24864v0(confirmCodeParams2);
            } else {
                mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.u0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoginByPhoneConfirmViewModel.m24815H0(this.f20890a, (InterfaceC15406a) obj);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: I0 */
    public final void m24844I0(final SuggestedAccount suggestedAccount) {
        ConfirmCodeParams confirmCodeParams = this.f20818t;
        ConfirmCodeParams confirmCodeParams2 = null;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        Credential.Phone phone = confirmCodeParams.getPhone();
        ConfirmCodeParams confirmCodeParams3 = this.f20818t;
        if (confirmCodeParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        } else {
            confirmCodeParams2 = confirmCodeParams3;
        }
        final RegistrationParams registrationParams = new RegistrationParams(phone, confirmCodeParams2.getSafeTicket(), LoginVerificationChannelKt.toVerificationChannel(this.f20816r));
        if (Intrinsics.areEqual(suggestedAccount.getSuggestedLoginType(), "EMAIL")) {
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.w0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginByPhoneConfirmViewModel.m24816J0(this.f20894a, suggestedAccount, registrationParams, (InterfaceC15406a) obj);
                }
            });
        } else if (Intrinsics.areEqual(suggestedAccount.getSuggestedLoginType(), "SNS")) {
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.x0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginByPhoneConfirmViewModel.m24817K0(suggestedAccount, this, registrationParams, (InterfaceC15406a) obj);
                }
            });
        }
    }

    /* renamed from: L */
    public final void m24845L(VerificationChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        LoginVerificationChannel loginVerificationChannel = VerificationChannelKt.toLoginVerificationChannel(channel);
        if (loginVerificationChannel == null) {
            return;
        }
        this.f20816r = loginVerificationChannel;
        mo19562h().getClearCode().invoke();
        if (this.f20816r != LoginVerificationChannel.LIBVERIFY) {
            this.f20813o.m67831g0(VerificationApi.CancelReason.CANCELLED_BY_USER);
            m24865w0(channel);
            return;
        }
        this.f20813o.m67839o0();
        ConfirmCodeParams confirmCodeParams = this.f20818t;
        ConfirmCodeParams confirmCodeParams2 = null;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        String strM22691m = confirmCodeParams.m22691m();
        ConfirmCodeParams confirmCodeParams3 = this.f20818t;
        if (confirmCodeParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        } else {
            confirmCodeParams2 = confirmCodeParams3;
        }
        m24855W0(strM22691m, confirmCodeParams2.getResendIntervalSec());
    }

    /* renamed from: L0 */
    public final void m24846L0(InterfaceC5769n.a.AbstractC23640a abstractC23640a) {
        mo19562h().mo24699P(AbstractC6327m1.a.f20867a);
        if (abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.b) {
            m24862t0(((InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.b) abstractC23640a).mo23261a());
            return;
        }
        if (!(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.C23642a) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.c) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.d) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.e) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.b) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.c)) {
            throw new NoWhenBranchMatchedException();
        }
        m24863u0(abstractC23640a.mo23261a());
    }

    /* renamed from: M0 */
    public final void m24847M0(ConfirmCodeParams params, InterfaceC4085d spmPageTrack) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(spmPageTrack, "spmPageTrack");
        this.f20818t = params;
        this.f20816r = params.getChannel();
        mo19562h().mo24699P(new AbstractC6327m1.c(C14269b.f42110a.m50356a(params.m22691m())));
        mo19562h().mo24694L1(this.f20816r);
        mo19562h().mo24700U(params.getResendVerificationChannels());
        mo19562h().mo24704n0(params.getCodeLength());
        this.f20811m.mo24899j(AbstractC6331o0.m24914a(LoginVerificationChannelKt.toVerificationChannel(mo19562h().mo24702e())));
        this.f20811m.mo24893D(spmPageTrack);
        if (this.f20816r == LoginVerificationChannel.LIBVERIFY) {
            this.f20811m.mo24898f();
            this.f20813o.m67840p0("+" + params.m22696v());
        }
    }

    /* renamed from: O0 */
    public final void m24848O0(String str) {
        if (str == null) {
            m24863u0(null);
        } else {
            m24856X0(str);
            mo19562h().getClearCode().invoke();
        }
    }

    /* renamed from: P0 */
    public final void m24849P0(CharSequence code) {
        Intrinsics.checkNotNullParameter(code, "code");
        m24858a1(code);
        this.f20811m.mo24900m(code.length());
    }

    /* renamed from: Q0 */
    public final void m24850Q0(VerificationChannel channel, String buttonTitle) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
        InterfaceC6292b interfaceC6292b = this.f20811m;
        ConfirmCodeParams confirmCodeParams = this.f20818t;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        interfaceC6292b.mo24894E(m24857Z0(confirmCodeParams.getEntrySource()), this.f20816r, buttonTitle, this.f20815q.length());
        m24845L(channel);
    }

    /* renamed from: R0 */
    public final void m24851R0(List availableChannelConfigs) {
        Intrinsics.checkNotNullParameter(availableChannelConfigs, "availableChannelConfigs");
        Iterator it = availableChannelConfigs.iterator();
        while (it.hasNext()) {
            RequestCodeAgainGroup.C7013a c7013a = (RequestCodeAgainGroup.C7013a) it.next();
            InterfaceC6292b interfaceC6292b = this.f20811m;
            ConfirmCodeParams confirmCodeParams = this.f20818t;
            if (confirmCodeParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
                confirmCodeParams = null;
            }
            interfaceC6292b.mo24895I(m24857Z0(confirmCodeParams.getEntrySource()), this.f20816r, c7013a.m26743a(), this.f20815q.length());
        }
    }

    /* renamed from: S0 */
    public final void m24852S0() {
        m24818N0();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: T0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m24853T0(java.lang.String r6, java.lang.String r7, com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$onValidateCodeSuccess$1
            if (r0 == 0) goto L13
            r0 = r9
            com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$onValidateCodeSuccess$1 r0 = (com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$onValidateCodeSuccess$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$onValidateCodeSuccess$1 r0 = new com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$onValidateCodeSuccess$1
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r6 = r0.L$2
            r8 = r6
            com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo r8 = (com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo) r8
            java.lang.Object r6 = r0.L$1
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L80
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            kotlin.ResultKt.throwOnFailure(r9)
            com.alibaba.sky.auth.user.pojo.UserInfo r9 = r8.getUserInfo()
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L5b
            com.aliexpress.aer.login.ui.loginByPhone.confirm.q0 r6 = r5.mo19562h()
            kotlin.jvm.functions.Function1 r6 = r6.getDisplayUndefinedError()
            r6.invoke(r4)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L5b:
            com.aliexpress.aer.login.data.models.ConfirmCodeParams r9 = r5.f20818t
            if (r9 != 0) goto L65
            java.lang.String r9 = "params"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r9)
            r9 = r4
        L65:
            java.lang.String r9 = r9.getBindFlowSessionId()
            if (r9 != 0) goto L6f
            r5.m24842E0(r8, r6, r7)
            goto Laf
        L6f:
            com.aliexpress.aer.login.data.repositories.h0 r2 = r5.f20809k
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r3
            java.lang.Object r9 = r2.mo22874a(r9, r0)
            if (r9 != r1) goto L80
            return r1
        L80:
            com.aliexpress.aer.login.data.repositories.h0$a r9 = (com.aliexpress.aer.login.data.repositories.InterfaceC5684h0.a) r9
            boolean r0 = r9 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5684h0.a.b
            if (r0 == 0) goto L8a
            r5.m24842E0(r8, r6, r7)
            goto Laf
        L8a:
            boolean r6 = r9 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5684h0.a.AbstractC23582a.C23583a
            if (r6 == 0) goto La0
            com.aliexpress.aer.login.ui.loginByPhone.confirm.q0 r6 = r5.mo19562h()
            kotlin.jvm.functions.Function1 r6 = r6.getDisplayUndefinedError()
            com.aliexpress.aer.login.data.repositories.h0$a$a$a r9 = (com.aliexpress.aer.login.data.repositories.InterfaceC5684h0.a.AbstractC23582a.C23583a) r9
            java.lang.String r7 = r9.m22930a()
            r6.invoke(r7)
            goto Laf
        La0:
            boolean r6 = r9 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5684h0.a.AbstractC23582a.b
            if (r6 == 0) goto Lb2
            com.aliexpress.aer.login.ui.loginByPhone.confirm.q0 r6 = r5.mo19562h()
            kotlin.jvm.functions.Function1 r6 = r6.getDisplayUndefinedError()
            r6.invoke(r4)
        Laf:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        Lb2:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel.m24853T0(java.lang.String, java.lang.String, com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* renamed from: U0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m24854U0(com.aliexpress.aer.login.tools.dto.VerificationChannel r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel.m24854U0(com.aliexpress.aer.login.tools.dto.VerificationChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: W0 */
    public final void m24855W0(String str, int i11) {
        C14269b c14269b = C14269b.f42110a;
        c14269b.m50358c(str, i11);
        InterfaceC6335q0 interfaceC6335q0Mo19562h = mo19562h();
        ConfirmCodeParams confirmCodeParams = this.f20818t;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        interfaceC6335q0Mo19562h.mo24699P(new AbstractC6327m1.c(c14269b.m50356a(confirmCodeParams.m22691m())));
    }

    /* renamed from: X0 */
    public final void m24856X0(final String str) {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.v0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmViewModel.m24820Y0(str, (InterfaceC15406a) obj);
            }
        });
        mo19562h().mo24692I1(AbstractC6289a.a.f20834a);
        m24819V0();
    }

    /* renamed from: Z0 */
    public final SignInType m24857Z0(EntrySource entrySource) {
        int i11 = C6287c.f20821a[entrySource.ordinal()];
        if (i11 == 1) {
            return SignInType.LOGIN;
        }
        if (i11 == 2) {
            return SignInType.REGISTER;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: a1 */
    public final void m24858a1(CharSequence charSequence) {
        this.f20815q = charSequence;
        if (charSequence.length() == mo19562h().mo24697O()) {
            m24866x0();
        } else {
            mo19562h().mo24692I1(AbstractC6289a.a.f20834a);
            m24819V0();
        }
    }

    /* renamed from: b1 */
    public final Object m24859b1(CharSequence charSequence, Continuation continuation) {
        ConfirmCodeParams confirmCodeParams = this.f20818t;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        if (this.f20816r == LoginVerificationChannel.LIBVERIFY) {
            this.f20813o.m67834j0(charSequence.toString());
            return Unit.INSTANCE;
        }
        Object objM24860c1 = m24860c1(confirmCodeParams, charSequence, continuation);
        return objM24860c1 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM24860c1 : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
    
        if (m24843G0((com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.c) r8, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m24860c1(com.aliexpress.aer.login.data.models.ConfirmCodeParams r6, java.lang.CharSequence r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$validateCodeAsLogin$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$validateCodeAsLogin$1 r0 = (com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$validateCodeAsLogin$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$validateCodeAsLogin$1 r0 = new com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$validateCodeAsLogin$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r8)
            goto L64
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L53
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            com.aliexpress.aer.login.ui.loginByPhone.confirm.q0 r8 = r5.mo19562h()
            com.aliexpress.aer.login.ui.loginByPhone.confirm.a$b r2 = com.aliexpress.aer.login.p077ui.loginByPhone.confirm.AbstractC6289a.b.f20835a
            r8.mo24692I1(r2)
            com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase r8 = r5.f20807i
            java.lang.String r7 = r7.toString()
            r0.label = r4
            java.lang.Object r8 = r8.m23101l(r7, r6, r0)
            if (r8 != r1) goto L53
            goto L63
        L53:
            com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a r8 = (com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a) r8
            boolean r6 = r8 instanceof com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.c
            if (r6 == 0) goto L67
            com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$c r8 = (com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.c) r8
            r0.label = r3
            java.lang.Object r6 = r5.m24843G0(r8, r0)
            if (r6 != r1) goto L64
        L63:
            return r1
        L64:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L67:
            boolean r6 = r8 instanceof com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a
            if (r6 == 0) goto L71
            com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase$a$a r8 = (com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.a) r8
            r5.m24868z0(r8)
            goto L85
        L71:
            boolean r6 = r8 instanceof com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.b
            if (r6 == 0) goto L88
            com.aliexpress.aer.login.ui.loginByPhone.confirm.q0 r6 = r5.mo19562h()
            kotlin.jvm.functions.Function1 r6 = r6.getExecuteNavigation()
            com.aliexpress.aer.login.ui.loginByPhone.confirm.s0 r7 = new com.aliexpress.aer.login.ui.loginByPhone.confirm.s0
            r7.<init>()
            r6.invoke(r7)
        L85:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L88:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel.m24860c1(com.aliexpress.aer.login.data.models.ConfirmCodeParams, java.lang.CharSequence, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: j */
    public final void m24861j(String token, String sessionId) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginByPhoneConfirmViewModel$onVerify$1(this, sessionId, token, null), 3, null);
    }

    /* renamed from: t0 */
    public final void m24862t0(String str) {
        mo19562h().mo24692I1(new AbstractC6289a.c(str));
        m24819V0();
    }

    /* renamed from: u0 */
    public final void m24863u0(String str) {
        Function1 displayUndefinedError = mo19562h().getDisplayUndefinedError();
        if (CollectionsKt.contains(f20806v, str)) {
            str = null;
        }
        displayUndefinedError.invoke(str);
        mo19562h().mo24692I1(AbstractC6289a.a.f20834a);
        m24819V0();
    }

    /* renamed from: v0 */
    public final void m24864v0(ConfirmCodeParams confirmCodeParams) {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginByPhoneConfirmViewModel$executePhoneRegister$1(this, confirmCodeParams, null), 3, null);
    }

    /* renamed from: w0 */
    public final void m24865w0(VerificationChannel verificationChannel) {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginByPhoneConfirmViewModel$executeRequestCodeAgain$1(this, verificationChannel, null), 3, null);
    }

    /* renamed from: x0 */
    public final void m24866x0() {
        this.f20811m.mo24898f();
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginByPhoneConfirmViewModel$executeValidateCode$1(this, null), 3, null);
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: y0, reason: merged with bridge method [inline-methods] */
    public InterfaceC6335q0 mo19562h() {
        return this.f20814p;
    }

    /* renamed from: z0 */
    public final void m24868z0(PhoneVerifyLoginUseCase.AbstractC5718a.a aVar) {
        InterfaceC6292b interfaceC6292b = this.f20811m;
        ConfirmCodeParams confirmCodeParams = this.f20818t;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        interfaceC6292b.mo24892B(m24857Z0(confirmCodeParams.getEntrySource()), aVar.mo23105a());
        if (aVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.AbstractC23616a) {
            m24848O0(((PhoneVerifyLoginUseCase.AbstractC5718a.a.AbstractC23616a) aVar).mo23106b());
        } else if (aVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b) {
            m24840A0((PhoneVerifyLoginUseCase.AbstractC5718a.a.b) aVar);
        } else {
            if (!(aVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            m24841C0((PhoneVerifyLoginUseCase.AbstractC5718a.a.c) aVar);
        }
    }
}
