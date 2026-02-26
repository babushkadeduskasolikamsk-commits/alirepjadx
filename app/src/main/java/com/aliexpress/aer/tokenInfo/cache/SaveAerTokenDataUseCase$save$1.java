package com.aliexpress.aer.tokenInfo.cache;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.tokenInfo.cache.SaveAerTokenDataUseCase", m58029f = "SaveAerTokenDataUseCase.kt", m58030i = {0, 0, 1, 1, 2, 2, 3}, m58031l = {11, 16, 21, 26, 31}, m58032m = "save", m58033n = {"tokenData", "isConfirmed", "tokenData", "isConfirmed", "tokenData", "isConfirmed", "isConfirmed"}, m58034s = {"L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "Z$0"})
/* loaded from: classes4.dex */
public final class SaveAerTokenDataUseCase$save$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SaveAerTokenDataUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveAerTokenDataUseCase$save$1(SaveAerTokenDataUseCase saveAerTokenDataUseCase, Continuation<? super SaveAerTokenDataUseCase$save$1> continuation) {
        super(continuation);
        this.this$0 = saveAerTokenDataUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m28387b(null, false, this);
    }
}
