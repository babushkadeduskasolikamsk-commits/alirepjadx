package com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.ConfirmCodeFreshFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.InterfaceC6842m;
import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import com.aliexpress.aer.login.tools.dto.ResendCodeData;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p191el.C14268a;

/* loaded from: classes4.dex */
public abstract class BaseConfirmCodeFreshViewModel extends AbstractC2165o0 {

    /* renamed from: d */
    public final ConfirmCodeAnalytics f21677d;

    /* renamed from: e */
    public final InterfaceC5769n f21678e;

    /* renamed from: f */
    public final InterfaceC18369w0 f21679f;

    /* renamed from: g */
    public final InterfaceC18308h1 f21680g;

    /* renamed from: h */
    public String f21681h;

    /* renamed from: i */
    public final String f21682i;

    /* renamed from: j */
    public int f21683j;

    /* renamed from: k */
    public VerificationChannel f21684k;

    /* renamed from: l */
    public List f21685l;

    /* renamed from: m */
    public String f21686m;

    /* renamed from: n */
    public final boolean f21687n;

    public BaseConfirmCodeFreshViewModel(ConfirmCodeAnalytics confirmCodeAnalytics, InterfaceC5769n verificationResendCodeRepository, ConfirmCodeFreshFragment.Config config) {
        Intrinsics.checkNotNullParameter(confirmCodeAnalytics, "confirmCodeAnalytics");
        Intrinsics.checkNotNullParameter(verificationResendCodeRepository, "verificationResendCodeRepository");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f21677d = confirmCodeAnalytics;
        this.f21678e = verificationResendCodeRepository;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(InterfaceC6842m.c.f21723a);
        this.f21679f = interfaceC18369w0M58842a;
        this.f21680g = AbstractC18300f.m58811e(interfaceC18369w0M58842a);
        this.f21681h = "";
        this.f21682i = config.getCredential();
        this.f21683j = config.getCodeLength();
        this.f21684k = config.getCurrentVerificationChannel();
        this.f21685l = config.getRequestCodeVerificationChannels();
        this.f21686m = config.getFlowSessionId();
        this.f21687n = config.getIsOldCredentialVerify();
    }

    /* renamed from: I */
    public abstract void mo26140I(String str, boolean z11);

    /* renamed from: S */
    public String m26141S() {
        return this.f21677d.getPageName();
    }

    /* renamed from: T */
    public final String m26142T() {
        return this.f21681h;
    }

    /* renamed from: U */
    public final int m26143U() {
        return this.f21683j;
    }

    /* renamed from: V */
    public final String m26144V() {
        return this.f21682i;
    }

    /* renamed from: W */
    public final VerificationChannel m26145W() {
        return this.f21684k;
    }

    /* renamed from: X */
    public final String m26146X() {
        return this.f21686m;
    }

    /* renamed from: Y */
    public final InterfaceC18369w0 m26147Y() {
        return this.f21679f;
    }

    /* renamed from: Z */
    public final List m26148Z() {
        return this.f21685l;
    }

    /* renamed from: a0 */
    public final long m26149a0() {
        return C14268a.f42108a.m50351a(this.f21682i, this.f21684k);
    }

    /* renamed from: b0 */
    public void m26150b0(String str) {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f21679f;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, new InterfaceC6842m.b.C23655b(str)));
    }

    /* renamed from: c0 */
    public void m26151c0(VerificationChannel channel, VerificationResendCodeData verificationResendCodeData) {
        Object value;
        Integer resendIntervalSec;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(verificationResendCodeData, "verificationResendCodeData");
        String flowSessionId = verificationResendCodeData.getFlowSessionId();
        if (flowSessionId == null) {
            flowSessionId = "";
        }
        this.f21686m = flowSessionId;
        Integer codeLength = verificationResendCodeData.getCodeLength();
        this.f21683j = codeLength != null ? codeLength.intValue() : 6;
        C14268a c14268a = C14268a.f42108a;
        String str = this.f21682i;
        ResendCodeData resendCodeData = verificationResendCodeData.getResendCodeData();
        c14268a.m50355e(str, channel, (resendCodeData == null || (resendIntervalSec = resendCodeData.getResendIntervalSec()) == null) ? 30 : resendIntervalSec.intValue());
        InterfaceC18369w0 interfaceC18369w0 = this.f21679f;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, new InterfaceC6842m.e(this.f21682i, this.f21683j, this.f21684k, this.f21685l, m26149a0())));
    }

    /* renamed from: d0 */
    public void m26152d0(InterfaceC5769n.a.AbstractC23640a.AbstractC23641a result) {
        Object value;
        Object value2;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.b) {
            InterfaceC18369w0 interfaceC18369w0 = this.f21679f;
            do {
                value2 = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value2, new InterfaceC6842m.b.a(((InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.b) result).mo23261a())));
            return;
        }
        if (!(result instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.e) && !(result instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.d) && !(result instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.c) && !(result instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.C23642a)) {
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC18369w0 interfaceC18369w02 = this.f21679f;
        do {
            value = interfaceC18369w02.getValue();
        } while (!interfaceC18369w02.mo58754e(value, new InterfaceC6842m.b.C23655b(result.mo23261a())));
    }

    /* renamed from: e0 */
    public void m26153e0() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f21679f;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, InterfaceC6842m.d.f21724a));
    }

    /* renamed from: f0 */
    public final boolean m26154f0() {
        return this.f21687n;
    }

    /* renamed from: g0 */
    public void m26155g0() {
        this.f21677d.mo19578b();
    }

    /* renamed from: h0 */
    public void m26156h0() {
        this.f21677d.mo19579c();
    }

    /* renamed from: i */
    public long m26157i() {
        return m26149a0();
    }

    /* renamed from: i0 */
    public void m26158i0(VerificationChannel channel) {
        Object value;
        Object value2;
        Intrinsics.checkNotNullParameter(channel, "channel");
        InterfaceC18369w0 interfaceC18369w0 = this.f21679f;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, InterfaceC6842m.a.f21720a));
        this.f21684k = channel;
        InterfaceC18369w0 interfaceC18369w02 = this.f21679f;
        do {
            value2 = interfaceC18369w02.getValue();
        } while (!interfaceC18369w02.mo58754e(value2, InterfaceC6842m.c.f21723a));
        m26159j0(channel);
    }

    /* renamed from: j0 */
    public void m26159j0(VerificationChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new BaseConfirmCodeFreshViewModel$requestCodeAgain$1(this, channel, null), 3, null);
    }

    /* renamed from: k0 */
    public final void m26160k0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f21681h = str;
    }

    /* renamed from: s */
    public final InterfaceC18308h1 m26161s() {
        return this.f21680g;
    }
}
