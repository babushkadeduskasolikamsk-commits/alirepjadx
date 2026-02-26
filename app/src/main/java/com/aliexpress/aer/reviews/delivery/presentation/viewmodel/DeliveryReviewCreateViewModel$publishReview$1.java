package com.aliexpress.aer.reviews.delivery.presentation.viewmodel;

import com.alibaba.wireless.security.SecExceptionCode;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.delivery.presentation.viewmodel.DeliveryReviewCreateViewModel$publishReview$1", m58029f = "DeliveryReviewCreateViewModel.kt", m58030i = {}, m58031l = {87, AppMetricaDefaultValues.DEFAULT_DISPATCH_PERIOD_SECONDS, 100, 104, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class DeliveryReviewCreateViewModel$publishReview$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $orderId;
    int label;
    final /* synthetic */ DeliveryReviewCreateViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeliveryReviewCreateViewModel$publishReview$1(DeliveryReviewCreateViewModel deliveryReviewCreateViewModel, long j11, Continuation<? super DeliveryReviewCreateViewModel$publishReview$1> continuation) {
        super(2, continuation);
        this.this$0 = deliveryReviewCreateViewModel;
        this.$orderId = j11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeliveryReviewCreateViewModel$publishReview$1(this.this$0, this.$orderId, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0113, code lost:
    
        if (r2.emit(r3, r21) != r1) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0085 A[Catch: Exception -> 0x002e, TryCatch #0 {Exception -> 0x002e, blocks: (B:12:0x0029, B:14:0x0031, B:27:0x007f, B:29:0x0085, B:31:0x0095, B:33:0x009b, B:36:0x00a8, B:38:0x00ac, B:40:0x00bc, B:42:0x00ca, B:47:0x00d5, B:50:0x00f0, B:51:0x00f5, B:20:0x0050, B:24:0x0072), top: B:60:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a8 A[Catch: Exception -> 0x002e, TryCatch #0 {Exception -> 0x002e, blocks: (B:12:0x0029, B:14:0x0031, B:27:0x007f, B:29:0x0085, B:31:0x0095, B:33:0x009b, B:36:0x00a8, B:38:0x00ac, B:40:0x00bc, B:42:0x00ca, B:47:0x00d5, B:50:0x00f0, B:51:0x00f5, B:20:0x0050, B:24:0x0072), top: B:60:0x0010 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.DeliveryReviewCreateViewModel$publishReview$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((DeliveryReviewCreateViewModel$publishReview$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
