package ru.aliexpress.mixer.experimental.viewModel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel", m58029f = "NewMixerViewModel.kt", m58030i = {0, 0, 0, 0, 0, 0, 0}, m58031l = {677}, m58032m = "prepareResponseToRender", m58033n = {"this", "mixerResponseBody", "mixerResponseHeaders", "source", "rootWidget", "layoutMesh", "manager"}, m58034s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
/* loaded from: classes3.dex */
public final class NewMixerViewModel$prepareResponseToRender$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NewMixerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMixerViewModel$prepareResponseToRender$1(NewMixerViewModel newMixerViewModel, Continuation<? super NewMixerViewModel$prepareResponseToRender$1> continuation) {
        super(continuation);
        this.this$0 = newMixerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m67097O0(null, null, null, false, null, this);
    }
}
