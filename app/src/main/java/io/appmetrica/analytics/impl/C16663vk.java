package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.cache.CachedDataProvider;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.vk */
/* loaded from: classes6.dex */
public final class C16663vk implements InterfaceC16690wm {

    /* renamed from: d */
    public static final long f48792d = TimeUnit.SECONDS.toMillis(20);

    /* renamed from: a */
    public final Context f48793a;

    /* renamed from: b */
    public final PermissionExtractor f48794b;

    /* renamed from: c */
    public final CachedDataProvider.CachedData f48795c;

    public C16663vk(Context context) {
        long j11 = f48792d;
        this.f48795c = new CachedDataProvider.CachedData(j11, j11, "sim-info");
        this.f48793a = context;
        this.f48794b = C16278ga.m54855h().m54863g();
    }

    /* renamed from: b */
    public final C16538qk m55529b() {
        return new C16538qk((Integer) SystemServiceUtils.accessSystemServiceByNameSafely(this.f48793a, "phone", "getting SimMcc", "TelephonyManager", new C16563rk()), (Integer) SystemServiceUtils.accessSystemServiceByNameSafely(this.f48793a, "phone", "getting SimMnc", "TelephonyManager", new C16588sk()), ((Boolean) SystemServiceUtils.accessSystemServiceByNameSafelyOrDefault(this.f48793a, "phone", "getting NetworkRoaming", "TelephonyManager", Boolean.FALSE, new C16638uk(this))).booleanValue(), (String) SystemServiceUtils.accessSystemServiceByNameSafely(this.f48793a, "phone", "getting SimOperatorName", "TelephonyManager", new C16613tk()));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x0011, B:12:0x001c, B:14:0x002f, B:16:0x0037, B:18:0x0043, B:19:0x004c, B:21:0x0052, B:22:0x005a, B:23:0x0061), top: B:28:0x0001 }] */
    @Override // io.appmetrica.analytics.impl.InterfaceC16690wm
    @androidx.annotation.Nullable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized java.util.List<io.appmetrica.analytics.impl.C16538qk> mo55503a() {
        /*
            r4 = this;
            monitor-enter(r4)
            io.appmetrica.analytics.coreutils.internal.cache.CachedDataProvider$CachedData r0 = r4.f48795c     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r0 = r0.getData()     // Catch: java.lang.Throwable -> L1a
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L1c
            boolean r1 = r0.isEmpty()     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L66
            io.appmetrica.analytics.coreutils.internal.cache.CachedDataProvider$CachedData r1 = r4.f48795c     // Catch: java.lang.Throwable -> L1a
            boolean r1 = r1.shouldUpdateData()     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L66
            goto L1c
        L1a:
            r0 = move-exception
            goto L68
        L1c:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1a
            r0.<init>()     // Catch: java.lang.Throwable -> L1a
            io.appmetrica.analytics.impl.ga r1 = io.appmetrica.analytics.impl.C16278ga.f47728C     // Catch: java.lang.Throwable -> L1a
            io.appmetrica.analytics.impl.sl r1 = r1.f47751u     // Catch: java.lang.Throwable -> L1a
            io.appmetrica.analytics.impl.ql r1 = r1.m55398a()     // Catch: java.lang.Throwable -> L1a
            io.appmetrica.analytics.impl.C4 r1 = r1.f48429n     // Catch: java.lang.Throwable -> L1a
            boolean r1 = r1.f45955d     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L61
            r1 = 23
            boolean r1 = io.appmetrica.analytics.coreutils.internal.AndroidUtils.isApiAchieved(r1)     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L5a
            io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor r1 = r4.f48794b     // Catch: java.lang.Throwable -> L1a
            android.content.Context r2 = r4.f48793a     // Catch: java.lang.Throwable -> L1a
            java.lang.String r3 = "android.permission.READ_PHONE_STATE"
            boolean r1 = r1.hasPermission(r2, r3)     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L4c
            android.content.Context r1 = r4.f48793a     // Catch: java.lang.Throwable -> L1a
            java.util.List r1 = io.appmetrica.analytics.impl.C16713xk.m55569a(r1)     // Catch: java.lang.Throwable -> L1a
            r0.addAll(r1)     // Catch: java.lang.Throwable -> L1a
        L4c:
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L1a
            if (r1 != 0) goto L61
            io.appmetrica.analytics.impl.qk r1 = r4.m55529b()     // Catch: java.lang.Throwable -> L1a
            r0.add(r1)     // Catch: java.lang.Throwable -> L1a
            goto L61
        L5a:
            io.appmetrica.analytics.impl.qk r1 = r4.m55529b()     // Catch: java.lang.Throwable -> L1a
            r0.add(r1)     // Catch: java.lang.Throwable -> L1a
        L61:
            io.appmetrica.analytics.coreutils.internal.cache.CachedDataProvider$CachedData r1 = r4.f48795c     // Catch: java.lang.Throwable -> L1a
            r1.setData(r0)     // Catch: java.lang.Throwable -> L1a
        L66:
            monitor-exit(r4)
            return r0
        L68:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16663vk.mo55503a():java.util.List");
    }
}
