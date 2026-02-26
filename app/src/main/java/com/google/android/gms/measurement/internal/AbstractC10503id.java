package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzko;
import com.google.android.gms.internal.measurement.zzkp;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.Map;

/* renamed from: com.google.android.gms.measurement.internal.id */
/* loaded from: classes5.dex */
public abstract class AbstractC10503id {

    /* renamed from: a */
    public static final ImmutableList f31826a = ImmutableList.m40898of("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");

    /* renamed from: a */
    public static String m37099a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static int m37100b(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean m37101c(com.google.android.gms.internal.measurement.zzko r19, com.google.common.collect.ImmutableMap r20, com.google.common.collect.ImmutableMap r21, com.google.common.collect.ImmutableSet r22, char[] r23, int r24, int r25, int r26, int r27, int r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, boolean r32, boolean r33, boolean r34) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AbstractC10503id.m37101c(com.google.android.gms.internal.measurement.zzko, com.google.common.collect.ImmutableMap, com.google.common.collect.ImmutableMap, com.google.common.collect.ImmutableSet, char[], int, int, int, int, int, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean):boolean");
    }

    /* renamed from: d */
    public static final Map m37102d(ImmutableMap immutableMap, ImmutableMap immutableMap2, ImmutableSet immutableSet, char[] cArr, int i11, int i12, int i13, int i14, int i15, String str, String str2, String str3, boolean z11, boolean z12, boolean z13) {
        zzko zzkoVar;
        Object obj;
        if (((Boolean) AbstractC10734x4.f32377b1.m37656b(null)).booleanValue() && !z13) {
            return ImmutableMap.m40915of();
        }
        zzko zzkoVar2 = zzko.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
        zzkp zzkpVar = (zzkp) immutableMap2.get(zzkoVar2);
        zzko zzkoVar3 = zzko.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
        zzkp zzkpVar2 = (zzkp) immutableMap2.get(zzkoVar3);
        zzko zzkoVar4 = zzko.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
        zzkp zzkpVar3 = (zzkp) immutableMap2.get(zzkoVar4);
        zzko zzkoVar5 = zzko.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
        zzkp zzkpVar4 = (zzkp) immutableMap2.get(zzkoVar5);
        ImmutableMap.C11413b c11413bMo40866g = ImmutableMap.builder().mo40863d("Version", "2").mo40863d("VendorConsent", true != z11 ? "0" : "1").mo40863d("VendorLegitimateInterest", true != z12 ? "0" : "1").mo40863d("gdprApplies", i13 != 1 ? "0" : "1").mo40863d("EnableAdvertiserConsentMode", i12 != 1 ? "0" : "1").mo40863d("PolicyVersion", String.valueOf(i14)).mo40863d("CmpSdkID", String.valueOf(i11)).mo40863d("PurposeOneTreatment", i15 != 1 ? "0" : "1").mo40863d("PublisherCC", str).mo40863d("PublisherRestrictions1", String.valueOf(zzkpVar != null ? zzkpVar.zza() : zzkp.PURPOSE_RESTRICTION_UNDEFINED.zza())).mo40863d("PublisherRestrictions3", String.valueOf(zzkpVar2 != null ? zzkpVar2.zza() : zzkp.PURPOSE_RESTRICTION_UNDEFINED.zza())).mo40863d("PublisherRestrictions4", String.valueOf(zzkpVar3 != null ? zzkpVar3.zza() : zzkp.PURPOSE_RESTRICTION_UNDEFINED.zza())).mo40863d("PublisherRestrictions7", String.valueOf(zzkpVar4 != null ? zzkpVar4.zza() : zzkp.PURPOSE_RESTRICTION_UNDEFINED.zza())).mo40866g(ImmutableMap.m40919of("Purpose1", m37104f(zzkoVar2, immutableMap, immutableMap2, immutableSet, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, z13), "Purpose3", m37104f(zzkoVar3, immutableMap, immutableMap2, immutableSet, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, z13), "Purpose4", m37104f(zzkoVar4, immutableMap, immutableMap2, immutableSet, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, z13), "Purpose7", m37104f(zzkoVar5, immutableMap, immutableMap2, immutableSet, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, z13)));
        String str4 = true != m37101c(zzkoVar2, immutableMap, immutableMap2, immutableSet, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, z13) ? "0" : "1";
        if (true != m37101c(zzkoVar3, immutableMap, immutableMap2, immutableSet, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, z13)) {
            zzkoVar = zzkoVar4;
            obj = "0";
        } else {
            zzkoVar = zzkoVar4;
            obj = "1";
        }
        return c11413bMo40866g.mo40866g(ImmutableMap.m40920of("AuthorizePurpose1", (String) str4, "AuthorizePurpose3", (String) obj, "AuthorizePurpose4", (String) (true != m37101c(zzkoVar, immutableMap, immutableMap2, immutableSet, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, z13) ? "0" : "1"), "AuthorizePurpose7", true != m37101c(zzkoVar5, immutableMap, immutableMap2, immutableSet, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, z13) ? "0" : "1", "PurposeDiagnostics", new String(cArr))).mo40862b();
    }

    /* renamed from: e */
    public static final int m37103e(zzko zzkoVar, ImmutableMap immutableMap, ImmutableMap immutableMap2, ImmutableSet immutableSet, char[] cArr, int i11, int i12, int i13, int i14, int i15, String str, String str2, String str3, boolean z11, boolean z12, boolean z13) {
        if (zzkoVar == zzko.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (zzkoVar == zzko.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (zzkoVar == zzko.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return zzkoVar == zzko.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    /* renamed from: f */
    public static final String m37104f(zzko zzkoVar, ImmutableMap immutableMap, ImmutableMap immutableMap2, ImmutableSet immutableSet, char[] cArr, int i11, int i12, int i13, int i14, int i15, String str, String str2, String str3, boolean z11, boolean z12, boolean z13) {
        String strValueOf = "0";
        String strValueOf2 = (TextUtils.isEmpty(str2) || str2.length() < zzkoVar.zza()) ? "0" : String.valueOf(str2.charAt(zzkoVar.zza() - 1));
        if (!TextUtils.isEmpty(str3) && str3.length() >= zzkoVar.zza()) {
            strValueOf = String.valueOf(str3.charAt(zzkoVar.zza() - 1));
        }
        return String.valueOf(strValueOf2).concat(String.valueOf(strValueOf));
    }

    /* renamed from: g */
    public static final boolean m37105g(zzko zzkoVar, ImmutableMap immutableMap, ImmutableMap immutableMap2, ImmutableSet immutableSet, char[] cArr, int i11, int i12, int i13, int i14, int i15, String str, String str2, String str3, boolean z11, boolean z12, boolean z13) {
        char c11;
        int iM37103e = m37103e(zzkoVar, immutableMap, immutableMap2, immutableSet, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, z13);
        if (!z11) {
            c11 = '4';
        } else {
            if (str2.length() >= zzkoVar.zza()) {
                char cCharAt = str2.charAt(zzkoVar.zza() - 1);
                boolean z14 = cCharAt == '1';
                if (iM37103e > 0 && cArr[iM37103e] != '2') {
                    cArr[iM37103e] = cCharAt != '1' ? '6' : '1';
                }
                return z14;
            }
            c11 = '0';
        }
        if (iM37103e > 0 && cArr[iM37103e] != '2') {
            cArr[iM37103e] = c11;
        }
        return false;
    }

    /* renamed from: h */
    public static final boolean m37106h(zzko zzkoVar, ImmutableMap immutableMap, ImmutableMap immutableMap2, ImmutableSet immutableSet, char[] cArr, int i11, int i12, int i13, int i14, int i15, String str, String str2, String str3, boolean z11, boolean z12, boolean z13) {
        char c11;
        int iM37103e = m37103e(zzkoVar, immutableMap, immutableMap2, immutableSet, cArr, i11, i12, i13, i14, i15, str, str2, str3, z11, z12, z13);
        if (!z12) {
            c11 = '5';
        } else {
            if (str3.length() >= zzkoVar.zza()) {
                char cCharAt = str3.charAt(zzkoVar.zza() - 1);
                boolean z14 = cCharAt == '1';
                if (iM37103e > 0 && cArr[iM37103e] != '2') {
                    cArr[iM37103e] = cCharAt != '1' ? '7' : '1';
                }
                return z14;
            }
            c11 = '0';
        }
        if (iM37103e > 0 && cArr[iM37103e] != '2') {
            cArr[iM37103e] = c11;
        }
        return false;
    }

    /* renamed from: i */
    public static final zzkp m37107i(zzko zzkoVar, ImmutableMap immutableMap, ImmutableMap immutableMap2, ImmutableSet immutableSet, char[] cArr, int i11, int i12, int i13, int i14, int i15, String str, String str2, String str3, boolean z11, boolean z12, boolean z13) {
        return (zzkp) immutableMap2.getOrDefault(zzkoVar, zzkp.PURPOSE_RESTRICTION_UNDEFINED);
    }
}
