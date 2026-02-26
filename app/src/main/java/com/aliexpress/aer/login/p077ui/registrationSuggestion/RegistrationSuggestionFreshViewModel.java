package com.aliexpress.aer.login.p077ui.registrationSuggestion;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.repositories.InterfaceC5694m0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.domain.RegisterPhoneUseCase;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionUiState;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18299e1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p301ik.InterfaceC15406a;

/* loaded from: classes4.dex */
public final class RegistrationSuggestionFreshViewModel extends AbstractC2165o0 {

    /* renamed from: d */
    public final InterfaceC5694m0 f21346d;

    /* renamed from: e */
    public final InterfaceC5703r f21347e;

    /* renamed from: f */
    public final ProcessUseCase f21348f;

    /* renamed from: g */
    public final RegisterPhoneUseCase f21349g;

    /* renamed from: h */
    public final C5786a f21350h;

    /* renamed from: i */
    public final InterfaceC6631a f21351i;

    /* renamed from: j */
    public final InterfaceC18369w0 f21352j;

    /* renamed from: k */
    public final InterfaceC18308h1 f21353k;

    /* renamed from: l */
    public RegistrationParams f21354l;

    /* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFreshViewModel$a */
    public interface InterfaceC6631a {
        /* renamed from: a */
        void mo25698a(VerificationChannel verificationChannel, String str);

        /* renamed from: b */
        void mo25699b(VerificationChannel verificationChannel);

        /* renamed from: c */
        void mo25700c(VerificationChannel verificationChannel);
    }

    public RegistrationSuggestionFreshViewModel(InterfaceC5694m0 suggestRegisterRepository, InterfaceC5703r layoutRepository, ProcessUseCase processUseCase, RegisterPhoneUseCase registerPhoneUseCase, C5786a saveLocalUserDataUseCase, InterfaceC6631a analytics) {
        Intrinsics.checkNotNullParameter(suggestRegisterRepository, "suggestRegisterRepository");
        Intrinsics.checkNotNullParameter(layoutRepository, "layoutRepository");
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        Intrinsics.checkNotNullParameter(registerPhoneUseCase, "registerPhoneUseCase");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f21346d = suggestRegisterRepository;
        this.f21347e = layoutRepository;
        this.f21348f = processUseCase;
        this.f21349g = registerPhoneUseCase;
        this.f21350h = saveLocalUserDataUseCase;
        this.f21351i = analytics;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new RegistrationSuggestionUiState(null, false, null, null, null, 31, null));
        this.f21352j = interfaceC18369w0M58842a;
        this.f21353k = AbstractC18300f.m58812e0(interfaceC18369w0M58842a, AbstractC2167p0.m10401a(this), InterfaceC18299e1.f53512a.m58775a(), interfaceC18369w0M58842a.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b0 */
    public final void m25690b0(Function1 function1) {
        InterfaceC18369w0 interfaceC18369w0 = this.f21352j;
        while (true) {
            Object value = interfaceC18369w0.getValue();
            Function1 function12 = function1;
            if (interfaceC18369w0.mo58754e(value, RegistrationSuggestionUiState.m25705b((RegistrationSuggestionUiState) value, null, false, null, null, function12, 15, null))) {
                return;
            } else {
                function1 = function12;
            }
        }
    }

    /* renamed from: d0 */
    private final void m25691d0() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f21352j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, RegistrationSuggestionUiState.m25705b((RegistrationSuggestionUiState) value, RegistrationSuggestionUiState.ScreenState.LOADING, false, null, null, null, 30, null)));
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new RegistrationSuggestionFreshViewModel$loadLayout$2(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g0 */
    public static final Unit m25692g0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53482D();
        return Unit.INSTANCE;
    }

    /* renamed from: c0 */
    public final void m25693c0(RegistrationParams registrationParams) {
        Intrinsics.checkNotNullParameter(registrationParams, "registrationParams");
        this.f21354l = registrationParams;
        m25691d0();
    }

    public final void clean() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f21352j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, RegistrationSuggestionUiState.m25705b((RegistrationSuggestionUiState) value, null, false, null, null, null, 11, null)));
    }

    /* renamed from: e0 */
    public final void m25694e0() {
        InterfaceC6631a interfaceC6631a = this.f21351i;
        RegistrationParams registrationParams = this.f21354l;
        interfaceC6631a.mo25700c(registrationParams != null ? registrationParams.getVerificationChannel() : null);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new RegistrationSuggestionFreshViewModel$onCreateButtonClick$1(this, null), 3, null);
    }

    /* renamed from: f0 */
    public final void m25695f0() {
        String flowSessionId;
        RegistrationParams registrationParams = this.f21354l;
        if (registrationParams == null || (flowSessionId = registrationParams.getFlowSessionId()) == null || flowSessionId.length() != 0) {
            m25690b0(new Function1() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RegistrationSuggestionFreshViewModel.m25692g0((InterfaceC15406a) obj);
                }
            });
        } else {
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new C6632xd2b11b00(this, null), 3, null);
        }
    }

    /* renamed from: h0 */
    public final void m25696h0() {
        m25691d0();
    }

    /* renamed from: s */
    public final InterfaceC18308h1 m25697s() {
        return this.f21353k;
    }
}
