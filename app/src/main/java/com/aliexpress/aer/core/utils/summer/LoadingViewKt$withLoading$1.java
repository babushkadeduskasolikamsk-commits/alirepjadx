package com.aliexpress.aer.core.utils.summer;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.utils.summer.LoadingViewKt", m58029f = "LoadingView.kt", m58030i = {0}, m58031l = {22}, m58032m = "withLoading", m58033n = {"$this$withLoading"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class LoadingViewKt$withLoading$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public LoadingViewKt$withLoading$1(Continuation<? super LoadingViewKt$withLoading$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return LoadingViewKt.m21587e(null, null, this);
    }
}
