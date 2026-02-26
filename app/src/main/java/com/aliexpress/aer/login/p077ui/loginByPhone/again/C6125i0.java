package com.aliexpress.aer.login.p077ui.loginByPhone.again;

import android.content.Context;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.login.data.repositories.C5700p0;
import com.aliexpress.aer.login.data.repositories.EntryByPhoneInitRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.LoginByPhoneRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.PhoneBindRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.PreCheckRepositoryImpl;
import com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.domain.RequestCodeUseCase;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.data.repositories.GetPhoneMasksRepositoryImpl;
import com.aliexpress.aer.login.tools.data.repositories.ProcessRepositoryImpl;
import com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.jvm.internal.Intrinsics;
import p483p3.AbstractC20042a;
import p811zc.C23389d;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.again.i0 */
/* loaded from: classes4.dex */
public final class C6125i0 implements C2169q0.b {

    /* renamed from: a */
    public final InterfaceC6108a f20512a;

    public C6125i0(InterfaceC6108a analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f20512a = analytics;
    }

    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        C4603d.a aVar = C4603d.f16735t;
        RequestCodeUseCase requestCodeUseCase = new RequestCodeUseCase(new LoginByPhoneRepositoryImpl(contextM30717b, aVar.m19293p()));
        PreCheckRepositoryImpl preCheckRepositoryImpl = new PreCheckRepositoryImpl(aVar.m19293p());
        Context contextM30717b2 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b2, "getContext(...)");
        EntryByPhoneInitRepositoryImpl entryByPhoneInitRepositoryImpl = new EntryByPhoneInitRepositoryImpl(contextM30717b2, aVar.m19293p());
        ProcessRepositoryImpl processRepositoryImpl = new ProcessRepositoryImpl(aVar.m19293p());
        Context contextM30717b3 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b3, "getContext(...)");
        LoginByTokenRepositoryImpl loginByTokenRepositoryImpl = new LoginByTokenRepositoryImpl(contextM30717b3, aVar.m19293p());
        C5700p0 c5700p0 = new C5700p0();
        ExecuteOnAuthSuccess executeOnAuthSuccess = new ExecuteOnAuthSuccess();
        C5786a c5786aM23205e = C5753d.f19763a.m23205e();
        Context contextM30717b4 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b4, "getContext(...)");
        return new LoginByPhoneAgainViewModel(requestCodeUseCase, new PhoneInitUseCase(preCheckRepositoryImpl, entryByPhoneInitRepositoryImpl, new ProcessUseCase(c5786aM23205e, c5700p0, processRepositoryImpl, loginByTokenRepositoryImpl, new LoginBySocialRepositoryImpl(contextM30717b4, aVar.m19293p()), new VerificationByPhoneInitRepositoryImpl(aVar.m19293p()), new PhoneBindRepositoryImpl(aVar.m19293p()), C23389d.f69684a.m74026i(), executeOnAuthSuccess)), this.f20512a, new GetPhoneMasksRepositoryImpl(aVar.m19293p()), new LayoutRepositoryImpl(aVar.m19293p()));
    }
}
