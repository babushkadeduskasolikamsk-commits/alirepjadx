package com.aliexpress.aer.delivery.address.util;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.util.RetryWithDelay$schedule$1", m58029f = "RetryWithDelay.kt", m58030i = {}, m58031l = {23, 28}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class RetryWithDelay$schedule$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<Object>, Object> $block;
    final /* synthetic */ Function1<Integer, Unit> $onFailure;
    final /* synthetic */ Function1<Object, Unit> $onSuccess;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ RetryWithDelay this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RetryWithDelay$schedule$1(RetryWithDelay retryWithDelay, Function1<? super Integer, Unit> function1, Function1<? super Continuation<Object>, ? extends Object> function12, Function1<Object, Unit> function13, Continuation<? super RetryWithDelay$schedule$1> continuation) {
        super(2, continuation);
        this.this$0 = retryWithDelay;
        this.$onFailure = function1;
        this.$block = function12;
        this.$onSuccess = function13;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RetryWithDelay$schedule$1(this.this$0, this.$onFailure, this.$block, this.$onSuccess, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0087, code lost:
    
        if (kotlinx.coroutines.DelayKt.m58190b(r8, r11) == r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0087 -> B:7:0x0021). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L40
            if (r1 == r3) goto L2c
            if (r1 != r2) goto L24
            int r1 = r11.I$1
            int r4 = r11.I$0
            java.lang.Object r5 = r11.L$2
            com.aliexpress.aer.delivery.address.util.RetryWithDelay r5 = (com.aliexpress.aer.delivery.address.util.RetryWithDelay) r5
            java.lang.Object r6 = r11.L$1
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.Object r7 = r11.L$0
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            kotlin.ResultKt.throwOnFailure(r12)
        L21:
            r12 = r4
            r4 = r6
            goto L8a
        L24:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L2c:
            int r1 = r11.I$1
            int r4 = r11.I$0
            java.lang.Object r5 = r11.L$2
            com.aliexpress.aer.delivery.address.util.RetryWithDelay r5 = (com.aliexpress.aer.delivery.address.util.RetryWithDelay) r5
            java.lang.Object r6 = r11.L$1
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.Object r7 = r11.L$0
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            kotlin.ResultKt.throwOnFailure(r12)
            goto L6b
        L40:
            kotlin.ResultKt.throwOnFailure(r12)
            com.aliexpress.aer.delivery.address.util.RetryWithDelay r12 = r11.this$0
            int r12 = com.aliexpress.aer.delivery.address.util.RetryWithDelay.m22096b(r12)
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> r1 = r11.$block
            kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r4 = r11.$onSuccess
            com.aliexpress.aer.delivery.address.util.RetryWithDelay r5 = r11.this$0
            r6 = 0
        L50:
            if (r6 >= r12) goto L8e
            r11.L$0 = r1
            r11.L$1 = r4
            r11.L$2 = r5
            r11.I$0 = r12
            r11.I$1 = r6
            r11.label = r3
            java.lang.Object r7 = r1.invoke(r11)
            if (r7 != r0) goto L65
            goto L89
        L65:
            r10 = r4
            r4 = r12
            r12 = r7
            r7 = r1
            r1 = r6
            r6 = r10
        L6b:
            if (r12 == 0) goto L73
            r6.invoke(r12)
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L73:
            long r8 = com.aliexpress.aer.delivery.address.util.RetryWithDelay.m22095a(r5)
            r11.L$0 = r7
            r11.L$1 = r6
            r11.L$2 = r5
            r11.I$0 = r4
            r11.I$1 = r1
            r11.label = r2
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.m58190b(r8, r11)
            if (r12 != r0) goto L21
        L89:
            return r0
        L8a:
            int r6 = r1 + 1
            r1 = r7
            goto L50
        L8e:
            kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r12 = r11.$onFailure
            if (r12 == 0) goto L9f
            com.aliexpress.aer.delivery.address.util.RetryWithDelay r0 = r11.this$0
            int r0 = com.aliexpress.aer.delivery.address.util.RetryWithDelay.m22096b(r0)
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r12.invoke(r0)
        L9f:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.util.RetryWithDelay$schedule$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((RetryWithDelay$schedule$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
