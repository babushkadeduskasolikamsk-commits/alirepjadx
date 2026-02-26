package ru.aliexpress.mixer.experimental.viewModel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel", m58029f = "NewMixerViewModel.kt", m58030i = {0, 0}, m58031l = {795}, m58032m = "getResponse", m58033n = {"this", "requestMeta"}, m58034s = {"L$0", "L$1"})
/* loaded from: classes3.dex */
public final class NewMixerViewModel$getResponse$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NewMixerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMixerViewModel$getResponse$1(NewMixerViewModel newMixerViewModel, Continuation<? super NewMixerViewModel$getResponse$1> continuation) {
        super(continuation);
        this.this$0 = newMixerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m67087E0(null, this);
    }
}
