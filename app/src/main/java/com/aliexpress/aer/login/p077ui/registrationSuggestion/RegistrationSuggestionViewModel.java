package com.aliexpress.aer.login.p077ui.registrationSuggestion;

import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.repositories.InterfaceC5694m0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.domain.RegisterPhoneUseCase;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.InterfaceC6639b0;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionFreshViewModel;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import p301ik.InterfaceC15406a;
import p334ji.AbstractC17521a;

/* loaded from: classes4.dex */
public final class RegistrationSuggestionViewModel extends AbstractC17521a {

    /* renamed from: i */
    public final InterfaceC5694m0 f21362i;

    /* renamed from: j */
    public final InterfaceC5703r f21363j;

    /* renamed from: k */
    public final ProcessUseCase f21364k;

    /* renamed from: l */
    public final RegisterPhoneUseCase f21365l;

    /* renamed from: m */
    public final C5786a f21366m;

    /* renamed from: n */
    public final RegistrationSuggestionFreshViewModel.InterfaceC6631a f21367n;

    /* renamed from: o */
    public final InterfaceC6639b0 f21368o;

    /* renamed from: p */
    public RegistrationParams f21369p;

    public RegistrationSuggestionViewModel(InterfaceC5694m0 suggestRegisterRepository, InterfaceC5703r layoutRepository, ProcessUseCase processUseCase, RegisterPhoneUseCase registerPhoneUseCase, C5786a saveLocalUserDataUseCase, RegistrationSuggestionFreshViewModel.InterfaceC6631a analytics) {
        Intrinsics.checkNotNullParameter(suggestRegisterRepository, "suggestRegisterRepository");
        Intrinsics.checkNotNullParameter(layoutRepository, "layoutRepository");
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        Intrinsics.checkNotNullParameter(registerPhoneUseCase, "registerPhoneUseCase");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f21362i = suggestRegisterRepository;
        this.f21363j = layoutRepository;
        this.f21364k = processUseCase;
        this.f21365l = registerPhoneUseCase;
        this.f21366m = saveLocalUserDataUseCase;
        this.f21367n = analytics;
        this.f21368o = new RegistrationSuggestionViewModel$viewProxy$1(this);
    }

    /* renamed from: l0 */
    private final void m25721l0() {
        mo19562h().mo25655t1(InterfaceC6639b0.a.b.f21385a);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new RegistrationSuggestionViewModel$loadLayout$1(this, null), 3, null);
    }

    /* renamed from: o0 */
    public static final Unit m25722o0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53482D();
        return Unit.INSTANCE;
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public InterfaceC6639b0 mo19562h() {
        return this.f21368o;
    }

    /* renamed from: k0 */
    public final void m25724k0(RegistrationParams registrationParams) {
        Intrinsics.checkNotNullParameter(registrationParams, "registrationParams");
        this.f21369p = registrationParams;
        m25721l0();
    }

    /* renamed from: m0 */
    public final void m25725m0() {
        RegistrationSuggestionFreshViewModel.InterfaceC6631a interfaceC6631a = this.f21367n;
        RegistrationParams registrationParams = this.f21369p;
        interfaceC6631a.mo25700c(registrationParams != null ? registrationParams.getVerificationChannel() : null);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new RegistrationSuggestionViewModel$onCreateButtonClick$1(this, null), 3, null);
    }

    /* renamed from: n0 */
    public final void m25726n0() {
        String flowSessionId;
        RegistrationParams registrationParams = this.f21369p;
        if (registrationParams == null || (flowSessionId = registrationParams.getFlowSessionId()) == null || flowSessionId.length() != 0) {
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.c0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RegistrationSuggestionViewModel.m25722o0((InterfaceC15406a) obj);
                }
            });
        } else {
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new C6635x565914c(this, null), 3, null);
        }
    }

    /* renamed from: p0 */
    public final void m25727p0() {
        m25721l0();
    }
}
