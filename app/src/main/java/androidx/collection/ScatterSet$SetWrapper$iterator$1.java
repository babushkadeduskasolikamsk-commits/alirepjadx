package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequenceScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, m57991d2 = {"<anonymous>", "", "E", "Lkotlin/sequences/SequenceScope;"}, m57992k = 3, m57993mv = {1, 8, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "androidx.collection.ScatterSet$SetWrapper$iterator$1", m58029f = "ScatterSet.kt", m58030i = {0, 0, 0, 0, 0, 0, 0, 0}, m58031l = {444}, m58032m = "invokeSuspend", m58033n = {"$this$iterator", "k$iv", "m$iv$iv", "lastIndex$iv$iv", "i$iv$iv", "slot$iv$iv", "bitCount$iv$iv", "j$iv$iv"}, m58034s = {"L$0", "L$1", "L$2", "I$0", "I$1", "J$0", "I$2", "I$3"})
@SourceDebugExtension({"SMAP\nScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/ScatterSet$SetWrapper$iterator$1\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1097:1\n228#2,4:1098\n198#2,7:1102\n209#2,3:1110\n212#2,9:1114\n232#2:1123\n1956#3:1109\n1820#3:1113\n*S KotlinDebug\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/ScatterSet$SetWrapper$iterator$1\n*L\n444#1:1098,4\n444#1:1102,7\n444#1:1110,3\n444#1:1114,9\n444#1:1123\n444#1:1109\n444#1:1113\n*E\n"})
/* loaded from: classes3.dex */
final class ScatterSet$SetWrapper$iterator$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<Object>, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AbstractC1388f0 this$0;

    public ScatterSet$SetWrapper$iterator$1(AbstractC1388f0 abstractC1388f0, Continuation<? super ScatterSet$SetWrapper$iterator$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ScatterSet$SetWrapper$iterator$1 scatterSet$SetWrapper$iterator$1 = new ScatterSet$SetWrapper$iterator$1(null, continuation);
        scatterSet$SetWrapper$iterator$1.L$0 = obj;
        return scatterSet$SetWrapper$iterator$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        r4 = 8 - ((~(r7 - r8)) >>> 31);
        r2 = 0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            if (r2 == 0) goto L7d
            r3 = 1
            if (r2 != r3) goto L75
            int r2 = r0.I$3
            int r4 = r0.I$2
            long r5 = r0.J$0
            int r7 = r0.I$1
            int r8 = r0.I$0
            java.lang.Object r9 = r0.L$2
            long[] r9 = (long[]) r9
            java.lang.Object r10 = r0.L$1
            java.lang.Object[] r10 = (java.lang.Object[]) r10
            java.lang.Object r11 = r0.L$0
            kotlin.sequences.SequenceScope r11 = (kotlin.sequences.SequenceScope) r11
            kotlin.ResultKt.throwOnFailure(r18)
        L26:
            r12 = 8
            long r5 = r5 >> r12
            int r2 = r2 + r3
        L2a:
            if (r2 >= r4) goto L53
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r5
            r14 = 128(0x80, double:6.3E-322)
            int r16 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r16 >= 0) goto L26
            int r12 = r7 << 3
            int r12 = r12 + r2
            r12 = r10[r12]
            r0.L$0 = r11
            r0.L$1 = r10
            r0.L$2 = r9
            r0.I$0 = r8
            r0.I$1 = r7
            r0.J$0 = r5
            r0.I$2 = r4
            r0.I$3 = r2
            r0.label = r3
            java.lang.Object r12 = r11.yield(r12, r0)
            if (r12 != r1) goto L26
            return r1
        L53:
            if (r4 != r12) goto L72
        L55:
            if (r7 == r8) goto L72
            int r7 = r7 + 1
            r5 = r9[r7]
            long r13 = ~r5
            r2 = 7
            long r13 = r13 << r2
            long r13 = r13 & r5
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r2 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r2 == 0) goto L55
            int r2 = r7 - r8
            int r2 = ~r2
            int r2 = r2 >>> 31
            int r4 = 8 - r2
            r2 = 0
            goto L2a
        L72:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L75:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L7d:
            kotlin.ResultKt.throwOnFailure(r18)
            java.lang.Object r1 = r0.L$0
            kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
            r1 = 0
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ScatterSet$SetWrapper$iterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull SequenceScope<Object> sequenceScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ScatterSet$SetWrapper$iterator$1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
