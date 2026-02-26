package com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone;

import android.os.Parcelable;
import androidx.view.AbstractC2167p0;
import androidx.view.C2169q0;
import cl.AbstractC3707a;
import com.aliexpress.aer.login.p077ui.tools.data.models.RequestCodeResult;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import p040bl.InterfaceC3420i;
import p160dl.InterfaceC14065e;
import p191el.C14268a;
import p334ji.AbstractC17521a;
import pk.AbstractC20239j;
import pk.AbstractC20241l;
import uk.InterfaceC22258c;

/* loaded from: classes4.dex */
public final class EnterPhoneViewModel extends AbstractC17521a {

    /* renamed from: i */
    public final String f21994i;

    /* renamed from: j */
    public final InterfaceC5757b f21995j;

    /* renamed from: k */
    public final InterfaceC22258c f21996k;

    /* renamed from: l */
    public final InterfaceC14065e f21997l;

    /* renamed from: m */
    public final InterfaceC6987q f21998m;

    /* renamed from: n */
    public String f21999n;

    /* renamed from: o */
    public PhoneMask f22000o;

    /* renamed from: p */
    public Map f22001p;

    /* renamed from: q */
    public List f22002q;

    @Metadata(m57990d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneViewModel$Factory;", "Landroidx/lifecycle/q0$b;", "Landroid/os/Parcelable;", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public interface Factory extends C2169q0.b, Parcelable {
    }

    public /* synthetic */ EnterPhoneViewModel(String str, InterfaceC5757b interfaceC5757b, InterfaceC22258c interfaceC22258c, InterfaceC14065e interfaceC14065e, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, interfaceC5757b, interfaceC22258c, interfaceC14065e);
    }

    /* renamed from: r0 */
    public static final Unit m26640r0(InterfaceC3420i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo15275b();
        return Unit.INSTANCE;
    }

    /* renamed from: x0 */
    public static final Unit m26641x0(BaseConfirmCodeViewModel.ViewModelConfig viewModelConfig, Credential.Phone phone, InterfaceC3420i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo15276s(viewModelConfig, phone);
        return Unit.INSTANCE;
    }

    /* renamed from: z0 */
    private final boolean m26642z0(String str, PhoneMask phoneMask) {
        AbstractC3707a abstractC3707a = StringsKt.isBlank(str) ? AbstractC3707a.a.f12635a : phoneMask == null ? AbstractC3707a.c.f12637a : phoneMask.m23301d(str) ? AbstractC3707a.a.f12635a : !phoneMask.m23302e(str) ? AbstractC3707a.c.f12637a : null;
        mo19562h().mo26615J0(abstractC3707a);
        return abstractC3707a == null;
    }

    /* renamed from: l0 */
    public final void m26643l0(Credential.Phone phone) {
        mo19562h().mo26618g0(true);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new EnterPhoneViewModel$executePhoneVerify$1(this, phone, null), 3, null);
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public InterfaceC6987q mo19562h() {
        return this.f21998m;
    }

    /* renamed from: n0 */
    public final void m26645n0(InterfaceC22258c.a.AbstractC23838a.AbstractC23839a abstractC23839a) {
        if (abstractC23839a instanceof InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.b) {
            mo19562h().mo26617b().invoke(abstractC23839a.m70914a());
        } else {
            if (!(abstractC23839a instanceof InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.C23840a)) {
                throw new NoWhenBranchMatchedException();
            }
            mo19562h().mo26615J0(new AbstractC3707a.b(abstractC23839a.m70914a()));
        }
    }

    /* renamed from: o0 */
    public final void m26646o0(Credential.Phone phone, RequestCodeResult requestCodeResult) {
        this.f22001p.put(phone.getFormattedPhone(), requestCodeResult);
        VerificationChannel channel = requestCodeResult.getChannel();
        if (channel == null) {
            mo19562h().mo26617b().invoke(null);
        } else {
            C14268a.f42108a.m50355e(phone.getFormattedPhone(), channel, requestCodeResult.getResendIntervalSec());
            m26653w0(phone, channel, requestCodeResult);
        }
    }

    /* renamed from: p0 */
    public final void m26647p0() {
        if (m26642z0(this.f21999n, this.f22000o)) {
            m26654y0(this.f21999n);
        }
    }

    /* renamed from: q0 */
    public final void m26648q0() {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterPhoneViewModel.m26640r0((InterfaceC3420i) obj);
            }
        });
    }

    /* renamed from: s0 */
    public final void m26649s0(String phone, PhoneMask phoneMask) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        if (!Intrinsics.areEqual(this.f21999n, phone)) {
            mo19562h().mo26615J0(null);
        }
        this.f21999n = phone;
        this.f22000o = phoneMask;
    }

    /* renamed from: t0 */
    public final void m26650t0() {
        m26652v0();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m26651u0(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.EnterPhoneViewModel$requestPhoneMask$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.login.ui.tools.ui.enterPhone.EnterPhoneViewModel$requestPhoneMask$1 r0 = (com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.EnterPhoneViewModel$requestPhoneMask$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.tools.ui.enterPhone.EnterPhoneViewModel$requestPhoneMask$1 r0 = new com.aliexpress.aer.login.ui.tools.ui.enterPhone.EnterPhoneViewModel$requestPhoneMask$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.aliexpress.aer.login.tools.data.repositories.b r5 = r4.f21995j
            r0.label = r3
            java.lang.Object r5 = r5.mo23222a(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.aliexpress.aer.login.tools.data.repositories.b$a r5 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b.a) r5
            boolean r0 = r5 instanceof com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b.a.b
            if (r0 == 0) goto L4c
            com.aliexpress.aer.login.tools.data.repositories.b$a$b r5 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b.a.b) r5
            java.util.List r5 = r5.m23238a()
            return r5
        L4c:
            com.aliexpress.aer.login.tools.data.repositories.b$a$a r0 = com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b.a.C23631a.f19781a
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r5 == 0) goto L59
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            return r5
        L59:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.EnterPhoneViewModel.m26651u0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: v0 */
    public final void m26652v0() {
        mo19562h().mo26620m0(InterfaceC6987q.a.c.f22028a);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new EnterPhoneViewModel$setupPhoneMask$1(this, null), 3, null);
    }

    /* renamed from: w0 */
    public final void m26653w0(final Credential.Phone phone, VerificationChannel verificationChannel, RequestCodeResult requestCodeResult) {
        String formattedPhone = phone.getFormattedPhone();
        List listFilterNotNull = CollectionsKt.filterNotNull(requestCodeResult.getVerifyChannels());
        String flowSessionId = requestCodeResult.getFlowSessionId();
        int resendIntervalSec = requestCodeResult.getResendIntervalSec();
        Integer codeLength = requestCodeResult.getCodeLength();
        final BaseConfirmCodeViewModel.ViewModelConfig viewModelConfig = new BaseConfirmCodeViewModel.ViewModelConfig(formattedPhone, verificationChannel, listFilterNotNull, flowSessionId, resendIntervalSec, codeLength != null ? codeLength.intValue() : 6);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterPhoneViewModel.m26641x0(viewModelConfig, phone, (InterfaceC3420i) obj);
            }
        });
    }

    /* renamed from: y0 */
    public final void m26654y0(String str) {
        PhoneMask phoneMaskM64779a;
        PhoneMask phoneMask = this.f22000o;
        if (phoneMask == null) {
            return;
        }
        Pair pairM64791a = AbstractC20241l.m64791a(str, phoneMask);
        String str2 = (String) pairM64791a.component1();
        String str3 = (String) pairM64791a.component2();
        if (str2 == null || (phoneMaskM64779a = AbstractC20239j.m64779a(this.f22002q, str2)) == null) {
            return;
        }
        Credential.Phone phone = new Credential.Phone(new Credential.Phone.PhoneInfo(str2, str3), phoneMaskM64779a.m23298a(str3));
        RequestCodeResult requestCodeResult = (RequestCodeResult) this.f22001p.get(phone.getFormattedPhone());
        VerificationChannel channel = requestCodeResult != null ? requestCodeResult.getChannel() : null;
        if (channel == null || !C14268a.f42108a.m50354d(str, channel)) {
            m26643l0(phone);
        } else {
            m26653w0(phone, channel, requestCodeResult);
        }
    }

    public EnterPhoneViewModel(String str, InterfaceC5757b countriesRepository, InterfaceC22258c initVerifyRepository, InterfaceC14065e userCredentialsChangeAnalytics) {
        Intrinsics.checkNotNullParameter(countriesRepository, "countriesRepository");
        Intrinsics.checkNotNullParameter(initVerifyRepository, "initVerifyRepository");
        Intrinsics.checkNotNullParameter(userCredentialsChangeAnalytics, "userCredentialsChangeAnalytics");
        this.f21994i = str;
        this.f21995j = countriesRepository;
        this.f21996k = initVerifyRepository;
        this.f21997l = userCredentialsChangeAnalytics;
        this.f21998m = new EnterPhoneViewModel$viewProxy$1(this);
        this.f21999n = "";
        this.f22001p = new LinkedHashMap();
        this.f22002q = CollectionsKt.emptyList();
        m26652v0();
    }
}
