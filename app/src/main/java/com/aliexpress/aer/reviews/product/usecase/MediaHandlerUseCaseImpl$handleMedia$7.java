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
import kotlinx.coroutines.flow.InterfaceC18294d;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Lcom/aliexpress/aer/core/mediapicker/model/MediaFile;", "it", "Lkotlinx/coroutines/flow/d;", "<anonymous>", "(Lcom/aliexpress/aer/core/mediapicker/model/MediaFile;)Lkotlinx/coroutines/flow/d;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$7", m58029f = "MediaHandlerUseCaseImpl.kt", m58030i = {}, m58031l = {59}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MediaHandlerUseCaseImpl$handleMedia$7 extends SuspendLambda implements Function2<MediaFile, Continuation<? super InterfaceC18294d>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MediaHandlerUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaHandlerUseCaseImpl$handleMedia$7(MediaHandlerUseCaseImpl mediaHandlerUseCaseImpl, Continuation<? super MediaHandlerUseCaseImpl$handleMedia$7> continuation) {
        super(2, continuation);
        this.this$0 = mediaHandlerUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MediaHandlerUseCaseImpl$handleMedia$7 mediaHandlerUseCaseImpl$handleMedia$7 = new MediaHandlerUseCaseImpl$handleMedia$7(this.this$0, continuation);
        mediaHandlerUseCaseImpl$handleMedia$7.L$0 = obj;
        return mediaHandlerUseCaseImpl$handleMedia$7;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MediaFile mediaFile, Continuation<? super InterfaceC18294d> continuation) {
        return ((MediaHandlerUseCaseImpl$handleMedia$7) create(mediaFile, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        MediaFile mediaFile = (MediaFile) this.L$0;
        MediaHandlerUseCaseImpl mediaHandlerUseCaseImpl = this.this$0;
        this.label = 1;
        Object objM27882q = mediaHandlerUseCaseImpl.m27882q(mediaFile, this);
        return objM27882q == coroutine_suspended ? coroutine_suspended : objM27882q;
    }
}
