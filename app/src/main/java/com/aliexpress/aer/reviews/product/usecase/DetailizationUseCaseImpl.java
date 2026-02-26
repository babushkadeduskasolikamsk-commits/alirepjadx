package com.aliexpress.aer.reviews.product.usecase;

import com.aliexpress.aer.reviews.product.data.InterfaceC7270b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class DetailizationUseCaseImpl implements InterfaceC7358c {

    /* renamed from: a */
    public final Function1 f22901a;

    /* renamed from: b */
    public final InterfaceC7270b f22902b;

    public DetailizationUseCaseImpl(Function1 bizEventSender, InterfaceC7270b repository) {
        Intrinsics.checkNotNullParameter(bizEventSender, "bizEventSender");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.f22901a = bizEventSender;
        this.f22902b = repository;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.aliexpress.aer.reviews.product.usecase.InterfaceC7358c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo27864a(long r14, java.lang.Boolean r16, java.util.Map r17, long r18, kotlin.coroutines.Continuation r20) {
        /*
            r13 = this;
            r0 = r16
            r1 = r20
            boolean r2 = r1 instanceof com.aliexpress.aer.reviews.product.usecase.DetailizationUseCaseImpl$sendDetailization$1
            if (r2 == 0) goto L17
            r2 = r1
            com.aliexpress.aer.reviews.product.usecase.DetailizationUseCaseImpl$sendDetailization$1 r2 = (com.aliexpress.aer.reviews.product.usecase.DetailizationUseCaseImpl$sendDetailization$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.aliexpress.aer.reviews.product.usecase.DetailizationUseCaseImpl$sendDetailization$1 r2 = new com.aliexpress.aer.reviews.product.usecase.DetailizationUseCaseImpl$sendDetailization$1
            r2.<init>(r13, r1)
        L1c:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L36
            if (r4 != r5) goto L2e
            kotlin.ResultKt.throwOnFailure(r1)
            goto Le6
        L2e:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L36:
            kotlin.ResultKt.throwOnFailure(r1)
            if (r17 == 0) goto L6c
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Set r4 = r17.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L48:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L70
            java.lang.Object r6 = r4.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r7 = r6.getValue()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            if (r7 <= 0) goto L48
            java.lang.Object r7 = r6.getKey()
            java.lang.Object r6 = r6.getValue()
            r1.put(r7, r6)
            goto L48
        L6c:
            java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
        L70:
            if (r0 != 0) goto L78
            boolean r4 = r1.isEmpty()
            if (r4 != 0) goto Le6
        L78:
            com.aliexpress.aer.reviews.product.data.b r4 = r13.f22902b
            java.util.ArrayList r7 = new java.util.ArrayList
            int r6 = r1.size()
            r7.<init>(r6)
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L8b:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto Lb4
            java.lang.Object r6 = r1.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r8 = r6.getKey()
            java.lang.Number r8 = (java.lang.Number) r8
            long r8 = r8.longValue()
            java.lang.Object r6 = r6.getValue()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            com.aliexpress.aer.reviews.product.data.pojo.DetailizationData$Property r10 = new com.aliexpress.aer.reviews.product.data.pojo.DetailizationData$Property
            r10.<init>(r8, r6)
            r7.add(r10)
            goto L8b
        Lb4:
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto Lc2
            com.aliexpress.aer.reviews.product.data.pojo.DetailizationData$Recommendation r0 = com.aliexpress.aer.reviews.product.data.pojo.DetailizationData.Recommendation.AGREE
        Lc0:
            r8 = r0
            goto Ld5
        Lc2:
            r1 = 0
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto Ld0
            com.aliexpress.aer.reviews.product.data.pojo.DetailizationData$Recommendation r0 = com.aliexpress.aer.reviews.product.data.pojo.DetailizationData.Recommendation.DISAGREE
            goto Lc0
        Ld0:
            if (r0 != 0) goto Lf2
            com.aliexpress.aer.reviews.product.data.pojo.DetailizationData$Recommendation r0 = com.aliexpress.aer.reviews.product.data.pojo.DetailizationData.Recommendation.UNDEFINED
            goto Lc0
        Ld5:
            com.aliexpress.aer.reviews.product.data.pojo.DetailizationData r6 = new com.aliexpress.aer.reviews.product.data.pojo.DetailizationData
            r9 = r14
            r11 = r18
            r6.<init>(r7, r8, r9, r11)
            r2.label = r5
            java.lang.Object r14 = r4.mo27622a(r6, r2)
            if (r14 != r3) goto Le6
            return r3
        Le6:
            kotlin.jvm.functions.Function1 r14 = r13.m27865b()
            com.aliexpress.aer.reviews.product.usecase.a$e$a r15 = com.aliexpress.aer.reviews.product.usecase.InterfaceC7356a.e.a.f22954a
            r14.invoke(r15)
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        Lf2:
            kotlin.NoWhenBranchMatchedException r14 = new kotlin.NoWhenBranchMatchedException
            r14.<init>()
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.usecase.DetailizationUseCaseImpl.mo27864a(long, java.lang.Boolean, java.util.Map, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public Function1 m27865b() {
        return this.f22901a;
    }
}
