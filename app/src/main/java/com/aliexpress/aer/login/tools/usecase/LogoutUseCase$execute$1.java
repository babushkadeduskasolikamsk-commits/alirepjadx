package com.aliexpress.aer.login.tools.usecase;

import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.tools.usecase.LogoutUseCase", m58029f = "LogoutUseCase.kt", m58030i = {0, 0, 2, 3, 4}, m58031l = {20, 21, 22, 23, 24}, m58032m = "execute", m58033n = {"reason", "isSaveAutoLogin", IWaStat.KEY_VERIFY_RESULT, IWaStat.KEY_VERIFY_RESULT, IWaStat.KEY_VERIFY_RESULT}, m58034s = {"L$0", "Z$0", "Z$0", "Z$0", "Z$0"})
/* loaded from: classes4.dex */
public final class LogoutUseCase$execute$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LogoutUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogoutUseCase$execute$1(LogoutUseCase logoutUseCase, Continuation<? super LogoutUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = logoutUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m23331a(false, null, this);
    }
}
