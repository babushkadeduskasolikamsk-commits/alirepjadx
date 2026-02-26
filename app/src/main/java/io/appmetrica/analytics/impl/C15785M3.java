package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.M3 */
/* loaded from: classes6.dex */
public final class C15785M3 {

    /* renamed from: a */
    public final Context f46485a;

    /* renamed from: b */
    public final C16582se f46486b;

    /* renamed from: c */
    public final String f46487c;

    /* renamed from: d */
    public final SafePackageManager f46488d;

    public C15785M3(Context context, C16582se c16582se, String str, SafePackageManager safePackageManager) {
        this.f46485a = context;
        this.f46486b = c16582se;
        this.f46487c = str;
        this.f46488d = safePackageManager;
    }

    /* renamed from: a */
    public final List m54003a() {
        Signature[] apkContentsSigners;
        String sha1;
        List<String> listM55385f = this.f46486b.m55385f();
        boolean zIsEmpty = listM55385f.isEmpty();
        List<String> list = listM55385f;
        if (zIsEmpty) {
            ArrayList arrayList = new ArrayList();
            try {
                if (AndroidUtils.isApiAchieved(28)) {
                    SigningInfo signingInfo = this.f46488d.getPackageInfo(this.f46485a, this.f46487c, 134217728).signingInfo;
                    apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
                } else {
                    apkContentsSigners = this.f46488d.getPackageInfo(this.f46485a, this.f46487c, 64).signatures;
                }
                if (apkContentsSigners != null) {
                    for (Signature signature : apkContentsSigners) {
                        try {
                            sha1 = StringUtils.formatSha1(MessageDigest.getInstance("SHA1").digest(signature.toByteArray()));
                        } catch (Throwable unused) {
                            sha1 = null;
                        }
                        if (sha1 != null) {
                            arrayList.add(sha1);
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
            Collections.sort(arrayList);
            boolean zIsEmpty2 = arrayList.isEmpty();
            list = arrayList;
            if (!zIsEmpty2) {
                this.f46486b.m55379a(arrayList).m55441b();
                list = arrayList;
            }
        }
        return list;
    }
}
