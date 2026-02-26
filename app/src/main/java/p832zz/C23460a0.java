package p832zz;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import p00.C20001d;

/* renamed from: zz.a0 */
/* loaded from: classes5.dex */
public final class C23460a0 {

    /* renamed from: a */
    public final Context f69910a;

    /* renamed from: b */
    public int f69911b;

    /* renamed from: c */
    public int f69912c = 0;

    public C23460a0(Context context) {
        this.f69910a = context;
    }

    /* renamed from: a */
    public final synchronized int m74242a() {
        PackageInfo packageInfoM64265e;
        if (this.f69911b == 0) {
            try {
                packageInfoM64265e = C20001d.m64268a(this.f69910a).m64265e("com.google.android.gms", 0);
            } catch (PackageManager.NameNotFoundException e11) {
                "Failed to find package ".concat(e11.toString());
                packageInfoM64265e = null;
            }
            if (packageInfoM64265e != null) {
                this.f69911b = packageInfoM64265e.versionCode;
            }
        }
        return this.f69911b;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0048 A[Catch: all -> 0x0026, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x001d, B:14:0x0028, B:16:0x002f, B:18:0x0041, B:26:0x0062, B:21:0x0048, B:23:0x005b, B:29:0x0066, B:33:0x006e), top: B:38:0x0001 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized int m74243b() {
        /*
            r5 = this;
            monitor-enter(r5)
            int r0 = r5.f69912c     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto L7
            monitor-exit(r5)
            return r0
        L7:
            android.content.Context r0 = r5.f69910a     // Catch: java.lang.Throwable -> L26
            android.content.pm.PackageManager r1 = r0.getPackageManager()     // Catch: java.lang.Throwable -> L26
            p00.c r0 = p00.C20001d.m64268a(r0)     // Catch: java.lang.Throwable -> L26
            java.lang.String r2 = "com.google.android.c2dm.permission.SEND"
            java.lang.String r3 = "com.google.android.gms"
            int r0 = r0.m64262b(r2, r3)     // Catch: java.lang.Throwable -> L26
            r2 = -1
            r3 = 0
            if (r0 != r2) goto L28
            java.lang.String r0 = "Metadata"
            java.lang.String r1 = "Google Play services missing or without correct permission."
            android.util.Log.e(r0, r1)     // Catch: java.lang.Throwable -> L26
            monitor-exit(r5)
            return r3
        L26:
            r0 = move-exception
            goto L72
        L28:
            boolean r0 = n00.AbstractC19281o.m61936e()     // Catch: java.lang.Throwable -> L26
            r2 = 1
            if (r0 != 0) goto L48
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Throwable -> L26
            java.lang.String r4 = "com.google.android.c2dm.intent.REGISTER"
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L26
            java.lang.String r4 = "com.google.android.gms"
            r0.setPackage(r4)     // Catch: java.lang.Throwable -> L26
            java.util.List r0 = r1.queryIntentServices(r0, r3)     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto L48
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L26
            if (r0 != 0) goto L48
            goto L62
        L48:
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Throwable -> L26
            java.lang.String r4 = "com.google.iid.TOKEN_REQUEST"
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L26
            java.lang.String r4 = "com.google.android.gms"
            r0.setPackage(r4)     // Catch: java.lang.Throwable -> L26
            java.util.List r0 = r1.queryBroadcastReceivers(r0, r3)     // Catch: java.lang.Throwable -> L26
            r1 = 2
            if (r0 == 0) goto L66
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L26
            if (r0 != 0) goto L66
            r2 = 2
        L62:
            r5.f69912c = r2     // Catch: java.lang.Throwable -> L26
            monitor-exit(r5)
            return r2
        L66:
            boolean r0 = n00.AbstractC19281o.m61936e()     // Catch: java.lang.Throwable -> L26
            if (r2 == r0) goto L6d
            goto L6e
        L6d:
            r2 = 2
        L6e:
            r5.f69912c = r2     // Catch: java.lang.Throwable -> L26
            monitor-exit(r5)
            return r2
        L72:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L26
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p832zz.C23460a0.m74243b():int");
    }
}
