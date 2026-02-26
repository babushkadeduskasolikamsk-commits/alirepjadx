package com.aliexpress.module.logout;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import com.aliexpress.aer.login.tools.usecase.LogoutUseCase;
import kotlin.jvm.internal.Intrinsics;
import p483p3.AbstractC20042a;

/* renamed from: com.aliexpress.module.logout.h */
/* loaded from: classes4.dex */
public final class C7980h implements C2169q0.b {

    /* renamed from: a */
    public final LogoutUseCase f24639a;

    public C7980h(LogoutUseCase logoutUseCase) {
        Intrinsics.checkNotNullParameter(logoutUseCase, "logoutUseCase");
        this.f24639a = logoutUseCase;
    }

    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (Intrinsics.areEqual(modelClass, LogoutViewModel.class)) {
            return new LogoutViewModel(this.f24639a);
        }
        throw new IllegalArgumentException("modelClass can not be " + modelClass.getName());
    }
}
