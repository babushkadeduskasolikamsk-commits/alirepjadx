package com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import cl.AbstractC3707a;
import com.aliexpress.aer.login.p077ui.tools.data.models.RequestCodeResult;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2.InterfaceC7009i;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p040bl.InterfaceC3422k;
import p160dl.InterfaceC14063c;
import p191el.C14268a;
import p819zk.C23424a;
import pk.AbstractC20239j;
import pk.AbstractC20241l;
import uk.InterfaceC22258c;

/* loaded from: classes4.dex */
public final class EnterPhoneV2ViewModel extends AbstractC2165o0 {

    /* renamed from: d */
    public final String f22046d;

    /* renamed from: e */
    public final InterfaceC3422k f22047e;

    /* renamed from: f */
    public final InterfaceC5757b f22048f;

    /* renamed from: g */
    public final InterfaceC22258c f22049g;

    /* renamed from: h */
    public final InterfaceC14063c f22050h;

    /* renamed from: i */
    public final InterfaceC18369w0 f22051i;

    /* renamed from: j */
    public final InterfaceC18308h1 f22052j;

    /* renamed from: k */
    public final InterfaceC18369w0 f22053k;

    /* renamed from: l */
    public final InterfaceC18308h1 f22054l;

    /* renamed from: m */
    public String f22055m;

    /* renamed from: n */
    public PhoneMask f22056n;

    /* renamed from: o */
    public final Map f22057o;

    public EnterPhoneV2ViewModel(String str, InterfaceC3422k navigator, InterfaceC5757b getPhoneMasksRepository, InterfaceC22258c initVerifyRepository, InterfaceC14063c analytics) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(getPhoneMasksRepository, "getPhoneMasksRepository");
        Intrinsics.checkNotNullParameter(initVerifyRepository, "initVerifyRepository");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f22046d = str;
        this.f22047e = navigator;
        this.f22048f = getPhoneMasksRepository;
        this.f22049g = initVerifyRepository;
        this.f22050h = analytics;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(InterfaceC7009i.b.f22066a);
        this.f22051i = interfaceC18369w0M58842a;
        this.f22052j = AbstractC18300f.m58811e(interfaceC18369w0M58842a);
        InterfaceC18369w0 interfaceC18369w0M58842a2 = AbstractC18311i1.m58842a(CollectionsKt.emptyList());
        this.f22053k = interfaceC18369w0M58842a2;
        this.f22054l = AbstractC18300f.m58811e(interfaceC18369w0M58842a2);
        this.f22055m = "";
        this.f22057o = new LinkedHashMap();
        m26719i0();
    }

    /* renamed from: Y */
    private final void m26707Y(Credential.Phone phone) {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new EnterPhoneV2ViewModel$executePhoneVerify$1(this, phone, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b0 */
    public final void m26708b0(InterfaceC22258c.a.AbstractC23838a abstractC23838a) {
        Object value;
        Object value2;
        if (abstractC23838a instanceof InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.C23840a) {
            InterfaceC18369w0 interfaceC18369w0 = this.f22051i;
            do {
                value2 = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value2, new InterfaceC7009i.c.a(null, new AbstractC3707a.b(abstractC23838a.m70914a()), 1, null)));
            return;
        }
        InterfaceC18369w0 interfaceC18369w02 = this.f22051i;
        do {
            value = interfaceC18369w02.getValue();
        } while (!interfaceC18369w02.mo58754e(value, new InterfaceC7009i.c.a(new InterfaceC7009i.c.a.C23659a(abstractC23838a.m70914a()), null, 2, null)));
    }

    /* renamed from: j0 */
    private final void m26709j0(String str) {
        Object value;
        Object value2;
        PhoneMask phoneMask = this.f22056n;
        if (phoneMask == null) {
            InterfaceC18369w0 interfaceC18369w0 = this.f22051i;
            do {
                value2 = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value2, new InterfaceC7009i.c.a(null, AbstractC3707a.c.f12637a, 1, null)));
            return;
        }
        Pair pairM64791a = AbstractC20241l.m64791a(str, phoneMask);
        String str2 = (String) pairM64791a.component1();
        String str3 = (String) pairM64791a.component2();
        if (str2 == null) {
            InterfaceC18369w0 interfaceC18369w02 = this.f22051i;
            do {
                value = interfaceC18369w02.getValue();
            } while (!interfaceC18369w02.mo58754e(value, new InterfaceC7009i.c.a(null, AbstractC3707a.c.f12637a, 1, null)));
            return;
        }
        PhoneMask phoneMaskM64779a = AbstractC20239j.m64779a((List) this.f22054l.getValue(), str2);
        if (phoneMaskM64779a == null) {
            return;
        }
        Credential.Phone phone = new Credential.Phone(new Credential.Phone.PhoneInfo(str2, str3), phoneMaskM64779a.m23298a(str3));
        RequestCodeResult requestCodeResult = (RequestCodeResult) this.f22057o.get(phone.getFormattedPhone());
        VerificationChannel channel = requestCodeResult != null ? requestCodeResult.getChannel() : null;
        if (channel == null || !C14268a.f42108a.m50354d(str, channel)) {
            m26707Y(phone);
            return;
        }
        InterfaceC3422k interfaceC3422k = this.f22047e;
        String formattedPhone = phone.getFormattedPhone();
        VerificationChannel channel2 = requestCodeResult.getChannel();
        String flowSessionId = requestCodeResult.getFlowSessionId();
        int resendIntervalSec = requestCodeResult.getResendIntervalSec();
        List listFilterNotNull = CollectionsKt.filterNotNull(requestCodeResult.getVerifyChannels());
        Integer codeLength = requestCodeResult.getCodeLength();
        interfaceC3422k.mo15279j(new C23424a(formattedPhone, channel2, flowSessionId, resendIntervalSec, listFilterNotNull, codeLength != null ? codeLength.intValue() : 6), phone);
    }

    /* renamed from: k0 */
    private final boolean m26710k0(String str, PhoneMask phoneMask) {
        Object value;
        AbstractC3707a abstractC3707a = StringsKt.isBlank(str) ? AbstractC3707a.a.f12635a : phoneMask == null ? AbstractC3707a.c.f12637a : phoneMask.m23301d(str) ? AbstractC3707a.a.f12635a : !phoneMask.m23302e(str) ? AbstractC3707a.c.f12637a : null;
        InterfaceC18369w0 interfaceC18369w0 = this.f22051i;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, new InterfaceC7009i.c.a(null, abstractC3707a, 1, null)));
        return abstractC3707a == null;
    }

    /* renamed from: Z */
    public final InterfaceC18308h1 m26711Z() {
        return this.f22054l;
    }

    /* renamed from: a0 */
    public final InterfaceC18308h1 m26712a0() {
        return this.f22052j;
    }

    /* renamed from: c0 */
    public final void m26713c0(Credential.Phone phone, RequestCodeResult requestCodeResult) {
        Object value;
        Object value2;
        this.f22057o.put(phone.getFormattedPhone(), requestCodeResult);
        VerificationChannel channel = requestCodeResult.getChannel();
        if (channel == null) {
            InterfaceC18369w0 interfaceC18369w0 = this.f22051i;
            do {
                value2 = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value2, new InterfaceC7009i.c.a(new InterfaceC7009i.c.a.C23659a(null), null, 2, null)));
            return;
        }
        C14268a.f42108a.m50355e(phone.getFormattedPhone(), channel, requestCodeResult.getResendIntervalSec());
        InterfaceC3422k interfaceC3422k = this.f22047e;
        String formattedPhone = phone.getFormattedPhone();
        VerificationChannel channel2 = requestCodeResult.getChannel();
        String flowSessionId = requestCodeResult.getFlowSessionId();
        int resendIntervalSec = requestCodeResult.getResendIntervalSec();
        List listFilterNotNull = CollectionsKt.filterNotNull(requestCodeResult.getVerifyChannels());
        Integer codeLength = requestCodeResult.getCodeLength();
        interfaceC3422k.mo15279j(new C23424a(formattedPhone, channel2, flowSessionId, resendIntervalSec, listFilterNotNull, codeLength != null ? codeLength.intValue() : 6), phone);
        InterfaceC18369w0 interfaceC18369w02 = this.f22051i;
        do {
            value = interfaceC18369w02.getValue();
        } while (!interfaceC18369w02.mo58754e(value, new InterfaceC7009i.c.a(null, null, 3, null)));
    }

    /* renamed from: d0 */
    public final void m26714d0() {
        if (m26710k0(this.f22055m, this.f22056n)) {
            m26709j0(this.f22055m);
        }
        this.f22050h.mo25998a("phone");
    }

    /* renamed from: e0 */
    public final void m26715e0() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f22051i;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, new InterfaceC7009i.c.a(null, null, 3, null)));
    }

    /* renamed from: f0 */
    public final void m26716f0() {
        this.f22050h.mo19578b();
    }

    /* renamed from: g0 */
    public final void m26717g0(String phone, PhoneMask phoneMask) {
        Object value;
        Intrinsics.checkNotNullParameter(phone, "phone");
        if (!Intrinsics.areEqual(this.f22055m, phone)) {
            InterfaceC18369w0 interfaceC18369w0 = this.f22051i;
            do {
                value = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value, new InterfaceC7009i.c.a(null, null, 3, null)));
        }
        this.f22055m = phone;
        this.f22056n = phoneMask;
    }

    /* renamed from: h0 */
    public final void m26718h0() {
        this.f22047e.mo15278b();
    }

    /* renamed from: i0 */
    public final void m26719i0() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new EnterPhoneV2ViewModel$setupPhoneMasks$1(this, null), 3, null);
    }
}
