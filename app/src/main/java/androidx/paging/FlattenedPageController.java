package androidx.paging;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.sync.InterfaceC18492a;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes3.dex */
public final class FlattenedPageController {

    /* renamed from: a */
    public final C2361h f8322a = new C2361h();

    /* renamed from: b */
    public List f8323b = CollectionsKt.emptyList();

    /* renamed from: c */
    public final InterfaceC18492a f8324c = MutexKt.m59323b(false, 1, null);

    /* JADX WARN: Removed duplicated region for block: B:27:0x0088 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x003b, B:25:0x0082, B:27:0x0088, B:29:0x0090, B:30:0x0093, B:24:0x006c), top: B:38:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m10977a(kotlin.coroutines.Continuation r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof androidx.paging.FlattenedPageController$createTemporaryDownstream$1
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == 0) goto L13
            r0 = r13
            androidx.paging.FlattenedPageController$createTemporaryDownstream$1 r0 = (androidx.paging.FlattenedPageController$createTemporaryDownstream$1) r0
            int r2 = r0.label
            r3 = r2 & r1
            if (r3 == 0) goto L13
            int r2 = r2 - r1
            r0.label = r2
            goto L18
        L13:
            androidx.paging.FlattenedPageController$createTemporaryDownstream$1 r0 = new androidx.paging.FlattenedPageController$createTemporaryDownstream$1
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L58
            if (r3 == r5) goto L4b
            if (r3 != r4) goto L43
            int r3 = r0.I$0
            java.lang.Object r5 = r0.L$3
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r7 = r0.L$2
            androidx.paging.TemporaryDownstream r7 = (androidx.paging.TemporaryDownstream) r7
            java.lang.Object r8 = r0.L$1
            androidx.paging.TemporaryDownstream r8 = (androidx.paging.TemporaryDownstream) r8
            java.lang.Object r9 = r0.L$0
            kotlinx.coroutines.sync.a r9 = (kotlinx.coroutines.sync.InterfaceC18492a) r9
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L40
            r13 = r3
            goto L82
        L40:
            r13 = move-exception
            goto Lbc
        L43:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L4b:
            java.lang.Object r3 = r0.L$1
            kotlinx.coroutines.sync.a r3 = (kotlinx.coroutines.sync.InterfaceC18492a) r3
            java.lang.Object r5 = r0.L$0
            androidx.paging.FlattenedPageController r5 = (androidx.paging.FlattenedPageController) r5
            kotlin.ResultKt.throwOnFailure(r13)
            r9 = r3
            goto L6c
        L58:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlinx.coroutines.sync.a r13 = r12.f8324c
            r0.L$0 = r12
            r0.L$1 = r13
            r0.label = r5
            java.lang.Object r3 = r13.mo12825g(r6, r0)
            if (r3 != r2) goto L6a
            goto Lb5
        L6a:
            r5 = r12
            r9 = r13
        L6c:
            androidx.paging.TemporaryDownstream r13 = new androidx.paging.TemporaryDownstream     // Catch: java.lang.Throwable -> L40
            r13.<init>()     // Catch: java.lang.Throwable -> L40
            androidx.paging.h r3 = r5.f8322a     // Catch: java.lang.Throwable -> L40
            java.util.List r3 = r3.m11207b()     // Catch: java.lang.Throwable -> L40
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch: java.lang.Throwable -> L40
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L40
            r5 = 0
            r7 = r13
            r8 = r7
            r5 = r3
            r13 = 0
        L82:
            boolean r3 = r5.hasNext()     // Catch: java.lang.Throwable -> L40
            if (r3 == 0) goto Lb8
            java.lang.Object r3 = r5.next()     // Catch: java.lang.Throwable -> L40
            int r10 = r13 + 1
            if (r13 >= 0) goto L93
            kotlin.collections.CollectionsKt.throwIndexOverflow()     // Catch: java.lang.Throwable -> L40
        L93:
            java.lang.Integer r13 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r13)     // Catch: java.lang.Throwable -> L40
            androidx.paging.PageEvent r3 = (androidx.paging.PageEvent) r3     // Catch: java.lang.Throwable -> L40
            int r13 = r13.intValue()     // Catch: java.lang.Throwable -> L40
            kotlin.collections.IndexedValue r11 = new kotlin.collections.IndexedValue     // Catch: java.lang.Throwable -> L40
            int r13 = r13 + r1
            r11.<init>(r13, r3)     // Catch: java.lang.Throwable -> L40
            r0.L$0 = r9     // Catch: java.lang.Throwable -> L40
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L40
            r0.L$2 = r7     // Catch: java.lang.Throwable -> L40
            r0.L$3 = r5     // Catch: java.lang.Throwable -> L40
            r0.I$0 = r10     // Catch: java.lang.Throwable -> L40
            r0.label = r4     // Catch: java.lang.Throwable -> L40
            java.lang.Object r13 = r7.m11162c(r11, r0)     // Catch: java.lang.Throwable -> L40
            if (r13 != r2) goto Lb6
        Lb5:
            return r2
        Lb6:
            r13 = r10
            goto L82
        Lb8:
            r9.mo12826h(r6)
            return r8
        Lbc:
            r9.mo12826h(r6)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.FlattenedPageController.m10977a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b2, code lost:
    
        if (r11 == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0099 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003f, B:30:0x00b5, B:25:0x0093, B:27:0x0099, B:33:0x00c9, B:32:0x00c5, B:24:0x0077), top: B:38:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c9 A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003f, B:30:0x00b5, B:25:0x0093, B:27:0x0099, B:33:0x00c9, B:32:0x00c5, B:24:0x0077), top: B:38:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b2 -> B:30:0x00b5). Please report as a decompilation issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m10978b(kotlin.collections.IndexedValue r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.FlattenedPageController.m10978b(kotlin.collections.IndexedValue, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
