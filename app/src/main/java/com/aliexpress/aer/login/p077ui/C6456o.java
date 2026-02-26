package com.aliexpress.aer.login.p077ui;

import android.content.Context;
import androidx.view.AbstractC2165o0;
import androidx.view.C2169q0;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.login.data.repositories.BindPhoneRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.C5690k0;
import com.aliexpress.aer.login.data.repositories.C5700p0;
import com.aliexpress.aer.login.data.repositories.EntryByPhoneBindSuggestedAccountRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.EntryByPhoneInitRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.LoginByEmailRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.PhoneBindRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.PreCheckRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.SnsBindRepositoryImpl;
import com.aliexpress.aer.login.data.repositories.SuggestRegisterRepositoryImpl;
import com.aliexpress.aer.login.domain.BindPhoneUseCase;
import com.aliexpress.aer.login.domain.C5723a;
import com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess;
import com.aliexpress.aer.login.domain.LoginByEmailUseCase;
import com.aliexpress.aer.login.domain.LoginBySnsUseCase;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.login.LoginActivity;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.C5999e;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.MergeSocialViewModel;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithEmailViewModel;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.C6185d;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.data.repositories.ProcessRepositoryImpl;
import com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.jvm.internal.Intrinsics;
import p811zc.C23389d;

/* renamed from: com.aliexpress.aer.login.ui.o */
/* loaded from: classes4.dex */
public final class C6456o extends C2169q0.c {

    /* renamed from: d */
    public final LoginActivity f21076d;

    public C6456o(LoginActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f21076d = activity;
    }

    @Override // androidx.view.C2169q0.c, androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (!Intrinsics.areEqual(modelClass, MergeSocialViewModel.class)) {
            if (!Intrinsics.areEqual(modelClass, BindPhoneWithEmailViewModel.class)) {
                return super.create(modelClass);
            }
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
            LoginByEmailRepositoryImpl loginByEmailRepositoryImpl = new LoginByEmailRepositoryImpl(this.f21076d, aVar.m19293p());
            ProcessRepositoryImpl processRepositoryImpl2 = new ProcessRepositoryImpl(aVar.m19293p());
            VerificationByPhoneInitRepositoryImpl verificationByPhoneInitRepositoryImpl2 = new VerificationByPhoneInitRepositoryImpl(aVar.m19293p());
            LoginByTokenRepositoryImpl loginByTokenRepositoryImpl2 = new LoginByTokenRepositoryImpl(this.f21076d, aVar.m19293p());
            C5700p0 c5700p02 = new C5700p0();
            PhoneBindRepositoryImpl phoneBindRepositoryImpl2 = new PhoneBindRepositoryImpl(aVar.m19293p());
            Context contextM30717b3 = AbstractC8160a.m30717b();
            Intrinsics.checkNotNullExpressionValue(contextM30717b3, "getContext(...)");
            LoginBySocialRepositoryImpl loginBySocialRepositoryImpl2 = new LoginBySocialRepositoryImpl(contextM30717b3, aVar.m19293p());
            C5786a c5786aM23205e2 = c5753d.m23205e();
            ProcessRepositoryImpl processRepositoryImpl3 = new ProcessRepositoryImpl(aVar.m19293p());
            Context contextM30717b4 = AbstractC8160a.m30717b();
            Intrinsics.checkNotNullExpressionValue(contextM30717b4, "getContext(...)");
            LoginByTokenRepositoryImpl loginByTokenRepositoryImpl3 = new LoginByTokenRepositoryImpl(contextM30717b4, aVar.m19293p());
            C5700p0 c5700p03 = new C5700p0();
            ExecuteOnAuthSuccess executeOnAuthSuccess2 = new ExecuteOnAuthSuccess();
            C5786a c5786aM23205e3 = c5753d.m23205e();
            Context contextM30717b5 = AbstractC8160a.m30717b();
            Intrinsics.checkNotNullExpressionValue(contextM30717b5, "getContext(...)");
            return new BindPhoneWithEmailViewModel(processUseCase, new LoginByEmailUseCase(loginByEmailRepositoryImpl, c5700p02, processRepositoryImpl2, loginByTokenRepositoryImpl2, verificationByPhoneInitRepositoryImpl2, phoneBindRepositoryImpl2, loginBySocialRepositoryImpl2, c5786aM23205e2, new ProcessUseCase(c5786aM23205e3, c5700p03, processRepositoryImpl3, loginByTokenRepositoryImpl3, new LoginBySocialRepositoryImpl(contextM30717b5, aVar.m19293p()), new VerificationByPhoneInitRepositoryImpl(aVar.m19293p()), new PhoneBindRepositoryImpl(aVar.m19293p()), c23389d.m74026i(), executeOnAuthSuccess2), c23389d.m74026i(), new ExecuteOnAuthSuccess()), new C5723a(new BindPhoneRepositoryImpl(aVar.m19293p())), new BindPhoneUseCase(new EntryByPhoneBindSuggestedAccountRepositoryImpl(aVar.m19293p())), c5753d.m23205e(), new C6185d());
        }
        C4603d.a aVar2 = C4603d.f16735t;
        ProcessRepositoryImpl processRepositoryImpl4 = new ProcessRepositoryImpl(aVar2.m19293p());
        Context contextM30717b6 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b6, "getContext(...)");
        LoginByTokenRepositoryImpl loginByTokenRepositoryImpl4 = new LoginByTokenRepositoryImpl(contextM30717b6, aVar2.m19293p());
        C5700p0 c5700p04 = new C5700p0();
        ExecuteOnAuthSuccess executeOnAuthSuccess3 = new ExecuteOnAuthSuccess();
        C5753d c5753d2 = C5753d.f19763a;
        C5786a c5786aM23205e4 = c5753d2.m23205e();
        Context contextM30717b7 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b7, "getContext(...)");
        LoginBySocialRepositoryImpl loginBySocialRepositoryImpl3 = new LoginBySocialRepositoryImpl(contextM30717b7, aVar2.m19293p());
        VerificationByPhoneInitRepositoryImpl verificationByPhoneInitRepositoryImpl3 = new VerificationByPhoneInitRepositoryImpl(aVar2.m19293p());
        PhoneBindRepositoryImpl phoneBindRepositoryImpl3 = new PhoneBindRepositoryImpl(aVar2.m19293p());
        C23389d c23389d2 = C23389d.f69684a;
        ProcessUseCase processUseCase2 = new ProcessUseCase(c5786aM23205e4, c5700p04, processRepositoryImpl4, loginByTokenRepositoryImpl4, loginBySocialRepositoryImpl3, verificationByPhoneInitRepositoryImpl3, phoneBindRepositoryImpl3, c23389d2.m74026i(), executeOnAuthSuccess3);
        SnsBindRepositoryImpl snsBindRepositoryImpl = new SnsBindRepositoryImpl(aVar2.m19293p());
        LoginByEmailRepositoryImpl loginByEmailRepositoryImpl2 = new LoginByEmailRepositoryImpl(this.f21076d, aVar2.m19293p());
        ProcessRepositoryImpl processRepositoryImpl5 = new ProcessRepositoryImpl(aVar2.m19293p());
        VerificationByPhoneInitRepositoryImpl verificationByPhoneInitRepositoryImpl4 = new VerificationByPhoneInitRepositoryImpl(aVar2.m19293p());
        LoginByTokenRepositoryImpl loginByTokenRepositoryImpl5 = new LoginByTokenRepositoryImpl(this.f21076d, aVar2.m19293p());
        C5700p0 c5700p05 = new C5700p0();
        PhoneBindRepositoryImpl phoneBindRepositoryImpl4 = new PhoneBindRepositoryImpl(aVar2.m19293p());
        Context contextM30717b8 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b8, "getContext(...)");
        LoginBySocialRepositoryImpl loginBySocialRepositoryImpl4 = new LoginBySocialRepositoryImpl(contextM30717b8, aVar2.m19293p());
        C5786a c5786aM23205e5 = c5753d2.m23205e();
        ProcessRepositoryImpl processRepositoryImpl6 = new ProcessRepositoryImpl(aVar2.m19293p());
        Context contextM30717b9 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b9, "getContext(...)");
        LoginByTokenRepositoryImpl loginByTokenRepositoryImpl6 = new LoginByTokenRepositoryImpl(contextM30717b9, aVar2.m19293p());
        C5700p0 c5700p06 = new C5700p0();
        ExecuteOnAuthSuccess executeOnAuthSuccess4 = new ExecuteOnAuthSuccess();
        C5786a c5786aM23205e6 = c5753d2.m23205e();
        Context contextM30717b10 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b10, "getContext(...)");
        LoginByEmailUseCase loginByEmailUseCase = new LoginByEmailUseCase(loginByEmailRepositoryImpl2, c5700p05, processRepositoryImpl5, loginByTokenRepositoryImpl5, verificationByPhoneInitRepositoryImpl4, phoneBindRepositoryImpl4, loginBySocialRepositoryImpl4, c5786aM23205e5, new ProcessUseCase(c5786aM23205e6, c5700p06, processRepositoryImpl6, loginByTokenRepositoryImpl6, new LoginBySocialRepositoryImpl(contextM30717b10, aVar2.m19293p()), new VerificationByPhoneInitRepositoryImpl(aVar2.m19293p()), new PhoneBindRepositoryImpl(aVar2.m19293p()), c23389d2.m74026i(), executeOnAuthSuccess4), c23389d2.m74026i(), new ExecuteOnAuthSuccess());
        C5690k0 c5690k0 = new C5690k0(this.f21076d);
        C5786a c5786aM23205e7 = c5753d2.m23205e();
        PreCheckRepositoryImpl preCheckRepositoryImpl = new PreCheckRepositoryImpl(aVar2.m19293p());
        Context contextM30717b11 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b11, "getContext(...)");
        EntryByPhoneInitRepositoryImpl entryByPhoneInitRepositoryImpl = new EntryByPhoneInitRepositoryImpl(contextM30717b11, aVar2.m19293p());
        ProcessRepositoryImpl processRepositoryImpl7 = new ProcessRepositoryImpl(aVar2.m19293p());
        Context contextM30717b12 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b12, "getContext(...)");
        LoginByTokenRepositoryImpl loginByTokenRepositoryImpl7 = new LoginByTokenRepositoryImpl(contextM30717b12, aVar2.m19293p());
        C5700p0 c5700p07 = new C5700p0();
        ExecuteOnAuthSuccess executeOnAuthSuccess5 = new ExecuteOnAuthSuccess();
        C5786a c5786aM23205e8 = c5753d2.m23205e();
        Context contextM30717b13 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b13, "getContext(...)");
        PhoneInitUseCase phoneInitUseCase = new PhoneInitUseCase(preCheckRepositoryImpl, entryByPhoneInitRepositoryImpl, new ProcessUseCase(c5786aM23205e8, c5700p07, processRepositoryImpl7, loginByTokenRepositoryImpl7, new LoginBySocialRepositoryImpl(contextM30717b13, aVar2.m19293p()), new VerificationByPhoneInitRepositoryImpl(aVar2.m19293p()), new PhoneBindRepositoryImpl(aVar2.m19293p()), c23389d2.m74026i(), executeOnAuthSuccess5));
        Context contextM30717b14 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b14, "getContext(...)");
        LoginBySocialRepositoryImpl loginBySocialRepositoryImpl5 = new LoginBySocialRepositoryImpl(contextM30717b14, aVar2.m19293p());
        ProcessRepositoryImpl processRepositoryImpl8 = new ProcessRepositoryImpl(aVar2.m19293p());
        Context contextM30717b15 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b15, "getContext(...)");
        LoginByTokenRepositoryImpl loginByTokenRepositoryImpl8 = new LoginByTokenRepositoryImpl(contextM30717b15, aVar2.m19293p());
        VerificationByPhoneInitRepositoryImpl verificationByPhoneInitRepositoryImpl5 = new VerificationByPhoneInitRepositoryImpl(aVar2.m19293p());
        PhoneBindRepositoryImpl phoneBindRepositoryImpl5 = new PhoneBindRepositoryImpl(aVar2.m19293p());
        SuggestRegisterRepositoryImpl suggestRegisterRepositoryImpl = new SuggestRegisterRepositoryImpl(aVar2.m19293p());
        ProcessRepositoryImpl processRepositoryImpl9 = new ProcessRepositoryImpl(aVar2.m19293p());
        Context contextM30717b16 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b16, "getContext(...)");
        LoginByTokenRepositoryImpl loginByTokenRepositoryImpl9 = new LoginByTokenRepositoryImpl(contextM30717b16, aVar2.m19293p());
        C5700p0 c5700p08 = new C5700p0();
        ExecuteOnAuthSuccess executeOnAuthSuccess6 = new ExecuteOnAuthSuccess();
        C5786a c5786aM23205e9 = c5753d2.m23205e();
        Context contextM30717b17 = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b17, "getContext(...)");
        return new MergeSocialViewModel(snsBindRepositoryImpl, loginByEmailUseCase, c5690k0, new LoginBySnsUseCase(loginBySocialRepositoryImpl5, processRepositoryImpl8, loginByTokenRepositoryImpl8, verificationByPhoneInitRepositoryImpl5, phoneBindRepositoryImpl5, suggestRegisterRepositoryImpl, new ProcessUseCase(c5786aM23205e9, c5700p08, processRepositoryImpl9, loginByTokenRepositoryImpl9, new LoginBySocialRepositoryImpl(contextM30717b17, aVar2.m19293p()), new VerificationByPhoneInitRepositoryImpl(aVar2.m19293p()), new PhoneBindRepositoryImpl(aVar2.m19293p()), c23389d2.m74026i(), executeOnAuthSuccess6)), c5786aM23205e7, phoneInitUseCase, processUseCase2, new C5700p0(), c23389d2.m74026i(), new ExecuteOnAuthSuccess(), new C5999e());
    }
}
