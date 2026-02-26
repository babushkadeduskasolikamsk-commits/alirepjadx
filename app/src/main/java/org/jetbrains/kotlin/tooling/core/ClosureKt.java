package org.jetbrains.kotlin.tooling.core;

import android.util.ArraySet;
import com.alibaba.wireless.security.SecExceptionCode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import p000.FeaturesInProgress;
import p252h.AbstractC14982b;

@Metadata(m57990d1 = {"\u0000f\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\u001a\u0083\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00072\u0006\u0010\b\u001a\u0002H\u000222\u0010\t\u001a.\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0007\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\n¢\u0006\u0002\b\u000fH\u0081\bø\u0001\u0000¢\u0006\u0002\u0010\u0010\u001a!\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0007\"\u0006\b\u0000\u0010\u0002\u0018\u00012\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0081\b\u001a%\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0007\"\u0006\b\u0000\u0010\u0002\u0018\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0015H\u0081\b\u001a%\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0007\"\u0006\b\u0000\u0010\u0002\u0018\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0017H\u0081\b\u001a+\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0019\u001a\u0002H\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0001¢\u0006\u0002\u0010\u001a\u001a\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004\"\u0004\b\u0000\u0010\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0001\u001a,\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004\"\u0004\b\u0000\u0010\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00172\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0001\u001a=\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u0002H\u00022\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00170\u001eH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u001f\u001a>\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00172\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00170\u001eH\u0086\bø\u0001\u0000\u001a?\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u00020!\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u0002H\u00022\u001a\b\u0004\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00170\u001eH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\"\u001a@\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u00020!\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00172\u001a\b\u0004\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00170\u001eH\u0086\bø\u0001\u0000\u001a@\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u00020!\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020!2\u001a\b\u0004\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00170\u001eH\u0086\bø\u0001\u0000\u001a=\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020$*\u0002H\u00022\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u001eH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u001f\u001a?\u0010&\u001a\b\u0012\u0004\u0012\u0002H\u00020!\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020$*\u0002H\u00022\u0016\b\u0004\u0010%\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u001eH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\"\u001a=\u0010'\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u0002H\u00022\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00170\u001eH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u001f\u001a>\u0010'\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00172\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00170\u001eH\u0086\bø\u0001\u0000\u001aD\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00010)\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00172\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00170\u001eH\u0086\bø\u0001\u0000\u001a?\u0010*\u001a\b\u0012\u0004\u0012\u0002H\u00020!\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u0002H\u00022\u001a\b\u0004\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00170\u001eH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\"\u001a@\u0010*\u001a\b\u0012\u0004\u0012\u0002H\u00020!\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00172\u001a\b\u0004\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00170\u001eH\u0086\bø\u0001\u0000\u001a@\u0010*\u001a\b\u0012\u0004\u0012\u0002H\u00020!\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020!2\u001a\b\u0004\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00170\u001eH\u0086\bø\u0001\u0000\u001a=\u0010+\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020$*\u0002H\u00022\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u001eH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u001f\u001a?\u0010,\u001a\b\u0012\u0004\u0012\u0002H\u00020!\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020$*\u0002H\u00022\u0016\b\u0004\u0010%\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u001eH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\"\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006-"}, m57991d2 = {"closureTo", "", "T", "destination", "", "exclude", "dequeue", "", "seed", "enqueueNextElements", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "", "Lkotlin/ExtensionFunctionType;", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/List;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/Set;", "createDequeue", "initialSize", "", "elements", "", "createDequeueFromIterable", "", "createResultSet", "withValue", "(Ljava/lang/Object;I)Ljava/util/Set;", "withValues", "closure", "edges", "Lkotlin/Function1;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/util/Set;", "closureSequence", "Lkotlin/sequences/Sequence;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;", "linearClosure", "", "next", "linearClosureSequence", "withClosure", "withClosureGroupingByDistance", "", "withClosureSequence", "withLinearClosure", "withLinearClosureSequence", "kotlin-tooling-core"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nclosure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 closure.kt\norg/jetbrains/kotlin/tooling/core/ClosureKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,407:1\n353#1,2:408\n359#1:410\n346#1,3:411\n360#1:414\n361#1:417\n346#1,3:418\n353#1,2:421\n359#1:423\n346#1,3:424\n360#1:427\n361#1:430\n346#1,3:431\n346#1,3:434\n353#1,2:439\n155#1,5:441\n353#1,2:446\n161#1:448\n353#1,2:449\n359#1:451\n346#1,3:452\n360#1:455\n361#1:458\n216#1,2:459\n346#1,3:461\n219#1:464\n346#1,3:465\n353#1,2:468\n359#1:470\n346#1,3:471\n360#1:474\n361#1:477\n346#1,3:478\n1869#2,2:415\n1869#2,2:428\n1869#2,2:437\n1869#2,2:456\n1869#2,2:475\n1869#2,2:481\n1#3:483\n*S KotlinDebug\n*F\n+ 1 closure.kt\norg/jetbrains/kotlin/tooling/core/ClosureKt\n*L\n23#1:408,2\n24#1:410\n24#1:411,3\n24#1:414\n24#1:417\n44#1:418,3\n78#1:421,2\n79#1:423\n79#1:424,3\n79#1:427\n79#1:430\n101#1:431,3\n134#1:434,3\n159#1:439,2\n178#1:441,5\n178#1:446,2\n178#1:448\n188#1:449,2\n189#1:451\n189#1:452,3\n189#1:455\n189#1:458\n208#1:459,2\n208#1:461,3\n208#1:464\n217#1:465,3\n322#1:468,2\n323#1:470\n323#1:471,3\n323#1:474\n323#1:477\n359#1:478,3\n24#1:415,2\n79#1:428,2\n135#1:437,2\n189#1:456,2\n323#1:475,2\n360#1:481,2\n*E\n"})
/* loaded from: classes6.dex */
public final class ClosureKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(m57990d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, m57991d2 = {"<anonymous>", "", "T", "Lkotlin/sequences/SequenceScope;"}, m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 176)
    @DebugMetadata(m58028c = "org.jetbrains.kotlin.tooling.core.ClosureKt$closureSequence$1", m58029f = "closure.kt", m58030i = {0, 0, 0, 1, 1, 1}, m58031l = {52, 60}, m58032m = "invokeSuspend", m58033n = {"$this$sequence", "results", "initialEdge", "$this$sequence", "results", "edge"}, m58034s = {"L$0", "L$1", "L$4", "L$0", "L$1", "L$4"})
    @SourceDebugExtension({"SMAP\nclosure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 closure.kt\norg/jetbrains/kotlin/tooling/core/ClosureKt$closureSequence$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,407:1\n1869#2,2:408\n1869#2,2:410\n*S KotlinDebug\n*F\n+ 1 closure.kt\norg/jetbrains/kotlin/tooling/core/ClosureKt$closureSequence$1\n*L\n50#1:408,2\n58#1:410,2\n*E\n"})
    /* renamed from: org.jetbrains.kotlin.tooling.core.ClosureKt$closureSequence$1 */
    public static final class C199461<T> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<T, Iterable<T>> $edges;
        final /* synthetic */ Iterable<T> $initialEdges;
        final /* synthetic */ List<T> $resolveDequeue;
        final /* synthetic */ T $this_closureSequence;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C199461(T t11, Iterable<? extends T> iterable, List<T> list, Function1<? super T, ? extends Iterable<? extends T>> function1, Continuation<? super C199461> continuation) {
            super(2, continuation);
            this.$this_closureSequence = t11;
            this.$initialEdges = iterable;
            this.$resolveDequeue = list;
            this.$edges = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.needClassReification();
            C199461 c199461 = new C199461(this.$this_closureSequence, this.$initialEdges, this.$resolveDequeue, this.$edges, continuation);
            c199461.L$0 = obj;
            return c199461;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x007e, code lost:
        
            if (r7.yield(r1, r8) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
        
            r8.L$0 = r7;
            r8.L$1 = r6;
            r8.L$2 = r4;
            r8.L$3 = r3;
            r8.L$4 = r1;
            r8.label = 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00c6, code lost:
        
            if (r7.yield(r1, r8) != r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00c8, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00c9, code lost:
        
            r5 = r6;
            r6 = r7;
         */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00ac  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00d1  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x007e -> B:18:0x0081). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x008f -> B:22:0x00a6). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00c9 -> B:30:0x00cb). Please report as a decompilation issue!!! */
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
                goto Lcb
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
                goto L81
            L43:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.L$0
                kotlin.sequences.SequenceScope r9 = (kotlin.sequences.SequenceScope) r9
                java.util.HashSet r1 = new java.util.HashSet
                r1.<init>()
                T r4 = r8.$this_closureSequence
                r1.add(r4)
                java.lang.Iterable<T> r4 = r8.$initialEdges
                java.util.List<T> r5 = r8.$resolveDequeue
                java.util.Iterator r4 = r4.iterator()
                r7 = r9
                r6 = r1
            L5e:
                boolean r9 = r4.hasNext()
                if (r9 == 0) goto L85
                java.lang.Object r1 = r4.next()
                boolean r9 = r6.add(r1)
                if (r9 == 0) goto L5e
                r8.L$0 = r7
                r8.L$1 = r6
                r8.L$2 = r5
                r8.L$3 = r4
                r8.L$4 = r1
                r8.label = r3
                java.lang.Object r9 = r7.yield(r1, r8)
                if (r9 != r0) goto L81
                goto Lc8
            L81:
                r5.add(r1)
                goto L5e
            L85:
                java.util.List<T> r9 = r8.$resolveDequeue
                java.util.Collection r9 = (java.util.Collection) r9
                boolean r9 = r9.isEmpty()
                if (r9 != 0) goto Ld1
                kotlin.jvm.functions.Function1<T, java.lang.Iterable<T>> r9 = r8.$edges
                java.util.List<T> r1 = r8.$resolveDequeue
                r3 = 0
                java.lang.Object r1 = r1.remove(r3)
                java.lang.Object r9 = r9.invoke(r1)
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.List<T> r1 = r8.$resolveDequeue
                java.util.Iterator r9 = r9.iterator()
                r3 = r9
                r4 = r1
            La6:
                boolean r9 = r3.hasNext()
                if (r9 == 0) goto L85
                java.lang.Object r1 = r3.next()
                boolean r9 = r6.add(r1)
                if (r9 == 0) goto La6
                r8.L$0 = r7
                r8.L$1 = r6
                r8.L$2 = r4
                r8.L$3 = r3
                r8.L$4 = r1
                r8.label = r2
                java.lang.Object r9 = r7.yield(r1, r8)
                if (r9 != r0) goto Lc9
            Lc8:
                return r0
            Lc9:
                r5 = r6
                r6 = r7
            Lcb:
                r4.add(r1)
                r7 = r6
                r6 = r5
                goto La6
            Ld1:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jetbrains.kotlin.tooling.core.ClosureKt.C199461.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            SequenceScope sequenceScope = (SequenceScope) this.L$0;
            HashSet hashSet = new HashSet();
            hashSet.add(this.$this_closureSequence);
            Iterable<T> iterable = this.$initialEdges;
            List<T> list = this.$resolveDequeue;
            for (T t11 : iterable) {
                if (hashSet.add(t11)) {
                    InlineMarker.mark(3);
                    InlineMarker.mark(0);
                    sequenceScope.yield(t11, null);
                    InlineMarker.mark(1);
                    list.add(t11);
                }
                Unit unit = Unit.INSTANCE;
            }
            while (!this.$resolveDequeue.isEmpty()) {
                Iterable iterable2 = (Iterable) this.$edges.invoke(this.$resolveDequeue.remove(0));
                List<T> list2 = this.$resolveDequeue;
                for (T t12 : iterable2) {
                    if (hashSet.add(t12)) {
                        InlineMarker.mark(3);
                        InlineMarker.mark(0);
                        sequenceScope.yield(t12, null);
                        InlineMarker.mark(1);
                        list2.add(t12);
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super T> sequenceScope, Continuation<? super Unit> continuation) {
            return ((C199461) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(m57990d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, m57991d2 = {"<anonymous>", "", "T", "Lkotlin/sequences/SequenceScope;"}, m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 176)
    @DebugMetadata(m58028c = "org.jetbrains.kotlin.tooling.core.ClosureKt$closureSequence$2", m58029f = "closure.kt", m58030i = {0, 0}, m58031l = {165}, m58032m = "invokeSuspend", m58033n = {"$this$sequence", "edge"}, m58034s = {"L$0", "L$4"})
    @SourceDebugExtension({"SMAP\nclosure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 closure.kt\norg/jetbrains/kotlin/tooling/core/ClosureKt$closureSequence$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,407:1\n1869#2,2:408\n*S KotlinDebug\n*F\n+ 1 closure.kt\norg/jetbrains/kotlin/tooling/core/ClosureKt$closureSequence$2\n*L\n163#1:408,2\n*E\n"})
    /* renamed from: org.jetbrains.kotlin.tooling.core.ClosureKt$closureSequence$2 */
    public static final class C199472<T> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<T, Iterable<T>> $edges;
        final /* synthetic */ List<T> $resolveQueue;
        final /* synthetic */ HashSet<T> $results;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C199472(List<T> list, Function1<? super T, ? extends Iterable<? extends T>> function1, HashSet<T> hashSet, Continuation<? super C199472> continuation) {
            super(2, continuation);
            this.$resolveQueue = list;
            this.$edges = function1;
            this.$results = hashSet;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.needClassReification();
            C199472 c199472 = new C199472(this.$resolveQueue, this.$edges, this.$results, continuation);
            c199472.L$0 = obj;
            return c199472;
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
                java.util.List<T> r1 = r7.$resolveQueue
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                if (r1 != 0) goto L7c
                kotlin.jvm.functions.Function1<T, java.lang.Iterable<T>> r1 = r7.$edges
                java.util.List<T> r3 = r7.$resolveQueue
                r4 = 0
                java.lang.Object r3 = r3.remove(r4)
                java.lang.Object r1 = r1.invoke(r3)
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.HashSet<T> r3 = r7.$results
                java.util.List<T> r4 = r7.$resolveQueue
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
            throw new UnsupportedOperationException("Method not decompiled: org.jetbrains.kotlin.tooling.core.ClosureKt.C199472.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            SequenceScope sequenceScope = (SequenceScope) this.L$0;
            while (!this.$resolveQueue.isEmpty()) {
                Iterable iterable = (Iterable) this.$edges.invoke(this.$resolveQueue.remove(0));
                HashSet<T> hashSet = this.$results;
                List<T> list = this.$resolveQueue;
                for (T t11 : iterable) {
                    if (hashSet.add(t11)) {
                        InlineMarker.mark(3);
                        InlineMarker.mark(0);
                        sequenceScope.yield(t11, null);
                        InlineMarker.mark(1);
                        list.add(t11);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super T> sequenceScope, Continuation<? super Unit> continuation) {
            return ((C199472) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u008a@"}, m57991d2 = {"<anonymous>", "", "T", "", "Lkotlin/sequences/SequenceScope;"}, m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 176)
    @DebugMetadata(m58028c = "org.jetbrains.kotlin.tooling.core.ClosureKt$linearClosureSequence$1", m58029f = "closure.kt", m58030i = {0, 0}, m58031l = {268}, m58032m = "invokeSuspend", m58033n = {"$this$sequence", "enqueued"}, m58034s = {"L$0", "L$1"})
    /* renamed from: org.jetbrains.kotlin.tooling.core.ClosureKt$linearClosureSequence$1 */
    public static final class C199481<T> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ T $initial;
        final /* synthetic */ Function1<T, T> $next;
        final /* synthetic */ HashSet<T> $results;
        final /* synthetic */ T $this_linearClosureSequence;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C199481(T t11, T t12, HashSet<T> hashSet, Function1<? super T, ? extends T> function1, Continuation<? super C199481> continuation) {
            super(2, continuation);
            this.$initial = t11;
            this.$this_linearClosureSequence = t12;
            this.$results = hashSet;
            this.$next = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.needClassReification();
            C199481 c199481 = new C199481(this.$initial, this.$this_linearClosureSequence, this.$results, this.$next, continuation);
            c199481.L$0 = obj;
            return c199481;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0043 -> B:17:0x0046). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r1 = r4.L$1
                java.lang.Object r3 = r4.L$0
                kotlin.sequences.SequenceScope r3 = (kotlin.sequences.SequenceScope) r3
                kotlin.ResultKt.throwOnFailure(r5)
                goto L46
            L15:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1d:
                kotlin.ResultKt.throwOnFailure(r5)
                java.lang.Object r5 = r4.L$0
                kotlin.sequences.SequenceScope r5 = (kotlin.sequences.SequenceScope) r5
                T r1 = r4.$initial
                r3 = r5
            L27:
                if (r1 == 0) goto L4d
                T r5 = r4.$this_linearClosureSequence
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
                if (r5 != 0) goto L4d
                java.util.HashSet<T> r5 = r4.$results
                boolean r5 = r5.add(r1)
                if (r5 == 0) goto L4d
                r4.L$0 = r3
                r4.L$1 = r1
                r4.label = r2
                java.lang.Object r5 = r3.yield(r1, r4)
                if (r5 != r0) goto L46
                return r0
            L46:
                kotlin.jvm.functions.Function1<T, T> r5 = r4.$next
                java.lang.Object r1 = r5.invoke(r1)
                goto L27
            L4d:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jetbrains.kotlin.tooling.core.ClosureKt.C199481.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            SequenceScope sequenceScope = (SequenceScope) this.L$0;
            T tInvoke = this.$initial;
            while (tInvoke != null && !Intrinsics.areEqual(tInvoke, this.$this_linearClosureSequence) && this.$results.add(tInvoke)) {
                InlineMarker.mark(0);
                sequenceScope.yield(tInvoke, this);
                InlineMarker.mark(1);
                tInvoke = this.$next.invoke(tInvoke);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super T> sequenceScope, Continuation<? super Unit> continuation) {
            return ((C199481) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(m57990d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, m57991d2 = {"<anonymous>", "", "T", "Lkotlin/sequences/SequenceScope;"}, m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 176)
    @DebugMetadata(m58028c = "org.jetbrains.kotlin.tooling.core.ClosureKt$withClosureSequence$1", m58029f = "closure.kt", m58030i = {0, 0, 1, 1, 1, 2, 2, 2}, m58031l = {105, 110, SecExceptionCode.SEC_ERROR_INIT_INVALID_PARAM}, m58032m = "invokeSuspend", m58033n = {"$this$sequence", "results", "$this$sequence", "results", "initialEdge", "$this$sequence", "results", "edge"}, m58034s = {"L$0", "L$1", "L$0", "L$1", "L$4", "L$0", "L$1", "L$4"})
    @SourceDebugExtension({"SMAP\nclosure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 closure.kt\norg/jetbrains/kotlin/tooling/core/ClosureKt$withClosureSequence$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,407:1\n1869#2,2:408\n1869#2,2:410\n*S KotlinDebug\n*F\n+ 1 closure.kt\norg/jetbrains/kotlin/tooling/core/ClosureKt$withClosureSequence$1\n*L\n108#1:408,2\n116#1:410,2\n*E\n"})
    /* renamed from: org.jetbrains.kotlin.tooling.core.ClosureKt$withClosureSequence$1 */
    public static final class C199491<T> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<T, Iterable<T>> $edges;
        final /* synthetic */ Iterable<T> $initialEdges;
        final /* synthetic */ List<T> $resolveDequeue;
        final /* synthetic */ T $this_withClosureSequence;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C199491(T t11, Iterable<? extends T> iterable, List<T> list, Function1<? super T, ? extends Iterable<? extends T>> function1, Continuation<? super C199491> continuation) {
            super(2, continuation);
            this.$this_withClosureSequence = t11;
            this.$initialEdges = iterable;
            this.$resolveDequeue = list;
            this.$edges = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.needClassReification();
            C199491 c199491 = new C199491(this.$this_withClosureSequence, this.$initialEdges, this.$resolveDequeue, this.$edges, continuation);
            c199491.L$0 = obj;
            return c199491;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x009f, code lost:
        
            if (r7.yield(r1, r8) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00d7, code lost:
        
            r8.L$0 = r7;
            r8.L$1 = r6;
            r8.L$2 = r4;
            r8.L$3 = r3;
            r8.L$4 = r1;
            r8.label = 3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00e7, code lost:
        
            if (r7.yield(r1, r8) != r0) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00ea, code lost:
        
            r5 = r6;
            r6 = r7;
         */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0085  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00b0  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00f2  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x009f -> B:24:0x00a2). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00b0 -> B:28:0x00c7). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00ea -> B:36:0x00ec). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instructions count: 245
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jetbrains.kotlin.tooling.core.ClosureKt.C199491.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            SequenceScope sequenceScope = (SequenceScope) this.L$0;
            HashSet hashSet = new HashSet();
            T t11 = this.$this_withClosureSequence;
            InlineMarker.mark(0);
            sequenceScope.yield(t11, this);
            InlineMarker.mark(1);
            hashSet.add(this.$this_withClosureSequence);
            Iterable<T> iterable = this.$initialEdges;
            List<T> list = this.$resolveDequeue;
            for (T t12 : iterable) {
                if (hashSet.add(t12)) {
                    InlineMarker.mark(3);
                    InlineMarker.mark(0);
                    sequenceScope.yield(t12, null);
                    InlineMarker.mark(1);
                    list.add(t12);
                }
                Unit unit = Unit.INSTANCE;
            }
            while (!this.$resolveDequeue.isEmpty()) {
                Iterable iterable2 = (Iterable) this.$edges.invoke(this.$resolveDequeue.remove(0));
                List<T> list2 = this.$resolveDequeue;
                for (T t13 : iterable2) {
                    if (hashSet.add(t13)) {
                        InlineMarker.mark(3);
                        InlineMarker.mark(0);
                        sequenceScope.yield(t13, null);
                        InlineMarker.mark(1);
                        list2.add(t13);
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super T> sequenceScope, Continuation<? super Unit> continuation) {
            return ((C199491) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(m57990d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, m57991d2 = {"<anonymous>", "", "T", "Lkotlin/sequences/SequenceScope;"}, m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 176)
    @DebugMetadata(m58028c = "org.jetbrains.kotlin.tooling.core.ClosureKt$withClosureSequence$2", m58029f = "closure.kt", m58030i = {0, 0, 1, 1}, m58031l = {222, 231}, m58032m = "invokeSuspend", m58033n = {"$this$sequence", "element", "$this$sequence", "resolvedEdge"}, m58034s = {"L$0", "L$4", "L$0", "L$4"})
    @SourceDebugExtension({"SMAP\nclosure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 closure.kt\norg/jetbrains/kotlin/tooling/core/ClosureKt$withClosureSequence$2\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,407:1\n1321#2,2:408\n1869#3,2:410\n*S KotlinDebug\n*F\n+ 1 closure.kt\norg/jetbrains/kotlin/tooling/core/ClosureKt$withClosureSequence$2\n*L\n220#1:408,2\n229#1:410,2\n*E\n"})
    /* renamed from: org.jetbrains.kotlin.tooling.core.ClosureKt$withClosureSequence$2 */
    public static final class C199502<T> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<T, Iterable<T>> $edges;
        final /* synthetic */ List<T> $resolveQueue;
        final /* synthetic */ HashSet<T> $results;
        final /* synthetic */ Sequence<T> $this_withClosureSequence;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C199502(Sequence<? extends T> sequence, List<T> list, Function1<? super T, ? extends Iterable<? extends T>> function1, HashSet<T> hashSet, Continuation<? super C199502> continuation) {
            super(2, continuation);
            this.$this_withClosureSequence = sequence;
            this.$resolveQueue = list;
            this.$edges = function1;
            this.$results = hashSet;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.needClassReification();
            C199502 c199502 = new C199502(this.$this_withClosureSequence, this.$resolveQueue, this.$edges, this.$results, continuation);
            c199502.L$0 = obj;
            return c199502;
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
                kotlin.sequences.Sequence<T> r1 = r8.$this_withClosureSequence
                java.util.HashSet<T> r4 = r8.$results
                java.util.List<T> r5 = r8.$resolveQueue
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
                java.util.List<T> r9 = r8.$resolveQueue
                java.util.Collection r9 = (java.util.Collection) r9
                boolean r9 = r9.isEmpty()
                if (r9 != 0) goto Lcb
                java.util.List<T> r9 = r8.$resolveQueue
                r1 = 0
                java.lang.Object r9 = r9.remove(r1)
                kotlin.jvm.functions.Function1<T, java.lang.Iterable<T>> r1 = r8.$edges
                java.lang.Object r9 = r1.invoke(r9)
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.HashSet<T> r1 = r8.$results
                java.util.List<T> r3 = r8.$resolveQueue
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
            throw new UnsupportedOperationException("Method not decompiled: org.jetbrains.kotlin.tooling.core.ClosureKt.C199502.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            SequenceScope sequenceScope = (SequenceScope) this.L$0;
            Sequence<T> sequence = this.$this_withClosureSequence;
            HashSet<T> hashSet = this.$results;
            List<T> list = this.$resolveQueue;
            for (T t11 : sequence) {
                if (hashSet.add(t11)) {
                    InlineMarker.mark(3);
                    InlineMarker.mark(0);
                    sequenceScope.yield(t11, null);
                    InlineMarker.mark(1);
                    list.add(t11);
                }
                Unit unit = Unit.INSTANCE;
            }
            while (!this.$resolveQueue.isEmpty()) {
                Iterable<T> iterableInvoke = this.$edges.invoke(this.$resolveQueue.remove(0));
                HashSet<T> hashSet2 = this.$results;
                List<T> list2 = this.$resolveQueue;
                for (T t12 : iterableInvoke) {
                    if (hashSet2.add(t12)) {
                        InlineMarker.mark(3);
                        InlineMarker.mark(0);
                        sequenceScope.yield(t12, null);
                        InlineMarker.mark(1);
                        list2.add(t12);
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super T> sequenceScope, Continuation<? super Unit> continuation) {
            return ((C199502) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u008a@"}, m57991d2 = {"<anonymous>", "", "T", "", "Lkotlin/sequences/SequenceScope;"}, m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 176)
    @DebugMetadata(m58028c = "org.jetbrains.kotlin.tooling.core.ClosureKt$withLinearClosureSequence$1", m58029f = "closure.kt", m58030i = {0, 1, 1}, m58031l = {303, SecExceptionCode.SEC_ERROR_STA_NO_MEMORY}, m58032m = "invokeSuspend", m58033n = {"$this$sequence", "$this$sequence", "enqueued"}, m58034s = {"L$0", "L$0", "L$1"})
    /* renamed from: org.jetbrains.kotlin.tooling.core.ClosureKt$withLinearClosureSequence$1 */
    public static final class C199511<T> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ T $initial;
        final /* synthetic */ Function1<T, T> $next;
        final /* synthetic */ HashSet<T> $results;
        final /* synthetic */ T $this_withLinearClosureSequence;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C199511(HashSet<T> hashSet, T t11, T t12, Function1<? super T, ? extends T> function1, Continuation<? super C199511> continuation) {
            super(2, continuation);
            this.$results = hashSet;
            this.$this_withLinearClosureSequence = t11;
            this.$initial = t12;
            this.$next = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.needClassReification();
            C199511 c199511 = new C199511(this.$results, this.$this_withLinearClosureSequence, this.$initial, this.$next, continuation);
            c199511.L$0 = obj;
            return c199511;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0041, code lost:
        
            if (r1.yield(r6, r5) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
        
            if (r6 == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
        
            return r0;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005c -> B:20:0x005f). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                java.lang.Object r1 = r5.L$1
                java.lang.Object r3 = r5.L$0
                kotlin.sequences.SequenceScope r3 = (kotlin.sequences.SequenceScope) r3
                kotlin.ResultKt.throwOnFailure(r6)
                goto L5f
            L18:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L20:
                java.lang.Object r1 = r5.L$0
                kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L44
            L28:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                r1 = r6
                kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
                java.util.HashSet<T> r6 = r5.$results
                T r4 = r5.$this_withLinearClosureSequence
                r6.add(r4)
                T r6 = r5.$this_withLinearClosureSequence
                r5.L$0 = r1
                r5.label = r3
                java.lang.Object r6 = r1.yield(r6, r5)
                if (r6 != r0) goto L44
                goto L5e
            L44:
                T r6 = r5.$initial
                r3 = r1
                r1 = r6
            L48:
                if (r1 == 0) goto L66
                java.util.HashSet<T> r6 = r5.$results
                boolean r6 = r6.add(r1)
                if (r6 == 0) goto L66
                r5.L$0 = r3
                r5.L$1 = r1
                r5.label = r2
                java.lang.Object r6 = r3.yield(r1, r5)
                if (r6 != r0) goto L5f
            L5e:
                return r0
            L5f:
                kotlin.jvm.functions.Function1<T, T> r6 = r5.$next
                java.lang.Object r1 = r6.invoke(r1)
                goto L48
            L66:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jetbrains.kotlin.tooling.core.ClosureKt.C199511.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            SequenceScope sequenceScope = (SequenceScope) this.L$0;
            this.$results.add(this.$this_withLinearClosureSequence);
            T t11 = this.$this_withLinearClosureSequence;
            InlineMarker.mark(0);
            sequenceScope.yield(t11, this);
            InlineMarker.mark(1);
            T tInvoke = this.$initial;
            while (tInvoke != null && this.$results.add(tInvoke)) {
                InlineMarker.mark(0);
                sequenceScope.yield(tInvoke, this);
                InlineMarker.mark(1);
                tInvoke = this.$next.invoke(tInvoke);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super T> sequenceScope, Continuation<? super Unit> continuation) {
            return ((C199511) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final /* synthetic */ <T> Set<T> closure(T t11, Function1<? super T, ? extends Iterable<? extends T>> edges) {
        List arrayDeque;
        Intrinsics.checkNotNullParameter(edges, "edges");
        Iterable<? extends T> iterableInvoke = edges.invoke(t11);
        if (iterableInvoke instanceof Collection) {
            Collection collection = (Collection) iterableInvoke;
            if (collection.isEmpty()) {
                return SetsKt.emptySet();
            }
            arrayDeque = KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(collection) : new ArrayList(collection);
        } else {
            arrayDeque = KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(16) : new ArrayList(16);
            Iterator<? extends T> it = iterableInvoke.iterator();
            while (it.hasNext()) {
                arrayDeque.add(it.next());
            }
        }
        ArraySet arraySet = (Set<T>) createResultSet(arrayDeque.size());
        while (!arrayDeque.isEmpty()) {
            FeaturesInProgress featuresInProgress = (Object) arrayDeque.remove(0);
            if (!Intrinsics.areEqual(featuresInProgress, t11) && arraySet.add(featuresInProgress)) {
                CollectionsKt.addAll(arrayDeque, edges.invoke(featuresInProgress));
            }
        }
        return arraySet;
    }

    public static final /* synthetic */ <T> Sequence<T> closureSequence(T t11, Function1<? super T, ? extends Iterable<? extends T>> edges) {
        Intrinsics.checkNotNullParameter(edges, "edges");
        Iterable<? extends T> iterableInvoke = edges.invoke(t11);
        if ((iterableInvoke instanceof Collection) && ((Collection) iterableInvoke).isEmpty()) {
            return SequencesKt.emptySequence();
        }
        List arrayDeque = KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(16) : new ArrayList(16);
        Intrinsics.needClassReification();
        return SequencesKt.sequence(new C199461(t11, iterableInvoke, arrayDeque, edges, null));
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Scheduled for removal in 2.0")
    @PublishedApi
    @NotNull
    public static final <T> Set<T> closureTo(@NotNull Set<T> destination, @NotNull Set<? extends T> exclude, @NotNull List<T> dequeue, T t11, @NotNull Function2<? super List<T>, ? super T, Unit> enqueueNextElements) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(exclude, "exclude");
        Intrinsics.checkNotNullParameter(dequeue, "dequeue");
        Intrinsics.checkNotNullParameter(enqueueNextElements, "enqueueNextElements");
        enqueueNextElements.invoke(dequeue, t11);
        while (!dequeue.isEmpty()) {
            T tRemove = dequeue.remove(0);
            if (!Intrinsics.areEqual(tRemove, t11) && !exclude.contains(tRemove) && destination.add(tRemove)) {
                enqueueNextElements.invoke(dequeue, tRemove);
            }
        }
        return destination;
    }

    @PublishedApi
    public static final /* synthetic */ <T> List<T> createDequeue(int i11) {
        return KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(i11) : new ArrayList(i11);
    }

    public static /* synthetic */ List createDequeue$default(int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 16;
        }
        return KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(i11) : new ArrayList(i11);
    }

    @PublishedApi
    public static final /* synthetic */ <T> List<T> createDequeueFromIterable(Iterable<? extends T> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        List<T> arrayDeque = KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque<>(16) : new ArrayList<>(16);
        Iterator<? extends T> it = elements.iterator();
        while (it.hasNext()) {
            arrayDeque.add(it.next());
        }
        return arrayDeque;
    }

    @PublishedApi
    @NotNull
    public static final <T> Set<T> createResultSet(int i11) {
        return new LinkedHashSet(i11);
    }

    public static /* synthetic */ Set createResultSet$default(int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 16;
        }
        return createResultSet(i11);
    }

    public static final /* synthetic */ <T> Set<T> linearClosure(T t11, Function1<? super T, ? extends T> next) {
        Intrinsics.checkNotNullParameter(t11, "<this>");
        Intrinsics.checkNotNullParameter(next, "next");
        T tInvoke = next.invoke(t11);
        if (tInvoke == null) {
            return SetsKt.emptySet();
        }
        Set<T> setCreateResultSet$default = createResultSet$default(0, 1, null);
        while (tInvoke != null && !Intrinsics.areEqual(tInvoke, t11) && setCreateResultSet$default.add(tInvoke)) {
            tInvoke = next.invoke(tInvoke);
        }
        return setCreateResultSet$default;
    }

    public static final /* synthetic */ <T> Sequence<T> linearClosureSequence(T t11, Function1<? super T, ? extends T> next) {
        Intrinsics.checkNotNullParameter(t11, "<this>");
        Intrinsics.checkNotNullParameter(next, "next");
        T tInvoke = next.invoke(t11);
        if (tInvoke == null) {
            return SequencesKt.emptySequence();
        }
        HashSet hashSet = new HashSet();
        Intrinsics.needClassReification();
        return SequencesKt.sequence(new C199481(tInvoke, t11, hashSet, next, null));
    }

    public static final /* synthetic */ <T> Set<T> withClosure(T t11, Function1<? super T, ? extends Iterable<? extends T>> edges) {
        List arrayDeque;
        Intrinsics.checkNotNullParameter(edges, "edges");
        Iterable<? extends T> iterableInvoke = edges.invoke(t11);
        if (iterableInvoke instanceof Collection) {
            Collection collection = (Collection) iterableInvoke;
            if (collection.isEmpty()) {
                return SetsKt.setOf(t11);
            }
            arrayDeque = KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(collection) : new ArrayList(collection);
        } else {
            arrayDeque = KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(16) : new ArrayList(16);
            Iterator<? extends T> it = iterableInvoke.iterator();
            while (it.hasNext()) {
                arrayDeque.add(it.next());
            }
        }
        ArraySet arraySet = (Set<T>) createResultSet(arrayDeque.size());
        arraySet.add(t11);
        while (!arrayDeque.isEmpty()) {
            FeaturesInProgress featuresInProgress = (Object) arrayDeque.remove(0);
            if (arraySet.add(featuresInProgress)) {
                CollectionsKt.addAll(arrayDeque, edges.invoke(featuresInProgress));
            }
        }
        return arraySet;
    }

    public static final /* synthetic */ <T> List<Set<T>> withClosureGroupingByDistance(Iterable<? extends T> iterable, Function1<? super T, ? extends Iterable<? extends T>> edges) {
        List arrayDeque;
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(edges, "edges");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            arrayDeque = KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(collection) : new ArrayList(collection);
        } else {
            arrayDeque = KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(16) : new ArrayList(16);
            Iterator<? extends T> it = iterable.iterator();
            while (it.hasNext()) {
                arrayDeque.add(it.next());
            }
        }
        Set setCreateResultSet = createResultSet(arrayDeque.size());
        ArrayList arrayList = new ArrayList();
        while (!arrayDeque.isEmpty()) {
            Set setCreateResultSet2 = createResultSet(arrayDeque.size());
            int size = arrayDeque.size();
            while (size != 0) {
                size--;
                FeaturesInProgress featuresInProgress = (Object) arrayDeque.remove(0);
                if (setCreateResultSet.add(featuresInProgress) && setCreateResultSet2.add(featuresInProgress)) {
                    CollectionsKt.addAll(arrayDeque, edges.invoke(featuresInProgress));
                }
            }
            if (!setCreateResultSet2.isEmpty()) {
                arrayList.add(setCreateResultSet2);
            }
        }
        return arrayList;
    }

    public static final /* synthetic */ <T> Sequence<T> withClosureSequence(T t11, Function1<? super T, ? extends Iterable<? extends T>> edges) {
        Intrinsics.checkNotNullParameter(edges, "edges");
        Iterable<? extends T> iterableInvoke = edges.invoke(t11);
        if ((iterableInvoke instanceof Collection) && ((Collection) iterableInvoke).isEmpty()) {
            Intrinsics.reifiedOperationMarker(0, "T");
            return SequencesKt.sequenceOf(t11);
        }
        List arrayDeque = KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(16) : new ArrayList(16);
        Intrinsics.needClassReification();
        return SequencesKt.sequence(new C199491(t11, iterableInvoke, arrayDeque, edges, null));
    }

    public static final /* synthetic */ <T> Set<T> withLinearClosure(T t11, Function1<? super T, ? extends T> next) {
        Intrinsics.checkNotNullParameter(t11, "<this>");
        Intrinsics.checkNotNullParameter(next, "next");
        T tInvoke = next.invoke(t11);
        if (tInvoke == null) {
            return SetsKt.setOf(t11);
        }
        Set<T> setCreateResultSet$default = createResultSet$default(0, 1, null);
        setCreateResultSet$default.add(t11);
        while (tInvoke != null && setCreateResultSet$default.add(tInvoke)) {
            tInvoke = next.invoke(tInvoke);
        }
        return setCreateResultSet$default;
    }

    public static final /* synthetic */ <T> Sequence<T> withLinearClosureSequence(T t11, Function1<? super T, ? extends T> next) {
        Intrinsics.checkNotNullParameter(t11, "<this>");
        Intrinsics.checkNotNullParameter(next, "next");
        T tInvoke = next.invoke(t11);
        if (tInvoke == null) {
            Intrinsics.reifiedOperationMarker(0, "T");
            return SequencesKt.sequenceOf(t11);
        }
        HashSet hashSet = new HashSet();
        Intrinsics.needClassReification();
        return SequencesKt.sequence(new C199511(hashSet, t11, tInvoke, next, null));
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Scheduled for removal in 2.0")
    @PublishedApi
    @NotNull
    public static final <T> Set<T> createResultSet(T t11, int i11) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(i11);
        linkedHashSet.add(t11);
        return linkedHashSet;
    }

    public static /* synthetic */ Set createResultSet$default(Object obj, int i11, int i12, Object obj2) {
        if ((i12 & 2) != 0) {
            i11 = 16;
        }
        return createResultSet(obj, i11);
    }

    @PublishedApi
    public static final /* synthetic */ <T> List<T> createDequeue(Collection<? extends T> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(elements) : new ArrayList(elements);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Scheduled for removal in 2.0")
    @PublishedApi
    @NotNull
    public static final <T> Set<T> createResultSet(@NotNull Iterable<? extends T> withValues, int i11) {
        Intrinsics.checkNotNullParameter(withValues, "withValues");
        LinkedHashSet linkedHashSet = new LinkedHashSet(i11);
        CollectionsKt.addAll(linkedHashSet, withValues);
        return linkedHashSet;
    }

    public static /* synthetic */ Set createResultSet$default(Iterable iterable, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 16;
        }
        return createResultSet(iterable, i11);
    }

    public static final /* synthetic */ <T> Sequence<T> closureSequence(Iterable<? extends T> iterable, Function1<? super T, ? extends Iterable<? extends T>> edges) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(edges, "edges");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return SequencesKt.emptySequence();
        }
        Set set = iterable instanceof Set ? (Set) iterable : CollectionsKt.toSet(iterable);
        HashSet hashSet = new HashSet(set);
        List arrayDeque = KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(set) : new ArrayList(set);
        Intrinsics.needClassReification();
        return SequencesKt.sequence(new C199472(arrayDeque, edges, hashSet, null));
    }

    public static final /* synthetic */ <T> Sequence<T> withClosureSequence(Iterable<? extends T> iterable, Function1<? super T, ? extends Iterable<? extends T>> edges) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(edges, "edges");
        Sequence sequenceAsSequence = CollectionsKt.asSequence(iterable);
        HashSet hashSet = new HashSet();
        List arrayDeque = KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(16) : new ArrayList(16);
        Intrinsics.needClassReification();
        return SequencesKt.sequence(new ClosureKt$withClosureSequence$$inlined$withClosureSequence$1(sequenceAsSequence, arrayDeque, edges, hashSet, null));
    }

    public static final /* synthetic */ <T> Sequence<T> withClosureSequence(Sequence<? extends T> sequence, Function1<? super T, ? extends Iterable<? extends T>> edges) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Intrinsics.checkNotNullParameter(edges, "edges");
        HashSet hashSet = new HashSet();
        List arrayDeque = KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(16) : new ArrayList(16);
        Intrinsics.needClassReification();
        return SequencesKt.sequence(new C199502(sequence, arrayDeque, edges, hashSet, null));
    }

    public static final /* synthetic */ <T> Sequence<T> closureSequence(Sequence<? extends T> sequence, Function1<? super T, ? extends Iterable<? extends T>> edges) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Intrinsics.checkNotNullParameter(edges, "edges");
        Set set = SequencesKt.toSet(sequence);
        if (AbstractC14982b.m52392a(set) && set.isEmpty()) {
            return SequencesKt.emptySequence();
        }
        if (!AbstractC14982b.m52392a(set)) {
            set = CollectionsKt.toSet(set);
        }
        HashSet hashSet = new HashSet(set);
        List arrayDeque = KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(set) : new ArrayList(set);
        Intrinsics.needClassReification();
        return SequencesKt.sequence(new ClosureKt$closureSequence$$inlined$closureSequence$1(arrayDeque, edges, hashSet, null));
    }

    public static final /* synthetic */ <T> Set<T> closure(Iterable<? extends T> iterable, Function1<? super T, ? extends Iterable<? extends T>> edges) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(edges, "edges");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return SetsKt.emptySet();
        }
        Set set = CollectionsKt.toSet(iterable);
        List arrayDeque = KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(16) : new ArrayList(16);
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayDeque, edges.invoke(it.next()));
        }
        if (arrayDeque.isEmpty()) {
            return SetsKt.emptySet();
        }
        ArraySet arraySet = (Set<T>) createResultSet$default(0, 1, null);
        while (!arrayDeque.isEmpty()) {
            Object objRemove = arrayDeque.remove(0);
            if (!set.contains(objRemove) && arraySet.add(objRemove)) {
                CollectionsKt.addAll(arrayDeque, edges.invoke(objRemove));
            }
        }
        return arraySet;
    }

    public static final /* synthetic */ <T> Set<T> withClosure(Iterable<? extends T> iterable, Function1<? super T, ? extends Iterable<? extends T>> edges) {
        List arrayDeque;
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(edges, "edges");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.isEmpty()) {
                return SetsKt.emptySet();
            }
            arrayDeque = KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(collection) : new ArrayList(collection);
        } else {
            arrayDeque = KotlinVersion.CURRENT.isAtLeast(1, 4) ? new ArrayDeque(16) : new ArrayList(16);
            Iterator<? extends T> it = iterable.iterator();
            while (it.hasNext()) {
                arrayDeque.add(it.next());
            }
        }
        ArraySet arraySet = (Set<T>) createResultSet$default(0, 1, null);
        while (!arrayDeque.isEmpty()) {
            FeaturesInProgress featuresInProgress = (Object) arrayDeque.remove(0);
            if (arraySet.add(featuresInProgress)) {
                CollectionsKt.addAll(arrayDeque, edges.invoke(featuresInProgress));
            }
        }
        return arraySet;
    }
}
