package com.aliexpress.aer.login.tools.data.repositories;

import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.tools.data.repositories.VerificationResendCodeRepositoryImpl", m58029f = "VerificationResendCodeRepositoryImpl.kt", m58030i = {}, m58031l = {C16177c9.f47433J, 56}, m58032m = "execute", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class VerificationResendCodeRepositoryImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VerificationResendCodeRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerificationResendCodeRepositoryImpl$execute$1(VerificationResendCodeRepositoryImpl verificationResendCodeRepositoryImpl, Continuation<? super VerificationResendCodeRepositoryImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = verificationResendCodeRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo23234a(null, null, this);
    }
}
