package com.aliexpress.aer.reviews.product.usecase;

import com.aliexpress.aer.core.mediapicker.model.MediaFile;
import com.aliexpress.aer.reviews.product.data.pojo.ImageParams;
import com.aliexpress.aer.reviews.product.viewmodel.model.PrepareProblem;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import p222fn.AbstractC14513b;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcom/aliexpress/aer/reviews/product/viewmodel/model/PrepareProblem;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/aliexpress/aer/reviews/product/viewmodel/model/PrepareProblem;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$isProperSized$2", m58029f = "MediaHandlerUseCaseImpl.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MediaHandlerUseCaseImpl$isProperSized$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super PrepareProblem>, Object> {
    final /* synthetic */ MediaFile $file;
    final /* synthetic */ ImageParams $imageParams;
    int label;
    final /* synthetic */ MediaHandlerUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaHandlerUseCaseImpl$isProperSized$2(MediaFile mediaFile, MediaHandlerUseCaseImpl mediaHandlerUseCaseImpl, ImageParams imageParams, Continuation<? super MediaHandlerUseCaseImpl$isProperSized$2> continuation) {
        super(2, continuation);
        this.$file = mediaFile;
        this.this$0 = mediaHandlerUseCaseImpl;
        this.$imageParams = imageParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaHandlerUseCaseImpl$isProperSized$2(this.$file, this.this$0, this.$imageParams, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PrepareProblem prepareProblemM27876k = this.this$0.m27876k(this.$imageParams, AbstractC14513b.m51072a(this.$file));
        if (prepareProblemM27876k != null) {
            return this.this$0.m27883r(this.$file, prepareProblemM27876k);
        }
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super PrepareProblem> continuation) {
        return ((MediaHandlerUseCaseImpl$isProperSized$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
