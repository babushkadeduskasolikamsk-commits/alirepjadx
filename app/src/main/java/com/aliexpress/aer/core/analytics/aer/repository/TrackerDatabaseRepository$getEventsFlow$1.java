package com.aliexpress.aer.core.analytics.aer.repository;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.InterfaceC18297e;

@Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m57991d2 = {"Lpe/a;", "E", "Lkotlinx/coroutines/flow/e;", "", "", "<anonymous>", "(Lkotlinx/coroutines/flow/e;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEventsFlow$1", m58029f = "TrackerDatabaseRepository.kt", m58030i = {0, 1, 2}, m58031l = {86, 86, 87}, m58032m = "invokeSuspend", m58033n = {"$this$flow", "$this$flow", "$this$flow"}, m58034s = {"L$0", "L$0", "L$0"})
@SourceDebugExtension({"SMAP\nTrackerDatabaseRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackerDatabaseRepository.kt\ncom/aliexpress/aer/core/analytics/aer/repository/TrackerDatabaseRepository$getEventsFlow$1\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,122:1\n375#2:123\n*S KotlinDebug\n*F\n+ 1 TrackerDatabaseRepository.kt\ncom/aliexpress/aer/core/analytics/aer/repository/TrackerDatabaseRepository$getEventsFlow$1\n*L\n85#1:123\n*E\n"})
/* loaded from: classes.dex */
public final class TrackerDatabaseRepository$getEventsFlow$1 extends SuspendLambda implements Function2<InterfaceC18297e, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $minBucketSize;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TrackerDatabaseRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackerDatabaseRepository$getEventsFlow$1(TrackerDatabaseRepository trackerDatabaseRepository, int i11, Continuation<? super TrackerDatabaseRepository$getEventsFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = trackerDatabaseRepository;
        this.$minBucketSize = i11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TrackerDatabaseRepository$getEventsFlow$1 trackerDatabaseRepository$getEventsFlow$1 = new TrackerDatabaseRepository$getEventsFlow$1(this.this$0, this.$minBucketSize, continuation);
        trackerDatabaseRepository$getEventsFlow$1.L$0 = obj;
        return trackerDatabaseRepository$getEventsFlow$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0076 -> B:13:0x003d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L35
            if (r1 == r4) goto L29
            if (r1 == r3) goto L21
            if (r1 != r2) goto L19
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.flow.e r1 = (kotlinx.coroutines.flow.InterfaceC18297e) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L3d
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L21:
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.flow.e r1 = (kotlinx.coroutines.flow.InterfaceC18297e) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L68
        L29:
            java.lang.Object r1 = r7.L$1
            kotlinx.coroutines.flow.e r1 = (kotlinx.coroutines.flow.InterfaceC18297e) r1
            java.lang.Object r5 = r7.L$0
            kotlinx.coroutines.flow.e r5 = (kotlinx.coroutines.flow.InterfaceC18297e) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L59
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            kotlinx.coroutines.flow.e r8 = (kotlinx.coroutines.flow.InterfaceC18297e) r8
            r1 = r8
        L3d:
            kotlin.coroutines.CoroutineContext r8 = r7.get$context()
            boolean r8 = kotlinx.coroutines.AbstractC18520x1.m59427n(r8)
            if (r8 == 0) goto L79
            com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository r8 = r7.this$0
            int r5 = r7.$minBucketSize
            r7.L$0 = r1
            r7.L$1 = r1
            r7.label = r4
            java.lang.Object r8 = r8.mo19871a(r5, r7)
            if (r8 != r0) goto L58
            goto L78
        L58:
            r5 = r1
        L59:
            r7.L$0 = r5
            r6 = 0
            r7.L$1 = r6
            r7.label = r3
            java.lang.Object r8 = r1.emit(r8, r7)
            if (r8 != r0) goto L67
            goto L78
        L67:
            r1 = r5
        L68:
            com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository r8 = r7.this$0
            long r5 = com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository.m19868f(r8)
            r7.L$0 = r1
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.m58190b(r5, r7)
            if (r8 != r0) goto L3d
        L78:
            return r0
        L79:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEventsFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18297e interfaceC18297e, Continuation<? super Unit> continuation) {
        return ((TrackerDatabaseRepository$getEventsFlow$1) create(interfaceC18297e, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
