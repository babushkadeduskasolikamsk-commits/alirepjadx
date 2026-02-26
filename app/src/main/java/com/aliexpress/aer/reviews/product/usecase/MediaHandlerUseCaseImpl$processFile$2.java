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
import kotlinx.coroutines.flow.InterfaceC18297e;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Lkotlinx/coroutines/flow/e;", "Lcom/aliexpress/aer/core/mediapicker/model/MediaFile;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/e;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$processFile$2", m58029f = "MediaHandlerUseCaseImpl.kt", m58030i = {}, m58031l = {66}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MediaHandlerUseCaseImpl$processFile$2 extends SuspendLambda implements Function2<InterfaceC18297e, Continuation<? super Unit>, Object> {
    final /* synthetic */ MediaFile $mediaFile;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MediaHandlerUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaHandlerUseCaseImpl$processFile$2(MediaHandlerUseCaseImpl mediaHandlerUseCaseImpl, MediaFile mediaFile, Continuation<? super MediaHandlerUseCaseImpl$processFile$2> continuation) {
        super(2, continuation);
        this.this$0 = mediaHandlerUseCaseImpl;
        this.$mediaFile = mediaFile;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MediaHandlerUseCaseImpl$processFile$2 mediaHandlerUseCaseImpl$processFile$2 = new MediaHandlerUseCaseImpl$processFile$2(this.this$0, this.$mediaFile, continuation);
        mediaHandlerUseCaseImpl$processFile$2.L$0 = obj;
        return mediaHandlerUseCaseImpl$processFile$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18297e interfaceC18297e = (InterfaceC18297e) this.L$0;
            MediaFile mediaFileM28087h = this.this$0.f22906d.m28087h(this.$mediaFile);
            this.label = 1;
            if (interfaceC18297e.emit(mediaFileM28087h, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18297e interfaceC18297e, Continuation<? super Unit> continuation) {
        return ((MediaHandlerUseCaseImpl$processFile$2) create(interfaceC18297e, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
