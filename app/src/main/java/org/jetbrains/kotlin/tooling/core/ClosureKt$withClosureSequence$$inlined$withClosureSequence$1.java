package org.jetbrains.kotlin.tooling.core;

import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;

/* JADX INFO: Add missing generic type declarations: [T] */
@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@¨\u0006\u0004"}, m57991d2 = {"<anonymous>", "", "T", "Lkotlin/sequences/SequenceScope;", "org/jetbrains/kotlin/tooling/core/ClosureKt$withClosureSequence$2"}, m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 176)
@DebugMetadata(m58028c = "org.jetbrains.kotlin.tooling.core.ClosureKt$withClosureSequence$$inlined$withClosureSequence$1", m58029f = "closure.kt", m58030i = {0, 0, 1, 1}, m58031l = {222, 231}, m58032m = "invokeSuspend", m58033n = {"$this$sequence", "element", "$this$sequence", "resolvedEdge"}, m58034s = {"L$0", "L$4", "L$0", "L$4"})
@SourceDebugExtension({"SMAP\nclosure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 closure.kt\norg/jetbrains/kotlin/tooling/core/ClosureKt$withClosureSequence$2\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,407:1\n1321#2,2:408\n1869#3,2:410\n*S KotlinDebug\n*F\n+ 1 closure.kt\norg/jetbrains/kotlin/tooling/core/ClosureKt$withClosureSequence$2\n*L\n220#1:408,2\n229#1:410,2\n*E\n"})
/* loaded from: classes6.dex */
public final class ClosureKt$withClosureSequence$$inlined$withClosureSequence$1<T> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super T>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1 $edges;
    final /* synthetic */ List $resolveQueue;
    final /* synthetic */ HashSet $results;
    final /* synthetic */ Sequence $this_withClosureSequence;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClosureKt$withClosureSequence$$inlined$withClosureSequence$1(Sequence sequence, List list, Function1 function1, HashSet hashSet, Continuation continuation) {
        super(2, continuation);
        this.$this_withClosureSequence = sequence;
        this.$resolveQueue = list;
        this.$edges = function1;
        this.$results = hashSet;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ClosureKt$withClosureSequence$$inlined$withClosureSequence$1 closureKt$withClosureSequence$$inlined$withClosureSequence$1 = new ClosureKt$withClosureSequence$$inlined$withClosureSequence$1(this.$this_withClosureSequence, this.$resolveQueue, this.$edges, this.$results, continuation);
        closureKt$withClosureSequence$$inlined$withClosureSequence$1.L$0 = obj;
        return closureKt$withClosureSequence$$inlined$withClosureSequence$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0077, code lost:
    
        if (r7.yield(r1, r8) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b2, code lost:
    
        r8.L$0 = r7;
        r8.L$1 = r5;
        r8.L$2 = r4;
        r8.L$3 = r3;
        r8.L$4 = r1;
        r8.label = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c2, code lost:
    
        if (r7.yield(r1, r8) != r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c4, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c5, code lost:
    
        r6 = r7;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0077 -> B:18:0x007a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0088 -> B:22:0x00a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00c5 -> B:30:0x00c6). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L43
            if (r1 == r3) goto L2d
            if (r1 != r2) goto L25
            java.lang.Object r1 = r8.L$4
            java.lang.Object r3 = r8.L$3
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r4 = r8.L$2
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r8.L$1
            java.util.HashSet r5 = (java.util.HashSet) r5
            java.lang.Object r6 = r8.L$0
            kotlin.sequences.SequenceScope r6 = (kotlin.sequences.SequenceScope) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lc6
        L25:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L2d:
            java.lang.Object r1 = r8.L$4
            java.lang.Object r4 = r8.L$3
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r5 = r8.L$2
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = r8.L$1
            java.util.HashSet r6 = (java.util.HashSet) r6
            java.lang.Object r7 = r8.L$0
            kotlin.sequences.SequenceScope r7 = (kotlin.sequences.SequenceScope) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7a
        L43:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.L$0
            kotlin.sequences.SequenceScope r9 = (kotlin.sequences.SequenceScope) r9
            kotlin.sequences.Sequence r1 = r8.$this_withClosureSequence
            java.util.HashSet r4 = r8.$results
            java.util.List r5 = r8.$resolveQueue
            java.util.Iterator r1 = r1.iterator()
            r7 = r9
            r6 = r4
            r4 = r1
        L57:
            boolean r9 = r4.hasNext()
            if (r9 == 0) goto L7e
            java.lang.Object r1 = r4.next()
            boolean r9 = r6.add(r1)
            if (r9 == 0) goto L57
            r8.L$0 = r7
            r8.L$1 = r6
            r8.L$2 = r5
            r8.L$3 = r4
            r8.L$4 = r1
            r8.label = r3
            java.lang.Object r9 = r7.yield(r1, r8)
            if (r9 != r0) goto L7a
            goto Lc4
        L7a:
            r5.add(r1)
            goto L57
        L7e:
            java.util.List r9 = r8.$resolveQueue
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto Lcb
            java.util.List r9 = r8.$resolveQueue
            r1 = 0
            java.lang.Object r9 = r9.remove(r1)
            kotlin.jvm.functions.Function1 r1 = r8.$edges
            java.lang.Object r9 = r1.invoke(r9)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.HashSet r1 = r8.$results
            java.util.List r3 = r8.$resolveQueue
            java.util.Iterator r9 = r9.iterator()
            r5 = r1
            r4 = r3
            r3 = r9
        La2:
            boolean r9 = r3.hasNext()
            if (r9 == 0) goto L7e
            java.lang.Object r1 = r3.next()
            boolean r9 = r5.add(r1)
            if (r9 == 0) goto La2
            r8.L$0 = r7
            r8.L$1 = r5
            r8.L$2 = r4
            r8.L$3 = r3
            r8.L$4 = r1
            r8.label = r2
            java.lang.Object r9 = r7.yield(r1, r8)
            if (r9 != r0) goto Lc5
        Lc4:
            return r0
        Lc5:
            r6 = r7
        Lc6:
            r4.add(r1)
            r7 = r6
            goto La2
        Lcb:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jetbrains.kotlin.tooling.core.ClosureKt$withClosureSequence$$inlined$withClosureSequence$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        SequenceScope sequenceScope = (SequenceScope) this.L$0;
        Sequence sequence = this.$this_withClosureSequence;
        HashSet hashSet = this.$results;
        List list = this.$resolveQueue;
        for (T t11 : sequence) {
            if (hashSet.add(t11)) {
                InlineMarker.mark(0);
                sequenceScope.yield(t11, this);
                InlineMarker.mark(1);
                list.add(t11);
            }
        }
        while (!this.$resolveQueue.isEmpty()) {
            Iterable iterable = (Iterable) this.$edges.invoke(this.$resolveQueue.remove(0));
            HashSet hashSet2 = this.$results;
            List list2 = this.$resolveQueue;
            for (T t12 : iterable) {
                if (hashSet2.add(t12)) {
                    InlineMarker.mark(0);
                    sequenceScope.yield(t12, this);
                    InlineMarker.mark(1);
                    list2.add(t12);
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super T> sequenceScope, Continuation<? super Unit> continuation) {
        return ((ClosureKt$withClosureSequence$$inlined$withClosureSequence$1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
