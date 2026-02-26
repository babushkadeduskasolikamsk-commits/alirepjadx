package com.aliexpress.aer.login.p077ui.login;

import android.app.Activity;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import com.aliexpress.aer.core.mixer.p074ab.storage.C4947b;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.data.models.LoginConfig;
import com.aliexpress.aer.login.tools.data.repositories.C5765j;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5764i;
import com.aliexpress.aer.login.tools.dto.ReloginInfo;
import com.aliexpress.aer.login.user.data.C7039f;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import p301ik.InterfaceC15406a;
import p334ji.AbstractC17521a;
import p464ok.C19680b;
import p464ok.InterfaceC19679a;
import p483p3.AbstractC20042a;

/* loaded from: classes4.dex */
public final class LoginViewModel extends AbstractC17521a {

    /* renamed from: i */
    public final InterfaceC5759d f19919i;

    /* renamed from: j */
    public final InterfaceC19679a f19920j;

    /* renamed from: k */
    public final InterfaceC5764i f19921k;

    /* renamed from: l */
    public final InterfaceC5844h f19922l;

    /* renamed from: m */
    public final LoginView f19923m;

    /* renamed from: n */
    public String f19924n;

    /* renamed from: com.aliexpress.aer.login.ui.login.LoginViewModel$a */
    public static final class C5827a implements C2169q0.b {

        /* renamed from: a */
        public final Activity f19925a;

        public C5827a(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.f19925a = activity;
        }

        @Override // androidx.view.C2169q0.b
        public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
            return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
        }

        @Override // androidx.view.C2169q0.b
        public AbstractC2165o0 create(Class modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new LoginViewModel(C5753d.m23201c(), new C19680b(), new C5765j(), new C5845i(this.f19925a, C4947b.f17514a.m20488d()));
        }
    }

    public LoginViewModel(InterfaceC5759d loginConfigRepository, InterfaceC19679a loginFinisher, InterfaceC5764i reloginLocalRepository, InterfaceC5844h analytics) {
        Intrinsics.checkNotNullParameter(loginConfigRepository, "loginConfigRepository");
        Intrinsics.checkNotNullParameter(loginFinisher, "loginFinisher");
        Intrinsics.checkNotNullParameter(reloginLocalRepository, "reloginLocalRepository");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f19919i = loginConfigRepository;
        this.f19920j = loginFinisher;
        this.f19921k = reloginLocalRepository;
        this.f19922l = analytics;
        this.f19923m = new LoginViewModel$viewProxy$1(this);
        this.f19924n = "";
    }

    /* renamed from: n0 */
    public static final Unit m23463n0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.finish();
        return Unit.INSTANCE;
    }

    /* renamed from: q0 */
    public static final Unit m23464q0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53482D();
        return Unit.INSTANCE;
    }

    /* renamed from: s0 */
    public static final Unit m23465s0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.finish();
        return Unit.INSTANCE;
    }

    /* renamed from: w0 */
    public static final Unit m23466w0(ReloginInfo reloginInfo, LoginViewModel loginViewModel, InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        ReloginInfo.LoginType loginType = reloginInfo.getLoginType();
        Intrinsics.checkNotNull(loginType, "null cannot be cast to non-null type com.aliexpress.aer.login.tools.dto.ReloginInfo.LoginType.Email");
        navigator.mo53495m(((ReloginInfo.LoginType.Email) loginType).getAddress(), reloginInfo.getFirstName(), reloginInfo.getPortraitUrl(), loginViewModel.f19924n);
        return Unit.INSTANCE;
    }

    /* renamed from: x0 */
    public static final Unit m23467x0(ReloginInfo reloginInfo, LoginViewModel loginViewModel, InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        ReloginInfo.LoginType loginType = reloginInfo.getLoginType();
        Intrinsics.checkNotNull(loginType, "null cannot be cast to non-null type com.aliexpress.aer.login.tools.dto.ReloginInfo.LoginType.Phone");
        String countryNumber = ((ReloginInfo.LoginType.Phone) loginType).getCountryNumber();
        ReloginInfo.LoginType loginType2 = reloginInfo.getLoginType();
        Intrinsics.checkNotNull(loginType2, "null cannot be cast to non-null type com.aliexpress.aer.login.tools.dto.ReloginInfo.LoginType.Phone");
        navigator.mo53489g(countryNumber, ((ReloginInfo.LoginType.Phone) loginType2).getPhoneNumber(), reloginInfo.getFirstName(), reloginInfo.getPortraitUrl(), loginViewModel.f19924n);
        return Unit.INSTANCE;
    }

    /* renamed from: y0 */
    public static final Unit m23468y0(ReloginInfo reloginInfo, LoginViewModel loginViewModel, InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        ReloginInfo.LoginType loginType = reloginInfo.getLoginType();
        Intrinsics.checkNotNull(loginType, "null cannot be cast to non-null type com.aliexpress.aer.login.tools.dto.ReloginInfo.LoginType.Sns");
        navigator.mo53480B(((ReloginInfo.LoginType.Sns) loginType).getMethod(), reloginInfo.getFirstName(), reloginInfo.getPortraitUrl(), loginViewModel.f19924n);
        return Unit.INSTANCE;
    }

    @Override // p334ji.AbstractC17521a, ck.AbstractC3706a, androidx.view.AbstractC2165o0
    /* renamed from: P */
    public void mo9939P() {
        super.mo9939P();
        this.f19922l.mo23500Q();
    }

    /* renamed from: k0 */
    public final ReloginInfo m23469k0() {
        return this.f19921k.mo23253b();
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public LoginView mo19562h() {
        return this.f19923m;
    }

    /* renamed from: m0 */
    public final void m23471m0() {
        if (C7039f.f22165a.mo26839a()) {
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.login.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginViewModel.m23463n0((InterfaceC15406a) obj);
                }
            });
        } else {
            m23472o0();
        }
    }

    /* renamed from: o0 */
    public final void m23472o0() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginViewModel$loadLoginConfig$1(this, null), 3, null);
    }

    /* renamed from: p0 */
    public final void m23473p0() {
        this.f19924n = "Login";
        this.f19922l.mo23501c(false);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.login.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginViewModel.m23464q0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: r0 */
    public final void m23474r0() {
        this.f19920j.cancel();
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.login.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginViewModel.m23465s0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: t0 */
    public final void m23475t0() {
        m23472o0();
    }

    /* renamed from: u0 */
    public final void m23476u0(LoginConfig loginConfig, ReloginInfo reloginInfo) {
        if ((reloginInfo != null ? reloginInfo.getLoginType() : null) == null) {
            m23473p0();
        } else {
            m23477v0(reloginInfo, loginConfig);
        }
    }

    /* renamed from: v0 */
    public final void m23477v0(final ReloginInfo reloginInfo, LoginConfig loginConfig) {
        String address;
        ReloginInfo.LoginType loginType = reloginInfo.getLoginType();
        if (loginType == null) {
            m23473p0();
            return;
        }
        boolean z11 = loginType instanceof ReloginInfo.LoginType.Sns;
        if (z11 && !loginConfig.getSnsConfig().contains(((ReloginInfo.LoginType.Sns) loginType).getMethod())) {
            m23473p0();
            return;
        }
        boolean z12 = loginType instanceof ReloginInfo.LoginType.Email;
        if (z12 && ((address = ((ReloginInfo.LoginType.Email) loginType).getAddress()) == null || address.length() == 0)) {
            m23473p0();
            return;
        }
        this.f19924n = "Relogin_Other_Exposure";
        this.f19922l.mo23501c(true);
        if (z12) {
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.login.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginViewModel.m23466w0(reloginInfo, this, (InterfaceC15406a) obj);
                }
            });
        } else if (loginType instanceof ReloginInfo.LoginType.Phone) {
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.login.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginViewModel.m23467x0(reloginInfo, this, (InterfaceC15406a) obj);
                }
            });
        } else {
            if (!z11) {
                throw new NoWhenBranchMatchedException();
            }
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.login.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginViewModel.m23468y0(reloginInfo, this, (InterfaceC15406a) obj);
                }
            });
        }
    }
}
