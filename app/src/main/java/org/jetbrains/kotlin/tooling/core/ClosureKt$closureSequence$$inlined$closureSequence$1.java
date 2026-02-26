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
import kotlin.sequences.SequenceScope;

/* JADX INFO: Add missing generic type declarations: [T] */
@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@¨\u0006\u0004"}, m57991d2 = {"<anonymous>", "", "T", "Lkotlin/sequences/SequenceScope;", "org/jetbrains/kotlin/tooling/core/ClosureKt$closureSequence$2"}, m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 176)
@DebugMetadata(m58028c = "org.jetbrains.kotlin.tooling.core.ClosureKt$closureSequence$$inlined$closureSequence$1", m58029f = "closure.kt", m58030i = {0, 0}, m58031l = {165}, m58032m = "invokeSuspend", m58033n = {"$this$sequence", "edge"}, m58034s = {"L$0", "L$4"})
@SourceDebugExtension({"SMAP\nclosure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 closure.kt\norg/jetbrains/kotlin/tooling/core/ClosureKt$closureSequence$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,407:1\n1869#2,2:408\n*S KotlinDebug\n*F\n+ 1 closure.kt\norg/jetbrains/kotlin/tooling/core/ClosureKt$closureSequence$2\n*L\n163#1:408,2\n*E\n"})
/* loaded from: classes6.dex */
public final class ClosureKt$closureSequence$$inlined$closureSequence$1<T> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super T>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1 $edges;
    final /* synthetic */ List $resolveQueue;
    final /* synthetic */ HashSet $results;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClosureKt$closureSequence$$inlined$closureSequence$1(List list, Function1 function1, HashSet hashSet, Continuation continuation) {
        super(2, continuation);
        this.$resolveQueue = list;
        this.$edges = function1;
        this.$results = hashSet;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ClosureKt$closureSequence$$inlined$closureSequence$1 closureKt$closureSequence$$inlined$closureSequence$1 = new ClosureKt$closureSequence$$inlined$closureSequence$1(this.$resolveQueue, this.$edges, this.$results, continuation);
        closureKt$closureSequence$$inlined$closureSequence$1.L$0 = obj;
        return closureKt$closureSequence$$inlined$closureSequence$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0063, code lost:
    
        r7.L$0 = r8;
        r7.L$1 = r5;
        r7.L$2 = r4;
        r7.L$3 = r3;
        r7.L$4 = r1;
        r7.label = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0073, code lost:
    
        if (r8.yield(r1, r7) != r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0075, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        r6 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003a -> B:12:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0076 -> B:20:0x0077). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L29
            if (r1 != r2) goto L21
            java.lang.Object r1 = r7.L$4
            java.lang.Object r3 = r7.L$3
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r4 = r7.L$2
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r7.L$1
            java.util.HashSet r5 = (java.util.HashSet) r5
            java.lang.Object r6 = r7.L$0
            kotlin.sequences.SequenceScope r6 = (kotlin.sequences.SequenceScope) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L77
        L21:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L29:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            kotlin.sequences.SequenceScope r8 = (kotlin.sequences.SequenceScope) r8
        L30:
            java.util.List r1 = r7.$resolveQueue
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L7c
            kotlin.jvm.functions.Function1 r1 = r7.$edges
            java.util.List r3 = r7.$resolveQueue
            r4 = 0
            java.lang.Object r3 = r3.remove(r4)
            java.lang.Object r1 = r1.invoke(r3)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.HashSet r3 = r7.$results
            java.util.List r4 = r7.$resolveQueue
            java.util.Iterator r1 = r1.iterator()
            r5 = r3
            r3 = r1
        L53:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L30
            java.lang.Object r1 = r3.next()
            boolean r6 = r5.add(r1)
            if (r6 == 0) goto L53
            r7.L$0 = r8
            r7.L$1 = r5
            r7.L$2 = r4
            r7.L$3 = r3
            r7.L$4 = r1
            r7.label = r2
            java.lang.Object r6 = r8.yield(r1, r7)
            if (r6 != r0) goto L76
            return r0
        L76:
            r6 = r8
        L77:
            r4.add(r1)
            r8 = r6
            goto L53
        L7c:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jetbrains.kotlin.tooling.core.ClosureKt$closureSequence$$inlined$closureSequence$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        SequenceScope sequenceScope = (SequenceScope) this.L$0;
        while (!this.$resolveQueue.isEmpty()) {
            Iterable iterable = (Iterable) this.$edges.invoke(this.$resolveQueue.remove(0));
            HashSet hashSet = this.$results;
            List list = this.$resolveQueue;
            for (T t11 : iterable) {
                if (hashSet.add(t11)) {
                    InlineMarker.mark(0);
                    sequenceScope.yield(t11, this);
                    InlineMarker.mark(1);
                    list.add(t11);
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super T> sequenceScope, Continuation<? super Unit> continuation) {
        return ((ClosureKt$closureSequence$$inlined$closureSequence$1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
