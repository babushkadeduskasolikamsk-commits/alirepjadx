package com.aliexpress.aer.debug.mixerAbTests;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18457p1;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;

/* loaded from: classes4.dex */
public final class MixerAbTests {

    /* renamed from: a */
    public static final MixerAbTests f18395a = new MixerAbTests();

    /* renamed from: b */
    public static Map f18396b = new LinkedHashMap();

    /* renamed from: c */
    public static Map f18397c = new LinkedHashMap();

    /* renamed from: d */
    public static InterfaceC18512v1 f18398d = AbstractC18431j.m59116d(C18457p1.f53675a, C18527z0.m59437b(), null, new C53201(null), 2, null);

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.debug.mixerAbTests.MixerAbTests$1", m58029f = "MixerAbTests.kt", m58030i = {0}, m58031l = {21, 28}, m58032m = "invokeSuspend", m58033n = {"$this$launch"}, m58034s = {"L$0"})
    @SourceDebugExtension({"SMAP\nMixerAbTests.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MixerAbTests.kt\ncom/aliexpress/aer/debug/mixerAbTests/MixerAbTests$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,139:1\n1869#2,2:140\n*S KotlinDebug\n*F\n+ 1 MixerAbTests.kt\ncom/aliexpress/aer/debug/mixerAbTests/MixerAbTests$1\n*L\n21#1:140,2\n*E\n"})
    /* renamed from: com.aliexpress.aer.debug.mixerAbTests.MixerAbTests$1 */
    public static final class C53201 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C53201(Continuation<? super C53201> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C53201 c53201 = new C53201(continuation);
            c53201.L$0 = obj;
            return c53201;
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
        
            if (r7.m21672f(r6) == r0) goto L26;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v7 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L7a
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.InterfaceC18448n0) r1
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L22
                goto L41
            L22:
                r7 = move-exception
                goto L5f
            L24:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                r1 = r7
                kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.InterfaceC18448n0) r1
                com.aliexpress.aer.debug.mixerAbTests.data.MixerAbTestDb$a r7 = com.aliexpress.aer.debug.mixerAbTests.data.MixerAbTestDb.INSTANCE     // Catch: java.lang.Throwable -> L22
                com.aliexpress.aer.debug.mixerAbTests.data.MixerAbTestDb r7 = r7.m21695a()     // Catch: java.lang.Throwable -> L22
                si.a r7 = r7.mo21694g0()     // Catch: java.lang.Throwable -> L22
                r6.L$0 = r1     // Catch: java.lang.Throwable -> L22
                r6.label = r3     // Catch: java.lang.Throwable -> L22
                java.lang.Object r7 = r7.mo21712a(r6)     // Catch: java.lang.Throwable -> L22
                if (r7 != r0) goto L41
                goto L79
            L41:
                java.lang.Iterable r7 = (java.lang.Iterable) r7     // Catch: java.lang.Throwable -> L22
                java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L22
            L47:
                boolean r3 = r7.hasNext()     // Catch: java.lang.Throwable -> L22
                if (r3 == 0) goto L6c
                java.lang.Object r3 = r7.next()     // Catch: java.lang.Throwable -> L22
                com.aliexpress.aer.debug.mixerAbTests.MixerAbTest r3 = (com.aliexpress.aer.debug.mixerAbTests.MixerAbTest) r3     // Catch: java.lang.Throwable -> L22
                java.util.Map r4 = com.aliexpress.aer.debug.mixerAbTests.MixerAbTests.m21667d()     // Catch: java.lang.Throwable -> L22
                java.lang.String r5 = r3.getAlias()     // Catch: java.lang.Throwable -> L22
                r4.put(r5, r3)     // Catch: java.lang.Throwable -> L22
                goto L47
            L5f:
                java.lang.Class r1 = r1.getClass()
                java.lang.String r1 = r1.getSimpleName()
                java.lang.String r3 = "Crash on fetch from DB"
                android.util.Log.e(r1, r3, r7)
            L6c:
                com.aliexpress.aer.debug.mixerAbTests.MixerAbTests r7 = com.aliexpress.aer.debug.mixerAbTests.MixerAbTests.f18395a
                r1 = 0
                r6.L$0 = r1
                r6.label = r2
                java.lang.Object r7 = com.aliexpress.aer.debug.mixerAbTests.MixerAbTests.m21668e(r7, r6)
                if (r7 != r0) goto L7a
            L79:
                return r0
            L7a:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.debug.mixerAbTests.MixerAbTests.C53201.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C53201) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* renamed from: g */
    public static final Unit m21669g(MixerAbTest it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPredefined(true);
        f18397c.put(it.getAlias(), it);
        MixerAbTest mixerAbTest = (MixerAbTest) f18396b.get(it.getAlias());
        if (mixerAbTest != null) {
            mixerAbTest.setVariants(it.getVariants());
        }
        return Unit.INSTANCE;
    }

    /* renamed from: h */
    public static final boolean m21670h(MixerAbTest it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !f18396b.containsKey(it.getAlias());
    }

    /* renamed from: i */
    public static final Unit m21671i(MixerAbTest it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f18396b.put(it.getAlias(), it);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m21672f(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.debug.mixerAbTests.MixerAbTests$initPredefined$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.debug.mixerAbTests.MixerAbTests$initPredefined$1 r0 = (com.aliexpress.aer.debug.mixerAbTests.MixerAbTests$initPredefined$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.debug.mixerAbTests.MixerAbTests$initPredefined$1 r0 = new com.aliexpress.aer.debug.mixerAbTests.MixerAbTests$initPredefined$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.L$0
            java.util.List r0 = (java.util.List) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L76
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r5)
            com.aliexpress.aer.debug.mixerAbTests.g0 r5 = com.aliexpress.aer.debug.mixerAbTests.C5338g0.f18428a
            java.util.Set r5 = r5.m21725b()
            kotlin.sequences.Sequence r5 = kotlin.collections.CollectionsKt.asSequence(r5)
            com.aliexpress.aer.debug.mixerAbTests.q r2 = new com.aliexpress.aer.debug.mixerAbTests.q
            r2.<init>()
            kotlin.sequences.Sequence r5 = kotlin.sequences.SequencesKt.onEach(r5, r2)
            com.aliexpress.aer.debug.mixerAbTests.r r2 = new com.aliexpress.aer.debug.mixerAbTests.r
            r2.<init>()
            kotlin.sequences.Sequence r5 = kotlin.sequences.SequencesKt.filter(r5, r2)
            com.aliexpress.aer.debug.mixerAbTests.s r2 = new com.aliexpress.aer.debug.mixerAbTests.s
            r2.<init>()
            kotlin.sequences.Sequence r5 = kotlin.sequences.SequencesKt.onEach(r5, r2)
            java.util.List r5 = kotlin.sequences.SequencesKt.toList(r5)
            com.aliexpress.aer.debug.mixerAbTests.data.MixerAbTestDb$a r2 = com.aliexpress.aer.debug.mixerAbTests.data.MixerAbTestDb.INSTANCE
            com.aliexpress.aer.debug.mixerAbTests.data.MixerAbTestDb r2 = r2.m21695a()
            si.a r2 = r2.mo21694g0()
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r5 = r2.mo21714c(r5, r0)
            if (r5 != r1) goto L76
            return r1
        L76:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.debug.mixerAbTests.MixerAbTests.m21672f(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
