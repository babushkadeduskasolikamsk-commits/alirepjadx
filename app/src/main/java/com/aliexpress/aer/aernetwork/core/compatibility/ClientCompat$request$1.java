package com.aliexpress.aer.aernetwork.core.compatibility;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat", m58029f = "ClientCompat.kt", m58030i = {0}, m58031l = {40}, m58032m = "request", m58033n = {"request"}, m58034s = {"L$0"})
/* loaded from: classes.dex */
public final class ClientCompat$request$1<R> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ClientCompat this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClientCompat$request$1(ClientCompat clientCompat, Continuation<? super ClientCompat$request$1> continuation) {
        super(continuation);
        this.this$0 = clientCompat;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m19228g(null, this);
    }
}
