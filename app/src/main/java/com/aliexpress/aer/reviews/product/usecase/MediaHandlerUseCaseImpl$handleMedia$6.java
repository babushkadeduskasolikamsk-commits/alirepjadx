package com.aliexpress.aer.reviews.product.usecase;

import com.aliexpress.aer.reviews.product.usecase.InterfaceC7356a;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$6", m58029f = "MediaHandlerUseCaseImpl.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MediaHandlerUseCaseImpl$handleMedia$6 extends SuspendLambda implements Function2<InterfaceC18297e, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MediaHandlerUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaHandlerUseCaseImpl$handleMedia$6(MediaHandlerUseCaseImpl mediaHandlerUseCaseImpl, Continuation<? super MediaHandlerUseCaseImpl$handleMedia$6> continuation) {
        super(2, continuation);
        this.this$0 = mediaHandlerUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaHandlerUseCaseImpl$handleMedia$6(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.m27877l().invoke(InterfaceC7356a.g.c.f22959a);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18297e interfaceC18297e, Continuation<? super Unit> continuation) {
        return ((MediaHandlerUseCaseImpl$handleMedia$6) create(interfaceC18297e, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
