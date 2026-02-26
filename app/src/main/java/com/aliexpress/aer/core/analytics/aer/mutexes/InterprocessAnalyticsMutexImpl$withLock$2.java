package com.aliexpress.aer.core.analytics.aer.mutexes;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m57991d2 = {"T", "Lkotlinx/coroutines/n0;", "<anonymous>"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.mutexes.InterprocessAnalyticsMutexImpl$withLock$2", m58029f = "InterprocessAnalyticsMutexImpl.kt", m58030i = {0, 1, 1, 1, 1}, m58031l = {53, 37}, m58032m = "invokeSuspend", m58033n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "raf", "channel", "lock"}, m58034s = {"L$0", "L$0", "L$1", "L$2", "L$3"})
@SourceDebugExtension({"SMAP\nInterprocessAnalyticsMutexImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InterprocessAnalyticsMutexImpl.kt\ncom/aliexpress/aer/core/analytics/aer/mutexes/InterprocessAnalyticsMutexImpl$withLock$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,47:1\n116#2,11:48\n*S KotlinDebug\n*F\n+ 1 InterprocessAnalyticsMutexImpl.kt\ncom/aliexpress/aer/core/analytics/aer/mutexes/InterprocessAnalyticsMutexImpl$withLock$2\n*L\n25#1:48,11\n*E\n"})
/* loaded from: classes4.dex */
public final class InterprocessAnalyticsMutexImpl$withLock$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<Object>, Object> {
    final /* synthetic */ Function1<Continuation<Object>, Object> $block;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ InterprocessAnalyticsMutexImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InterprocessAnalyticsMutexImpl$withLock$2(InterprocessAnalyticsMutexImpl interprocessAnalyticsMutexImpl, Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<? super InterprocessAnalyticsMutexImpl$withLock$2> continuation) {
        super(2, continuation);
        this.this$0 = interprocessAnalyticsMutexImpl;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InterprocessAnalyticsMutexImpl$withLock$2(this.this$0, this.$block, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c0 A[Catch: all -> 0x00c4, TRY_LEAVE, TryCatch #1 {all -> 0x00c4, blocks: (B:28:0x00b8, B:30:0x00c0, B:38:0x00d1, B:40:0x00d9, B:41:0x00dc), top: B:46:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d9 A[Catch: all -> 0x00c4, TryCatch #1 {all -> 0x00c4, blocks: (B:28:0x00b8, B:30:0x00c0, B:38:0x00d1, B:40:0x00d9, B:41:0x00dc), top: B:46:0x0009 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.aer.mutexes.InterprocessAnalyticsMutexImpl$withLock$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<Object> continuation) {
        return ((InterprocessAnalyticsMutexImpl$withLock$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
