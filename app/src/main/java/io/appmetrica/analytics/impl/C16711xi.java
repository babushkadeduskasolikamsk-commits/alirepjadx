package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.xi */
/* loaded from: classes6.dex */
public final class C16711xi {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0012 A[Catch: all -> 0x001f, TRY_ENTER, TryCatch #3 {all -> 0x001f, blocks: (B:3:0x0003, B:10:0x0012, B:13:0x0023), top: B:33:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0023 A[Catch: all -> 0x001f, TRY_LEAVE, TryCatch #3 {all -> 0x001f, blocks: (B:3:0x0003, B:10:0x0012, B:13:0x0023), top: B:33:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static io.appmetrica.analytics.coreapi.internal.model.ScreenInfo m55568a(android.content.Context r5) {
        /*
            r0 = 30
            r1 = 0
            boolean r0 = io.appmetrica.analytics.coreutils.internal.AndroidUtils.isApiAchieved(r0)     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto Lf
            android.view.Display r0 = r5.getDisplay()     // Catch: java.lang.Throwable -> Le
            goto L10
        Le:
        Lf:
            r0 = r1
        L10:
            if (r0 != 0) goto L21
            java.lang.String r0 = "window"
            java.lang.Object r0 = r5.getSystemService(r0)     // Catch: java.lang.Throwable -> L1f
            android.view.WindowManager r0 = (android.view.WindowManager) r0     // Catch: java.lang.Throwable -> L1f
            android.view.Display r0 = r0.getDefaultDisplay()     // Catch: java.lang.Throwable -> L1f
            goto L21
        L1f:
            goto L33
        L21:
            if (r0 == 0) goto L33
            java.lang.String r2 = "getting display metrics"
            java.lang.String r3 = "Display"
            io.appmetrica.analytics.impl.wi r4 = new io.appmetrica.analytics.impl.wi     // Catch: java.lang.Throwable -> L1f
            r4.<init>()     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r0 = io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils.accessSystemServiceSafely(r0, r2, r3, r4)     // Catch: java.lang.Throwable -> L1f
            android.graphics.Point r0 = (android.graphics.Point) r0     // Catch: java.lang.Throwable -> L1f
            goto L34
        L33:
            r0 = r1
        L34:
            if (r0 != 0) goto L37
            return r1
        L37:
            int r1 = r0.x
            int r2 = r0.y
            int r1 = java.lang.Math.max(r1, r2)
            int r2 = r0.x
            int r0 = r0.y
            int r0 = java.lang.Math.min(r2, r0)
            android.content.res.Resources r5 = r5.getResources()     // Catch: java.lang.Throwable -> L54
            android.util.DisplayMetrics r5 = r5.getDisplayMetrics()     // Catch: java.lang.Throwable -> L54
            int r2 = r5.densityDpi     // Catch: java.lang.Throwable -> L54
            float r5 = r5.density     // Catch: java.lang.Throwable -> L55
            goto L56
        L54:
            r2 = 0
        L55:
            r5 = 0
        L56:
            io.appmetrica.analytics.coreapi.internal.model.ScreenInfo r3 = new io.appmetrica.analytics.coreapi.internal.model.ScreenInfo
            r3.<init>(r1, r0, r2, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16711xi.m55568a(android.content.Context):io.appmetrica.analytics.coreapi.internal.model.ScreenInfo");
    }
}
