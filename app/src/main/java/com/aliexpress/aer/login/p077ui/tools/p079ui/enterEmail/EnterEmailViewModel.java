package com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail;

import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.p077ui.tools.data.models.RequestCodeResult;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail.AbstractC6949s;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18512v1;
import p040bl.InterfaceC3417f;
import p160dl.InterfaceC14065e;
import p191el.C14268a;
import p334ji.AbstractC17521a;
import uk.InterfaceC22258c;

/* loaded from: classes4.dex */
public final class EnterEmailViewModel extends AbstractC17521a {

    /* renamed from: i */
    public final InterfaceC22258c f21908i;

    /* renamed from: j */
    public final InterfaceC14065e f21909j;

    /* renamed from: k */
    public final InterfaceC6943m f21910k;

    /* renamed from: l */
    public String f21911l;

    /* renamed from: m */
    public Map f21912m;

    public EnterEmailViewModel(InterfaceC22258c initVerifyRepository, InterfaceC14065e userCredentialsChangeAnalytics) {
        Intrinsics.checkNotNullParameter(initVerifyRepository, "initVerifyRepository");
        Intrinsics.checkNotNullParameter(userCredentialsChangeAnalytics, "userCredentialsChangeAnalytics");
        this.f21908i = initVerifyRepository;
        this.f21909j = userCredentialsChangeAnalytics;
        this.f21910k = new EnterEmailViewModel$viewProxy$1(this);
        this.f21912m = new LinkedHashMap();
    }

    /* renamed from: n0 */
    public static final Unit m26504n0(InterfaceC3417f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo15270b();
        return Unit.INSTANCE;
    }

    /* renamed from: q0 */
    private final void m26505q0(String str, VerificationChannel verificationChannel, RequestCodeResult requestCodeResult) {
        List listFilterNotNull = CollectionsKt.filterNotNull(requestCodeResult.getVerifyChannels());
        String flowSessionId = requestCodeResult.getFlowSessionId();
        int resendIntervalSec = requestCodeResult.getResendIntervalSec();
        Integer codeLength = requestCodeResult.getCodeLength();
        final BaseConfirmCodeViewModel.ViewModelConfig viewModelConfig = new BaseConfirmCodeViewModel.ViewModelConfig(str, verificationChannel, listFilterNotNull, flowSessionId, resendIntervalSec, codeLength != null ? codeLength.intValue() : 6);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterEmailViewModel.m26506r0(viewModelConfig, (InterfaceC3417f) obj);
            }
        });
    }

    /* renamed from: r0 */
    public static final Unit m26506r0(BaseConfirmCodeViewModel.ViewModelConfig viewModelConfig, InterfaceC3417f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo15271s(viewModelConfig);
        return Unit.INSTANCE;
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public InterfaceC6943m mo19562h() {
        return this.f21910k;
    }

    /* renamed from: j0 */
    public final void m26508j0(String flowSessionId) {
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        this.f21911l = flowSessionId;
    }

    /* renamed from: k0 */
    public final InterfaceC18512v1 m26509k0(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        return AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new EnterEmailViewModel$onConfirmClick$1(email, this, null), 3, null);
    }

    /* renamed from: l0 */
    public final void m26510l0() {
        mo19562h().mo26493k1(null);
    }

    /* renamed from: m0 */
    public final void m26511m0() {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterEmailViewModel.m26504n0((InterfaceC3417f) obj);
            }
        });
    }

    /* renamed from: o0 */
    public final void m26512o0(String str, RequestCodeResult requestCodeResult) {
        this.f21912m.put(str, requestCodeResult);
        VerificationChannel channel = requestCodeResult.getChannel();
        if (channel == null) {
            mo19562h().mo26492d().invoke(AbstractC6949s.b.f21934a);
        } else {
            C14268a.f42108a.m50355e(str, channel, requestCodeResult.getResendIntervalSec());
            m26505q0(str, channel, requestCodeResult);
        }
    }

    /* renamed from: p0 */
    public final InterfaceC18512v1 m26513p0(String str) {
        return AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new EnterEmailViewModel$requestCode$1(this, str, null), 3, null);
    }

    /* renamed from: s0 */
    public final void m26514s0(String str) {
        RequestCodeResult requestCodeResult = (RequestCodeResult) this.f21912m.get(str);
        VerificationChannel channel = requestCodeResult != null ? requestCodeResult.getChannel() : null;
        if (channel == null || !C14268a.f42108a.m50354d(str, channel)) {
            m26513p0(str);
        } else {
            m26505q0(str, channel, requestCodeResult);
        }
    }
}
