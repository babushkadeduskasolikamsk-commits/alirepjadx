package com.yandex.pay.domain.usecases;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.domain.usecases.ButtonCashbackUseCase", m58029f = "ButtonCashbackUseCase.kt", m58030i = {0}, m58031l = {21}, m58032m = "run-NkRNvPY", m58033n = {"this"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
final class ButtonCashbackUseCase$run$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC13742a this$0;

    public ButtonCashbackUseCase$run$1(AbstractC13742a abstractC13742a, Continuation<? super ButtonCashbackUseCase$run$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
