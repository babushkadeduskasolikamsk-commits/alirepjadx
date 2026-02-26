package com.aliexpress.aer.reviews.product.viewmodel;

import com.aliexpress.aer.reviews.product.viewmodel.data.ProductState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(m57990d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m57991d2 = {"<anonymous>", "", "it", "Lcom/aliexpress/aer/reviews/product/viewmodel/data/ProductState;"}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel$state$1", m58029f = "ReviewViewModel.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ReviewViewModel$state$1 extends SuspendLambda implements Function2<ProductState, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ReviewViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewViewModel$state$1(ReviewViewModel reviewViewModel, Continuation<? super ReviewViewModel$state$1> continuation) {
        super(2, continuation);
        this.this$0 = reviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ReviewViewModel$state$1 reviewViewModel$state$1 = new ReviewViewModel$state$1(this.this$0, continuation);
        reviewViewModel$state$1.L$0 = obj;
        return reviewViewModel$state$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProductState productState, Continuation<? super Unit> continuation) {
        return ((ReviewViewModel$state$1) create(productState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.f22973h.mo28073a((ProductState) this.L$0);
        return Unit.INSTANCE;
    }
}
