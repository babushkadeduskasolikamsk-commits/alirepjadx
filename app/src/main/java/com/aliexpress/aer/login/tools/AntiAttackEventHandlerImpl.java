package com.aliexpress.aer.login.tools;

import com.aliexpress.aer.core.auth.baxia.InterfaceC4846a;
import com.aliexpress.aer.login.tools.usecase.LogoutUseCase;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18452o0;

/* loaded from: classes.dex */
public final class AntiAttackEventHandlerImpl implements InterfaceC4846a {

    /* renamed from: a */
    public final LogoutUseCase f19750a;

    public AntiAttackEventHandlerImpl(LogoutUseCase logoutUseCase) {
        Intrinsics.checkNotNullParameter(logoutUseCase, "logoutUseCase");
        this.f19750a = logoutUseCase;
    }

    @Override // com.aliexpress.aer.core.auth.baxia.InterfaceC4846a
    /* renamed from: a */
    public void mo20218a() {
        AbstractC18431j.m59116d(AbstractC18452o0.m59181b(), null, null, new AntiAttackEventHandlerImpl$onRequestLogin$1(this, null), 3, null);
    }
}
