package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.List;
import s20.C21386b;
import s20.C21390f;

/* renamed from: com.google.android.play.core.splitinstall.internal.i */
/* loaded from: classes.dex */
public final class C11182i {

    /* renamed from: a */
    public final C21390f f34879a;

    /* renamed from: b */
    public final C11172d f34880b;

    /* renamed from: c */
    public final Context f34881c;

    /* renamed from: d */
    public final C11180h f34882d;

    /* renamed from: e */
    public PackageInfo f34883e;

    public C11182i(Context context, C21390f c21390f, C11172d c11172d) {
        C11180h c11180h = new C11180h(new C21386b(c21390f));
        this.f34879a = c21390f;
        this.f34880b = c11172d;
        this.f34881c = context;
        this.f34882d = c11180h;
    }

    /* renamed from: e */
    public static X509Certificate m40479e(Signature signature) {
        try {
            return (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signature.toByteArray()));
        } catch (CertificateException e11) {
            Log.e("SplitCompat", "Cannot decode certificate.", e11);
            return null;
        }
    }

    /* renamed from: a */
    public final boolean m40480a(File[] fileArr) {
        long longVersionCode = Build.VERSION.SDK_INT >= 28 ? m40483d().getLongVersionCode() : r0.versionCode;
        AssetManager assetManager = (AssetManager) AbstractC11181h0.m40472c(AssetManager.class);
        int length = fileArr.length;
        do {
            length--;
            if (length < 0) {
                return true;
            }
            this.f34882d.m40469b(assetManager, fileArr[length]);
        } while (longVersionCode == this.f34882d.m40468a());
        return false;
    }

    /* renamed from: b */
    public final boolean m40481b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!this.f34879a.m68696g(((Intent) it.next()).getStringExtra("split_id")).exists()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x007f, code lost:
    
        android.util.Log.e("SplitCompat", "Downloaded split " + r6 + " is not signed.");
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m40482c(java.io.File[] r13) {
        /*
            r12 = this;
            java.lang.String r0 = " is not signed."
            java.lang.String r1 = "Downloaded split "
            android.content.pm.PackageInfo r2 = r12.m40483d()
            r3 = 0
            r4 = 0
            if (r2 == 0) goto L2a
            android.content.pm.Signature[] r5 = r2.signatures
            if (r5 != 0) goto L11
            goto L2a
        L11:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            android.content.pm.Signature[] r2 = r2.signatures
            int r5 = r2.length
            r6 = 0
        L1a:
            if (r6 >= r5) goto L2a
            r7 = r2[r6]
            java.security.cert.X509Certificate r7 = m40479e(r7)
            if (r7 == 0) goto L27
            r3.add(r7)
        L27:
            int r6 = r6 + 1
            goto L1a
        L2a:
            java.lang.String r2 = "SplitCompat"
            if (r3 == 0) goto Lb9
            boolean r5 = r3.isEmpty()
            if (r5 == 0) goto L36
            goto Lb9
        L36:
            int r5 = r13.length
        L37:
            int r5 = r5 + (-1)
            if (r5 < 0) goto Lb7
            r6 = r13[r5]
            java.lang.String r6 = r6.getAbsolutePath()     // Catch: java.lang.Exception -> L5c
            java.security.cert.X509Certificate[][] r7 = com.google.android.play.core.splitinstall.internal.AbstractC11207u0.m40503a(r6)     // Catch: java.lang.Exception -> L95
            if (r7 == 0) goto L7f
            int r8 = r7.length     // Catch: java.lang.Exception -> L5c
            if (r8 == 0) goto L7f
            r8 = r7[r4]     // Catch: java.lang.Exception -> L5c
            int r8 = r8.length     // Catch: java.lang.Exception -> L5c
            if (r8 != 0) goto L50
            goto L7f
        L50:
            boolean r6 = r3.isEmpty()     // Catch: java.lang.Exception -> L5c
            if (r6 == 0) goto L5e
            java.lang.String r13 = "No certificates found for app."
            android.util.Log.e(r2, r13)     // Catch: java.lang.Exception -> L5c
            goto Lab
        L5c:
            r13 = move-exception
            goto Lb1
        L5e:
            java.util.Iterator r6 = r3.iterator()     // Catch: java.lang.Exception -> L5c
        L62:
            boolean r8 = r6.hasNext()     // Catch: java.lang.Exception -> L5c
            if (r8 == 0) goto L37
            java.lang.Object r8 = r6.next()     // Catch: java.lang.Exception -> L5c
            java.security.cert.X509Certificate r8 = (java.security.cert.X509Certificate) r8     // Catch: java.lang.Exception -> L5c
            int r9 = r7.length     // Catch: java.lang.Exception -> L5c
            r10 = 0
        L70:
            if (r10 >= r9) goto Lab
            r11 = r7[r10]     // Catch: java.lang.Exception -> L5c
            r11 = r11[r4]     // Catch: java.lang.Exception -> L5c
            boolean r11 = r11.equals(r8)     // Catch: java.lang.Exception -> L5c
            if (r11 != 0) goto L62
            int r10 = r10 + 1
            goto L70
        L7f:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L5c
            r13.<init>()     // Catch: java.lang.Exception -> L5c
            r13.append(r1)     // Catch: java.lang.Exception -> L5c
            r13.append(r6)     // Catch: java.lang.Exception -> L5c
            r13.append(r0)     // Catch: java.lang.Exception -> L5c
            java.lang.String r13 = r13.toString()     // Catch: java.lang.Exception -> L5c
            android.util.Log.e(r2, r13)     // Catch: java.lang.Exception -> L5c
            goto Lab
        L95:
            r13 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L5c
            r3.<init>()     // Catch: java.lang.Exception -> L5c
            r3.append(r1)     // Catch: java.lang.Exception -> L5c
            r3.append(r6)     // Catch: java.lang.Exception -> L5c
            r3.append(r0)     // Catch: java.lang.Exception -> L5c
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Exception -> L5c
            android.util.Log.e(r2, r0, r13)     // Catch: java.lang.Exception -> L5c
        Lab:
            java.lang.String r13 = "Split verification failure."
            android.util.Log.e(r2, r13)     // Catch: java.lang.Exception -> L5c
            return r4
        Lb1:
            java.lang.String r0 = "Split verification error."
            android.util.Log.e(r2, r0, r13)
            return r4
        Lb7:
            r13 = 1
            return r13
        Lb9:
            java.lang.String r13 = "No app certificates found."
            android.util.Log.e(r2, r13)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.core.splitinstall.internal.C11182i.m40482c(java.io.File[]):boolean");
    }

    /* renamed from: d */
    public final PackageInfo m40483d() {
        if (this.f34883e == null) {
            try {
                this.f34883e = this.f34881c.getPackageManager().getPackageInfo(this.f34881c.getPackageName(), 64);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
        return this.f34883e;
    }
}
