package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import com.alibaba.aliexpress.masonry.track.InterfaceC4085d;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.models.SignInType;
import com.aliexpress.aer.login.data.models.SnsProfile;
import com.aliexpress.aer.login.data.models.SuggestedAccount;
import com.aliexpress.aer.login.data.repositories.InterfaceC5684h0;
import com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase;
import com.aliexpress.aer.login.domain.RegisterPhoneUseCase;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.AbstractC6289a;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmUiState;
import com.aliexpress.aer.login.tools.EntrySource;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannel;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannelKt;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.aer.login.tools.dto.VerificationChannelKt;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import com.p125uc.webview.export.cyclone.ErrorCode;
import com.taobao.accs.data.Message;
import java.util.ArrayList;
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
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18299e1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p191el.C14268a;
import p301ik.InterfaceC15406a;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.controls.VerificationController;

/* loaded from: classes4.dex */
public final class LoginByPhoneConfirmFreshViewModel extends AbstractC2165o0 {

    /* renamed from: q */
    public static final C6282a f20779q = new C6282a(null);

    /* renamed from: d */
    public final PhoneVerifyLoginUseCase f20780d;

    /* renamed from: e */
    public final InterfaceC5769n f20781e;

    /* renamed from: f */
    public final InterfaceC5684h0 f20782f;

    /* renamed from: g */
    public final RegisterPhoneUseCase f20783g;

    /* renamed from: h */
    public final InterfaceC6292b f20784h;

    /* renamed from: i */
    public final C5786a f20785i;

    /* renamed from: j */
    public final VerificationController f20786j;

    /* renamed from: k */
    public final InterfaceC18369w0 f20787k;

    /* renamed from: l */
    public final InterfaceC18308h1 f20788l;

    /* renamed from: m */
    public CharSequence f20789m;

    /* renamed from: n */
    public LoginVerificationChannel f20790n;

    /* renamed from: o */
    public final List f20791o;

    /* renamed from: p */
    public ConfirmCodeParams f20792p;

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFreshViewModel$a */
    public static final class C6282a {
        public /* synthetic */ C6282a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C6282a() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFreshViewModel$b */
    public /* synthetic */ class C6283b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20793a;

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
            f20793a = iArr;
        }
    }

    public LoginByPhoneConfirmFreshViewModel(PhoneVerifyLoginUseCase phoneVerifyLoginUseCase, InterfaceC5769n verificationResendCodeRepository, InterfaceC5684h0 snsBindRepository, RegisterPhoneUseCase registerPhoneUseCase, InterfaceC6292b analytics, C5786a saveLocalUserDataUseCase, VerificationController libverifyController) {
        Intrinsics.checkNotNullParameter(phoneVerifyLoginUseCase, "phoneVerifyLoginUseCase");
        Intrinsics.checkNotNullParameter(verificationResendCodeRepository, "verificationResendCodeRepository");
        Intrinsics.checkNotNullParameter(snsBindRepository, "snsBindRepository");
        Intrinsics.checkNotNullParameter(registerPhoneUseCase, "registerPhoneUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(libverifyController, "libverifyController");
        this.f20780d = phoneVerifyLoginUseCase;
        this.f20781e = verificationResendCodeRepository;
        this.f20782f = snsBindRepository;
        this.f20783g = registerPhoneUseCase;
        this.f20784h = analytics;
        this.f20785i = saveLocalUserDataUseCase;
        this.f20786j = libverifyController;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new LoginByPhoneConfirmUiState(null, false, 0, null, null, null, 0L, null, null, null, Message.EXT_HEADER_VALUE_MAX_LEN, null));
        this.f20787k = interfaceC18369w0M58842a;
        this.f20788l = AbstractC18300f.m58812e0(interfaceC18369w0M58842a, AbstractC2167p0.m10401a(this), InterfaceC18299e1.f53512a.m58775a(), interfaceC18369w0M58842a.getValue());
        this.f20789m = "";
        this.f20790n = LoginVerificationChannel.CALL;
        this.f20791o = CollectionsKt.listOf((Object[]) new String[]{"bx_moduleLogin_byPhoneConfirmCode_descriptionWithPhone", "bx_moduleLogin_phoneVerification_enterCode", "bx_moduleLogin_phoneVerification_requestCall", "bx_moduleLogin_phoneVerification_requestCallAgainAfter", "bx_moduleLogin_phoneVerification_requestSMS", "bx_moduleLogin_byPhoneConfirmCode_title", "bx_moduleLogin_byPhoneConfirmCode_requestAgain", "bx_moduleLogin_byPhoneConfirmCode_requestAgainAfter", "bx_moduleLogin_phoneVerification_requestCodeByCall", "bx_moduleLogin_errorNetwork", "bx_moduleLogin_byPhoneConfirmCode_title", "bx_moduleLogin_phoneVerification_enterCodeDescription"});
        m24744G0();
    }

    /* renamed from: A0 */
    private final void m24740A0(final SuggestedAccount suggestedAccount) {
        ConfirmCodeParams confirmCodeParams = this.f20792p;
        ConfirmCodeParams confirmCodeParams2 = null;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        Credential.Phone phone = confirmCodeParams.getPhone();
        ConfirmCodeParams confirmCodeParams3 = this.f20792p;
        if (confirmCodeParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        } else {
            confirmCodeParams2 = confirmCodeParams3;
        }
        final RegistrationParams registrationParams = new RegistrationParams(phone, confirmCodeParams2.getSafeTicket(), LoginVerificationChannelKt.toVerificationChannel(this.f20790n));
        if (Intrinsics.areEqual(suggestedAccount.getSuggestedLoginType(), "EMAIL")) {
            m24777n0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.k0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginByPhoneConfirmFreshViewModel.m24742C0(this.f20854a, suggestedAccount, registrationParams, (InterfaceC15406a) obj);
                }
            });
        } else if (Intrinsics.areEqual(suggestedAccount.getSuggestedLoginType(), "SNS")) {
            m24777n0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.l0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginByPhoneConfirmFreshViewModel.m24741B0(suggestedAccount, this, registrationParams, (InterfaceC15406a) obj);
                }
            });
        }
    }

    /* renamed from: B0 */
    public static final Unit m24741B0(SuggestedAccount suggestedAccount, LoginByPhoneConfirmFreshViewModel loginByPhoneConfirmFreshViewModel, RegistrationParams registrationParams, InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        List<SnsProfile> snsProfiles = suggestedAccount.getSnsProfiles();
        ConfirmCodeParams confirmCodeParams = null;
        SnsProfile snsProfile = snsProfiles != null ? (SnsProfile) CollectionsKt.firstOrNull((List) snsProfiles) : null;
        ConfirmCodeParams confirmCodeParams2 = loginByPhoneConfirmFreshViewModel.f20792p;
        if (confirmCodeParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        } else {
            confirmCodeParams = confirmCodeParams2;
        }
        navigator.mo53488f(snsProfile, confirmCodeParams.getSafeTicket(), registrationParams);
        return Unit.INSTANCE;
    }

    /* renamed from: C0 */
    public static final Unit m24742C0(LoginByPhoneConfirmFreshViewModel loginByPhoneConfirmFreshViewModel, SuggestedAccount suggestedAccount, RegistrationParams registrationParams, InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        ConfirmCodeParams confirmCodeParams = loginByPhoneConfirmFreshViewModel.f20792p;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        navigator.mo53487e(confirmCodeParams.getSafeTicket(), suggestedAccount, registrationParams);
        return Unit.INSTANCE;
    }

    /* renamed from: E0 */
    private final void m24743E0(InterfaceC5769n.a.AbstractC23640a abstractC23640a) {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20787k;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginByPhoneConfirmUiState.m24801b((LoginByPhoneConfirmUiState) value, null, false, 0, null, null, null, 0L, null, null, null, 1021, null)));
        if (abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.b) {
            m24775l0(((InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.b) abstractC23640a).mo23261a());
            return;
        }
        if (!(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.C23642a) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.c) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.d) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.e) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.b) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.c)) {
            throw new NoWhenBranchMatchedException();
        }
        m24776m0(abstractC23640a.mo23261a());
    }

    /* renamed from: G0 */
    private final void m24744G0() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20787k;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginByPhoneConfirmUiState.m24801b((LoginByPhoneConfirmUiState) value, LoginByPhoneConfirmUiState.ScreenState.LOADING, false, 0, null, null, null, 0L, null, null, null, 1022, null)));
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginByPhoneConfirmFreshViewModel$loadTranslations$2(this, null), 3, null);
    }

    /* renamed from: H0 */
    private final void m24745H0(String str) {
        Object value;
        if (str == null) {
            m24776m0(null);
            return;
        }
        m24749O0(str);
        InterfaceC18369w0 interfaceC18369w0 = this.f20787k;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginByPhoneConfirmUiState.m24801b((LoginByPhoneConfirmUiState) value, null, false, 0, AbstractC6289a.a.f20834a, null, null, 0L, null, null, null, ErrorCode.CALC_SHA1_FAILED, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* renamed from: L0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m24746L0(java.lang.String r26, java.lang.String r27, com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo r28, kotlin.coroutines.Continuation r29) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmFreshViewModel.m24746L0(java.lang.String, java.lang.String, com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: M0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m24747M0(com.aliexpress.aer.login.tools.dto.VerificationChannel r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmFreshViewModel.m24747M0(com.aliexpress.aer.login.tools.dto.VerificationChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: N0 */
    private final void m24748N0(String str, int i11) {
        Object value;
        LoginByPhoneConfirmUiState loginByPhoneConfirmUiState;
        VerificationChannel verificationChannel;
        ArrayList arrayList;
        C14268a c14268a = C14268a.f42108a;
        ConfirmCodeParams confirmCodeParams = this.f20792p;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        c14268a.m50355e(str, LoginVerificationChannelKt.toVerificationChannel(confirmCodeParams.getChannel()), i11);
        InterfaceC18369w0 interfaceC18369w0 = this.f20787k;
        do {
            value = interfaceC18369w0.getValue();
            loginByPhoneConfirmUiState = (LoginByPhoneConfirmUiState) value;
            verificationChannel = LoginVerificationChannelKt.toVerificationChannel(this.f20790n);
            ConfirmCodeParams confirmCodeParams2 = this.f20792p;
            if (confirmCodeParams2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
                confirmCodeParams2 = null;
            }
            List resendVerificationChannels = confirmCodeParams2.getResendVerificationChannels();
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(resendVerificationChannels, 10));
            Iterator it = resendVerificationChannels.iterator();
            while (it.hasNext()) {
                arrayList.add(LoginVerificationChannelKt.toVerificationChannel((LoginVerificationChannel) it.next()));
            }
        } while (!interfaceC18369w0.mo58754e(value, LoginByPhoneConfirmUiState.m24801b(loginByPhoneConfirmUiState, null, false, 0, null, verificationChannel, arrayList, m24781r0(), null, null, null, 909, null)));
    }

    /* renamed from: O0 */
    private final void m24749O0(final String str) {
        Object value;
        m24777n0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmFreshViewModel.m24750P0(str, (InterfaceC15406a) obj);
            }
        });
        InterfaceC18369w0 interfaceC18369w0 = this.f20787k;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginByPhoneConfirmUiState.m24801b((LoginByPhoneConfirmUiState) value, null, false, 0, AbstractC6289a.a.f20834a, null, null, 0L, null, null, null, ErrorCode.CALC_SHA1_FAILED, null)));
    }

    /* renamed from: P0 */
    public static final Unit m24750P0(String str, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53500z(str);
        return Unit.INSTANCE;
    }

    /* renamed from: Q0 */
    private final SignInType m24751Q0(EntrySource entrySource) {
        int i11 = C6283b.f20793a[entrySource.ordinal()];
        if (i11 == 1) {
            return SignInType.LOGIN;
        }
        if (i11 == 2) {
            return SignInType.REGISTER;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S0 */
    public final Object m24754S0(CharSequence charSequence, Continuation continuation) {
        ConfirmCodeParams confirmCodeParams = this.f20792p;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        if (this.f20790n == LoginVerificationChannel.LIBVERIFY) {
            this.f20786j.m67834j0(charSequence.toString());
            return Unit.INSTANCE;
        }
        Object objM24756T0 = m24756T0(confirmCodeParams, charSequence, continuation);
        return objM24756T0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM24756T0 : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
    
        if (m24788y0((com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase.AbstractC5718a.c) r1, r2) == r3) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: T0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m24756T0(com.aliexpress.aer.login.data.models.ConfirmCodeParams r22, java.lang.CharSequence r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmFreshViewModel.m24756T0(com.aliexpress.aer.login.data.models.ConfirmCodeParams, java.lang.CharSequence, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: U0 */
    public static final Unit m24758U0(PhoneVerifyLoginUseCase.AbstractC5718a abstractC5718a, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((PhoneVerifyLoginUseCase.AbstractC5718a.b) abstractC5718a).m23107a().invoke(it);
        return Unit.INSTANCE;
    }

    /* renamed from: l0 */
    private final void m24775l0(String str) {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20787k;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginByPhoneConfirmUiState.m24801b((LoginByPhoneConfirmUiState) value, null, false, 0, new AbstractC6289a.c(str), null, null, 0L, null, null, null, ErrorCode.CALC_SHA1_FAILED, null)));
    }

    /* renamed from: m0 */
    private final void m24776m0(String str) {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20787k;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginByPhoneConfirmUiState.m24801b((LoginByPhoneConfirmUiState) value, null, false, 0, AbstractC6289a.a.f20834a, null, null, 0L, new LoginByPhoneConfirmUiState.AbstractC6284a.a(str), null, null, 885, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n0 */
    public final void m24777n0(Function1 function1) {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20787k;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginByPhoneConfirmUiState.m24801b((LoginByPhoneConfirmUiState) value, null, false, 0, null, null, null, 0L, null, null, function1, 511, null)));
    }

    /* renamed from: o0 */
    private final void m24778o0(ConfirmCodeParams confirmCodeParams) {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginByPhoneConfirmFreshViewModel$executePhoneRegister$1(this, confirmCodeParams, null), 3, null);
    }

    /* renamed from: p0 */
    private final void m24779p0(VerificationChannel verificationChannel) {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginByPhoneConfirmFreshViewModel$executeRequestCodeAgain$1(this, verificationChannel, null), 3, null);
    }

    /* renamed from: q0 */
    private final void m24780q0() {
        this.f20784h.mo24898f();
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginByPhoneConfirmFreshViewModel$executeValidateCode$1(this, null), 3, null);
    }

    /* renamed from: r0 */
    private final long m24781r0() {
        C14268a c14268a = C14268a.f42108a;
        ConfirmCodeParams confirmCodeParams = this.f20792p;
        ConfirmCodeParams confirmCodeParams2 = null;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        String strM22691m = confirmCodeParams.m22691m();
        ConfirmCodeParams confirmCodeParams3 = this.f20792p;
        if (confirmCodeParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        } else {
            confirmCodeParams2 = confirmCodeParams3;
        }
        return c14268a.m50351a(strM22691m, LoginVerificationChannelKt.toVerificationChannel(confirmCodeParams2.getChannel()));
    }

    /* renamed from: s0 */
    private final void m24782s0(PhoneVerifyLoginUseCase.AbstractC5718a.a aVar) {
        InterfaceC6292b interfaceC6292b = this.f20784h;
        ConfirmCodeParams confirmCodeParams = this.f20792p;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        interfaceC6292b.mo24892B(m24751Q0(confirmCodeParams.getEntrySource()), aVar.mo23105a());
        if (aVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.AbstractC23616a) {
            m24745H0(((PhoneVerifyLoginUseCase.AbstractC5718a.a.AbstractC23616a) aVar).mo23106b());
        } else if (aVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b) {
            m24783t0((PhoneVerifyLoginUseCase.AbstractC5718a.a.b) aVar);
        } else {
            if (!(aVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            m24785v0((PhoneVerifyLoginUseCase.AbstractC5718a.a.c) aVar);
        }
    }

    /* renamed from: t0 */
    private final void m24783t0(PhoneVerifyLoginUseCase.AbstractC5718a.a.b bVar) {
        if (bVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b.C23621b) {
            m24776m0(null);
            return;
        }
        if (bVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b.AbstractC23618a.d) {
            m24777n0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.j0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginByPhoneConfirmFreshViewModel.m24784u0((InterfaceC15406a) obj);
                }
            });
            return;
        }
        if (!(bVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b.AbstractC23618a.C23619a) && !(bVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b.AbstractC23618a.C23620b) && !(bVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b.AbstractC23618a.c) && !(bVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b.AbstractC23618a.e) && !(bVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b.c) && !(bVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.b.d)) {
            throw new NoWhenBranchMatchedException();
        }
        m24776m0(null);
    }

    /* renamed from: u0 */
    public static final Unit m24784u0(InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: v0 */
    private final void m24785v0(PhoneVerifyLoginUseCase.AbstractC5718a.a.c cVar) {
        if ((cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.c.AbstractC23622a.b) || (cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.c.AbstractC23622a.d)) {
            m24775l0(((PhoneVerifyLoginUseCase.AbstractC5718a.a.c.AbstractC23622a) cVar).mo23105a());
            return;
        }
        if (!(cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.c.AbstractC23622a.C23623a) && !(cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.c.AbstractC23622a.e) && !(cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.c.AbstractC23622a.C23624c) && !(cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.c.b) && !(cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.a.c.C23625c)) {
            throw new NoWhenBranchMatchedException();
        }
        m24776m0(null);
    }

    /* renamed from: w0 */
    private final void m24786w0(SafeAuthLoginInfo safeAuthLoginInfo, String str, String str2) {
        this.f20785i.m23333b(safeAuthLoginInfo, str, str2);
        m24777n0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmFreshViewModel.m24787x0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: x0 */
    public static final Unit m24787x0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* renamed from: y0 */
    private final Object m24788y0(PhoneVerifyLoginUseCase.AbstractC5718a.c cVar, Continuation continuation) {
        InterfaceC6292b interfaceC6292b = this.f20784h;
        ConfirmCodeParams confirmCodeParams = this.f20792p;
        ConfirmCodeParams confirmCodeParams2 = null;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        SignInType signInTypeM24751Q0 = m24751Q0(confirmCodeParams.getEntrySource());
        ConfirmCodeParams confirmCodeParams3 = this.f20792p;
        if (confirmCodeParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams3 = null;
        }
        interfaceC6292b.mo24896K(signInTypeM24751Q0, confirmCodeParams3.getPhone().getUnformattedPhone());
        if (cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.c.a) {
            ConfirmCodeParams confirmCodeParams4 = this.f20792p;
            if (confirmCodeParams4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
                confirmCodeParams4 = null;
            }
            String strM22688h = confirmCodeParams4.m22688h();
            ConfirmCodeParams confirmCodeParams5 = this.f20792p;
            if (confirmCodeParams5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
            } else {
                confirmCodeParams2 = confirmCodeParams5;
            }
            Object objM24746L0 = m24746L0(strM22688h, confirmCodeParams2.m22691m(), ((PhoneVerifyLoginUseCase.AbstractC5718a.c.a) cVar).m23108a(), continuation);
            return objM24746L0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM24746L0 : Unit.INSTANCE;
        }
        if (cVar instanceof PhoneVerifyLoginUseCase.AbstractC5718a.c.b) {
            m24740A0(((PhoneVerifyLoginUseCase.AbstractC5718a.c.b) cVar).m23109a());
        } else {
            if (!Intrinsics.areEqual(cVar, PhoneVerifyLoginUseCase.AbstractC5718a.c.C23626c.f19655a)) {
                throw new NoWhenBranchMatchedException();
            }
            ConfirmCodeParams confirmCodeParams6 = this.f20792p;
            if (confirmCodeParams6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
                confirmCodeParams6 = null;
            }
            if (confirmCodeParams6.getEntrySource() == EntrySource.REGISTRATION) {
                ConfirmCodeParams confirmCodeParams7 = this.f20792p;
                if (confirmCodeParams7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("params");
                } else {
                    confirmCodeParams2 = confirmCodeParams7;
                }
                m24778o0(confirmCodeParams2);
            } else {
                m24777n0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.i0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoginByPhoneConfirmFreshViewModel.m24789z0(this.f20851a, (InterfaceC15406a) obj);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: z0 */
    public static final Unit m24789z0(LoginByPhoneConfirmFreshViewModel loginByPhoneConfirmFreshViewModel, InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        ConfirmCodeParams confirmCodeParams = loginByPhoneConfirmFreshViewModel.f20792p;
        ConfirmCodeParams confirmCodeParams2 = null;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        Credential.Phone phone = confirmCodeParams.getPhone();
        ConfirmCodeParams confirmCodeParams3 = loginByPhoneConfirmFreshViewModel.f20792p;
        if (confirmCodeParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        } else {
            confirmCodeParams2 = confirmCodeParams3;
        }
        navigator.mo53490h(new RegistrationParams(phone, confirmCodeParams2.getSafeTicket(), LoginVerificationChannelKt.toVerificationChannel(loginByPhoneConfirmFreshViewModel.f20790n)));
        return Unit.INSTANCE;
    }

    /* renamed from: F0 */
    public final void m24790F0(ConfirmCodeParams params, InterfaceC4085d spmPageTrack) {
        Object value;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(spmPageTrack, "spmPageTrack");
        this.f20792p = params;
        this.f20790n = params.getChannel();
        InterfaceC18369w0 interfaceC18369w0 = this.f20787k;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginByPhoneConfirmUiState.m24801b((LoginByPhoneConfirmUiState) value, null, false, params.getCodeLength(), null, null, null, 0L, null, null, null, 1019, null)));
        m24748N0(params.m22691m(), params.getResendIntervalSec());
        this.f20784h.mo24899j(AbstractC6331o0.m24914a(((LoginByPhoneConfirmUiState) this.f20788l.getValue()).m24806f()));
        this.f20784h.mo24893D(spmPageTrack);
        if (this.f20790n == LoginVerificationChannel.LIBVERIFY) {
            this.f20784h.mo24898f();
            this.f20786j.m67840p0("+" + params.m22696v());
        }
    }

    /* renamed from: I0 */
    public final void m24791I0(CharSequence code, boolean z11) {
        Intrinsics.checkNotNullParameter(code, "code");
        m24795R0(code, z11);
        this.f20784h.mo24900m(code.length());
    }

    /* renamed from: J0 */
    public final void m24792J0(VerificationChannel channel, String buttonTitle) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
        InterfaceC6292b interfaceC6292b = this.f20784h;
        ConfirmCodeParams confirmCodeParams = this.f20792p;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        interfaceC6292b.mo24894E(m24751Q0(confirmCodeParams.getEntrySource()), this.f20790n, buttonTitle, this.f20789m.length());
        m24794L(channel);
    }

    /* renamed from: K0 */
    public final void m24793K0() {
        m24744G0();
    }

    /* renamed from: L */
    public final void m24794L(VerificationChannel channel) {
        Object value;
        Intrinsics.checkNotNullParameter(channel, "channel");
        LoginVerificationChannel loginVerificationChannel = VerificationChannelKt.toLoginVerificationChannel(channel);
        if (loginVerificationChannel == null) {
            return;
        }
        this.f20790n = loginVerificationChannel;
        InterfaceC18369w0 interfaceC18369w0 = this.f20787k;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginByPhoneConfirmUiState.m24801b((LoginByPhoneConfirmUiState) value, null, false, 0, AbstractC6289a.a.f20834a, null, null, 0L, null, null, null, ErrorCode.PAK_FILE_HASH_MISMATCH, null)));
        if (this.f20790n != LoginVerificationChannel.LIBVERIFY) {
            this.f20786j.m67831g0(VerificationApi.CancelReason.CANCELLED_BY_USER);
            m24779p0(channel);
            return;
        }
        this.f20786j.m67839o0();
        ConfirmCodeParams confirmCodeParams = this.f20792p;
        ConfirmCodeParams confirmCodeParams2 = null;
        if (confirmCodeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            confirmCodeParams = null;
        }
        String strM22691m = confirmCodeParams.m22691m();
        ConfirmCodeParams confirmCodeParams3 = this.f20792p;
        if (confirmCodeParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        } else {
            confirmCodeParams2 = confirmCodeParams3;
        }
        m24748N0(strM22691m, confirmCodeParams2.getResendIntervalSec());
    }

    /* renamed from: R0 */
    public final void m24795R0(CharSequence charSequence, boolean z11) {
        Object value;
        this.f20789m = charSequence;
        if (z11) {
            m24780q0();
            return;
        }
        InterfaceC18369w0 interfaceC18369w0 = this.f20787k;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginByPhoneConfirmUiState.m24801b((LoginByPhoneConfirmUiState) value, null, false, 0, AbstractC6289a.a.f20834a, null, null, 0L, null, null, null, ErrorCode.PAK_FILE_HASH_MISMATCH, null)));
    }

    public final void clean() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20787k;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginByPhoneConfirmUiState.m24801b((LoginByPhoneConfirmUiState) value, null, false, 0, null, null, null, 0L, null, null, null, 381, null)));
    }

    /* renamed from: i */
    public final long m24796i() {
        return m24781r0();
    }

    /* renamed from: j */
    public final void m24797j(String token, String sessionId) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginByPhoneConfirmFreshViewModel$onVerify$1(this, sessionId, token, null), 3, null);
    }

    /* renamed from: s */
    public final InterfaceC18308h1 m24798s() {
        return this.f20788l;
    }
}
