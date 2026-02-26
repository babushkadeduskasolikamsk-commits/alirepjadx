package com.aliexpress.aer.login.p077ui.loginByEmail.confirmcode;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6819u;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshUiState;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshViewModel;
import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import com.aliexpress.aer.login.tools.dto.ResendCodeData;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.p125uc.webview.export.cyclone.ErrorCode;
import com.taobao.accs.data.Message;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18299e1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p040bl.InterfaceC3414c;
import p191el.C14268a;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.controls.VerificationController;
import uk.InterfaceC22261f;

/* loaded from: classes4.dex */
public final class LoginConfirmCodeViewModel extends AbstractC2165o0 implements ConfirmCodeFreshViewModel {

    /* renamed from: d */
    public final ProcessUseCase f20175d;

    /* renamed from: e */
    public final InterfaceC22261f f20176e;

    /* renamed from: f */
    public final InterfaceC5769n f20177f;

    /* renamed from: g */
    public final VerificationController f20178g;

    /* renamed from: h */
    public final InterfaceC18369w0 f20179h;

    /* renamed from: i */
    public final InterfaceC18308h1 f20180i;

    /* renamed from: j */
    public VerificationChannel f20181j;

    /* renamed from: k */
    public String f20182k;

    /* renamed from: l */
    public String f20183l;

    /* renamed from: m */
    public ConfirmCodeFreshViewModel.ViewModelConfig f20184m;

    public LoginConfirmCodeViewModel(ProcessUseCase processUseCase, InterfaceC22261f verifyCodeRepository, InterfaceC5769n verificationResendCodeRepository, VerificationController libverifyController) {
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        Intrinsics.checkNotNullParameter(verifyCodeRepository, "verifyCodeRepository");
        Intrinsics.checkNotNullParameter(verificationResendCodeRepository, "verificationResendCodeRepository");
        Intrinsics.checkNotNullParameter(libverifyController, "libverifyController");
        this.f20175d = processUseCase;
        this.f20176e = verifyCodeRepository;
        this.f20177f = verificationResendCodeRepository;
        this.f20178g = libverifyController;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new ConfirmCodeFreshUiState(null, false, false, null, 0, null, null, 0L, null, null, Message.EXT_HEADER_VALUE_MAX_LEN, null));
        this.f20179h = interfaceC18369w0M58842a;
        this.f20180i = AbstractC18300f.m58812e0(interfaceC18369w0M58842a, AbstractC2167p0.m10401a(this), InterfaceC18299e1.f53512a.m58775a(), interfaceC18369w0M58842a.getValue());
        this.f20181j = VerificationChannel.SMS;
        this.f20182k = "";
    }

    /* renamed from: h0 */
    private final void m23898h0(String str) {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20179h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, ConfirmCodeFreshUiState.m26384b((ConfirmCodeFreshUiState) value, null, false, false, new AbstractC6819u.c(str), 0, null, null, 0L, null, null, ErrorCode.CALC_SHA1_FAILED, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i0 */
    public final void m23899i0(String str) {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20179h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, ConfirmCodeFreshUiState.m26384b((ConfirmCodeFreshUiState) value, null, false, false, AbstractC6819u.a.f21670a, 0, null, null, 0L, new ConfirmCodeFreshUiState.AbstractC6876a.a(str), null, 757, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j0 */
    public final void m23900j0(Function1 function1) {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20179h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, ConfirmCodeFreshUiState.m26384b((ConfirmCodeFreshUiState) value, null, false, false, null, 0, null, null, 0L, null, function1, 511, null)));
    }

    /* renamed from: k0 */
    private final void m23901k0(String str) {
        if (this.f20181j == VerificationChannel.LIBVERIFY) {
            this.f20178g.m67834j0(str);
        } else {
            m23908s0(str);
        }
    }

    /* renamed from: l0 */
    private final long m23902l0() {
        C14268a c14268a = C14268a.f42108a;
        ConfirmCodeFreshViewModel.ViewModelConfig viewModelConfig = this.f20184m;
        if (viewModelConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            viewModelConfig = null;
        }
        return c14268a.m50351a(viewModelConfig.getCredential(), this.f20181j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m0 */
    public final void m23903m0(InterfaceC22261f.b.a.AbstractC23843a abstractC23843a) {
        if (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.g) {
            m23900j0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.confirmcode.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginConfirmCodeViewModel.m23904n0((InterfaceC3414c) obj);
                }
            });
            return;
        }
        if ((abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.C23845b) || (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.d) || (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.i) || (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.f)) {
            m23898h0(abstractC23843a.mo70917a());
        } else {
            if (!(abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.C23844a) && !(abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.e) && !(abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.h) && !(abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            m23899i0(abstractC23843a.mo70917a());
        }
    }

    /* renamed from: n0 */
    public static final Unit m23904n0(InterfaceC3414c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo15265a();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o0 */
    public final void m23905o0(VerificationChannel verificationChannel, VerificationResendCodeData verificationResendCodeData) {
        Object value;
        ConfirmCodeFreshUiState confirmCodeFreshUiState;
        Integer codeLength;
        Integer resendIntervalSec;
        InterfaceC18369w0 interfaceC18369w0 = this.f20179h;
        do {
            value = interfaceC18369w0.getValue();
            confirmCodeFreshUiState = (ConfirmCodeFreshUiState) value;
            codeLength = verificationResendCodeData.getCodeLength();
        } while (!interfaceC18369w0.mo58754e(value, ConfirmCodeFreshUiState.m26384b(confirmCodeFreshUiState, null, false, false, null, codeLength != null ? codeLength.intValue() : 6, null, null, 0L, null, null, 1007, null)));
        String flowSessionId = verificationResendCodeData.getFlowSessionId();
        if (flowSessionId == null) {
            flowSessionId = "";
        }
        this.f20182k = flowSessionId;
        ConfirmCodeFreshViewModel.ViewModelConfig viewModelConfig = this.f20184m;
        if (viewModelConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            viewModelConfig = null;
        }
        String credential = viewModelConfig.getCredential();
        ResendCodeData resendCodeData = verificationResendCodeData.getResendCodeData();
        m23915r0(verificationChannel, credential, (resendCodeData == null || (resendIntervalSec = resendCodeData.getResendIntervalSec()) == null) ? 30 : resendIntervalSec.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p0 */
    public final void m23906p0(InterfaceC5769n.a.AbstractC23640a abstractC23640a) {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20179h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, ConfirmCodeFreshUiState.m26384b((ConfirmCodeFreshUiState) value, null, false, false, null, 0, null, null, 0L, null, null, 1021, null)));
        if (abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.b) {
            m23898h0(((InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.b) abstractC23640a).mo23261a());
            return;
        }
        if (!(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.C23642a) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.c) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.d) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.e) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.b) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.c)) {
            throw new NoWhenBranchMatchedException();
        }
        m23899i0(abstractC23640a.mo23261a());
    }

    /* renamed from: q0 */
    private final void m23907q0(VerificationChannel verificationChannel) {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20179h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, ConfirmCodeFreshUiState.m26384b((ConfirmCodeFreshUiState) value, null, true, false, null, 0, null, null, 0L, null, null, 1021, null)));
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginConfirmCodeViewModel$requestCodeAgain$2(this, verificationChannel, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s0 */
    public final void m23908s0(String str) {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20179h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, ConfirmCodeFreshUiState.m26384b((ConfirmCodeFreshUiState) value, null, false, false, AbstractC6819u.b.f21671a, 0, null, null, 0L, null, null, ErrorCode.PAK_FILE_HASH_MISMATCH, null)));
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginConfirmCodeViewModel$verifyCode$2(this, str, null), 3, null);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshViewModel
    /* renamed from: I */
    public void mo23909I(String code, boolean z11) {
        Object value;
        Intrinsics.checkNotNullParameter(code, "code");
        if (z11) {
            m23901k0(code);
            return;
        }
        InterfaceC18369w0 interfaceC18369w0 = this.f20179h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, ConfirmCodeFreshUiState.m26384b((ConfirmCodeFreshUiState) value, null, false, false, AbstractC6819u.a.f21670a, 0, null, null, 0L, null, null, ErrorCode.PAK_FILE_HASH_MISMATCH, null)));
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshViewModel
    /* renamed from: L */
    public void mo23910L(VerificationChannel channel) {
        Object value;
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.f20181j = channel;
        InterfaceC18369w0 interfaceC18369w0 = this.f20179h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, ConfirmCodeFreshUiState.m26384b((ConfirmCodeFreshUiState) value, null, false, false, AbstractC6819u.a.f21670a, 0, null, null, 0L, null, null, ErrorCode.PAK_FILE_HASH_MISMATCH, null)));
        if (channel != VerificationChannel.LIBVERIFY) {
            this.f20178g.m67831g0(VerificationApi.CancelReason.CANCELLED_BY_USER);
            m23907q0(channel);
            return;
        }
        this.f20178g.m67839o0();
        ConfirmCodeFreshViewModel.ViewModelConfig viewModelConfig = this.f20184m;
        ConfirmCodeFreshViewModel.ViewModelConfig viewModelConfig2 = null;
        if (viewModelConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            viewModelConfig = null;
        }
        String credential = viewModelConfig.getCredential();
        ConfirmCodeFreshViewModel.ViewModelConfig viewModelConfig3 = this.f20184m;
        if (viewModelConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        } else {
            viewModelConfig2 = viewModelConfig3;
        }
        m23915r0(channel, credential, viewModelConfig2.getResendIntervalSec());
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshViewModel
    public void clean() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20179h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, ConfirmCodeFreshUiState.m26384b((ConfirmCodeFreshUiState) value, null, false, false, null, 0, null, null, 0L, null, null, 249, null)));
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshViewModel
    /* renamed from: i */
    public long mo23911i() {
        return m23902l0();
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshViewModel
    /* renamed from: j */
    public void mo23912j(String token, String sessionId) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginConfirmCodeViewModel$onVerify$1(this, sessionId, token, null), 3, null);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshViewModel
    /* renamed from: m */
    public void mo23913m(ConfirmCodeFreshViewModel.ViewModelConfig config) {
        Object value;
        Intrinsics.checkNotNullParameter(config, "config");
        this.f20184m = config;
        this.f20182k = config.getFlowSessionId();
        this.f20181j = config.getChannel();
        InterfaceC18369w0 interfaceC18369w0 = this.f20179h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, ConfirmCodeFreshUiState.m26384b((ConfirmCodeFreshUiState) value, null, false, false, null, config.getCodeLength(), null, null, 0L, null, null, 1007, null)));
        m23915r0(config.getChannel(), config.getCredential(), config.getResendIntervalSec());
        if (config.getChannel() == VerificationChannel.LIBVERIFY) {
            this.f20178g.m67840p0(config.getCredential());
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshViewModel
    /* renamed from: o */
    public void mo23914o() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginConfirmCodeViewModel$onBackClick$1(this, null), 3, null);
    }

    /* renamed from: r0 */
    public final void m23915r0(VerificationChannel verificationChannel, String str, int i11) {
        LoginConfirmCodeViewModel loginConfirmCodeViewModel = this;
        VerificationChannel verificationChannel2 = verificationChannel;
        C14268a.f42108a.m50355e(str, verificationChannel2, i11);
        InterfaceC18369w0 interfaceC18369w0 = loginConfirmCodeViewModel.f20179h;
        while (true) {
            Object value = interfaceC18369w0.getValue();
            ConfirmCodeFreshUiState confirmCodeFreshUiState = (ConfirmCodeFreshUiState) value;
            ConfirmCodeFreshViewModel.ViewModelConfig viewModelConfig = loginConfirmCodeViewModel.f20184m;
            if (viewModelConfig == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                viewModelConfig = null;
            }
            if (interfaceC18369w0.mo58754e(value, ConfirmCodeFreshUiState.m26384b(confirmCodeFreshUiState, null, false, false, null, 0, verificationChannel2, viewModelConfig.getResendCodeChannels(), loginConfirmCodeViewModel.m23902l0(), null, null, 797, null))) {
                return;
            }
            loginConfirmCodeViewModel = this;
            verificationChannel2 = verificationChannel;
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshViewModel
    /* renamed from: s */
    public InterfaceC18308h1 mo23916s() {
        return this.f20180i;
    }
}
