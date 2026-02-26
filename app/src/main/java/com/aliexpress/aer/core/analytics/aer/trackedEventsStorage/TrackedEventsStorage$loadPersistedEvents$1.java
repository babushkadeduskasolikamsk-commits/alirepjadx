package com.aliexpress.aer.core.analytics.aer.trackedEventsStorage;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$loadPersistedEvents$1", m58029f = "TrackedEventsStorage.kt", m58030i = {0, 1, 1}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, 94, 98}, m58032m = "invokeSuspend", m58033n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "size"}, m58034s = {"L$1", "L$1", "I$0"})
@SourceDebugExtension({"SMAP\nTrackedEventsStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackedEventsStorage.kt\ncom/aliexpress/aer/core/analytics/aer/trackedEventsStorage/TrackedEventsStorage$loadPersistedEvents$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n116#2,8:118\n125#2,2:130\n1563#3:126\n1634#3,3:127\n*S KotlinDebug\n*F\n+ 1 TrackedEventsStorage.kt\ncom/aliexpress/aer/core/analytics/aer/trackedEventsStorage/TrackedEventsStorage$loadPersistedEvents$1\n*L\n92#1:118,8\n92#1:130,2\n94#1:126\n94#1:127,3\n*E\n"})
/* loaded from: classes4.dex */
public final class TrackedEventsStorage$loadPersistedEvents$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TrackedEventsStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackedEventsStorage$loadPersistedEvents$1(TrackedEventsStorage trackedEventsStorage, Continuation<? super TrackedEventsStorage$loadPersistedEvents$1> continuation) {
        super(2, continuation);
        this.this$0 = trackedEventsStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TrackedEventsStorage$loadPersistedEvents$1 trackedEventsStorage$loadPersistedEvents$1 = new TrackedEventsStorage$loadPersistedEvents$1(this.this$0, continuation);
        trackedEventsStorage$loadPersistedEvents$1.L$0 = obj;
        return trackedEventsStorage$loadPersistedEvents$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c2, code lost:
    
        if (r11.mo19906c(r1, r10) != r0) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b A[Catch: all -> 0x0030, LOOP:0: B:31:0x0095->B:33:0x009b, LOOP_END, TryCatch #0 {all -> 0x0030, blocks: (B:14:0x002c, B:30:0x0080, B:31:0x0095, B:33:0x009b, B:34:0x00a9), top: B:46:0x002c }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L3f
            if (r1 == r4) goto L33
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L17
            goto Lc5
        L17:
            r11 = move-exception
            goto Ld1
        L1a:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L22:
            int r1 = r10.I$0
            java.lang.Object r3 = r10.L$1
            kotlinx.coroutines.sync.a r3 = (kotlinx.coroutines.sync.InterfaceC18492a) r3
            java.lang.Object r4 = r10.L$0
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage r4 = (com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage) r4
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L30
            goto L80
        L30:
            r11 = move-exception
            goto Lcd
        L33:
            java.lang.Object r1 = r10.L$1
            kotlinx.coroutines.sync.a r1 = (kotlinx.coroutines.sync.InterfaceC18492a) r1
            java.lang.Object r4 = r10.L$0
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage r4 = (com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage) r4
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L17
            goto L5c
        L3f:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.L$0
            kotlinx.coroutines.n0 r11 = (kotlinx.coroutines.InterfaceC18448n0) r11
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage r11 = r10.this$0
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L17
            kotlinx.coroutines.sync.a r1 = com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage.m19890h(r11)     // Catch: java.lang.Throwable -> L17
            r10.L$0 = r11     // Catch: java.lang.Throwable -> L17
            r10.L$1 = r1     // Catch: java.lang.Throwable -> L17
            r10.label = r4     // Catch: java.lang.Throwable -> L17
            java.lang.Object r4 = r1.mo12825g(r5, r10)     // Catch: java.lang.Throwable -> L17
            if (r4 != r0) goto L5b
            goto Lc4
        L5b:
            r4 = r11
        L5c:
            int r11 = com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage.m19883a(r4)     // Catch: java.lang.Throwable -> Lcb
            kotlin.collections.ArrayDeque r6 = com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage.m19891i(r4)     // Catch: java.lang.Throwable -> Lcb
            int r6 = r6.size()     // Catch: java.lang.Throwable -> Lcb
            int r11 = r11 - r6
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.b r6 = com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage.m19885c(r4)     // Catch: java.lang.Throwable -> Lcb
            r10.L$0 = r4     // Catch: java.lang.Throwable -> Lcb
            r10.L$1 = r1     // Catch: java.lang.Throwable -> Lcb
            r10.I$0 = r11     // Catch: java.lang.Throwable -> Lcb
            r10.label = r3     // Catch: java.lang.Throwable -> Lcb
            java.lang.Object r3 = r6.mo19904a(r11, r10)     // Catch: java.lang.Throwable -> Lcb
            if (r3 != r0) goto L7c
            goto Lc4
        L7c:
            r9 = r1
            r1 = r11
            r11 = r3
            r3 = r9
        L80:
            java.lang.Iterable r11 = (java.lang.Iterable) r11     // Catch: java.lang.Throwable -> L30
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.i r6 = com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage.m19889g(r4)     // Catch: java.lang.Throwable -> L30
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L30
            r8 = 10
            int r8 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r11, r8)     // Catch: java.lang.Throwable -> L30
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L30
            java.util.Iterator r11 = r11.iterator()     // Catch: java.lang.Throwable -> L30
        L95:
            boolean r8 = r11.hasNext()     // Catch: java.lang.Throwable -> L30
            if (r8 == 0) goto La9
            java.lang.Object r8 = r11.next()     // Catch: java.lang.Throwable -> L30
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.g r8 = (com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.C4764g) r8     // Catch: java.lang.Throwable -> L30
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.a r8 = r6.mo19924b(r8)     // Catch: java.lang.Throwable -> L30
            r7.add(r8)     // Catch: java.lang.Throwable -> L30
            goto L95
        La9:
            kotlin.collections.ArrayDeque r11 = com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage.m19891i(r4)     // Catch: java.lang.Throwable -> L30
            r6 = 0
            r11.addAll(r6, r7)     // Catch: java.lang.Throwable -> L30
            r3.mo12826h(r5)     // Catch: java.lang.Throwable -> L17
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.b r11 = com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage.m19885c(r4)     // Catch: java.lang.Throwable -> L17
            r10.L$0 = r5     // Catch: java.lang.Throwable -> L17
            r10.L$1 = r5     // Catch: java.lang.Throwable -> L17
            r10.label = r2     // Catch: java.lang.Throwable -> L17
            java.lang.Object r11 = r11.mo19906c(r1, r10)     // Catch: java.lang.Throwable -> L17
            if (r11 != r0) goto Lc5
        Lc4:
            return r0
        Lc5:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L17
            kotlin.Result.m74317constructorimpl(r11)     // Catch: java.lang.Throwable -> L17
            goto Lda
        Lcb:
            r11 = move-exception
            r3 = r1
        Lcd:
            r3.mo12826h(r5)     // Catch: java.lang.Throwable -> L17
            throw r11     // Catch: java.lang.Throwable -> L17
        Ld1:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r11 = kotlin.ResultKt.createFailure(r11)
            kotlin.Result.m74317constructorimpl(r11)
        Lda:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$loadPersistedEvents$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((TrackedEventsStorage$loadPersistedEvents$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
