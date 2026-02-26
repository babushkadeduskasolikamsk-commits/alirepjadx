package io;

import android.webkit.ValueCallback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.i */
/* loaded from: classes4.dex */
public final class C16833i {

    /* renamed from: a */
    public ValueCallback f49189a;

    /* renamed from: a */
    public final void m55708a() {
        this.f49189a = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m55709b(com.aliexpress.aer.core.mediapicker.model.MediaResult r4) {
        /*
            r3 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = r4 instanceof com.aliexpress.aer.core.mediapicker.model.MediaResult.Success
            r1 = 0
            if (r0 == 0) goto L41
            com.aliexpress.aer.core.mediapicker.model.MediaResult$Success r4 = (com.aliexpress.aer.core.mediapicker.model.MediaResult.Success) r4
            java.util.List r0 = r4.getFiles()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L41
            java.util.List r4 = r4.getFiles()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r2)
            r0.<init>(r2)
            java.util.Iterator r4 = r4.iterator()
        L2d:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L42
            java.lang.Object r2 = r4.next()
            com.aliexpress.aer.core.mediapicker.model.MediaFile r2 = (com.aliexpress.aer.core.mediapicker.model.MediaFile) r2
            android.net.Uri r2 = r2.getUri()
            r0.add(r2)
            goto L2d
        L41:
            r0 = r1
        L42:
            android.webkit.ValueCallback r4 = r3.f49189a     // Catch: java.lang.Throwable -> L53
            if (r4 == 0) goto L58
            if (r0 == 0) goto L55
            r1 = 0
            android.net.Uri[] r1 = new android.net.Uri[r1]     // Catch: java.lang.Throwable -> L53
            java.lang.Object[] r0 = r0.toArray(r1)     // Catch: java.lang.Throwable -> L53
            r1 = r0
            android.net.Uri[] r1 = (android.net.Uri[]) r1     // Catch: java.lang.Throwable -> L53
            goto L55
        L53:
            r4 = move-exception
            goto L5c
        L55:
            r4.onReceiveValue(r1)     // Catch: java.lang.Throwable -> L53
        L58:
            r3.m55708a()
            return
        L5c:
            r3.m55708a()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.C16833i.m55709b(com.aliexpress.aer.core.mediapicker.model.MediaResult):void");
    }

    /* renamed from: c */
    public final void m55710c(ValueCallback filePathCallback) {
        Intrinsics.checkNotNullParameter(filePathCallback, "filePathCallback");
        this.f49189a = filePathCallback;
    }
}
