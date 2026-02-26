package com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.change.data.models.InitVerifyConfigResponse;
import com.aliexpress.aer.change.data.repositories.InterfaceC4634a;
import com.aliexpress.aer.change.data.repositories.InterfaceC4635b;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.InterfaceC4696j;
import com.aliexpress.aer.login.p077ui.tools.data.models.RequestCodeResult;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.ConfirmCodeFreshFragment;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import de.InterfaceC14020h;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p191el.C14268a;

/* loaded from: classes4.dex */
public final class ChooseVerificationMethodV2ViewModel extends AbstractC2165o0 {

    /* renamed from: d */
    public final InterfaceC14020h f16947d;

    /* renamed from: e */
    public final InterfaceC4634a f16948e;

    /* renamed from: f */
    public final InterfaceC4635b f16949f;

    /* renamed from: g */
    public final InterfaceC4687a f16950g;

    /* renamed from: h */
    public final InterfaceC18369w0 f16951h;

    /* renamed from: i */
    public final InterfaceC18308h1 f16952i;

    /* renamed from: j */
    public List f16953j;

    /* renamed from: k */
    public InitVerifyConfigResponse.Flow f16954k;

    /* renamed from: l */
    public Map f16955l;

    public ChooseVerificationMethodV2ViewModel(InterfaceC14020h navigator, InterfaceC4634a initVerifyConfigRepository, InterfaceC4635b initVerifyOldRepository, InterfaceC4687a chooseVerificationMethodV2Analytics) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(initVerifyConfigRepository, "initVerifyConfigRepository");
        Intrinsics.checkNotNullParameter(initVerifyOldRepository, "initVerifyOldRepository");
        Intrinsics.checkNotNullParameter(chooseVerificationMethodV2Analytics, "chooseVerificationMethodV2Analytics");
        this.f16947d = navigator;
        this.f16948e = initVerifyConfigRepository;
        this.f16949f = initVerifyOldRepository;
        this.f16950g = chooseVerificationMethodV2Analytics;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new InterfaceC4696j.a(null));
        this.f16951h = interfaceC18369w0M58842a;
        this.f16952i = AbstractC18300f.m58811e(interfaceC18369w0M58842a);
        this.f16955l = new LinkedHashMap();
        m19628d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public final void m19619Z(RequestCodeResult requestCodeResult, InitVerifyConfigResponse.Flow flow) {
        this.f16955l.put(m19622f0(flow), requestCodeResult);
        VerificationChannel verificationChannelM25982a = requestCodeResult.getChannel();
        String login = flow.getLogin();
        if (verificationChannelM25982a == null || login == null) {
            this.f16951h.setValue(new InterfaceC4696j.b(null));
        } else {
            C14268a.f42108a.m50355e(login, verificationChannelM25982a, requestCodeResult.getResendIntervalSec());
            m19621e0(login, verificationChannelM25982a, requestCodeResult);
        }
    }

    /* renamed from: c0 */
    private final InterfaceC18512v1 m19620c0(InitVerifyConfigResponse.Flow flow) {
        return AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new ChooseVerificationMethodV2ViewModel$requestCode$1(flow, this, null), 3, null);
    }

    /* renamed from: e0 */
    private final void m19621e0(String str, VerificationChannel verificationChannel, RequestCodeResult requestCodeResult) {
        InterfaceC14020h interfaceC14020h = this.f16947d;
        List listFilterNotNull = CollectionsKt.filterNotNull(requestCodeResult.getVerifyChannels());
        int iM25985d = requestCodeResult.getResendIntervalSec();
        String strM25984c = requestCodeResult.getFlowSessionId();
        Integer numM25983b = requestCodeResult.getCodeLength();
        interfaceC14020h.mo49613i(new ConfirmCodeFreshFragment.Config(str, verificationChannel, listFilterNotNull, iM25985d, strM25984c, true, numM25983b != null ? numM25983b.intValue() : 6));
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new ChooseVerificationMethodV2ViewModel$toConfirmCode$1(this, null), 3, null);
    }

    /* renamed from: f0 */
    private final String m19622f0(InitVerifyConfigResponse.Flow flow) {
        String strName;
        String login = flow.getLogin();
        String str = "null";
        if (login == null) {
            login = "null";
        }
        VerificationChannel channel = flow.getChannel();
        if (channel != null && (strName = channel.name()) != null) {
            str = strName;
        }
        return login + "@@@" + str;
    }

    /* renamed from: g0 */
    private final void m19623g0(InitVerifyConfigResponse.Flow flow) {
        String login = flow.getLogin();
        RequestCodeResult requestCodeResult = (RequestCodeResult) this.f16955l.get(m19622f0(flow));
        VerificationChannel verificationChannelM25982a = requestCodeResult != null ? requestCodeResult.getChannel() : null;
        if (requestCodeResult == null || login == null || verificationChannelM25982a == null || !C14268a.f42108a.m50354d(login, verificationChannelM25982a)) {
            m19620c0(flow);
            return;
        }
        InterfaceC14020h interfaceC14020h = this.f16947d;
        List listFilterNotNull = CollectionsKt.filterNotNull(requestCodeResult.getVerifyChannels());
        int iM25985d = requestCodeResult.getResendIntervalSec();
        String strM25984c = requestCodeResult.getFlowSessionId();
        Integer numM25983b = requestCodeResult.getCodeLength();
        interfaceC14020h.mo49613i(new ConfirmCodeFreshFragment.Config(login, verificationChannelM25982a, listFilterNotNull, iM25985d, strM25984c, true, numM25983b != null ? numM25983b.intValue() : 6));
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new ChooseVerificationMethodV2ViewModel$tryRequestCode$1(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m19624X(com.aliexpress.aer.change.data.repositories.InterfaceC4634a.a.c r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel$handleSuccessResult$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel$handleSuccessResult$1 r0 = (com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel$handleSuccessResult$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel$handleSuccessResult$1 r0 = new com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel$handleSuccessResult$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r6 = r0.L$0
            com.aliexpress.aer.change.data.repositories.a$a$c r6 = (com.aliexpress.aer.change.data.repositories.InterfaceC4634a.a.c) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L77
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            com.aliexpress.aer.change.data.models.InitVerifyConfigResponse$Result r7 = r6.m19486a()
            java.lang.Boolean r7 = r7.getIsJvAccount()
            r2 = 0
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            if (r7 == 0) goto L5d
            kotlinx.coroutines.flow.w0 r6 = r5.f16951h
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$a r7 = new com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$a
            java.util.List r0 = r5.f16953j
            r7.<init>(r0)
            r6.setValue(r7)
            de.h r6 = r5.f16947d
            r6.mo15263a()
            goto L81
        L5d:
            kotlinx.coroutines.flow.w0 r7 = r5.f16951h
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$a r2 = new com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$a
            com.aliexpress.aer.change.data.models.InitVerifyConfigResponse$Result r4 = r6.m19486a()
            java.util.List r4 = r4.getVerificationFlows()
            r2.<init>(r4)
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = r7.emit(r2, r0)
            if (r7 != r1) goto L77
            return r1
        L77:
            com.aliexpress.aer.change.data.models.InitVerifyConfigResponse$Result r6 = r6.m19486a()
            java.util.List r6 = r6.getVerificationFlows()
            r5.f16953j = r6
        L81:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel.m19624X(com.aliexpress.aer.change.data.repositories.a$a$c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: Y */
    public final void m19625Y(InitVerifyConfigResponse.Flow flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.f16951h.setValue(InterfaceC4696j.c.f16966a);
        this.f16954k = flow;
        if (flow.getType() != InitVerifyConfigResponse.FlowType.SUPPORT) {
            m19623g0(flow);
            return;
        }
        String url = flow.getUrl();
        if (url != null) {
            this.f16947d.mo49612c(url);
        }
        this.f16951h.setValue(new InterfaceC4696j.a(this.f16953j));
    }

    /* renamed from: a0 */
    public final void m19626a0() {
        this.f16950g.mo19578b();
    }

    /* renamed from: b0 */
    public final void m19627b0() {
        InitVerifyConfigResponse.Flow flow = this.f16954k;
        if (flow == null) {
            m19628d0();
        } else {
            m19620c0(flow);
        }
    }

    /* renamed from: d0 */
    public final void m19628d0() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new ChooseVerificationMethodV2ViewModel$requestVerificationFlows$1(this, null), 3, null);
    }

    /* renamed from: s */
    public final InterfaceC18308h1 m19629s() {
        return this.f16952i;
    }
}
