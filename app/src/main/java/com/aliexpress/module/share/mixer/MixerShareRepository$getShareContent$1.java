package com.aliexpress.module.share.mixer;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.module.share.mixer.MixerShareRepository", m58029f = "MixerShareRepository.kt", m58030i = {1, 1}, m58031l = {28, 39, 49}, m58032m = "getShareContent", m58033n = {"shareUnit", "callback"}, m58034s = {"L$0", "L$1"})
/* loaded from: classes4.dex */
public final class MixerShareRepository$getShareContent$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MixerShareRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixerShareRepository$getShareContent$1(MixerShareRepository mixerShareRepository, Continuation<? super MixerShareRepository$getShareContent$1> continuation) {
        super(continuation);
        this.this$0 = mixerShareRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m30325e(null, null, null, null, this);
    }
}
