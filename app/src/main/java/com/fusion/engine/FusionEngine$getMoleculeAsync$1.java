package com.fusion.engine;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.fusion.engine.FusionEngine", m58029f = "FusionEngine.kt", m58030i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, m58031l = {336, SecExceptionCode.SEC_ERROR_INIT_LOAD_CLASS_ERROR, SecExceptionCode.SEC_ERROR_INIT_MEET_REVERSE_ERROR}, m58032m = "getMoleculeAsync-J81fQuo", m58033n = {"this", "moleculeUrl", "data", "$this$withLock_u24default$iv$iv", "this", "moleculeUrl", "data", "$this$withLock_u24default$iv$iv", "this", "moleculeUrl", "data", "$this$withLock_u24default$iv$iv"}, m58034s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes.dex */
public final class FusionEngine$getMoleculeAsync$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FusionEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FusionEngine$getMoleculeAsync$1(FusionEngine fusionEngine, Continuation<? super FusionEngine$getMoleculeAsync$1> continuation) {
        super(continuation);
        this.this$0 = fusionEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m32556x(null, null, this);
    }
}
