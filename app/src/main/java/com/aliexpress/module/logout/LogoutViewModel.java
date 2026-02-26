package com.aliexpress.module.logout;

import androidx.view.AbstractC2165o0;
import com.aliexpress.aer.login.tools.usecase.LogoutUseCase;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18457p1;

/* loaded from: classes4.dex */
public final class LogoutViewModel extends AbstractC2165o0 {

    /* renamed from: d */
    public final LogoutUseCase f24635d;

    public LogoutViewModel(LogoutUseCase logoutUseCase) {
        Intrinsics.checkNotNullParameter(logoutUseCase, "logoutUseCase");
        this.f24635d = logoutUseCase;
    }

    /* renamed from: S */
    public final void m30074S() {
        AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new LogoutViewModel$logout$1(this, null), 3, null);
    }
}
