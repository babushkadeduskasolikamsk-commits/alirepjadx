package com.aliexpress.aer.reviews.delivery.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.p369io.encoding.Base64;
import kotlinx.coroutines.InterfaceC18448n0;
import p502q.InterfaceC20330q;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.delivery.presentation.viewmodel.DeliveryReviewCreateViewModel$loadConfig$1", m58029f = "DeliveryReviewCreateViewModel.kt", m58030i = {}, m58031l = {InterfaceC20330q.FROM_UC_WEBVIEW_E, 73, 74, Base64.mimeLineLength, 80}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class DeliveryReviewCreateViewModel$loadConfig$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $id;
    int label;
    final /* synthetic */ DeliveryReviewCreateViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeliveryReviewCreateViewModel$loadConfig$1(DeliveryReviewCreateViewModel deliveryReviewCreateViewModel, long j11, Continuation<? super DeliveryReviewCreateViewModel$loadConfig$1> continuation) {
        super(2, continuation);
        this.this$0 = deliveryReviewCreateViewModel;
        this.$id = j11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeliveryReviewCreateViewModel$loadConfig$1(this.this$0, this.$id, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a7, code lost:
    
        if (r9.emit(r1, r8) != r0) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f A[Catch: Exception -> 0x0029, TryCatch #0 {Exception -> 0x0029, blocks: (B:12:0x0024, B:14:0x002c, B:23:0x0059, B:25:0x005f, B:28:0x0070, B:30:0x0074, B:33:0x0093, B:34:0x0098, B:20:0x0048), top: B:40:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070 A[Catch: Exception -> 0x0029, TryCatch #0 {Exception -> 0x0029, blocks: (B:12:0x0024, B:14:0x002c, B:23:0x0059, B:25:0x005f, B:28:0x0070, B:30:0x0074, B:33:0x0093, B:34:0x0098, B:20:0x0048), top: B:40:0x000b }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L34
            if (r1 == r6) goto L30
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L24
            if (r1 == r3) goto L24
            if (r1 != r2) goto L1c
            kotlin.ResultKt.throwOnFailure(r9)
            goto Laa
        L1c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L24:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L29
            goto Laa
        L29:
            goto L99
        L2c:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L29
            goto L59
        L30:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L48
        L34:
            kotlin.ResultKt.throwOnFailure(r9)
            com.aliexpress.aer.reviews.delivery.presentation.viewmodel.DeliveryReviewCreateViewModel r9 = r8.this$0
            kotlinx.coroutines.flow.w0 r9 = com.aliexpress.aer.reviews.delivery.presentation.viewmodel.DeliveryReviewCreateViewModel.m27405S(r9)
            com.aliexpress.aer.reviews.delivery.presentation.viewmodel.a$b r1 = com.aliexpress.aer.reviews.delivery.presentation.viewmodel.InterfaceC7190a.b.f22614a
            r8.label = r6
            java.lang.Object r9 = r9.emit(r1, r8)
            if (r9 != r0) goto L48
            goto La9
        L48:
            com.aliexpress.aer.reviews.delivery.presentation.viewmodel.DeliveryReviewCreateViewModel r9 = r8.this$0     // Catch: java.lang.Exception -> L29
            com.aliexpress.aer.reviews.delivery.data.repository.a r9 = com.aliexpress.aer.reviews.delivery.presentation.viewmodel.DeliveryReviewCreateViewModel.m27406T(r9)     // Catch: java.lang.Exception -> L29
            long r6 = r8.$id     // Catch: java.lang.Exception -> L29
            r8.label = r5     // Catch: java.lang.Exception -> L29
            java.lang.Object r9 = r9.mo27397a(r6, r8)     // Catch: java.lang.Exception -> L29
            if (r9 != r0) goto L59
            goto La9
        L59:
            com.aliexpress.aer.reviews.product.data.e r9 = (com.aliexpress.aer.reviews.product.data.InterfaceC7273e) r9     // Catch: java.lang.Exception -> L29
            boolean r1 = r9 instanceof com.aliexpress.aer.reviews.product.data.InterfaceC7273e.a     // Catch: java.lang.Exception -> L29
            if (r1 == 0) goto L70
            com.aliexpress.aer.reviews.delivery.presentation.viewmodel.DeliveryReviewCreateViewModel r9 = r8.this$0     // Catch: java.lang.Exception -> L29
            kotlinx.coroutines.flow.w0 r9 = com.aliexpress.aer.reviews.delivery.presentation.viewmodel.DeliveryReviewCreateViewModel.m27405S(r9)     // Catch: java.lang.Exception -> L29
            com.aliexpress.aer.reviews.delivery.presentation.viewmodel.a$a r1 = com.aliexpress.aer.reviews.delivery.presentation.viewmodel.InterfaceC7190a.a.f22613a     // Catch: java.lang.Exception -> L29
            r8.label = r4     // Catch: java.lang.Exception -> L29
            java.lang.Object r9 = r9.emit(r1, r8)     // Catch: java.lang.Exception -> L29
            if (r9 != r0) goto Laa
            goto La9
        L70:
            boolean r1 = r9 instanceof com.aliexpress.aer.reviews.product.data.InterfaceC7273e.b     // Catch: java.lang.Exception -> L29
            if (r1 == 0) goto L93
            com.aliexpress.aer.reviews.delivery.presentation.viewmodel.DeliveryReviewCreateViewModel r1 = r8.this$0     // Catch: java.lang.Exception -> L29
            kotlinx.coroutines.flow.w0 r1 = com.aliexpress.aer.reviews.delivery.presentation.viewmodel.DeliveryReviewCreateViewModel.m27405S(r1)     // Catch: java.lang.Exception -> L29
            com.aliexpress.aer.reviews.delivery.presentation.viewmodel.a$c r4 = new com.aliexpress.aer.reviews.delivery.presentation.viewmodel.a$c     // Catch: java.lang.Exception -> L29
            com.aliexpress.aer.reviews.product.data.e$b r9 = (com.aliexpress.aer.reviews.product.data.InterfaceC7273e.b) r9     // Catch: java.lang.Exception -> L29
            java.lang.Object r9 = r9.m27629a()     // Catch: java.lang.Exception -> L29
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)     // Catch: java.lang.Exception -> L29
            com.aliexpress.aer.reviews.delivery.data.pojo.GetDeliveryReviewConfigResponse r9 = (com.aliexpress.aer.reviews.delivery.data.pojo.GetDeliveryReviewConfigResponse) r9     // Catch: java.lang.Exception -> L29
            r4.<init>(r9)     // Catch: java.lang.Exception -> L29
            r8.label = r3     // Catch: java.lang.Exception -> L29
            java.lang.Object r9 = r1.emit(r4, r8)     // Catch: java.lang.Exception -> L29
            if (r9 != r0) goto Laa
            goto La9
        L93:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Exception -> L29
            r9.<init>()     // Catch: java.lang.Exception -> L29
            throw r9     // Catch: java.lang.Exception -> L29
        L99:
            com.aliexpress.aer.reviews.delivery.presentation.viewmodel.DeliveryReviewCreateViewModel r9 = r8.this$0
            kotlinx.coroutines.flow.w0 r9 = com.aliexpress.aer.reviews.delivery.presentation.viewmodel.DeliveryReviewCreateViewModel.m27405S(r9)
            com.aliexpress.aer.reviews.delivery.presentation.viewmodel.a$a r1 = com.aliexpress.aer.reviews.delivery.presentation.viewmodel.InterfaceC7190a.a.f22613a
            r8.label = r2
            java.lang.Object r9 = r9.emit(r1, r8)
            if (r9 != r0) goto Laa
        La9:
            return r0
        Laa:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.DeliveryReviewCreateViewModel$loadConfig$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((DeliveryReviewCreateViewModel$loadConfig$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
