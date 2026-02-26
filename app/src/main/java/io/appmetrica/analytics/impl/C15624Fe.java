package io.appmetrica.analytics.impl;

import android.content.Context;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.Fe */
/* loaded from: classes6.dex */
public final class C15624Fe implements InterfaceC16561ri {

    /* renamed from: a */
    public final Context f46104a;

    /* renamed from: b */
    public final String f46105b = "content://com.yandex.preinstallsatellite.appmetrica.provider/preload_info";

    /* renamed from: c */
    public final String f46106c = "tracking_id";

    /* renamed from: d */
    public final String f46107d = "additional_parameters";

    public C15624Fe(@NotNull Context context) {
        this.f46104a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054 A[Catch: all -> 0x009b, TryCatch #2 {all -> 0x009b, blocks: (B:6:0x0018, B:8:0x001e, B:18:0x004e, B:20:0x0054, B:23:0x005b, B:24:0x0065, B:17:0x0048, B:27:0x0086, B:28:0x0090, B:10:0x0034, B:13:0x003b, B:15:0x0042), top: B:39:0x0016, inners: #0 }] */
    @Override // kotlin.jvm.functions.Function0
    @org.jetbrains.annotations.Nullable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.appmetrica.analytics.impl.C15796Me invoke() {
        /*
            r10 = this;
            r0 = 0
            android.content.Context r1 = r10.f46104a     // Catch: java.lang.Throwable -> L9a
            android.content.ContentResolver r2 = r1.getContentResolver()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r1 = r10.f46105b     // Catch: java.lang.Throwable -> L9a
            android.net.Uri r3 = android.net.Uri.parse(r1)     // Catch: java.lang.Throwable -> L9a
            r6 = 0
            r7 = 0
            r4 = 0
            r5 = 0
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L9a
            r2 = 0
            if (r1 == 0) goto L90
            boolean r3 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L9b
            if (r3 == 0) goto L86
            java.lang.String r3 = r10.f46106c     // Catch: java.lang.Throwable -> L9b
            int r3 = r1.getColumnIndexOrThrow(r3)     // Catch: java.lang.Throwable -> L9b
            java.lang.String r5 = r1.getString(r3)     // Catch: java.lang.Throwable -> L9b
            java.lang.String r3 = r10.f46107d     // Catch: java.lang.Throwable -> L9b
            int r3 = r1.getColumnIndexOrThrow(r3)     // Catch: java.lang.Throwable -> L9b
            java.lang.String r3 = r1.getString(r3)     // Catch: java.lang.Throwable -> L9b
            if (r3 == 0) goto L42
            int r4 = r3.length()     // Catch: java.lang.Throwable -> L48
            if (r4 != 0) goto L3b
            goto L42
        L3b:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L48
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L48
        L40:
            r6 = r4
            goto L4e
        L42:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L48
            r4.<init>()     // Catch: java.lang.Throwable -> L48
            goto L40
        L48:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L9b
            r4.<init>()     // Catch: java.lang.Throwable -> L9b
            goto L40
        L4e:
            boolean r3 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L9b
            if (r3 != 0) goto L65
            java.lang.Long r3 = io.appmetrica.analytics.coreutils.internal.parsing.ParseUtils.parseLong(r5)     // Catch: java.lang.Throwable -> L9b
            if (r3 == 0) goto L5b
            goto L65
        L5b:
            java.lang.String r3 = "Tracking id from Satellite is not a number."
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L9b
            java.util.regex.Pattern r4 = io.appmetrica.analytics.impl.AbstractC15603Ei.f46066a     // Catch: java.lang.Throwable -> L9b
            java.lang.String.format(r3, r2)     // Catch: java.lang.Throwable -> L9b
            goto L9b
        L65:
            java.lang.String r3 = "Preload info from Satellite: {tracking id = %s, additional parameters = %s}"
            r4 = 2
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L9b
            r4[r2] = r5     // Catch: java.lang.Throwable -> L9b
            r2 = 1
            r4[r2] = r6     // Catch: java.lang.Throwable -> L9b
            java.util.regex.Pattern r7 = io.appmetrica.analytics.impl.AbstractC15603Ei.f46066a     // Catch: java.lang.Throwable -> L9b
            java.lang.String.format(r3, r4)     // Catch: java.lang.Throwable -> L9b
            io.appmetrica.analytics.impl.Me r4 = new io.appmetrica.analytics.impl.Me     // Catch: java.lang.Throwable -> L9b
            boolean r3 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L9b
            r7 = r3 ^ 1
            io.appmetrica.analytics.impl.P7 r9 = io.appmetrica.analytics.impl.EnumC15861P7.f46653d     // Catch: java.lang.Throwable -> L9b
            r8 = 0
            r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L9b
            io.appmetrica.analytics.impl.AbstractC16391kn.m55070a(r1)
            return r4
        L86:
            java.lang.String r3 = "No Preload Info data in Satellite content provider"
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L9b
            java.util.regex.Pattern r4 = io.appmetrica.analytics.impl.AbstractC15603Ei.f46066a     // Catch: java.lang.Throwable -> L9b
            java.lang.String.format(r3, r2)     // Catch: java.lang.Throwable -> L9b
            goto L9b
        L90:
            java.lang.String r3 = "No Satellite content provider found"
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L9b
            java.util.regex.Pattern r4 = io.appmetrica.analytics.impl.AbstractC15603Ei.f46066a     // Catch: java.lang.Throwable -> L9b
            java.lang.String.format(r3, r2)     // Catch: java.lang.Throwable -> L9b
            goto L9b
        L9a:
            r1 = r0
        L9b:
            io.appmetrica.analytics.impl.AbstractC16391kn.m55070a(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C15624Fe.invoke():io.appmetrica.analytics.impl.Me");
    }
}
