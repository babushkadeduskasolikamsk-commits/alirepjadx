package com.aliexpress.aer.binding.common.unified.verifyPrimaryCredential;

import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6803f0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6819u;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import md.AbstractC19102b;
import ru.mail.libverify.controls.VerificationController;
import uk.InterfaceC22257b;

/* loaded from: classes4.dex */
public final class VerifyPrimaryCredentialViewModel extends AbstractC19102b {

    /* renamed from: s */
    public final InterfaceC22257b f16830s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifyPrimaryCredentialViewModel(InterfaceC22257b verifyCodeRepository, InterfaceC5769n verificationResendCodeRepository, VerificationController libverifyController) {
        super(verificationResendCodeRepository, libverifyController);
        Intrinsics.checkNotNullParameter(verifyCodeRepository, "verifyCodeRepository");
        Intrinsics.checkNotNullParameter(verificationResendCodeRepository, "verificationResendCodeRepository");
        Intrinsics.checkNotNullParameter(libverifyController, "libverifyController");
        this.f16830s = verifyCodeRepository;
    }

    /* renamed from: G0 */
    public final void m19369G0(InterfaceC22257b.a.AbstractC23835a.AbstractC23836a abstractC23836a) {
        if (abstractC23836a instanceof InterfaceC22257b.a.AbstractC23835a.AbstractC23836a.b) {
            mo19562h().mo26037t0(new AbstractC6819u.c(((InterfaceC22257b.a.AbstractC23835a.AbstractC23836a.b) abstractC23836a).m70910a()));
            m26076x0();
        } else if (abstractC23836a instanceof InterfaceC22257b.a.AbstractC23835a.AbstractC23836a.C23837a) {
            mo19562h().mo26037t0(new AbstractC6819u.c(((InterfaceC22257b.a.AbstractC23835a.AbstractC23836a.C23837a) abstractC23836a).m70909a()));
        } else {
            if (!(abstractC23836a instanceof InterfaceC22257b.a.AbstractC23835a.AbstractC23836a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            mo19562h().mo26037t0(AbstractC6819u.a.f21670a);
            mo19562h().mo26034b().invoke(((InterfaceC22257b.a.AbstractC23835a.AbstractC23836a.c) abstractC23836a).m70911a());
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeViewModel
    /* renamed from: z0 */
    public void mo19364z0(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        mo19562h().mo26037t0(AbstractC6819u.b.f21671a);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new VerifyPrimaryCredentialViewModel$verifyCode$1(this, code, null), 3, null);
        if (Intrinsics.areEqual(mo19562h().mo26029E(), AbstractC6803f0.b.f21657a)) {
            mo19562h().mo26039y1(m26062h0());
        }
    }
}
