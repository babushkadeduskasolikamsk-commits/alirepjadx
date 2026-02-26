package androidx.datastore.core;

/* loaded from: classes.dex */
public abstract class FileReadScope implements InterfaceC1778t {
    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
    
        throw null;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object m7953f(androidx.datastore.core.FileReadScope r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r0 = r5 instanceof androidx.datastore.core.FileReadScope$readData$1
            if (r0 == 0) goto L13
            r0 = r5
            androidx.datastore.core.FileReadScope$readData$1 r0 = (androidx.datastore.core.FileReadScope$readData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.core.FileReadScope$readData$1 r0 = new androidx.datastore.core.FileReadScope$readData$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r4 = r0.result
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r0.label
            r1 = 0
            if (r5 == 0) goto L5a
            r2 = 1
            if (r5 == r2) goto L42
            r2 = 2
            if (r5 != r2) goto L3a
            java.lang.Object r5 = r0.L$0
            java.io.Closeable r5 = (java.io.Closeable) r5
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Throwable -> L33
            kotlin.p369io.CloseableKt.closeFinally(r5, r1)
            return r4
        L33:
            r4 = move-exception
            throw r4     // Catch: java.lang.Throwable -> L35
        L35:
            r0 = move-exception
            kotlin.p369io.CloseableKt.closeFinally(r5, r4)
            throw r0
        L3a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L42:
            java.lang.Object r5 = r0.L$1
            java.io.Closeable r5 = (java.io.Closeable) r5
            java.lang.Object r0 = r0.L$0
            android.support.v4.media.AbstractC0272a.m854a(r0)
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Throwable -> L52
            kotlin.p369io.CloseableKt.closeFinally(r5, r1)     // Catch: java.io.FileNotFoundException -> L59
            return r4
        L52:
            r4 = move-exception
            throw r4     // Catch: java.lang.Throwable -> L54
        L54:
            r0 = move-exception
            kotlin.p369io.CloseableKt.closeFinally(r5, r4)     // Catch: java.io.FileNotFoundException -> L59
            throw r0     // Catch: java.io.FileNotFoundException -> L59
        L59:
            throw r1
        L5a:
            kotlin.ResultKt.throwOnFailure(r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.FileReadScope.m7953f(androidx.datastore.core.FileReadScope, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
