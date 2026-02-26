package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.internal.IdentifiersResult;

/* renamed from: io.appmetrica.analytics.impl.Yc */
/* loaded from: classes6.dex */
public final class C16081Yc {

    /* renamed from: a */
    public final Context f47139a;

    /* renamed from: b */
    public final InterfaceC15570Da f47140b;

    /* renamed from: c */
    public final C16602t9 f47141c;

    /* renamed from: d */
    public final C16010Vd f47142d;

    /* renamed from: e */
    public final C16491on f47143e;

    /* renamed from: f */
    public volatile IdentifiersResult f47144f;

    public C16081Yc(Context context, InterfaceC15570Da interfaceC15570Da) {
        this(context, interfaceC15570Da, AbstractC16105Zc.m54530a(context), new C16010Vd(context), new C16491on());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:10:0x0019, B:12:0x0029, B:14:0x002f, B:18:0x003f, B:20:0x0058, B:21:0x0066, B:23:0x0071), top: B:35:0x0019 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.appmetrica.analytics.internal.IdentifiersResult m54496a() {
        /*
            r5 = this;
            io.appmetrica.analytics.internal.IdentifiersResult r0 = r5.f47144f
            if (r0 == 0) goto L18
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r1 = r0.status
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r2 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.OK
            if (r1 != r2) goto L18
            io.appmetrica.analytics.impl.on r1 = r5.f47143e
            java.lang.String r2 = r0.f48947id
            r1.getClass()
            boolean r1 = io.appmetrica.analytics.impl.C16491on.m55212a(r2)
            if (r1 == 0) goto L18
            return r0
        L18:
            r1 = 0
            io.appmetrica.analytics.impl.t9 r2 = r5.f47141c     // Catch: java.lang.Throwable -> L3d
            java.util.concurrent.locks.ReentrantLock r3 = r2.f48615a     // Catch: java.lang.Throwable -> L3d
            r3.lock()     // Catch: java.lang.Throwable -> L3d
            io.appmetrica.analytics.impl.S9 r2 = r2.f48616b     // Catch: java.lang.Throwable -> L3d
            r2.m54224a()     // Catch: java.lang.Throwable -> L3d
            io.appmetrica.analytics.internal.IdentifiersResult r0 = r5.f47144f     // Catch: java.lang.Throwable -> L3d
            if (r0 == 0) goto L3f
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r2 = r0.status     // Catch: java.lang.Throwable -> L3d
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r3 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.OK     // Catch: java.lang.Throwable -> L3d
            if (r2 != r3) goto L3f
            io.appmetrica.analytics.impl.on r2 = r5.f47143e     // Catch: java.lang.Throwable -> L3d
            java.lang.String r3 = r0.f48947id     // Catch: java.lang.Throwable -> L3d
            r2.getClass()     // Catch: java.lang.Throwable -> L3d
            boolean r2 = io.appmetrica.analytics.impl.C16491on.m55212a(r3)     // Catch: java.lang.Throwable -> L3d
            if (r2 == 0) goto L3f
            goto L7d
        L3d:
            goto L7d
        L3f:
            io.appmetrica.analytics.impl.Vd r2 = r5.f47142d     // Catch: java.lang.Throwable -> L3d
            android.content.Context r2 = r2.f46969a     // Catch: java.lang.Throwable -> L3d
            java.lang.String r3 = "uuid.dat"
            java.io.File r2 = io.appmetrica.analytics.coreutils.internal.p305io.FileUtils.getFileFromSdkStorage(r2, r3)     // Catch: java.lang.Throwable -> L3d
            java.lang.String r2 = io.appmetrica.analytics.impl.AbstractC15545Ca.m53707a(r2)     // Catch: java.lang.Throwable -> L3d
            io.appmetrica.analytics.impl.on r3 = r5.f47143e     // Catch: java.lang.Throwable -> L3d
            r3.getClass()     // Catch: java.lang.Throwable -> L3d
            boolean r3 = io.appmetrica.analytics.impl.C16491on.m55212a(r2)     // Catch: java.lang.Throwable -> L3d
            if (r3 != 0) goto L66
            io.appmetrica.analytics.impl.Da r2 = r5.f47140b     // Catch: java.lang.Throwable -> L3d
            android.content.Context r3 = r5.f47139a     // Catch: java.lang.Throwable -> L3d
            java.lang.String r2 = r2.mo53735a(r3)     // Catch: java.lang.Throwable -> L3d
            io.appmetrica.analytics.impl.Vd r3 = r5.f47142d     // Catch: java.lang.Throwable -> L3d
            java.lang.String r2 = r3.m54349a(r2)     // Catch: java.lang.Throwable -> L3d
        L66:
            io.appmetrica.analytics.impl.on r3 = r5.f47143e     // Catch: java.lang.Throwable -> L3d
            r3.getClass()     // Catch: java.lang.Throwable -> L3d
            boolean r3 = io.appmetrica.analytics.impl.C16491on.m55212a(r2)     // Catch: java.lang.Throwable -> L3d
            if (r3 == 0) goto L7d
            io.appmetrica.analytics.internal.IdentifiersResult r3 = new io.appmetrica.analytics.internal.IdentifiersResult     // Catch: java.lang.Throwable -> L3d
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r4 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.OK     // Catch: java.lang.Throwable -> L3d
            r3.<init>(r2, r4, r1)     // Catch: java.lang.Throwable -> L3d
            r5.f47144f = r3     // Catch: java.lang.Throwable -> L7b
            goto L7c
        L7b:
        L7c:
            r0 = r3
        L7d:
            io.appmetrica.analytics.impl.t9 r2 = r5.f47141c
            io.appmetrica.analytics.impl.S9 r3 = r2.f48616b
            r3.m54225b()
            java.util.concurrent.locks.ReentrantLock r2 = r2.f48615a
            r2.unlock()
            if (r0 == 0) goto L8c
            goto L95
        L8c:
            io.appmetrica.analytics.internal.IdentifiersResult r0 = new io.appmetrica.analytics.internal.IdentifiersResult
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r2 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.UNKNOWN
            java.lang.String r3 = "Uuid must be obtained via async API AppMetrica#requestStartupParams(Context, StartupParamsCallback, List<String>)"
            r0.<init>(r1, r2, r3)
        L95:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16081Yc.m54496a():io.appmetrica.analytics.internal.IdentifiersResult");
    }

    public C16081Yc(Context context, InterfaceC15570Da interfaceC15570Da, C16602t9 c16602t9, C16010Vd c16010Vd, C16491on c16491on) {
        this.f47139a = context;
        this.f47140b = interfaceC15570Da;
        this.f47141c = c16602t9;
        this.f47142d = c16010Vd;
        this.f47143e = c16491on;
        try {
            c16602t9.m55424a();
            c16010Vd.m54350a();
            c16602t9.m55425b();
        } catch (Throwable unused) {
            this.f47141c.m55425b();
        }
    }
}
