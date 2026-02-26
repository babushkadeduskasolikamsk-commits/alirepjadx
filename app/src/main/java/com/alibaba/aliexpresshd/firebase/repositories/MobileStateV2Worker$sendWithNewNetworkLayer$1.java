package com.alibaba.aliexpresshd.firebase.repositories;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker", m58029f = "MobileStateV2Worker.kt", m58030i = {}, m58031l = {102}, m58032m = "sendWithNewNetworkLayer", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class MobileStateV2Worker$sendWithNewNetworkLayer$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MobileStateV2Worker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileStateV2Worker$sendWithNewNetworkLayer$1(MobileStateV2Worker mobileStateV2Worker, Continuation<? super MobileStateV2Worker$sendWithNewNetworkLayer$1> continuation) {
        super(continuation);
        this.this$0 = mobileStateV2Worker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m17462x(null, null, this);
    }
}
