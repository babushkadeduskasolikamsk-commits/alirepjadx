package com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh;

import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.p077ui.tools.data.models.BindingVerifyAttemptData;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.ConfirmCodeFreshFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.InterfaceC6842m;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import com.aliexpress.aer.login.tools.dto.ResendCodeData;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p040bl.InterfaceC3412a;
import p191el.C14268a;
import uk.InterfaceC22256a;
import uk.InterfaceC22257b;

/* loaded from: classes4.dex */
public final class BindConfirmCodeFreshViewModel extends BaseConfirmCodeFreshViewModel {

    /* renamed from: o */
    public final InterfaceC22256a f21688o;

    /* renamed from: p */
    public final InterfaceC22257b f21689p;

    /* renamed from: q */
    public final InterfaceC3412a f21690q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindConfirmCodeFreshViewModel(InterfaceC22256a bindingVerifyAttemptRepository, InterfaceC22257b bindingVerifyConfirmRepository, InterfaceC3412a navigator, InterfaceC5769n verificationResendCodeRepository, ConfirmCodeAnalytics confirmCodeAnalytics, ConfirmCodeFreshFragment.Config config) {
        super(confirmCodeAnalytics, verificationResendCodeRepository, config);
        Intrinsics.checkNotNullParameter(bindingVerifyAttemptRepository, "bindingVerifyAttemptRepository");
        Intrinsics.checkNotNullParameter(bindingVerifyConfirmRepository, "bindingVerifyConfirmRepository");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(verificationResendCodeRepository, "verificationResendCodeRepository");
        Intrinsics.checkNotNullParameter(confirmCodeAnalytics, "confirmCodeAnalytics");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f21688o = bindingVerifyAttemptRepository;
        this.f21689p = bindingVerifyConfirmRepository;
        this.f21690q = navigator;
        m26147Y().setValue(new InterfaceC6842m.e(m26144V(), m26143U(), m26145W(), m26148Z(), m26149a0()));
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.BaseConfirmCodeFreshViewModel
    /* renamed from: I */
    public void mo26140I(String code, boolean z11) {
        Intrinsics.checkNotNullParameter(code, "code");
        m26160k0(code);
        if (z11) {
            m26168r0();
        }
    }

    /* renamed from: n0 */
    public final void m26164n0(InterfaceC22256a.a.AbstractC23832a.AbstractC23833a abstractC23833a) {
        Object value;
        Object value2;
        if (abstractC23833a instanceof InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.d) {
            InterfaceC18369w0 interfaceC18369w0M26147Y = m26147Y();
            do {
                value2 = interfaceC18369w0M26147Y.getValue();
            } while (!interfaceC18369w0M26147Y.mo58754e(value2, new InterfaceC6842m.b.C23655b(((InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.d) abstractC23833a).mo70905a())));
            return;
        }
        if (!(abstractC23833a instanceof InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.c) && !(abstractC23833a instanceof InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.C23834a) && !(abstractC23833a instanceof InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.e) && !(abstractC23833a instanceof InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.b) && !(abstractC23833a instanceof InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.f)) {
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC18369w0 interfaceC18369w0M26147Y2 = m26147Y();
        do {
            value = interfaceC18369w0M26147Y2.getValue();
        } while (!interfaceC18369w0M26147Y2.mo58754e(value, new InterfaceC6842m.b.a(abstractC23833a.mo70905a())));
    }

    /* renamed from: o0 */
    public final void m26165o0(BindingVerifyAttemptData bindingVerifyAttemptData) {
        String str;
        Object value;
        List<VerificationChannel> listEmptyList;
        Integer resendIntervalSec;
        Integer resendIntervalSec2;
        String code = bindingVerifyAttemptData.getCode();
        if (Intrinsics.areEqual(code, "OK")) {
            this.f21690q.mo15261d(m26154f0(), m26146X());
            return;
        }
        if (Intrinsics.areEqual(code, "CONFIRM_REQUIRED")) {
            BindingVerifyAttemptData.Result result = bindingVerifyAttemptData.getResult();
            if (result == null || (emailMask = result.getPhoneMask()) == null) {
                BindingVerifyAttemptData.Result result2 = bindingVerifyAttemptData.getResult();
                if (result2 != null) {
                    String emailMask = result2.getEmailMask();
                    str = emailMask;
                } else {
                    str = null;
                }
            } else {
                str = emailMask;
            }
            BindingVerifyAttemptData.Result result3 = bindingVerifyAttemptData.getResult();
            if ((result3 != null ? result3.getChannel() : null) == null || bindingVerifyAttemptData.getResult().getFlowSessionId() == null || str == null) {
                InterfaceC18369w0 interfaceC18369w0M26147Y = m26147Y();
                do {
                    value = interfaceC18369w0M26147Y.getValue();
                } while (!interfaceC18369w0M26147Y.mo58754e(value, new InterfaceC6842m.b.C23655b(null)));
                return;
            }
            C14268a c14268a = C14268a.f42108a;
            VerificationChannel channel = bindingVerifyAttemptData.getResult().getChannel();
            ResendCodeData resendCodeData = bindingVerifyAttemptData.getResult().getResendCodeData();
            c14268a.m50355e(str, channel, (resendCodeData == null || (resendIntervalSec2 = resendCodeData.getResendIntervalSec()) == null) ? 0 : resendIntervalSec2.intValue());
            VerificationChannel channel2 = bindingVerifyAttemptData.getResult().getChannel();
            ResendCodeData resendCodeData2 = bindingVerifyAttemptData.getResult().getResendCodeData();
            if (resendCodeData2 == null || (listEmptyList = resendCodeData2.getResendChannels()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<VerificationChannel> list = listEmptyList;
            ResendCodeData resendCodeData3 = bindingVerifyAttemptData.getResult().getResendCodeData();
            int iIntValue = (resendCodeData3 == null || (resendIntervalSec = resendCodeData3.getResendIntervalSec()) == null) ? 0 : resendIntervalSec.intValue();
            String flowSessionId = bindingVerifyAttemptData.getResult().getFlowSessionId();
            Integer codeLength = bindingVerifyAttemptData.getResult().getCodeLength();
            this.f21690q.mo15262i(new ConfirmCodeFreshFragment.Config(str, channel2, list, iIntValue, flowSessionId, true, codeLength != null ? codeLength.intValue() : 6));
        }
    }

    /* renamed from: p0 */
    public final void m26166p0(InterfaceC22257b.a.AbstractC23835a.AbstractC23836a abstractC23836a) {
        Object value;
        Object value2;
        Object value3;
        if (abstractC23836a instanceof InterfaceC22257b.a.AbstractC23835a.AbstractC23836a.b) {
            InterfaceC18369w0 interfaceC18369w0M26147Y = m26147Y();
            do {
                value3 = interfaceC18369w0M26147Y.getValue();
            } while (!interfaceC18369w0M26147Y.mo58754e(value3, new InterfaceC6842m.b.a(((InterfaceC22257b.a.AbstractC23835a.AbstractC23836a.b) abstractC23836a).m70910a())));
            return;
        }
        if (abstractC23836a instanceof InterfaceC22257b.a.AbstractC23835a.AbstractC23836a.c) {
            InterfaceC18369w0 interfaceC18369w0M26147Y2 = m26147Y();
            do {
                value2 = interfaceC18369w0M26147Y2.getValue();
            } while (!interfaceC18369w0M26147Y2.mo58754e(value2, new InterfaceC6842m.b.a(((InterfaceC22257b.a.AbstractC23835a.AbstractC23836a.c) abstractC23836a).m70911a())));
            return;
        }
        if (!(abstractC23836a instanceof InterfaceC22257b.a.AbstractC23835a.AbstractC23836a.C23837a)) {
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC18369w0 interfaceC18369w0M26147Y3 = m26147Y();
        do {
            value = interfaceC18369w0M26147Y3.getValue();
        } while (!interfaceC18369w0M26147Y3.mo58754e(value, new InterfaceC6842m.b.a(((InterfaceC22257b.a.AbstractC23835a.AbstractC23836a.C23837a) abstractC23836a).m70909a())));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m26167q0(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.BindConfirmCodeFreshViewModel$verifyBindedCredential$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.BindConfirmCodeFreshViewModel$verifyBindedCredential$1 r0 = (com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.BindConfirmCodeFreshViewModel$verifyBindedCredential$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.BindConfirmCodeFreshViewModel$verifyBindedCredential$1 r0 = new com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.BindConfirmCodeFreshViewModel$verifyBindedCredential$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            uk.a r6 = r5.f21688o
            java.lang.String r2 = r5.m26146X()
            java.lang.String r4 = r5.m26142T()
            r0.label = r3
            java.lang.Object r6 = r6.mo19408a(r2, r4, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            uk.a$a r6 = (uk.InterfaceC22256a.a) r6
            boolean r0 = r6 instanceof uk.InterfaceC22256a.a.b
            if (r0 == 0) goto L57
            uk.a$a$b r6 = (uk.InterfaceC22256a.a.b) r6
            com.aliexpress.aer.login.ui.tools.data.models.BindingVerifyAttemptData r6 = r6.m70908a()
            r5.m26165o0(r6)
            goto L7c
        L57:
            boolean r0 = r6 instanceof uk.InterfaceC22256a.a.AbstractC23832a.AbstractC23833a
            if (r0 == 0) goto L61
            uk.a$a$a$a r6 = (uk.InterfaceC22256a.a.AbstractC23832a.AbstractC23833a) r6
            r5.m26164n0(r6)
            goto L7c
        L61:
            boolean r0 = r6 instanceof uk.InterfaceC22256a.a.AbstractC23832a.b
            if (r0 == 0) goto L6f
            uk.a$a$a$b r6 = (uk.InterfaceC22256a.a.AbstractC23832a.b) r6
            java.lang.String r6 = r6.m70906a()
            r5.m26150b0(r6)
            goto L7c
        L6f:
            boolean r0 = r6 instanceof uk.InterfaceC22256a.a.AbstractC23832a.c
            if (r0 == 0) goto L7f
            uk.a$a$a$c r6 = (uk.InterfaceC22256a.a.AbstractC23832a.c) r6
            java.lang.String r6 = r6.m70907a()
            r5.m26150b0(r6)
        L7c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L7f:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.BindConfirmCodeFreshViewModel.m26167q0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: r0 */
    public final void m26168r0() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new BindConfirmCodeFreshViewModel$verifyCode$1(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: s0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m26169s0(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.BindConfirmCodeFreshViewModel$verifyPrimaryCredential$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.BindConfirmCodeFreshViewModel$verifyPrimaryCredential$1 r0 = (com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.BindConfirmCodeFreshViewModel$verifyPrimaryCredential$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.BindConfirmCodeFreshViewModel$verifyPrimaryCredential$1 r0 = new com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.BindConfirmCodeFreshViewModel$verifyPrimaryCredential$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            uk.b r6 = r5.f21689p
            java.lang.String r2 = r5.m26146X()
            java.lang.String r4 = r5.m26142T()
            r0.label = r3
            java.lang.Object r6 = r6.mo19412a(r2, r4, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            uk.b$a r6 = (uk.InterfaceC22257b.a) r6
            uk.b$a$b r0 = uk.InterfaceC22257b.a.b.f65990a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L5f
            bl.a r6 = r5.f21690q
            boolean r0 = r5.m26154f0()
            java.lang.String r1 = r5.m26146X()
            r6.mo15261d(r0, r1)
            goto L84
        L5f:
            boolean r0 = r6 instanceof uk.InterfaceC22257b.a.AbstractC23835a.AbstractC23836a
            if (r0 == 0) goto L69
            uk.b$a$a$a r6 = (uk.InterfaceC22257b.a.AbstractC23835a.AbstractC23836a) r6
            r5.m26166p0(r6)
            goto L84
        L69:
            boolean r0 = r6 instanceof uk.InterfaceC22257b.a.AbstractC23835a.b
            if (r0 == 0) goto L77
            uk.b$a$a$b r6 = (uk.InterfaceC22257b.a.AbstractC23835a.b) r6
            java.lang.String r6 = r6.m70912a()
            r5.m26150b0(r6)
            goto L84
        L77:
            boolean r0 = r6 instanceof uk.InterfaceC22257b.a.AbstractC23835a.c
            if (r0 == 0) goto L87
            uk.b$a$a$c r6 = (uk.InterfaceC22257b.a.AbstractC23835a.c) r6
            java.lang.String r6 = r6.m70913a()
            r5.m26150b0(r6)
        L84:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L87:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.BindConfirmCodeFreshViewModel.m26169s0(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
