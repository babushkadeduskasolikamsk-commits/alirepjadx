package com.aliexpress.aer.reviews.product.viewmodel;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import p193en.InterfaceC14275b;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel$handleUserEvent$1", m58029f = "ReviewViewModel.kt", m58030i = {}, m58031l = {128, SecExceptionCode.SEC_ERROR_INIT_INDEX_ERROR, 130, SecExceptionCode.SEC_ERROR_INIT_NAME_VERSION_REVERSE_ERROR}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ReviewViewModel$handleUserEvent$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC14275b $event;
    int label;
    final /* synthetic */ ReviewViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewViewModel$handleUserEvent$1(InterfaceC14275b interfaceC14275b, ReviewViewModel reviewViewModel, Continuation<? super ReviewViewModel$handleUserEvent$1> continuation) {
        super(2, continuation);
        this.$event = interfaceC14275b;
        this.this$0 = reviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReviewViewModel$handleUserEvent$1(this.$event, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if (r6.mo27982b(r8, r7) == r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
    
        if (r6.mo27982b(r8, r7) == r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007f, code lost:
    
        if (r6.mo27982b(r8, r7) == r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009d, code lost:
    
        if (r6.mo27982b(r8, r7) == r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009f, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L22
            if (r1 == r5) goto L1d
            if (r1 == r4) goto L1d
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            goto L1d
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1d:
            kotlin.ResultKt.throwOnFailure(r8)
            goto La0
        L22:
            kotlin.ResultKt.throwOnFailure(r8)
            en.b r8 = r7.$event
            boolean r1 = r8 instanceof p193en.InterfaceC14275b.c
            r6 = 0
            if (r1 == 0) goto L46
            com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel r8 = r7.this$0
            com.aliexpress.aer.reviews.product.viewmodel.controller.h r8 = com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel.m27916V(r8)
            if (r8 != 0) goto L3a
            java.lang.String r8 = "mediaController"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            goto L3b
        L3a:
            r6 = r8
        L3b:
            en.b r8 = r7.$event
            r7.label = r5
            java.lang.Object r8 = r6.mo27982b(r8, r7)
            if (r8 != r0) goto La0
            goto L9f
        L46:
            boolean r1 = r8 instanceof p193en.InterfaceC14275b.d
            if (r1 == 0) goto L64
            com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel r8 = r7.this$0
            com.aliexpress.aer.reviews.product.viewmodel.controller.j r8 = com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel.m27918X(r8)
            if (r8 != 0) goto L58
            java.lang.String r8 = "publishController"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            goto L59
        L58:
            r6 = r8
        L59:
            en.b r8 = r7.$event
            r7.label = r4
            java.lang.Object r8 = r6.mo27982b(r8, r7)
            if (r8 != r0) goto La0
            goto L9f
        L64:
            boolean r1 = r8 instanceof p193en.InterfaceC14275b.a
            if (r1 == 0) goto L82
            com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel r8 = r7.this$0
            com.aliexpress.aer.reviews.product.viewmodel.controller.d r8 = com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel.m27914T(r8)
            if (r8 != 0) goto L76
            java.lang.String r8 = "createController"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            goto L77
        L76:
            r6 = r8
        L77:
            en.b r8 = r7.$event
            r7.label = r3
            java.lang.Object r8 = r6.mo27982b(r8, r7)
            if (r8 != r0) goto La0
            goto L9f
        L82:
            boolean r8 = r8 instanceof p193en.InterfaceC14275b.b
            if (r8 == 0) goto La3
            com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel r8 = r7.this$0
            com.aliexpress.aer.reviews.product.viewmodel.controller.f r8 = com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel.m27915U(r8)
            if (r8 != 0) goto L94
            java.lang.String r8 = "detailizationController"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            goto L95
        L94:
            r6 = r8
        L95:
            en.b r8 = r7.$event
            r7.label = r2
            java.lang.Object r8 = r6.mo27982b(r8, r7)
            if (r8 != r0) goto La0
        L9f:
            return r0
        La0:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        La3:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.viewmodel.ReviewViewModel$handleUserEvent$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((ReviewViewModel$handleUserEvent$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
