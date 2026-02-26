package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.google.common.collect.ImmutableList;
import d00.AbstractC13910m;
import java.util.HashMap;
import java.util.Map;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.hd */
/* loaded from: classes5.dex */
public final class C10487hd {

    /* renamed from: a */
    public final Map f31762a;

    public C10487hd(Map map) {
        HashMap map2 = new HashMap();
        this.f31762a = map2;
        map2.putAll(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final String m37059a() {
        StringBuilder sb2 = new StringBuilder();
        ImmutableList immutableList = AbstractC10503id.f31826a;
        int size = immutableList.size();
        for (int i11 = 0; i11 < size; i11++) {
            String str = (String) immutableList.get(i11);
            Map map = this.f31762a;
            if (map.containsKey(str)) {
                if (sb2.length() > 0) {
                    sb2.append(FixedSizeBlockingDeque.SEPERATOR_1);
                }
                sb2.append(str);
                sb2.append("=");
                sb2.append((String) map.get(str));
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.Bundle m37060b() {
        /*
            r9 = this;
            com.google.android.gms.measurement.internal.w4 r0 = com.google.android.gms.measurement.internal.AbstractC10734x4.f32374a1
            r1 = 0
            java.lang.Object r2 = r0.m37656b(r1)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.lang.String r3 = "EnableAdvertiserConsentMode"
            java.lang.String r4 = "gdprApplies"
            java.lang.String r5 = "1"
            if (r2 == 0) goto L2c
            java.util.Map r2 = r9.f31762a
            java.lang.Object r4 = r2.get(r4)
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto Ldf
            java.lang.Object r2 = r2.get(r3)
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto Ldf
            goto L4e
        L2c:
            java.util.Map r2 = r9.f31762a
            java.lang.String r6 = "GoogleConsent"
            java.lang.Object r6 = r2.get(r6)
            boolean r6 = r5.equals(r6)
            if (r6 == 0) goto Ldf
            java.lang.Object r4 = r2.get(r4)
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto Ldf
            java.lang.Object r2 = r2.get(r3)
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto Ldf
        L4e:
            java.lang.Object r0 = r0.m37656b(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lda
            java.util.Map r0 = r9.f31762a
            java.lang.String r1 = "Version"
            java.lang.Object r1 = r0.get(r1)
            if (r1 != 0) goto L69
            android.os.Bundle r0 = r9.m37064f()
            return r0
        L69:
            int r1 = r9.m37065g()
            if (r1 >= 0) goto L71
            goto Ldf
        L71:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            com.google.android.gms.measurement.internal.zzjj r2 = com.google.android.gms.measurement.internal.zzjj.AD_STORAGE
            java.lang.String r2 = r2.zze
            java.lang.String r3 = "AuthorizePurpose1"
            java.lang.Object r4 = r0.get(r3)
            boolean r4 = p315j$.util.Objects.equals(r4, r5)
            java.lang.String r6 = "granted"
            java.lang.String r7 = "denied"
            r8 = 1
            if (r8 == r4) goto L8d
            r4 = r7
            goto L8e
        L8d:
            r4 = r6
        L8e:
            r1.putString(r2, r4)
            com.google.android.gms.measurement.internal.zzjj r2 = com.google.android.gms.measurement.internal.zzjj.AD_PERSONALIZATION
            java.lang.String r2 = r2.zze
            java.lang.String r4 = "AuthorizePurpose3"
            java.lang.Object r4 = r0.get(r4)
            boolean r4 = p315j$.util.Objects.equals(r4, r5)
            if (r4 == 0) goto Laf
            java.lang.String r4 = "AuthorizePurpose4"
            java.lang.Object r4 = r0.get(r4)
            boolean r4 = p315j$.util.Objects.equals(r4, r5)
            if (r4 == 0) goto Laf
            r4 = r6
            goto Lb0
        Laf:
            r4 = r7
        Lb0:
            r1.putString(r2, r4)
            int r2 = r9.m37065g()
            r4 = 4
            if (r2 < r4) goto Ld9
            com.google.android.gms.measurement.internal.zzjj r2 = com.google.android.gms.measurement.internal.zzjj.AD_USER_DATA
            java.lang.String r2 = r2.zze
            java.lang.Object r3 = r0.get(r3)
            boolean r3 = p315j$.util.Objects.equals(r3, r5)
            if (r3 == 0) goto Ld5
            java.lang.String r3 = "AuthorizePurpose7"
            java.lang.Object r0 = r0.get(r3)
            boolean r0 = p315j$.util.Objects.equals(r0, r5)
            if (r0 == 0) goto Ld5
            goto Ld6
        Ld5:
            r6 = r7
        Ld6:
            r1.putString(r2, r6)
        Ld9:
            return r1
        Lda:
            android.os.Bundle r0 = r9.m37064f()
            return r0
        Ldf:
            android.os.Bundle r0 = android.os.Bundle.EMPTY
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10487hd.m37060b():android.os.Bundle");
    }

    /* renamed from: c */
    public final String m37061c() {
        String str = (String) this.f31762a.get("PurposeDiagnostics");
        return TextUtils.isEmpty(str) ? "200000" : str;
    }

    /* renamed from: d */
    public final String m37062d(C10487hd c10487hd) {
        Map map = c10487hd.f31762a;
        String str = (map.isEmpty() || ((String) map.get("Version")) != null) ? "0" : "1";
        Bundle bundleM37060b = m37060b();
        Bundle bundleM37060b2 = c10487hd.m37060b();
        return str.concat((bundleM37060b.size() == bundleM37060b2.size() && Objects.equals(bundleM37060b.getString("ad_storage"), bundleM37060b2.getString("ad_storage")) && Objects.equals(bundleM37060b.getString("ad_personalization"), bundleM37060b2.getString("ad_personalization")) && Objects.equals(bundleM37060b.getString("ad_user_data"), bundleM37060b2.getString("ad_user_data"))) ? "0" : "1");
    }

    /* renamed from: e */
    public final String m37063e() throws NumberFormatException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("1");
        int i11 = -1;
        try {
            String str = (String) this.f31762a.get("CmpSdkID");
            if (!TextUtils.isEmpty(str)) {
                i11 = Integer.parseInt(str);
            }
        } catch (NumberFormatException unused) {
        }
        if (i11 < 0 || i11 > 4095) {
            sb2.append("00");
        } else {
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i11 >> 6));
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i11 & 63));
        }
        int iM37065g = m37065g();
        if (iM37065g < 0 || iM37065g > 63) {
            sb2.append("0");
        } else {
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(iM37065g));
        }
        AbstractC13910m.m49324a(true);
        Map map = this.f31762a;
        int i12 = true != "1".equals(map.get("gdprApplies")) ? 0 : 2;
        boolean zEquals = "1".equals(map.get("EnableAdvertiserConsentMode"));
        int i13 = i12 | 4;
        if (zEquals) {
            i13 = i12 | 12;
        }
        sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i13));
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10487hd) {
            return m37059a().equalsIgnoreCase(((C10487hd) obj).m37059a());
        }
        return false;
    }

    /* renamed from: f */
    public final Bundle m37064f() {
        int iM37065g;
        Map map = this.f31762a;
        if ("1".equals(map.get("GoogleConsent")) && (iM37065g = m37065g()) >= 0) {
            String str = (String) map.get("PurposeConsents");
            if (!TextUtils.isEmpty(str)) {
                Bundle bundle = new Bundle();
                String str2 = "denied";
                if (str.length() > 0) {
                    bundle.putString(zzjj.AD_STORAGE.zze, str.charAt(0) == '1' ? "granted" : "denied");
                }
                if (str.length() > 3) {
                    bundle.putString(zzjj.AD_PERSONALIZATION.zze, (str.charAt(2) == '1' && str.charAt(3) == '1') ? "granted" : "denied");
                }
                if (str.length() > 6 && iM37065g >= 4) {
                    String str3 = zzjj.AD_USER_DATA.zze;
                    if (str.charAt(0) == '1' && str.charAt(6) == '1') {
                        str2 = "granted";
                    }
                    bundle.putString(str3, str2);
                }
                return bundle;
            }
        }
        return Bundle.EMPTY;
    }

    /* renamed from: g */
    public final int m37065g() {
        try {
            String str = (String) this.f31762a.get("PolicyVersion");
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public final int hashCode() {
        return m37059a().hashCode();
    }

    public final String toString() {
        return m37059a();
    }
}
