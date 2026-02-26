package com.aliexpress.aer.reviews.product.viewmodel;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import p193en.InterfaceC14275b;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel$subscribeForUserEvents$1", m58029f = "ReviewViewModel.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ReviewViewModel$subscribeForUserEvents$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ReviewViewModel this$0;

    /* renamed from: com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel$subscribeForUserEvents$1$a */
    public /* synthetic */ class C7363a implements InterfaceC18297e, FunctionAdapter {

        /* renamed from: a */
        public final /* synthetic */ ReviewViewModel f22988a;

        public C7363a(ReviewViewModel reviewViewModel) {
            this.f22988a = reviewViewModel;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(InterfaceC14275b interfaceC14275b, Continuation continuation) {
            Object objInvokeSuspend$handleUserEvent = ReviewViewModel$subscribeForUserEvents$1.invokeSuspend$handleUserEvent(this.f22988a, interfaceC14275b, continuation);
            return objInvokeSuspend$handleUserEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvokeSuspend$handleUserEvent : Unit.INSTANCE;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC18297e) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new AdaptedFunctionReference(2, this.f22988a, ReviewViewModel.class, "handleUserEvent", "handleUserEvent(Lcom/aliexpress/aer/reviews/product/viewmodel/data/UserEvent;)Lkotlinx/coroutines/Job;", 12);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewViewModel$subscribeForUserEvents$1(ReviewViewModel reviewViewModel, Continuation<? super ReviewViewModel$subscribeForUserEvents$1> continuation) {
        super(2, continuation);
        this.this$0 = reviewViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object invokeSuspend$handleUserEvent(ReviewViewModel reviewViewModel, InterfaceC14275b interfaceC14275b, Continuation continuation) {
        reviewViewModel.m27944s0(interfaceC14275b);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReviewViewModel$subscribeForUserEvents$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18294d interfaceC18294dM58802Z = AbstractC18300f.m58802Z(this.this$0.f22977l);
            C7363a c7363a = new C7363a(this.this$0);
            this.label = 1;
            if (interfaceC18294dM58802Z.mo7947a(c7363a, this) == coroutine_suspended) {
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
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((ReviewViewModel$subscribeForUserEvents$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
