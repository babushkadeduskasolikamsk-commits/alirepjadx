package androidx.paging;

/* renamed from: androidx.paging.p1 */
/* loaded from: classes3.dex */
public abstract class AbstractC2399p1 extends DataSource {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object m11311a(androidx.paging.AbstractC2399p1 r3, androidx.paging.DataSource.C2284e r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r4 = r5 instanceof androidx.paging.WrapperDataSource$load$1
            if (r4 == 0) goto L13
            r4 = r5
            androidx.paging.WrapperDataSource$load$1 r4 = (androidx.paging.WrapperDataSource$load$1) r4
            int r0 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r4.label = r0
            goto L18
        L13:
            androidx.paging.WrapperDataSource$load$1 r4 = new androidx.paging.WrapperDataSource$load$1
            r4.<init>(r3, r5)
        L18:
            java.lang.Object r3 = r4.result
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r4.label
            r0 = 0
            if (r5 == 0) goto L3a
            r1 = 1
            if (r5 == r1) goto L2d
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L2d:
            java.lang.Object r4 = r4.L$0
            android.support.v4.media.AbstractC0272a.m854a(r4)
            kotlin.ResultKt.throwOnFailure(r3)
            androidx.paging.DataSource$a r3 = (androidx.paging.DataSource.C2280a) r3
            androidx.paging.DataSource$a$a r3 = androidx.paging.DataSource.C2280a.f8315b
            throw r0
        L3a:
            kotlin.ResultKt.throwOnFailure(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.AbstractC2399p1.m11311a(androidx.paging.p1, androidx.paging.DataSource$e, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
