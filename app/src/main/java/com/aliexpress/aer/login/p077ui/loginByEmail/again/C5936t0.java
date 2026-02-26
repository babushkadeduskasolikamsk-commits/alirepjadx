package com.aliexpress.aer.login.p077ui.loginByEmail.again;

import android.content.Context;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.login.data.repositories.C5700p0;
import com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.LoginByEmailRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.PhoneBindRepositoryImpl;
import com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess;
import com.aliexpress.aer.login.domain.LoginByEmailUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.login.LoginActivity;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.data.repositories.ProcessRepositoryImpl;
import com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.jvm.internal.Intrinsics;
import p483p3.AbstractC20042a;
import p811zc.C23389d;

/* renamed from: com.aliexpress.aer.login.ui.loginByEmail.again.t0 */
/* loaded from: classes4.dex */
public final class C5936t0 implements C2169q0.b {

    /* renamed from: a */
    public final LoginActivity f20162a;

    /* renamed from: b */
    public final InterfaceC5897a f20163b;

    public C5936t0(LoginActivity activity, InterfaceC5897a analytics) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f20162a = activity;
        this.f20163b = analytics;
    }

    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        C4603d.a aVar = C4603d.f16735t;
        ProcessRepositoryImpl processRepositoryImpl = new ProcessRepositoryImpl(aVar.m19293p());
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        LoginByTokenRepositoryImpl loginByTokenRepositoryImpl = new LoginByTokenRepositoryImpl(contextM30717b, aVar.m19293p());
        C5700p0 c5700p0 = new C5700p0();
        ExecuteOnAuthSuccess executeOnAuthSuccess = new ExecuteOnAuthSuccess();
        C5753d c5753d = C5753d.f19763a;
        C5786a c5786aM23205e = c5753d.m23205e();
        Context contextM30717b2 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b2, "getContext(...)");
        LoginBySocialRepositoryImpl loginBySocialRepositoryImpl = new LoginBySocialRepositoryImpl(contextM30717b2, aVar.m19293p());
        VerificationByPhoneInitRepositoryImpl verificationByPhoneInitRepositoryImpl = new VerificationByPhoneInitRepositoryImpl(aVar.m19293p());
        PhoneBindRepositoryImpl phoneBindRepositoryImpl = new PhoneBindRepositoryImpl(aVar.m19293p());
        C23389d c23389d = C23389d.f69684a;
        ProcessUseCase processUseCase = new ProcessUseCase(c5786aM23205e, c5700p0, processRepositoryImpl, loginByTokenRepositoryImpl, loginBySocialRepositoryImpl, verificationByPhoneInitRepositoryImpl, phoneBindRepositoryImpl, c23389d.m74026i(), executeOnAuthSuccess);
        Context contextM30717b3 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b3, "getContext(...)");
        LoginByEmailRepositoryImpl loginByEmailRepositoryImpl = new LoginByEmailRepositoryImpl(contextM30717b3, aVar.m19293p());
        C5700p0 c5700p02 = new C5700p0();
        ProcessRepositoryImpl processRepositoryImpl2 = new ProcessRepositoryImpl(aVar.m19293p());
        VerificationByPhoneInitRepositoryImpl verificationByPhoneInitRepositoryImpl2 = new VerificationByPhoneInitRepositoryImpl(aVar.m19293p());
        LoginByTokenRepositoryImpl loginByTokenRepositoryImpl2 = new LoginByTokenRepositoryImpl(this.f20162a, aVar.m19293p());
        PhoneBindRepositoryImpl phoneBindRepositoryImpl2 = new PhoneBindRepositoryImpl(aVar.m19293p());
        Context contextM30717b4 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b4, "getContext(...)");
        LoginBySocialRepositoryImpl loginBySocialRepositoryImpl2 = new LoginBySocialRepositoryImpl(contextM30717b4, aVar.m19293p());
        C5786a c5786aM23205e2 = c5753d.m23205e();
        ProcessRepositoryImpl processRepositoryImpl3 = new ProcessRepositoryImpl(aVar.m19293p());
        Context contextM30717b5 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b5, "getContext(...)");
        LoginByTokenRepositoryImpl loginByTokenRepositoryImpl3 = new LoginByTokenRepositoryImpl(contextM30717b5, aVar.m19293p());
        C5700p0 c5700p03 = new C5700p0();
        ExecuteOnAuthSuccess executeOnAuthSuccess2 = new ExecuteOnAuthSuccess();
        C5786a c5786aM23205e3 = c5753d.m23205e();
        Context contextM30717b6 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b6, "getContext(...)");
        return new LoginByEmailAgainViewModel(processUseCase, new LoginByEmailUseCase(loginByEmailRepositoryImpl, c5700p02, processRepositoryImpl2, loginByTokenRepositoryImpl2, verificationByPhoneInitRepositoryImpl2, phoneBindRepositoryImpl2, loginBySocialRepositoryImpl2, c5786aM23205e2, new ProcessUseCase(c5786aM23205e3, c5700p03, processRepositoryImpl3, loginByTokenRepositoryImpl3, new LoginBySocialRepositoryImpl(contextM30717b6, aVar.m19293p()), new VerificationByPhoneInitRepositoryImpl(aVar.m19293p()), new PhoneBindRepositoryImpl(aVar.m19293p()), c23389d.m74026i(), executeOnAuthSuccess2), c23389d.m74026i(), new ExecuteOnAuthSuccess()), c5753d.m23205e(), new LayoutRepositoryImpl(aVar.m19293p()), this.f20163b);
    }
}
