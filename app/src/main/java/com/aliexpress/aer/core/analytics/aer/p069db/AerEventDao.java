package com.aliexpress.aer.core.analytics.aer.p069db;

import com.aliexpress.aer.core.analytics.aer.p069db.EventEntity;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public interface AerEventDao {

    public static final class DefaultImpls {
        /* renamed from: a */
        public static /* synthetic */ Object m19730a(AerEventDao aerEventDao, EventEntity.State state, EventEntity.State state2, List list, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateState");
            }
            if ((i11 & 1) != 0) {
                state = EventEntity.State.PROCESSING;
            }
            if ((i11 & 2) != 0) {
                state2 = EventEntity.State.NEW;
            }
            return aerEventDao.mo19727h(state, state2, list, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static java.lang.Object m19731b(com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao r7, int r8, int r9, kotlin.coroutines.Continuation r10) {
            /*
                boolean r0 = r10 instanceof com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao$updateStateToProcessingAndGetEvents$1
                if (r0 == 0) goto L13
                r0 = r10
                com.aliexpress.aer.core.analytics.aer.db.AerEventDao$updateStateToProcessingAndGetEvents$1 r0 = (com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao$updateStateToProcessingAndGetEvents$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.aliexpress.aer.core.analytics.aer.db.AerEventDao$updateStateToProcessingAndGetEvents$1 r0 = new com.aliexpress.aer.core.analytics.aer.db.AerEventDao$updateStateToProcessingAndGetEvents$1
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L40
                if (r2 == r4) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r7 = r0.L$0
                java.util.List r7 = (java.util.List) r7
                kotlin.ResultKt.throwOnFailure(r10)
                return r7
            L30:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L38:
                java.lang.Object r7 = r0.L$0
                com.aliexpress.aer.core.analytics.aer.db.AerEventDao r7 = (com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao) r7
                kotlin.ResultKt.throwOnFailure(r10)
                goto L50
            L40:
                kotlin.ResultKt.throwOnFailure(r10)
                com.aliexpress.aer.core.analytics.aer.db.EventEntity$State r10 = com.aliexpress.aer.core.analytics.aer.db.EventEntity.State.NEW
                r0.L$0 = r7
                r0.label = r4
                java.lang.Object r10 = r7.mo19725f(r10, r8, r9, r0)
                if (r10 != r1) goto L50
                goto L8a
            L50:
                java.util.List r10 = (java.util.List) r10
                com.aliexpress.aer.core.analytics.aer.db.EventEntity$State r8 = com.aliexpress.aer.core.analytics.aer.db.EventEntity.State.NEW
                com.aliexpress.aer.core.analytics.aer.db.EventEntity$State r9 = com.aliexpress.aer.core.analytics.aer.db.EventEntity.State.PROCESSING
                r2 = r10
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.ArrayList r4 = new java.util.ArrayList
                r5 = 10
                int r5 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r5)
                r4.<init>(r5)
                java.util.Iterator r2 = r2.iterator()
            L68:
                boolean r5 = r2.hasNext()
                if (r5 == 0) goto L80
                java.lang.Object r5 = r2.next()
                com.aliexpress.aer.core.analytics.aer.db.EventEntity r5 = (com.aliexpress.aer.core.analytics.aer.p069db.EventEntity) r5
                long r5 = r5.m19755b()
                java.lang.Long r5 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)
                r4.add(r5)
                goto L68
            L80:
                r0.L$0 = r10
                r0.label = r3
                java.lang.Object r7 = r7.mo19727h(r8, r9, r4, r0)
                if (r7 != r1) goto L8b
            L8a:
                return r1
            L8b:
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.aer.db.AerEventDao.DefaultImpls.m19731b(com.aliexpress.aer.core.analytics.aer.db.AerEventDao, int, int, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* renamed from: b */
    Object mo19721b(List list, Continuation continuation);

    /* renamed from: c */
    Object mo19722c(List list, Continuation continuation);

    /* renamed from: d */
    Object mo19723d(int i11, int i12, Continuation continuation);

    /* renamed from: e */
    Object mo19724e(List list, Continuation continuation);

    /* renamed from: f */
    Object mo19725f(EventEntity.State state, int i11, int i12, Continuation continuation);

    /* renamed from: g */
    Object mo19726g(Continuation continuation);

    /* renamed from: h */
    Object mo19727h(EventEntity.State state, EventEntity.State state2, List list, Continuation continuation);

    /* renamed from: i */
    Object mo19728i(EventEntity eventEntity, Continuation continuation);

    /* renamed from: j */
    Object mo19729j(EventEntity.State state, EventEntity.State state2, Continuation continuation);
}
