package com.aliexpress.aer.login.p077ui.loginByPhone.again;

import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.domain.RequestCodeUseCase;
import com.aliexpress.aer.login.p077ui.loginByPhone.BaseLoginByPhoneViewModel;
import com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import com.aliexpress.aer.login.tools.dto.Credential;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import p301ik.InterfaceC15406a;

/* loaded from: classes4.dex */
public final class LoginByPhoneAgainViewModel extends BaseLoginByPhoneViewModel {

    /* renamed from: o */
    public final InterfaceC6108a f20487o;

    /* renamed from: p */
    public final InterfaceC5757b f20488p;

    /* renamed from: q */
    public final InterfaceC5703r f20489q;

    /* renamed from: r */
    public final InterfaceC6109a0 f20490r;

    /* renamed from: s */
    public final String f20491s;

    /* renamed from: t */
    public String f20492t;

    /* renamed from: u */
    public String f20493u;

    /* renamed from: v */
    public String f20494v;

    /* renamed from: w */
    public Credential.Phone f20495w;

    /* renamed from: x */
    public final ProcessStateRequestBody.ProcessType f20496x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByPhoneAgainViewModel(RequestCodeUseCase requestCodeUseCase, PhoneInitUseCase phoneInitUseCase, InterfaceC6108a analytics, InterfaceC5757b getPhoneMasksRepository, InterfaceC5703r layoutRepository) {
        super(requestCodeUseCase, phoneInitUseCase, analytics, "Relogin");
        Intrinsics.checkNotNullParameter(requestCodeUseCase, "requestCodeUseCase");
        Intrinsics.checkNotNullParameter(phoneInitUseCase, "phoneInitUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(getPhoneMasksRepository, "getPhoneMasksRepository");
        Intrinsics.checkNotNullParameter(layoutRepository, "layoutRepository");
        this.f20487o = analytics;
        this.f20488p = getPhoneMasksRepository;
        this.f20489q = layoutRepository;
        this.f20490r = new LoginByPhoneAgainViewModel$viewProxy$1(this);
        this.f20491s = "Page_Relogin";
        this.f20492t = "";
        this.f20493u = "";
        this.f20494v = "";
        this.f20496x = ProcessStateRequestBody.ProcessType.RELOGIN_BY_PHONE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G0 */
    public final void m24314G0() {
        mo19562h().mo24261R(InterfaceC6109a0.a.b.f20504a);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginByPhoneAgainViewModel$loadLayout$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I0 */
    public static final Unit m24315I0(InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo53479A();
        return Unit.INSTANCE;
    }

    /* renamed from: K0 */
    public static final Unit m24316K0(InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo53482D();
        return Unit.INSTANCE;
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: C0, reason: merged with bridge method [inline-methods] */
    public InterfaceC6109a0 mo19562h() {
        return this.f20490r;
    }

    /* renamed from: E0 */
    public final void m24324E0(String countryNumber, String phoneNumber, String str, String str2) {
        Intrinsics.checkNotNullParameter(countryNumber, "countryNumber");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        this.f20492t = countryNumber;
        this.f20493u = phoneNumber;
        if (str == null) {
            str = "";
        }
        this.f20494v = str;
        mo19562h().mo24263f(str2);
        m24325F0();
    }

    /* renamed from: F0 */
    public final void m24325F0() {
        mo19562h().mo24261R(InterfaceC6109a0.a.b.f20504a);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginByPhoneAgainViewModel$loadCountriesPhoneInfo$1(this, null), 3, null);
    }

    /* renamed from: H0 */
    public final void m24326H0() {
        this.f20487o.mo24341a();
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.c0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneAgainViewModel.m24315I0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: J0 */
    public final void m24327J0(LoginFlow flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.f20487o.mo23425C(m24217i0(), flow);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneAgainViewModel.m24316K0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: L0 */
    public final void m24328L0() {
        m24216h0();
    }

    /* renamed from: M0 */
    public final void m24329M0() {
        m24325F0();
    }

    /* renamed from: N0 */
    public void m24330N0(Credential.Phone phone) {
        Intrinsics.checkNotNullParameter(phone, "<set-?>");
        this.f20495w = phone;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.BaseLoginByPhoneViewModel
    /* renamed from: j0 */
    public Credential.Phone mo24218j0() {
        Credential.Phone phone = this.f20495w;
        if (phone != null) {
            return phone;
        }
        Intrinsics.throwUninitializedPropertyAccessException("phone");
        return null;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.BaseLoginByPhoneViewModel
    /* renamed from: k0 */
    public ProcessStateRequestBody.ProcessType mo24219k0() {
        return this.f20496x;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.BaseLoginByPhoneViewModel
    /* renamed from: q0 */
    public void mo24222q0(String str) {
        mo19562h().getDisplayError().invoke(str);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.BaseLoginByPhoneViewModel
    /* renamed from: r0 */
    public void mo24223r0() {
        mo19562h().getDisplayNetworkError().invoke();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.BaseLoginByPhoneViewModel
    /* renamed from: s0 */
    public void mo24224s0() {
        mo19562h().getDisplayError().invoke(null);
    }
}
