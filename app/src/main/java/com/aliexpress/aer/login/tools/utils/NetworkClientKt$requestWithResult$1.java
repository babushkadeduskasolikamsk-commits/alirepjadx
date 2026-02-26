package com.aliexpress.aer.login.tools.utils;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.tools.utils.NetworkClientKt", m58029f = "NetworkClient.kt", m58030i = {0}, m58031l = {18}, m58032m = "requestWithResult", m58033n = {"mixerRequest"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class NetworkClientKt$requestWithResult$1<R> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public NetworkClientKt$requestWithResult$1(Continuation<? super NetworkClientKt$requestWithResult$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return NetworkClientKt.m23345b(null, null, this);
    }
}
