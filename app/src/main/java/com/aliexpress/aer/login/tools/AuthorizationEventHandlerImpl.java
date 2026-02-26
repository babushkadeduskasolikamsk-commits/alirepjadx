package com.aliexpress.aer.login.tools;

import com.aliexpress.aer.core.auth.InterfaceC4840a;
import com.aliexpress.aer.core.cookie.AerCookieManager;
import com.aliexpress.aer.login.tools.usecase.ClearLocalUserDataUseCase;
import com.aliexpress.aer.login.tools.usecase.LogoutUseCase;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18457p1;

/* loaded from: classes.dex */
public final class AuthorizationEventHandlerImpl implements InterfaceC4840a {

    /* renamed from: a */
    public final LogoutUseCase f19751a;

    /* renamed from: b */
    public final ClearLocalUserDataUseCase f19752b;

    /* renamed from: c */
    public final AerCookieManager f19753c;

    public AuthorizationEventHandlerImpl(LogoutUseCase logoutUseCase, ClearLocalUserDataUseCase clearLocalUserDataUseCase, AerCookieManager aerCookieManager) {
        Intrinsics.checkNotNullParameter(logoutUseCase, "logoutUseCase");
        Intrinsics.checkNotNullParameter(clearLocalUserDataUseCase, "clearLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(aerCookieManager, "aerCookieManager");
        this.f19751a = logoutUseCase;
        this.f19752b = clearLocalUserDataUseCase;
        this.f19753c = aerCookieManager;
    }

    @Override // com.aliexpress.aer.core.auth.InterfaceC4840a
    /* renamed from: a */
    public void mo20204a(String errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new AuthorizationEventHandlerImpl$onRefreshTokenFailed$1(this, errorCode, null), 3, null);
    }

    @Override // com.aliexpress.aer.core.auth.InterfaceC4840a
    /* renamed from: b */
    public void mo20205b(boolean z11) {
        AbstractC18431j.m59116d(AbstractC18452o0.m59181b(), null, null, new AuthorizationEventHandlerImpl$onLogout$1(z11, this, null), 3, null);
    }
}
