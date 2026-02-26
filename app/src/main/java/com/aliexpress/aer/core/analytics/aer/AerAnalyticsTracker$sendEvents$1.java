package com.aliexpress.aer.core.analytics.aer;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import pe.AbstractC20164a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker$sendEvents$1", m58029f = "AerAnalyticsTracker.kt", m58030i = {}, m58031l = {85, 86, 89, 91}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nAerAnalyticsTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AerAnalyticsTracker.kt\ncom/aliexpress/aer/core/analytics/aer/AerAnalyticsTracker$sendEvents$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
/* loaded from: classes.dex */
public final class AerAnalyticsTracker$sendEvents$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<AbstractC20164a> $events;
    final /* synthetic */ String $sendTrigger;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AerAnalyticsTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerAnalyticsTracker$sendEvents$1(AerAnalyticsTracker aerAnalyticsTracker, List<AbstractC20164a> list, String str, Continuation<? super AerAnalyticsTracker$sendEvents$1> continuation) {
        super(2, continuation);
        this.this$0 = aerAnalyticsTracker;
        this.$events = list;
        this.$sendTrigger = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AerAnalyticsTracker$sendEvents$1 aerAnalyticsTracker$sendEvents$1 = new AerAnalyticsTracker$sendEvents$1(this.this$0, this.$events, this.$sendTrigger, continuation);
        aerAnalyticsTracker$sendEvents$1.L$0 = obj;
        return aerAnalyticsTracker$sendEvents$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c6, code lost:
    
        if (r10.m19900r(r1, r9) == r0) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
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
            if (r1 == 0) goto L40
            if (r1 == r5) goto L30
            if (r1 == r4) goto L2a
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lc9
        L1a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L22:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L27
            goto La3
        L27:
            r10 = move-exception
            goto La9
        L2a:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L2e
            goto L80
        L2e:
            r10 = move-exception
            goto L86
        L30:
            java.lang.Object r1 = r9.L$2
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r3 = r9.L$1
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r5 = r9.L$0
            com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker r5 = (com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker) r5
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L2e
            goto L6d
        L40:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.L$0
            kotlinx.coroutines.n0 r10 = (kotlinx.coroutines.InterfaceC18448n0) r10
            boolean r10 = p364kf.C17759a.m57837d()
            if (r10 == 0) goto L90
            com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker r10 = r9.this$0
            java.util.List<pe.a> r3 = r9.$events
            java.lang.String r1 = r9.$sendTrigger
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L2e
            com.aliexpress.aer.core.analytics.aer.repository.a r7 = com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker.m19673c(r10)     // Catch: java.lang.Throwable -> L2e
            int r8 = com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker.m19674d(r10)     // Catch: java.lang.Throwable -> L2e
            r9.L$0 = r10     // Catch: java.lang.Throwable -> L2e
            r9.L$1 = r3     // Catch: java.lang.Throwable -> L2e
            r9.L$2 = r1     // Catch: java.lang.Throwable -> L2e
            r9.label = r5     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r5 = r7.mo19879a(r3, r8, r9)     // Catch: java.lang.Throwable -> L2e
            if (r5 != r0) goto L6c
            goto Lc8
        L6c:
            r5 = r10
        L6d:
            com.aliexpress.aer.core.analytics.aer.repository.b r10 = com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker.m19675e(r5)     // Catch: java.lang.Throwable -> L2e
            r9.L$0 = r6     // Catch: java.lang.Throwable -> L2e
            r9.L$1 = r6     // Catch: java.lang.Throwable -> L2e
            r9.L$2 = r6     // Catch: java.lang.Throwable -> L2e
            r9.label = r4     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r10 = r10.mo19874d(r3, r1, r9)     // Catch: java.lang.Throwable -> L2e
            if (r10 != r0) goto L80
            goto Lc8
        L80:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2e
            kotlin.Result.m74317constructorimpl(r10)     // Catch: java.lang.Throwable -> L2e
            goto Lb2
        L86:
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            kotlin.Result.m74317constructorimpl(r10)
            goto Lb2
        L90:
            com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker r10 = r9.this$0
            java.util.List<pe.a> r1 = r9.$events
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L27
            com.aliexpress.aer.core.analytics.aer.repository.a r10 = com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker.m19673c(r10)     // Catch: java.lang.Throwable -> L27
            r9.label = r3     // Catch: java.lang.Throwable -> L27
            java.lang.Object r10 = r10.mo19880b(r1, r9)     // Catch: java.lang.Throwable -> L27
            if (r10 != r0) goto La3
            goto Lc8
        La3:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L27
            kotlin.Result.m74317constructorimpl(r10)     // Catch: java.lang.Throwable -> L27
            goto Lb2
        La9:
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            kotlin.Result.m74317constructorimpl(r10)
        Lb2:
            com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker r10 = r9.this$0
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage r10 = com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker.m19676f(r10)
            java.util.List<pe.a> r1 = r9.$events
            r9.L$0 = r6
            r9.L$1 = r6
            r9.L$2 = r6
            r9.label = r2
            java.lang.Object r10 = r10.m19900r(r1, r9)
            if (r10 != r0) goto Lc9
        Lc8:
            return r0
        Lc9:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker$sendEvents$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((AerAnalyticsTracker$sendEvents$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
