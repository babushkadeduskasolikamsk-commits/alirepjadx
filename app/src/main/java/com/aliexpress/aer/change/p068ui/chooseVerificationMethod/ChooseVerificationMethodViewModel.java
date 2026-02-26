package com.aliexpress.aer.change.p068ui.chooseVerificationMethod;

import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.change.data.models.InitVerifyConfigResponse;
import com.aliexpress.aer.change.data.repositories.InterfaceC4634a;
import com.aliexpress.aer.change.data.repositories.InterfaceC4635b;
import com.aliexpress.aer.login.p077ui.tools.data.models.RequestCodeResult;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeViewModel;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import de.InterfaceC14018f;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18512v1;
import p191el.C14268a;
import p334ji.AbstractC17521a;

/* loaded from: classes4.dex */
public final class ChooseVerificationMethodViewModel extends AbstractC17521a {

    /* renamed from: i */
    public final InterfaceC4634a f16909i;

    /* renamed from: j */
    public final InterfaceC4635b f16910j;

    /* renamed from: k */
    public final InterfaceC4670l f16911k;

    /* renamed from: l */
    public InitVerifyConfigResponse.Flow f16912l;

    /* renamed from: m */
    public Map f16913m;

    public ChooseVerificationMethodViewModel(InterfaceC4634a initVerifyConfigRepository, InterfaceC4635b initVerifyOldRepository) {
        Intrinsics.checkNotNullParameter(initVerifyConfigRepository, "initVerifyConfigRepository");
        Intrinsics.checkNotNullParameter(initVerifyOldRepository, "initVerifyOldRepository");
        this.f16909i = initVerifyConfigRepository;
        this.f16910j = initVerifyOldRepository;
        this.f16911k = new ChooseVerificationMethodViewModel$viewProxy$1(this);
        this.f16913m = new LinkedHashMap();
    }

    /* renamed from: k0 */
    public static final Unit m19559k0(InterfaceC14018f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo15265a();
        return Unit.INSTANCE;
    }

    /* renamed from: m0 */
    public static final Unit m19560m0(String str, InterfaceC14018f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo49601c(str);
        return Unit.INSTANCE;
    }

    /* renamed from: s0 */
    public static final Unit m19561s0(String str, VerificationChannel verificationChannel, RequestCodeResult requestCodeResult, InterfaceC14018f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List listFilterNotNull = CollectionsKt.filterNotNull(requestCodeResult.getVerifyChannels());
        String flowSessionId = requestCodeResult.getFlowSessionId();
        int resendIntervalSec = requestCodeResult.getResendIntervalSec();
        Integer codeLength = requestCodeResult.getCodeLength();
        it.mo49602q(new BaseConfirmCodeViewModel.ViewModelConfig(str, verificationChannel, listFilterNotNull, flowSessionId, resendIntervalSec, codeLength != null ? codeLength.intValue() : 6));
        return Unit.INSTANCE;
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public InterfaceC4670l mo19562h() {
        return this.f16911k;
    }

    /* renamed from: j0 */
    public final void m19564j0(InterfaceC4634a.a.c cVar) {
        if (Intrinsics.areEqual(cVar.m19486a().getIsJvAccount(), Boolean.FALSE)) {
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChooseVerificationMethodViewModel.m19559k0((InterfaceC14018f) obj);
                }
            });
        } else {
            mo19562h().mo19546U0(cVar.m19486a().getVerificationFlows());
        }
    }

    /* renamed from: l0 */
    public final void m19565l0(InitVerifyConfigResponse.Flow flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.f16912l = flow;
        if (flow.getType() != InitVerifyConfigResponse.FlowType.SUPPORT) {
            m19572u0(flow);
            return;
        }
        final String url = flow.getUrl();
        if (url != null) {
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChooseVerificationMethodViewModel.m19560m0(url, (InterfaceC14018f) obj);
                }
            });
        }
    }

    /* renamed from: n0 */
    public final void m19566n0(RequestCodeResult requestCodeResult, InitVerifyConfigResponse.Flow flow) {
        this.f16913m.put(m19571t0(flow), requestCodeResult);
        VerificationChannel channel = requestCodeResult.getChannel();
        String login = flow.getLogin();
        if (channel == null || login == null) {
            mo19562h().mo19545T("");
        } else {
            C14268a.f42108a.m50355e(login, channel, requestCodeResult.getResendIntervalSec());
            m19570r0(login, channel, requestCodeResult);
        }
    }

    /* renamed from: o0 */
    public final void m19567o0() {
        InitVerifyConfigResponse.Flow flow = this.f16912l;
        if (flow == null) {
            m19569q0();
        } else {
            m19568p0(flow);
        }
    }

    /* renamed from: p0 */
    public final InterfaceC18512v1 m19568p0(InitVerifyConfigResponse.Flow flow) {
        return AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new ChooseVerificationMethodViewModel$requestCode$1(this, flow, null), 3, null);
    }

    /* renamed from: q0 */
    public final InterfaceC18512v1 m19569q0() {
        return AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new ChooseVerificationMethodViewModel$requestVerificationFlows$1(this, null), 3, null);
    }

    /* renamed from: r0 */
    public final void m19570r0(final String str, final VerificationChannel verificationChannel, final RequestCodeResult requestCodeResult) {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChooseVerificationMethodViewModel.m19561s0(str, verificationChannel, requestCodeResult, (InterfaceC14018f) obj);
            }
        });
    }

    /* renamed from: t0 */
    public final String m19571t0(InitVerifyConfigResponse.Flow flow) {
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

    /* renamed from: u0 */
    public final void m19572u0(InitVerifyConfigResponse.Flow flow) {
        String login = flow.getLogin();
        RequestCodeResult requestCodeResult = (RequestCodeResult) this.f16913m.get(m19571t0(flow));
        VerificationChannel channel = requestCodeResult != null ? requestCodeResult.getChannel() : null;
        if (channel == null || login == null || !C14268a.f42108a.m50354d(login, channel)) {
            m19568p0(flow);
        } else {
            m19570r0(login, channel, requestCodeResult);
        }
    }

    @Override // summer.arch.AbstractC21607a, summer.InterfaceC21631f
    /* renamed from: w */
    public void mo19573w() {
        super.mo19573w();
        if (mo19562h().mo19548q1() == null) {
            m19569q0();
        }
    }
}
