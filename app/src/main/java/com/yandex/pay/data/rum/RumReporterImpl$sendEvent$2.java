package com.yandex.pay.data.rum;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import o60.AbstractC19579b;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lkotlin/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lkotlin/Result;"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.data.rum.RumReporterImpl$sendEvent$2", m58029f = "RumReporterImpl.kt", m58030i = {0}, m58031l = {43, 45}, m58032m = "invokeSuspend", m58033n = {"allParams"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class RumReporterImpl$sendEvent$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Result<? extends Unit>>, Object> {
    final /* synthetic */ Map<String, String> $baseParams;
    final /* synthetic */ AbstractC19579b $event;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ RumReporterImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RumReporterImpl$sendEvent$2(Map<String, String> map, AbstractC19579b abstractC19579b, RumReporterImpl rumReporterImpl, Continuation<? super RumReporterImpl$sendEvent$2> continuation) {
        super(2, continuation);
        this.$baseParams = map;
        this.$event = abstractC19579b;
        this.this$0 = rumReporterImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RumReporterImpl$sendEvent$2 rumReporterImpl$sendEvent$2 = new RumReporterImpl$sendEvent$2(this.$baseParams, this.$event, this.this$0, continuation);
        rumReporterImpl$sendEvent$2.L$0 = obj;
        return rumReporterImpl$sendEvent$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Result<? extends Unit>> continuation) {
        return invoke2(interfaceC18448n0, (Continuation<? super Result<Unit>>) continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ad, code lost:
    
        if (r3.m48842f(r10, r9) == r0) goto L24;
     */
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2e
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L13
            goto Lb0
        L13:
            r10 = move-exception
            goto Lb7
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1e:
            java.lang.Object r1 = r9.L$2
            o60.b r1 = (o60.AbstractC19579b) r1
            java.lang.Object r3 = r9.L$1
            com.yandex.pay.data.rum.RumReporterImpl r3 = (com.yandex.pay.data.rum.RumReporterImpl) r3
            java.lang.Object r4 = r9.L$0
            java.util.Map r4 = (java.util.Map) r4
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L13
            goto L82
        L2e:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.L$0
            kotlinx.coroutines.n0 r10 = (kotlinx.coroutines.InterfaceC18448n0) r10
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Map<java.lang.String, java.lang.String> r10 = r9.$baseParams
            o60.b r1 = r9.$event
            com.yandex.pay.data.rum.RumReporterImpl r5 = r9.this$0
            r4.putAll(r10)
            java.util.Map r10 = r1.mo48054a()
            r4.putAll(r10)
            com.yandex.pay.data.rum.b r10 = com.yandex.pay.data.rum.RumReporterImpl.m48839d(r5)
            java.lang.String r10 = r10.m48858g()
            java.lang.String r5 = "puid"
            r70.AbstractC20681b.m66173a(r4, r5, r10)
            r1.mo62598b()
            com.yandex.pay.data.rum.RumReporterImpl r10 = r9.this$0
            o60.b r1 = r9.$event
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L13
            com.yandex.pay.data.rum.a r5 = com.yandex.pay.data.rum.RumReporterImpl.m48837b(r10)     // Catch: java.lang.Throwable -> L13
            java.lang.String r6 = r1.mo48055c()     // Catch: java.lang.Throwable -> L13
            java.lang.String r7 = "rum_events"
            com.yandex.pay.data.rum.b r8 = com.yandex.pay.data.rum.RumReporterImpl.m48839d(r10)     // Catch: java.lang.Throwable -> L13
            java.lang.String r5 = r5.m48846b(r6, r4, r7, r8)     // Catch: java.lang.Throwable -> L13
            r9.L$0 = r4     // Catch: java.lang.Throwable -> L13
            r9.L$1 = r10     // Catch: java.lang.Throwable -> L13
            r9.L$2 = r1     // Catch: java.lang.Throwable -> L13
            r9.label = r3     // Catch: java.lang.Throwable -> L13
            java.lang.Object r3 = com.yandex.pay.data.rum.RumReporterImpl.m48840e(r10, r5, r9)     // Catch: java.lang.Throwable -> L13
            if (r3 != r0) goto L81
            goto Laf
        L81:
            r3 = r10
        L82:
            com.yandex.pay.data.rum.b r10 = com.yandex.pay.data.rum.RumReporterImpl.m48839d(r3)     // Catch: java.lang.Throwable -> L13
            com.yandex.pay.data.rum.RumEnvironment r10 = r10.m48852a()     // Catch: java.lang.Throwable -> L13
            com.yandex.pay.data.rum.RumEnvironment r5 = com.yandex.pay.data.rum.RumEnvironment.PRODUCTION     // Catch: java.lang.Throwable -> L13
            if (r10 != r5) goto Lb0
            com.yandex.pay.data.rum.a r10 = com.yandex.pay.data.rum.RumReporterImpl.m48837b(r3)     // Catch: java.lang.Throwable -> L13
            java.lang.String r1 = r1.mo48055c()     // Catch: java.lang.Throwable -> L13
            java.lang.String r5 = "trust_front"
            com.yandex.pay.data.rum.b r6 = com.yandex.pay.data.rum.RumReporterImpl.m48839d(r3)     // Catch: java.lang.Throwable -> L13
            java.lang.String r10 = r10.m48846b(r1, r4, r5, r6)     // Catch: java.lang.Throwable -> L13
            r1 = 0
            r9.L$0 = r1     // Catch: java.lang.Throwable -> L13
            r9.L$1 = r1     // Catch: java.lang.Throwable -> L13
            r9.L$2 = r1     // Catch: java.lang.Throwable -> L13
            r9.label = r2     // Catch: java.lang.Throwable -> L13
            java.lang.Object r10 = com.yandex.pay.data.rum.RumReporterImpl.m48840e(r3, r10, r9)     // Catch: java.lang.Throwable -> L13
            if (r10 != r0) goto Lb0
        Laf:
            return r0
        Lb0:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L13
            java.lang.Object r10 = kotlin.Result.m74317constructorimpl(r10)     // Catch: java.lang.Throwable -> L13
            goto Lc1
        Lb7:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m74317constructorimpl(r10)
        Lc1:
            kotlin.Result r10 = kotlin.Result.m74316boximpl(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.data.rum.RumReporterImpl$sendEvent$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Result<Unit>> continuation) {
        return ((RumReporterImpl$sendEvent$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
