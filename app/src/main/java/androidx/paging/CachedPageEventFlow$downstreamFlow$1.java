package androidx.paging;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m57991d2 = {"", "T", "Landroidx/paging/k1;", "Landroidx/paging/PageEvent;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
@DebugMetadata(m58028c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1", m58029f = "CachedPageEventFlow.kt", m58030i = {0}, m58031l = {83, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET}, m58032m = "invokeSuspend", m58033n = {"$this$simpleChannelFlow"}, m58034s = {"L$0"})
/* loaded from: classes3.dex */
public final class CachedPageEventFlow$downstreamFlow$1 extends SuspendLambda implements Function2<InterfaceC2372k1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CachedPageEventFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CachedPageEventFlow$downstreamFlow$1(CachedPageEventFlow cachedPageEventFlow, Continuation continuation) {
        super(2, continuation);
        this.this$0 = cachedPageEventFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        CachedPageEventFlow$downstreamFlow$1 cachedPageEventFlow$downstreamFlow$1 = new CachedPageEventFlow$downstreamFlow$1(this.this$0, completion);
        cachedPageEventFlow$downstreamFlow$1.L$0 = obj;
        return cachedPageEventFlow$downstreamFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC2372k1 interfaceC2372k1, Continuation<? super Unit> continuation) {
        return ((CachedPageEventFlow$downstreamFlow$1) create(interfaceC2372k1, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x007e, code lost:
    
        if (kotlinx.coroutines.AwaitKt.m58188c(r5, r12) == r0) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L25
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            kotlin.ResultKt.throwOnFailure(r13)
            r13 = r12
            goto L81
        L14:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1c:
            java.lang.Object r1 = r12.L$0
            androidx.paging.k1 r1 = (androidx.paging.InterfaceC2372k1) r1
            kotlin.ResultKt.throwOnFailure(r13)
        L23:
            r4 = r1
            goto L3f
        L25:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.L$0
            r1 = r13
            androidx.paging.k1 r1 = (androidx.paging.InterfaceC2372k1) r1
            androidx.paging.CachedPageEventFlow r13 = r12.this$0
            androidx.paging.FlattenedPageController r13 = androidx.paging.CachedPageEventFlow.m10955c(r13)
            r12.L$0 = r1
            r12.label = r3
            java.lang.Object r13 = r13.m10977a(r12)
            if (r13 != r0) goto L23
            r13 = r12
            goto L80
        L3f:
            androidx.paging.TemporaryDownstream r13 = (androidx.paging.TemporaryDownstream) r13
            kotlin.jvm.internal.Ref$IntRef r1 = new kotlin.jvm.internal.Ref$IntRef
            r1.<init>()
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r1.element = r5
            androidx.paging.CachedPageEventFlow$downstreamFlow$1$historyCollection$1 r7 = new androidx.paging.CachedPageEventFlow$downstreamFlow$1$historyCollection$1
            r11 = 0
            r7.<init>(r4, r13, r1, r11)
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            kotlinx.coroutines.v1 r8 = kotlinx.coroutines.AbstractC18380h.m58943d(r4, r5, r6, r7, r8, r9)
            androidx.paging.CachedPageEventFlow$downstreamFlow$1$activeStreamCollection$1 r7 = new androidx.paging.CachedPageEventFlow$downstreamFlow$1$activeStreamCollection$1
            r10 = 0
            r5 = r12
            r9 = r1
            r6 = r4
            r4 = r7
            r7 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r7 = r4
            r13 = r5
            r4 = r6
            r1 = r8
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            kotlinx.coroutines.v1 r4 = kotlinx.coroutines.AbstractC18380h.m58943d(r4, r5, r6, r7, r8, r9)
            kotlinx.coroutines.v1[] r5 = new kotlinx.coroutines.InterfaceC18512v1[r2]
            r6 = 0
            r5[r6] = r4
            r5[r3] = r1
            r13.L$0 = r11
            r13.label = r2
            java.lang.Object r1 = kotlinx.coroutines.AwaitKt.m58188c(r5, r12)
            if (r1 != r0) goto L81
        L80:
            return r0
        L81:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.CachedPageEventFlow$downstreamFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
