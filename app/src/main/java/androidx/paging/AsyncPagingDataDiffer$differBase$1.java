package androidx.paging;

import kotlinx.coroutines.AbstractC18385i0;

/* loaded from: classes3.dex */
public final class AsyncPagingDataDiffer$differBase$1 extends PagingDataDiffer {

    /* renamed from: l */
    public final /* synthetic */ AsyncPagingDataDiffer f8288l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncPagingDataDiffer$differBase$1(AsyncPagingDataDiffer asyncPagingDataDiffer, InterfaceC2352e interfaceC2352e, AbstractC18385i0 abstractC18385i0) {
        super(interfaceC2352e, abstractC18385i0);
        this.f8288l = asyncPagingDataDiffer;
    }

    @Override // androidx.paging.PagingDataDiffer
    /* renamed from: v */
    public boolean mo10951v() {
        return this.f8288l.m10941h();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.paging.PagingDataDiffer
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo10952w(androidx.paging.InterfaceC2410v r5, androidx.paging.InterfaceC2410v r6, androidx.paging.C2349d r7, int r8, kotlin.jvm.functions.Function0 r9, kotlin.coroutines.Continuation r10) {
        /*
            r4 = this;
            boolean r7 = r10 instanceof androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$1
            if (r7 == 0) goto L13
            r7 = r10
            androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$1 r7 = (androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$1) r7
            int r0 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r7.label = r0
            goto L18
        L13:
            androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$1 r7 = new androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$1
            r7.<init>(r4, r10)
        L18:
            java.lang.Object r10 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L45
            if (r1 != r2) goto L3d
            int r8 = r7.I$0
            java.lang.Object r5 = r7.L$3
            r9 = r5
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            java.lang.Object r5 = r7.L$2
            r6 = r5
            androidx.paging.v r6 = (androidx.paging.InterfaceC2410v) r6
            java.lang.Object r5 = r7.L$1
            androidx.paging.v r5 = (androidx.paging.InterfaceC2410v) r5
            java.lang.Object r7 = r7.L$0
            androidx.paging.AsyncPagingDataDiffer$differBase$1 r7 = (androidx.paging.AsyncPagingDataDiffer$differBase$1) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto L97
        L3d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L45:
            kotlin.ResultKt.throwOnFailure(r10)
            int r10 = r5.getSize()
            r1 = 0
            r3 = 0
            if (r10 != 0) goto L61
            r9.invoke()
            androidx.paging.AsyncPagingDataDiffer r5 = r4.f8288l
            androidx.paging.e r5 = r5.m10940g()
            int r6 = r6.getSize()
            r5.mo10948a(r1, r6)
            return r3
        L61:
            int r10 = r6.getSize()
            if (r10 != 0) goto L78
            r9.invoke()
            androidx.paging.AsyncPagingDataDiffer r6 = r4.f8288l
            androidx.paging.e r6 = r6.m10940g()
            int r5 = r5.getSize()
            r6.mo10949b(r1, r5)
            return r3
        L78:
            androidx.paging.AsyncPagingDataDiffer r10 = r4.f8288l
            kotlinx.coroutines.i0 r10 = androidx.paging.AsyncPagingDataDiffer.m10938e(r10)
            androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$diffResult$1 r1 = new androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$diffResult$1
            r1.<init>(r4, r5, r6, r3)
            r7.L$0 = r4
            r7.L$1 = r5
            r7.L$2 = r6
            r7.L$3 = r9
            r7.I$0 = r8
            r7.label = r2
            java.lang.Object r10 = kotlinx.coroutines.AbstractC18380h.m58946g(r10, r1, r7)
            if (r10 != r0) goto L96
            return r0
        L96:
            r7 = r4
        L97:
            androidx.paging.u r10 = (androidx.paging.C2408u) r10
            r9.invoke()
            androidx.paging.AsyncPagingDataDiffer r7 = r7.f8288l
            androidx.recyclerview.widget.p r7 = androidx.paging.AsyncPagingDataDiffer.m10937d(r7)
            androidx.paging.AbstractC2412w.m11341b(r5, r7, r6, r10)
            int r5 = androidx.paging.AbstractC2412w.m11342c(r5, r10, r6, r8)
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.AsyncPagingDataDiffer$differBase$1.mo10952w(androidx.paging.v, androidx.paging.v, androidx.paging.d, int, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
