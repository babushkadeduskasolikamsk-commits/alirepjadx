package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageInfo;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.ArrayList;

/* renamed from: io.appmetrica.analytics.impl.xg */
/* loaded from: classes6.dex */
public final class C16709xg extends AbstractC16534qg {

    /* renamed from: b */
    public final SafePackageManager f48864b;

    public C16709xg(C16348j5 c16348j5) {
        this(c16348j5, new SafePackageManager());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:15:0x0043, B:17:0x004d, B:18:0x005d, B:19:0x0066, B:21:0x006c, B:23:0x008f, B:24:0x0094, B:25:0x0098), top: B:29:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005d A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:15:0x0043, B:17:0x004d, B:18:0x005d, B:19:0x0066, B:21:0x006c, B:23:0x008f, B:24:0x0094, B:25:0x0098), top: B:29:0x0043 }] */
    @Override // io.appmetrica.analytics.impl.AbstractC16534qg
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo53706a(@androidx.annotation.NonNull io.appmetrica.analytics.impl.C15954T5 r10) {
        /*
            r9 = this;
            io.appmetrica.analytics.impl.j5 r0 = r9.f48404a
            io.appmetrica.analytics.impl.yn r1 = r0.f47973v
            boolean r1 = r1.m55604c()
            r2 = 0
            if (r1 == 0) goto Ld0
            boolean r1 = r0.m55012y()
            if (r1 == 0) goto Ld0
            io.appmetrica.analytics.impl.se r1 = r0.f47954c
            io.appmetrica.analytics.impl.j5 r3 = r9.f48404a
            io.appmetrica.analytics.impl.se r3 = r3.f47954c
            java.lang.String r3 = r3.m55384e()
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 == 0) goto L22
            goto L42
        L22:
            java.util.HashSet r4 = new java.util.HashSet     // Catch: java.lang.Throwable -> L42
            r4.<init>()     // Catch: java.lang.Throwable -> L42
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L42
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L42
            r3 = 0
        L2d:
            int r6 = r5.length()     // Catch: java.lang.Throwable -> L42
            if (r3 >= r6) goto L43
            io.appmetrica.analytics.impl.L9 r6 = new io.appmetrica.analytics.impl.L9     // Catch: java.lang.Throwable -> L42
            org.json.JSONObject r7 = r5.getJSONObject(r3)     // Catch: java.lang.Throwable -> L42
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L42
            r4.add(r6)     // Catch: java.lang.Throwable -> L42
            int r3 = r3 + 1
            goto L2d
        L42:
            r4 = 0
        L43:
            java.util.ArrayList r3 = r9.m55567b()     // Catch: java.lang.Throwable -> Ld0
            boolean r4 = io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils.areCollectionsEqual(r4, r3)     // Catch: java.lang.Throwable -> Ld0
            if (r4 == 0) goto L5d
            io.appmetrica.analytics.impl.i9 r10 = r0.f47966o     // Catch: java.lang.Throwable -> Ld0
            int r0 = r10.f47901k     // Catch: java.lang.Throwable -> Ld0
            r10.f47903m = r0     // Catch: java.lang.Throwable -> Ld0
            io.appmetrica.analytics.impl.se r10 = r10.f47891a     // Catch: java.lang.Throwable -> Ld0
            io.appmetrica.analytics.impl.se r10 = r10.m55376a(r0)     // Catch: java.lang.Throwable -> Ld0
            r10.m55441b()     // Catch: java.lang.Throwable -> Ld0
            goto Ld0
        L5d:
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch: java.lang.Throwable -> Ld0
            r4.<init>()     // Catch: java.lang.Throwable -> Ld0
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> Ld0
        L66:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> Ld0
            if (r5 == 0) goto L98
            java.lang.Object r5 = r3.next()     // Catch: java.lang.Throwable -> Ld0
            io.appmetrica.analytics.impl.L9 r5 = (io.appmetrica.analytics.impl.C15767L9) r5     // Catch: java.lang.Throwable -> Ld0
            r5.getClass()     // Catch: java.lang.Throwable -> Ld0
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Ld0
            r6.<init>()     // Catch: java.lang.Throwable -> Ld0
            java.lang.String r7 = "name"
            java.lang.String r8 = r5.f46442a     // Catch: java.lang.Throwable -> Ld0
            org.json.JSONObject r6 = r6.put(r7, r8)     // Catch: java.lang.Throwable -> Ld0
            java.lang.String r7 = "required"
            boolean r8 = r5.f46444c     // Catch: java.lang.Throwable -> Ld0
            org.json.JSONObject r6 = r6.put(r7, r8)     // Catch: java.lang.Throwable -> Ld0
            int r5 = r5.f46443b     // Catch: java.lang.Throwable -> Ld0
            r7 = -1
            if (r5 == r7) goto L94
            java.lang.String r7 = "version"
            r6.put(r7, r5)     // Catch: java.lang.Throwable -> Ld0
        L94:
            r4.put(r6)     // Catch: java.lang.Throwable -> Ld0
            goto L66
        L98:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Ld0
            r3.<init>()     // Catch: java.lang.Throwable -> Ld0
            java.lang.String r5 = "features"
            org.json.JSONObject r3 = r3.put(r5, r4)     // Catch: java.lang.Throwable -> Ld0
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> Ld0
            io.appmetrica.analytics.impl.T5 r10 = io.appmetrica.analytics.impl.C15954T5.m54251a(r10, r3)     // Catch: java.lang.Throwable -> Ld0
            io.appmetrica.analytics.impl.i9 r0 = r0.f47966o     // Catch: java.lang.Throwable -> Ld0
            io.appmetrica.analytics.impl.Xj r3 = r0.f47893c     // Catch: java.lang.Throwable -> Ld0
            io.appmetrica.analytics.impl.Jj r3 = r3.m54452b(r10)     // Catch: java.lang.Throwable -> Ld0
            long r5 = r10.f46875i     // Catch: java.lang.Throwable -> Ld0
            io.appmetrica.analytics.impl.Zj r3 = io.appmetrica.analytics.impl.C16064Xj.m54448a(r3, r5)     // Catch: java.lang.Throwable -> Ld0
            r0.m54955a(r10, r3)     // Catch: java.lang.Throwable -> Ld0
            int r10 = r0.f47901k     // Catch: java.lang.Throwable -> Ld0
            r0.f47903m = r10     // Catch: java.lang.Throwable -> Ld0
            io.appmetrica.analytics.impl.se r0 = r0.f47891a     // Catch: java.lang.Throwable -> Ld0
            io.appmetrica.analytics.impl.se r10 = r0.m55376a(r10)     // Catch: java.lang.Throwable -> Ld0
            r10.m55441b()     // Catch: java.lang.Throwable -> Ld0
            java.lang.String r10 = r4.toString()     // Catch: java.lang.Throwable -> Ld0
            r1.m55389i(r10)     // Catch: java.lang.Throwable -> Ld0
        Ld0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16709xg.mo53706a(io.appmetrica.analytics.impl.T5):boolean");
    }

    /* renamed from: b */
    public final ArrayList m55567b() {
        FeatureInfo[] featureInfoArr;
        try {
            C16348j5 c16348j5 = this.f48404a;
            SafePackageManager safePackageManager = this.f48864b;
            Context context = c16348j5.f47952a;
            PackageInfo packageInfo = safePackageManager.getPackageInfo(context, context.getPackageName(), 16384);
            ArrayList arrayList = new ArrayList();
            AbstractC15743K9 c15694i9 = AndroidUtils.isApiAchieved(24) ? new C15694I9() : new C15719J9();
            if (packageInfo != null && (featureInfoArr = packageInfo.reqFeatures) != null) {
                for (FeatureInfo featureInfo : featureInfoArr) {
                    arrayList.add(c15694i9.m53944a(featureInfo));
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    @VisibleForTesting
    public C16709xg(C16348j5 c16348j5, @NonNull SafePackageManager safePackageManager) {
        super(c16348j5);
        this.f48864b = safePackageManager;
    }
}
