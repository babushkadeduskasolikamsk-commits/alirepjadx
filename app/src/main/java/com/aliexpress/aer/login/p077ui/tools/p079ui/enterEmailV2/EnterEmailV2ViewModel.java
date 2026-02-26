package com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import cl.AbstractC3707a;
import com.aliexpress.aer.login.p077ui.tools.data.models.RequestCodeResult;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2.InterfaceC6962g;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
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
import p040bl.InterfaceC3419h;
import p160dl.InterfaceC14062b;
import p191el.C14268a;
import p819zk.C23424a;
import uk.InterfaceC22258c;

/* loaded from: classes4.dex */
public final class EnterEmailV2ViewModel extends AbstractC2165o0 {

    /* renamed from: d */
    public final String f21951d;

    /* renamed from: e */
    public final InterfaceC3419h f21952e;

    /* renamed from: f */
    public final InterfaceC22258c f21953f;

    /* renamed from: g */
    public final InterfaceC14062b f21954g;

    /* renamed from: h */
    public final InterfaceC18369w0 f21955h;

    /* renamed from: i */
    public final InterfaceC18308h1 f21956i;

    /* renamed from: j */
    public String f21957j;

    /* renamed from: k */
    public final Map f21958k;

    public EnterEmailV2ViewModel(String str, InterfaceC3419h navigator, InterfaceC22258c initVerifyRepository, InterfaceC14062b analytics) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(initVerifyRepository, "initVerifyRepository");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f21951d = str;
        this.f21952e = navigator;
        this.f21953f = initVerifyRepository;
        this.f21954g = analytics;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new InterfaceC6962g.a.C23656a(null, null, 3, null));
        this.f21955h = interfaceC18369w0M58842a;
        this.f21956i = AbstractC18300f.m58811e(interfaceC18369w0M58842a);
        this.f21957j = "";
        this.f21958k = new LinkedHashMap();
    }

    /* renamed from: h0 */
    private final InterfaceC18512v1 m26560h0(String str) {
        return AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new EnterEmailV2ViewModel$requestCode$1(this, str, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i0 */
    public final void m26561i0(String str) {
        RequestCodeResult requestCodeResult = (RequestCodeResult) this.f21958k.get(str);
        VerificationChannel channel = requestCodeResult != null ? requestCodeResult.getChannel() : null;
        if (channel == null || !C14268a.f42108a.m50354d(str, channel)) {
            m26560h0(str);
            return;
        }
        String flowSessionId = requestCodeResult.getFlowSessionId();
        int resendIntervalSec = requestCodeResult.getResendIntervalSec();
        List listFilterNotNull = CollectionsKt.filterNotNull(requestCodeResult.getVerifyChannels());
        Integer codeLength = requestCodeResult.getCodeLength();
        this.f21952e.mo15274j(new C23424a(str, channel, flowSessionId, resendIntervalSec, listFilterNotNull, codeLength != null ? codeLength.intValue() : 6), str);
    }

    /* renamed from: Z */
    public final InterfaceC18308h1 m26562Z() {
        return this.f21956i;
    }

    /* renamed from: a0 */
    public final void m26563a0(InterfaceC22258c.a.AbstractC23838a abstractC23838a) {
        Object value;
        Object value2;
        if (abstractC23838a instanceof InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.C23840a) {
            InterfaceC18369w0 interfaceC18369w0 = this.f21955h;
            do {
                value2 = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value2, new InterfaceC6962g.a.C23656a(null, new AbstractC3707a.b(abstractC23838a.m70914a()), 1, null)));
            return;
        }
        InterfaceC18369w0 interfaceC18369w02 = this.f21955h;
        do {
            value = interfaceC18369w02.getValue();
        } while (!interfaceC18369w02.mo58754e(value, new InterfaceC6962g.a.C23656a(new InterfaceC6962g.a.C23656a.C23657a(abstractC23838a.m70914a()), null, 2, null)));
    }

    /* renamed from: b0 */
    public final void m26564b0(String str, RequestCodeResult requestCodeResult) {
        Object value;
        Object value2;
        this.f21958k.put(str, requestCodeResult);
        VerificationChannel channel = requestCodeResult.getChannel();
        if (channel == null) {
            InterfaceC18369w0 interfaceC18369w0 = this.f21955h;
            do {
                value2 = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value2, new InterfaceC6962g.a.C23656a(new InterfaceC6962g.a.C23656a.C23657a(null), null, 2, null)));
            return;
        }
        C14268a.f42108a.m50355e(str, channel, requestCodeResult.getResendIntervalSec());
        InterfaceC18369w0 interfaceC18369w02 = this.f21955h;
        do {
            value = interfaceC18369w02.getValue();
        } while (!interfaceC18369w02.mo58754e(value, new InterfaceC6962g.a.C23656a(null, null, 3, null)));
        String flowSessionId = requestCodeResult.getFlowSessionId();
        int resendIntervalSec = requestCodeResult.getResendIntervalSec();
        List listFilterNotNull = CollectionsKt.filterNotNull(requestCodeResult.getVerifyChannels());
        Integer codeLength = requestCodeResult.getCodeLength();
        this.f21952e.mo15274j(new C23424a(str, channel, flowSessionId, resendIntervalSec, listFilterNotNull, codeLength != null ? codeLength.intValue() : 6), str);
    }

    /* renamed from: c0 */
    public final void m26565c0(String email) {
        Object value;
        Intrinsics.checkNotNullParameter(email, "email");
        if (!Intrinsics.areEqual(this.f21957j, email)) {
            InterfaceC18369w0 interfaceC18369w0 = this.f21955h;
            do {
                value = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value, new InterfaceC6962g.a.C23656a(null, null, 3, null)));
        }
        this.f21957j = email;
    }

    /* renamed from: d0 */
    public final void m26566d0() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f21955h;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, new InterfaceC6962g.a.C23656a(null, null, 3, null)));
    }

    /* renamed from: e0 */
    public final void m26567e0() {
        this.f21954g.mo19578b();
    }

    /* renamed from: f0 */
    public final InterfaceC18512v1 m26568f0() {
        return AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new EnterEmailV2ViewModel$onSaveButtonClicked$1(this, null), 3, null);
    }

    /* renamed from: g0 */
    public final void m26569g0() {
        this.f21952e.mo15273b();
    }
}
