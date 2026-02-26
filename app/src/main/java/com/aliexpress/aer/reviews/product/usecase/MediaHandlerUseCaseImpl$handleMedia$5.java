package com.aliexpress.aer.reviews.product.usecase;

import com.aliexpress.aer.core.mediapicker.model.MediaFile;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

@Metadata(m57990d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m57991d2 = {"<anonymous>", "", "it", "Lcom/aliexpress/aer/core/mediapicker/model/MediaFile;"}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$5", m58029f = "MediaHandlerUseCaseImpl.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MediaHandlerUseCaseImpl$handleMedia$5 extends SuspendLambda implements Function2<MediaFile, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.IntRef $count;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaHandlerUseCaseImpl$handleMedia$5(Ref.IntRef intRef, Continuation<? super MediaHandlerUseCaseImpl$handleMedia$5> continuation) {
        super(2, continuation);
        this.$count = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaHandlerUseCaseImpl$handleMedia$5(this.$count, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MediaFile mediaFile, Continuation<? super Unit> continuation) {
        return ((MediaHandlerUseCaseImpl$handleMedia$5) create(mediaFile, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$count.element++;
        return Unit.INSTANCE;
    }
}
