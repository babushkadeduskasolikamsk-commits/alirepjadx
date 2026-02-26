package com.aliexpress.aer.login.domain;

import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess", m58029f = "ExecuteOnAuthSuccess.kt", m58030i = {}, m58031l = {25, 26, C16177c9.f47433J}, m58032m = "invoke", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ExecuteOnAuthSuccess$invoke$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ExecuteOnAuthSuccess this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExecuteOnAuthSuccess$invoke$1(ExecuteOnAuthSuccess executeOnAuthSuccess, Continuation<? super ExecuteOnAuthSuccess$invoke$1> continuation) {
        super(continuation);
        this.this$0 = executeOnAuthSuccess;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m23035a(null, this);
    }
}
