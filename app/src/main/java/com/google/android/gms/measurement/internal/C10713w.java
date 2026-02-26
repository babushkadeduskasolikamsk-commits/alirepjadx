package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.alibaba.wireless.security.SecExceptionCode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.w */
/* loaded from: classes.dex */
public final class C10713w {

    /* renamed from: f */
    public static final C10713w f32266f = new C10713w((Boolean) null, 100, (Boolean) null, (String) null);

    /* renamed from: a */
    public final int f32267a;

    /* renamed from: b */
    public final String f32268b;

    /* renamed from: c */
    public final Boolean f32269c;

    /* renamed from: d */
    public final String f32270d;

    /* renamed from: e */
    public final EnumMap f32271e;

    public C10713w(Boolean bool, int i11, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(zzjj.class);
        this.f32271e = enumMap;
        enumMap.put((EnumMap) zzjj.AD_USER_DATA, (zzjj) C10546l8.m37193h(bool));
        this.f32267a = i11;
        this.f32268b = m37654l();
        this.f32269c = bool2;
        this.f32270d = str;
    }

    /* renamed from: a */
    public static C10713w m37643a(zzjh zzjhVar, int i11) {
        EnumMap enumMap = new EnumMap(zzjj.class);
        enumMap.put((EnumMap) zzjj.AD_USER_DATA, (zzjj) zzjhVar);
        return new C10713w(enumMap, -10, (Boolean) null, (String) null);
    }

    /* renamed from: g */
    public static C10713w m37644g(String str) throws NumberFormatException {
        if (str == null || str.length() <= 0) {
            return f32266f;
        }
        String[] strArrSplit = str.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
        int i11 = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(zzjj.class);
        zzjj[] zzjjVarArrZza = zzji.DMA.zza();
        int length = zzjjVarArrZza.length;
        int i12 = 1;
        int i13 = 0;
        while (i13 < length) {
            enumMap.put((EnumMap) zzjjVarArrZza[i13], (zzjj) C10546l8.m37195j(strArrSplit[i12].charAt(0)));
            i13++;
            i12++;
        }
        return new C10713w(enumMap, i11, (Boolean) null, (String) null);
    }

    /* renamed from: h */
    public static C10713w m37645h(Bundle bundle, int i11) {
        if (bundle == null) {
            return new C10713w((Boolean) null, i11, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(zzjj.class);
        for (zzjj zzjjVar : zzji.DMA.zza()) {
            enumMap.put((EnumMap) zzjjVar, (zzjj) C10546l8.m37192g(bundle.getString(zzjjVar.zze)));
        }
        return new C10713w(enumMap, i11, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    /* renamed from: i */
    public static Boolean m37646i(Bundle bundle) {
        zzjh zzjhVarM37192g;
        if (bundle == null || (zzjhVarM37192g = C10546l8.m37192g(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int iOrdinal = zzjhVarM37192g.ordinal();
        if (iOrdinal == 2) {
            return Boolean.FALSE;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return Boolean.TRUE;
    }

    /* renamed from: b */
    public final int m37647b() {
        return this.f32267a;
    }

    /* renamed from: c */
    public final zzjh m37648c() {
        zzjh zzjhVar = (zzjh) this.f32271e.get(zzjj.AD_USER_DATA);
        return zzjhVar == null ? zzjh.UNINITIALIZED : zzjhVar;
    }

    /* renamed from: d */
    public final boolean m37649d() {
        Iterator it = this.f32271e.values().iterator();
        while (it.hasNext()) {
            if (((zzjh) it.next()) != zzjh.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public final String m37650e() {
        return this.f32268b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10713w)) {
            return false;
        }
        C10713w c10713w = (C10713w) obj;
        if (this.f32268b.equalsIgnoreCase(c10713w.f32268b) && Objects.equals(this.f32269c, c10713w.f32269c)) {
            return Objects.equals(this.f32270d, c10713w.f32270d);
        }
        return false;
    }

    /* renamed from: f */
    public final Bundle m37651f() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f32271e.entrySet()) {
            String strM37194i = C10546l8.m37194i((zzjh) entry.getValue());
            if (strM37194i != null) {
                bundle.putString(((zzjj) entry.getKey()).zze, strM37194i);
            }
        }
        Boolean bool = this.f32269c;
        if (bool != null) {
            bundle.putString("is_dma_region", bool.toString());
        }
        String str = this.f32270d;
        if (str != null) {
            bundle.putString("cps_display_str", str);
        }
        return bundle;
    }

    public final int hashCode() {
        Boolean bool = this.f32269c;
        int i11 = bool == null ? 3 : true != bool.booleanValue() ? 13 : 7;
        String str = this.f32270d;
        return this.f32268b.hashCode() + (i11 * 29) + ((str == null ? 17 : str.hashCode()) * SecExceptionCode.SEC_ERROR_INIT_MEET_REVERSE_ERROR);
    }

    /* renamed from: j */
    public final Boolean m37652j() {
        return this.f32269c;
    }

    /* renamed from: k */
    public final String m37653k() {
        return this.f32270d;
    }

    /* renamed from: l */
    public final String m37654l() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f32267a);
        for (zzjj zzjjVar : zzji.DMA.zza()) {
            sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb2.append(C10546l8.m37196m((zzjh) this.f32271e.get(zzjjVar)));
        }
        return sb2.toString();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(C10546l8.m37189d(this.f32267a));
        for (zzjj zzjjVar : zzji.DMA.zza()) {
            sb2.append(",");
            sb2.append(zzjjVar.zze);
            sb2.append("=");
            zzjh zzjhVar = (zzjh) this.f32271e.get(zzjjVar);
            if (zzjhVar == null) {
                sb2.append("uninitialized");
            } else {
                int iOrdinal = zzjhVar.ordinal();
                if (iOrdinal == 0) {
                    sb2.append("uninitialized");
                } else if (iOrdinal == 1) {
                    sb2.append("eu_consent_policy");
                } else if (iOrdinal == 2) {
                    sb2.append("denied");
                } else if (iOrdinal == 3) {
                    sb2.append("granted");
                }
            }
        }
        Boolean bool = this.f32269c;
        if (bool != null) {
            sb2.append(",isDmaRegion=");
            sb2.append(bool);
        }
        String str = this.f32270d;
        if (str != null) {
            sb2.append(",cpsDisplayStr=");
            sb2.append(str);
        }
        return sb2.toString();
    }

    public C10713w(EnumMap enumMap, int i11, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(zzjj.class);
        this.f32271e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f32267a = i11;
        this.f32268b = m37654l();
        this.f32269c = bool;
        this.f32270d = str;
    }
}
