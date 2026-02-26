package com.aliexpress.aer.debug.mixerAbTests;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.debug.mixerAbTests.MixerAbTests", m58029f = "MixerAbTests.kt", m58030i = {}, m58031l = {45}, m58032m = "initPredefined", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MixerAbTests$initPredefined$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MixerAbTests this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixerAbTests$initPredefined$1(MixerAbTests mixerAbTests, Continuation<? super MixerAbTests$initPredefined$1> continuation) {
        super(continuation);
        this.this$0 = mixerAbTests;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m21672f(this);
    }
}
