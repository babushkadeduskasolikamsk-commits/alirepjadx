package androidx.paging;

import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m57991d2 = {"T", "R", "Lkotlinx/coroutines/flow/e;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
@DebugMetadata(m58028c = "androidx.paging.FlowExtKt$simpleScan$1", m58029f = "FlowExt.kt", m58030i = {0, 0}, m58031l = {C16177c9.f47438O, 102}, m58032m = "invokeSuspend", m58033n = {"$this$flow", "accumulator"}, m58034s = {"L$0", "L$1"})
/* loaded from: classes3.dex */
public final class FlowExtKt$simpleScan$1 extends SuspendLambda implements Function2<InterfaceC18297e, Continuation<? super Unit>, Object> {
    final /* synthetic */ Object $initial;
    final /* synthetic */ Function3 $operation;
    final /* synthetic */ InterfaceC18294d $this_simpleScan;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowExtKt$simpleScan$1(InterfaceC18294d interfaceC18294d, Object obj, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.$this_simpleScan = interfaceC18294d;
        this.$initial = obj;
        this.$operation = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        FlowExtKt$simpleScan$1 flowExtKt$simpleScan$1 = new FlowExtKt$simpleScan$1(this.$this_simpleScan, this.$initial, this.$operation, completion);
        flowExtKt$simpleScan$1.L$0 = obj;
        return flowExtKt$simpleScan$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18297e interfaceC18297e, Continuation<? super Unit> continuation) {
        return ((FlowExtKt$simpleScan$1) create(interfaceC18297e, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        if (r6.mo7947a(r4, r5) == r0) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L26
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L59
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            java.lang.Object r1 = r5.L$1
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            java.lang.Object r3 = r5.L$0
            kotlinx.coroutines.flow.e r3 = (kotlinx.coroutines.flow.InterfaceC18297e) r3
            kotlin.ResultKt.throwOnFailure(r6)
            goto L44
        L26:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.L$0
            kotlinx.coroutines.flow.e r6 = (kotlinx.coroutines.flow.InterfaceC18297e) r6
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            java.lang.Object r4 = r5.$initial
            r1.element = r4
            r5.L$0 = r6
            r5.L$1 = r1
            r5.label = r3
            java.lang.Object r3 = r6.emit(r4, r5)
            if (r3 != r0) goto L43
            goto L58
        L43:
            r3 = r6
        L44:
            kotlinx.coroutines.flow.d r6 = r5.$this_simpleScan
            androidx.paging.FlowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1 r4 = new androidx.paging.FlowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1
            r4.<init>(r5, r3, r1)
            r1 = 0
            r5.L$0 = r1
            r5.L$1 = r1
            r5.label = r2
            java.lang.Object r6 = r6.mo7947a(r4, r5)
            if (r6 != r0) goto L59
        L58:
            return r0
        L59:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.FlowExtKt$simpleScan$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
