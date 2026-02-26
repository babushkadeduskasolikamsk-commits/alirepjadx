package com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel", m58029f = "ChooseVerificationMethodV2ViewModel.kt", m58030i = {0}, m58031l = {180}, m58032m = "handleSuccessResult", m58033n = {"success"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class ChooseVerificationMethodV2ViewModel$handleSuccessResult$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChooseVerificationMethodV2ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseVerificationMethodV2ViewModel$handleSuccessResult$1(ChooseVerificationMethodV2ViewModel chooseVerificationMethodV2ViewModel, Continuation<? super ChooseVerificationMethodV2ViewModel$handleSuccessResult$1> continuation) {
        super(continuation);
        this.this$0 = chooseVerificationMethodV2ViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m19624X(null, this);
    }
}
