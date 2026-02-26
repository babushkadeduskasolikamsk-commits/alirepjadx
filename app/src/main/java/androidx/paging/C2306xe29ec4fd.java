package androidx.paging;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18297e;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"T", "R", "Lkotlinx/coroutines/flow/e;", "it", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "androidx/paging/FlowExtKt$simpleFlatMapLatest$1", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
@DebugMetadata(m58028c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1", m58029f = "PageFetcherSnapshot.kt", m58030i = {0, 0}, m58031l = {109, 130}, m58032m = "invokeSuspend", m58033n = {"this_$iv", "generationId"}, m58034s = {"L$1", "I$0"})
/* renamed from: androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1 */
/* loaded from: classes3.dex */
public final class C2306xe29ec4fd extends SuspendLambda implements Function3<InterfaceC18297e, Integer, Continuation<? super Unit>, Object> {
    final /* synthetic */ LoadType $loadType$inlined;
    int I$0;
    private /* synthetic */ Object L$0;
    private /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ PageFetcherSnapshot this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2306xe29ec4fd(Continuation continuation, PageFetcherSnapshot pageFetcherSnapshot, LoadType loadType) {
        super(3, continuation);
        this.this$0 = pageFetcherSnapshot;
        this.$loadType$inlined = loadType;
    }

    @NotNull
    public final Continuation<Unit> create(@NotNull InterfaceC18297e create, Integer num, @NotNull Continuation<? super Unit> continuation) {
        Intrinsics.checkNotNullParameter(create, "$this$create");
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        C2306xe29ec4fd c2306xe29ec4fd = new C2306xe29ec4fd(continuation, this.this$0, this.$loadType$inlined);
        c2306xe29ec4fd.L$0 = create;
        c2306xe29ec4fd.L$1 = num;
        return c2306xe29ec4fd;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC18297e interfaceC18297e, Integer num, Continuation<? super Unit> continuation) {
        return ((C2306xe29ec4fd) create(interfaceC18297e, num, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00bb, code lost:
    
        if (r12.mo7947a(r7, r11) == r0) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2e
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            kotlin.ResultKt.throwOnFailure(r12)
            goto Lbe
        L14:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1c:
            int r1 = r11.I$0
            java.lang.Object r5 = r11.L$2
            kotlinx.coroutines.sync.a r5 = (kotlinx.coroutines.sync.InterfaceC18492a) r5
            java.lang.Object r6 = r11.L$1
            androidx.paging.PageFetcherSnapshotState$Holder r6 = (androidx.paging.PageFetcherSnapshotState.Holder) r6
            java.lang.Object r7 = r11.L$0
            kotlinx.coroutines.flow.e r7 = (kotlinx.coroutines.flow.InterfaceC18297e) r7
            kotlin.ResultKt.throwOnFailure(r12)
            goto L59
        L2e:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.L$0
            r7 = r12
            kotlinx.coroutines.flow.e r7 = (kotlinx.coroutines.flow.InterfaceC18297e) r7
            java.lang.Object r12 = r11.L$1
            java.lang.Number r12 = (java.lang.Number) r12
            int r1 = r12.intValue()
            androidx.paging.PageFetcherSnapshot r12 = r11.this$0
            androidx.paging.PageFetcherSnapshotState$Holder r6 = androidx.paging.PageFetcherSnapshot.m11043i(r12)
            kotlinx.coroutines.sync.a r5 = androidx.paging.PageFetcherSnapshotState.Holder.m11082a(r6)
            r11.L$0 = r7
            r11.L$1 = r6
            r11.L$2 = r5
            r11.I$0 = r1
            r11.label = r3
            java.lang.Object r12 = r5.mo12825g(r4, r11)
            if (r12 != r0) goto L59
            goto Lbd
        L59:
            androidx.paging.PageFetcherSnapshotState r12 = androidx.paging.PageFetcherSnapshotState.Holder.m11083b(r6)     // Catch: java.lang.Throwable -> L7e
            androidx.paging.r r6 = r12.m11075p()     // Catch: java.lang.Throwable -> L7e
            androidx.paging.LoadType r8 = r11.$loadType$inlined     // Catch: java.lang.Throwable -> L7e
            androidx.paging.p r6 = r6.m11323d(r8)     // Catch: java.lang.Throwable -> L7e
            androidx.paging.p$c$a r8 = androidx.paging.AbstractC2397p.c.f8588d     // Catch: java.lang.Throwable -> L7e
            androidx.paging.p$c r9 = r8.m11309a()     // Catch: java.lang.Throwable -> L7e
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r9)     // Catch: java.lang.Throwable -> L7e
            r9 = 0
            if (r6 == 0) goto L80
            androidx.paging.j[] r12 = new androidx.paging.C2367j[r9]     // Catch: java.lang.Throwable -> L7e
            kotlinx.coroutines.flow.d r12 = kotlinx.coroutines.flow.AbstractC18300f.m58788L(r12)     // Catch: java.lang.Throwable -> L7e
            r5.mo12826h(r4)
            goto Laf
        L7e:
            r12 = move-exception
            goto Lc1
        L80:
            androidx.paging.r r6 = r12.m11075p()     // Catch: java.lang.Throwable -> L7e
            androidx.paging.LoadType r10 = r11.$loadType$inlined     // Catch: java.lang.Throwable -> L7e
            androidx.paging.p r6 = r6.m11323d(r10)     // Catch: java.lang.Throwable -> L7e
            boolean r6 = r6 instanceof androidx.paging.AbstractC2397p.a     // Catch: java.lang.Throwable -> L7e
            if (r6 != 0) goto L97
            androidx.paging.LoadType r6 = r11.$loadType$inlined     // Catch: java.lang.Throwable -> L7e
            androidx.paging.p$c r8 = r8.m11310b()     // Catch: java.lang.Throwable -> L7e
            r12.m11080u(r6, r8)     // Catch: java.lang.Throwable -> L7e
        L97:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7e
            r5.mo12826h(r4)
            androidx.paging.PageFetcherSnapshot r12 = r11.this$0
            kotlinx.coroutines.flow.v0 r12 = androidx.paging.PageFetcherSnapshot.m11036b(r12)
            if (r1 != 0) goto La5
            r3 = 0
        La5:
            kotlinx.coroutines.flow.d r12 = kotlinx.coroutines.flow.AbstractC18300f.m58834u(r12, r3)
            androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1$lambda$1 r3 = new androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1$lambda$1
            r3.<init>()
            r12 = r3
        Laf:
            r11.L$0 = r4
            r11.L$1 = r4
            r11.L$2 = r4
            r11.label = r2
            java.lang.Object r12 = r12.mo7947a(r7, r11)
            if (r12 != r0) goto Lbe
        Lbd:
            return r0
        Lbe:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        Lc1:
            r5.mo12826h(r4)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.C2306xe29ec4fd.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
