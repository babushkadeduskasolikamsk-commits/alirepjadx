package com.alibaba.aliexpresshd.firebase.repositories;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker", m58029f = "MobileStateV2Worker.kt", m58030i = {0, 1}, m58031l = {78, 80}, m58032m = "doWork", m58033n = {"data", "data"}, m58034s = {"L$0", "L$0"})
/* loaded from: classes.dex */
public final class MobileStateV2Worker$doWork$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MobileStateV2Worker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileStateV2Worker$doWork$1(MobileStateV2Worker mobileStateV2Worker, Continuation<? super MobileStateV2Worker$doWork$1> continuation) {
        super(continuation);
        this.this$0 = mobileStateV2Worker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo13708d(this);
    }
}
