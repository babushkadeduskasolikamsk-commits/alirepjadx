package com.yandex.pay.button;

import com.yandex.pay.core.mvi.components.AbstractC13493d;
import com.yandex.pay.core.mvi.components.C13492c;
import com.yandex.pay.wigets.button.YPayButtonState;
import g70.C14773a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m57991d2 = {"Lcom/yandex/pay/core/mvi/components/c;", "Lcom/yandex/pay/wigets/button/YPayButtonState;", "", "", "<anonymous>", "(Lcom/yandex/pay/core/mvi/components/c;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.button.PayButtonStoreHostImpl$onButtonClick$1", m58029f = "PayButtonStoreHostImpl.kt", m58030i = {0, 1, 3}, m58031l = {83, 84, 87, 236}, m58032m = "invokeSuspend", m58033n = {"$this$intent", "$this$intent", "this_$iv"}, m58034s = {"L$0", "L$0", "L$0"})
@SourceDebugExtension({"SMAP\nPayButtonStoreHostImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PayButtonStoreHostImpl.kt\ncom/yandex/pay/button/PayButtonStoreHostImpl$onButtonClick$1\n+ 2 PayButtonStoreHostImpl.kt\ncom/yandex/pay/button/PayButtonStoreHostImpl\n*L\n1#1,231:1\n168#2,7:232\n*S KotlinDebug\n*F\n+ 1 PayButtonStoreHostImpl.kt\ncom/yandex/pay/button/PayButtonStoreHostImpl$onButtonClick$1\n*L\n95#1:232,7\n*E\n"})
/* loaded from: classes4.dex */
final class PayButtonStoreHostImpl$onButtonClick$1 extends SuspendLambda implements Function2<C13492c, Continuation<? super Unit>, Object> {
    final /* synthetic */ C14773a $startTime;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbstractC13447b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayButtonStoreHostImpl$onButtonClick$1(AbstractC13447b abstractC13447b, C14773a c14773a, Continuation<? super PayButtonStoreHostImpl$onButtonClick$1> continuation) {
        super(2, continuation);
        this.$startTime = c14773a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final YPayButtonState invokeSuspend$lambda$0(AbstractC13493d abstractC13493d) {
        return YPayButtonState.m49018b((YPayButtonState) abstractC13493d.m48006a(), YPayButtonState.ContentState.LOADING, null, null, 6, null);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PayButtonStoreHostImpl$onButtonClick$1 payButtonStoreHostImpl$onButtonClick$1 = new PayButtonStoreHostImpl$onButtonClick$1(null, this.$startTime, continuation);
        payButtonStoreHostImpl$onButtonClick$1.L$0 = obj;
        return payButtonStoreHostImpl$onButtonClick$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C13492c c13492c, Continuation<? super Unit> continuation) {
        return ((PayButtonStoreHostImpl$onButtonClick$1) create(c13492c, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        if (com.yandex.pay.button.AbstractC13447b.m47956j(null, r1, r9) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ae, code lost:
    
        if (kotlinx.coroutines.DelayKt.m58190b(800, r9) == r0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L3c
            if (r1 == r5) goto L34
            if (r1 == r4) goto L2c
            if (r1 == r3) goto L27
            if (r1 != r2) goto L1f
            java.lang.Object r0 = r9.L$0
            android.support.v4.media.AbstractC0272a.m854a(r0)
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lb1
        L1f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L27:
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lb4
        L2c:
            java.lang.Object r1 = r9.L$0
            com.yandex.pay.core.mvi.components.c r1 = (com.yandex.pay.core.mvi.components.C13492c) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5f
        L34:
            java.lang.Object r1 = r9.L$0
            com.yandex.pay.core.mvi.components.c r1 = (com.yandex.pay.core.mvi.components.C13492c) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L54
        L3c:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.L$0
            com.yandex.pay.core.mvi.components.c r10 = (com.yandex.pay.core.mvi.components.C13492c) r10
            com.yandex.pay.button.c r1 = new com.yandex.pay.button.c
            r1.<init>()
            r9.L$0 = r10
            r9.label = r5
            java.lang.Object r1 = com.yandex.pay.core.mvi.components.StoreExtensionsKt.m48001c(r10, r1, r9)
            if (r1 != r0) goto L53
            goto Lb0
        L53:
            r1 = r10
        L54:
            r9.L$0 = r1
            r9.label = r4
            java.lang.Object r10 = com.yandex.pay.button.AbstractC13447b.m47961o(r6, r9)
            if (r10 != r0) goto L5f
            goto Lb0
        L5f:
            com.yandex.pay.r r10 = (com.yandex.pay.C13781r) r10
            if (r10 != 0) goto L6e
            r9.L$0 = r6
            r9.label = r3
            java.lang.Object r10 = com.yandex.pay.button.AbstractC13447b.m47956j(r6, r1, r9)
            if (r10 != r0) goto Lb4
            goto Lb0
        L6e:
            com.yandex.pay.core.network.metrica.Metrica r1 = com.yandex.pay.button.AbstractC13447b.m47950d(r6)
            x80.c r3 = new x80.c
            com.yandex.pay.PaymentData r4 = r10.m49001a()
            g70.a r5 = r9.$startTime
            long r7 = r5.m51939a()
            long r7 = kotlin.time.Duration.m75667getInWholeMillisecondsimpl(r7)
            r3.<init>(r4, r7)
            r1.mo48052d(r3)
            g70.a r1 = r9.$startTime
            com.yandex.pay.button.AbstractC13447b.m47947a(r6, r10)
            com.yandex.pay.core.network.metrica.Metrica r3 = com.yandex.pay.button.AbstractC13447b.m47950d(r6)
            x80.b$a r4 = new x80.b$a
            long r7 = r1.m51939a()
            long r7 = kotlin.time.Duration.m75667getInWholeMillisecondsimpl(r7)
            r4.<init>(r7)
            r3.mo48052d(r4)
            com.yandex.pay.button.AbstractC13447b.m47954h(r6, r10)
            r9.L$0 = r6
            r9.label = r2
            r1 = 800(0x320, double:3.953E-321)
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.m58190b(r1, r9)
            if (r10 != r0) goto Lb1
        Lb0:
            return r0
        Lb1:
            com.yandex.pay.button.AbstractC13447b.m47957k(r6)
        Lb4:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.button.PayButtonStoreHostImpl$onButtonClick$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
