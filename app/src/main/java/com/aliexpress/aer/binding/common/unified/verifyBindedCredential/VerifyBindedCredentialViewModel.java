package com.aliexpress.aer.binding.common.unified.verifyBindedCredential;

import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.p077ui.tools.data.models.BindingVerifyAttemptData;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6803f0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6819u;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeViewModel;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import com.aliexpress.aer.login.tools.dto.ResendCodeData;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import md.AbstractC19102b;
import p191el.C14268a;
import p430nd.InterfaceC19428a;
import ru.mail.libverify.controls.VerificationController;
import uk.InterfaceC22256a;

/* loaded from: classes4.dex */
public final class VerifyBindedCredentialViewModel extends AbstractC19102b {

    /* renamed from: s */
    public final InterfaceC22256a f16827s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifyBindedCredentialViewModel(InterfaceC22256a bindingVerifyAttemptRepository, InterfaceC5769n verificationResendCodeRepository, VerificationController libverifyController) {
        super(verificationResendCodeRepository, libverifyController);
        Intrinsics.checkNotNullParameter(bindingVerifyAttemptRepository, "bindingVerifyAttemptRepository");
        Intrinsics.checkNotNullParameter(verificationResendCodeRepository, "verificationResendCodeRepository");
        Intrinsics.checkNotNullParameter(libverifyController, "libverifyController");
        this.f16827s = bindingVerifyAttemptRepository;
    }

    /* renamed from: L0 */
    public static final Unit m19360L0(InterfaceC19428a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo62325c();
        return Unit.INSTANCE;
    }

    /* renamed from: M0 */
    public static final Unit m19361M0(String str, InterfaceC22256a.a.b bVar, InterfaceC19428a it) {
        List<VerificationChannel> listEmptyList;
        Integer codeLength;
        ResendCodeData resendCodeData;
        Integer resendIntervalSec;
        ResendCodeData resendCodeData2;
        Intrinsics.checkNotNullParameter(it, "it");
        BindingVerifyAttemptData.Result result = bVar.m70908a().getResult();
        VerificationChannel channel = result != null ? result.getChannel() : null;
        Intrinsics.checkNotNull(channel);
        BindingVerifyAttemptData.Result result2 = bVar.m70908a().getResult();
        if (result2 == null || (resendCodeData2 = result2.getResendCodeData()) == null || (listEmptyList = resendCodeData2.getResendChannels()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<VerificationChannel> list = listEmptyList;
        BindingVerifyAttemptData.Result result3 = bVar.m70908a().getResult();
        String flowSessionId = result3 != null ? result3.getFlowSessionId() : null;
        Intrinsics.checkNotNull(flowSessionId);
        BindingVerifyAttemptData.Result result4 = bVar.m70908a().getResult();
        int iIntValue = (result4 == null || (resendCodeData = result4.getResendCodeData()) == null || (resendIntervalSec = resendCodeData.getResendIntervalSec()) == null) ? 0 : resendIntervalSec.intValue();
        BindingVerifyAttemptData.Result result5 = bVar.m70908a().getResult();
        it.mo62324a(new BaseConfirmCodeViewModel.ViewModelConfig(str, channel, list, flowSessionId, iIntValue, (result5 == null || (codeLength = result5.getCodeLength()) == null) ? 6 : codeLength.intValue()));
        return Unit.INSTANCE;
    }

    /* renamed from: J0 */
    public final void m19362J0(InterfaceC22256a.a.AbstractC23832a.AbstractC23833a abstractC23833a) {
        if (abstractC23833a instanceof InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.C23834a) {
            mo19562h().mo26037t0(new AbstractC6819u.c(((InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.C23834a) abstractC23833a).mo70905a()));
            return;
        }
        if ((abstractC23833a instanceof InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.b) || (abstractC23833a instanceof InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.e) || (abstractC23833a instanceof InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.d) || (abstractC23833a instanceof InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.f)) {
            mo19562h().mo26037t0(AbstractC6819u.a.f21670a);
            mo19562h().mo26034b().invoke(abstractC23833a.mo70905a());
        } else {
            if (!(abstractC23833a instanceof InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            mo19562h().mo26037t0(new AbstractC6819u.c(((InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.c) abstractC23833a).mo70905a()));
            m26076x0();
        }
    }

    /* renamed from: K0 */
    public final void m19363K0(final InterfaceC22256a.a.b bVar) {
        final String emailMask;
        ResendCodeData resendCodeData;
        Integer resendIntervalSec;
        String code = bVar.m70908a().getCode();
        if (Intrinsics.areEqual(code, "OK")) {
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.binding.common.unified.verifyBindedCredential.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VerifyBindedCredentialViewModel.m19360L0((InterfaceC19428a) obj);
                }
            });
            return;
        }
        if (Intrinsics.areEqual(code, "CONFIRM_REQUIRED")) {
            BindingVerifyAttemptData.Result result = bVar.m70908a().getResult();
            if (result == null || (emailMask = result.getPhoneMask()) == null) {
                BindingVerifyAttemptData.Result result2 = bVar.m70908a().getResult();
                emailMask = result2 != null ? result2.getEmailMask() : null;
            }
            BindingVerifyAttemptData.Result result3 = bVar.m70908a().getResult();
            if ((result3 != null ? result3.getChannel() : null) != null) {
                BindingVerifyAttemptData.Result result4 = bVar.m70908a().getResult();
                if ((result4 != null ? result4.getFlowSessionId() : null) != null && emailMask != null) {
                    C14268a c14268a = C14268a.f42108a;
                    BindingVerifyAttemptData.Result result5 = bVar.m70908a().getResult();
                    VerificationChannel channel = result5 != null ? result5.getChannel() : null;
                    Intrinsics.checkNotNull(channel);
                    BindingVerifyAttemptData.Result result6 = bVar.m70908a().getResult();
                    c14268a.m50355e(emailMask, channel, (result6 == null || (resendCodeData = result6.getResendCodeData()) == null || (resendIntervalSec = resendCodeData.getResendIntervalSec()) == null) ? 0 : resendIntervalSec.intValue());
                    mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.binding.common.unified.verifyBindedCredential.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VerifyBindedCredentialViewModel.m19361M0(emailMask, bVar, (InterfaceC19428a) obj);
                        }
                    });
                    return;
                }
            }
            mo19562h().mo26034b().invoke(null);
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeViewModel
    /* renamed from: z0 */
    public void mo19364z0(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        mo19562h().mo26037t0(AbstractC6819u.b.f21671a);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new VerifyBindedCredentialViewModel$verifyCode$1(this, code, null), 3, null);
        if (Intrinsics.areEqual(mo19562h().mo26029E(), AbstractC6803f0.b.f21657a)) {
            mo19562h().mo26039y1(m26062h0());
        }
    }
}
