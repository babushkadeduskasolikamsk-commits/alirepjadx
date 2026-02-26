package com.google.android.gms.measurement.internal;

import java.util.EnumMap;

/* renamed from: com.google.android.gms.measurement.internal.l */
/* loaded from: classes.dex */
public final class C10537l {

    /* renamed from: a */
    public final EnumMap f31892a;

    public C10537l() {
        this.f31892a = new EnumMap(zzjj.class);
    }

    /* renamed from: d */
    public static C10537l m37171d(String str) {
        EnumMap enumMap = new EnumMap(zzjj.class);
        if (str.length() >= zzjj.values().length) {
            int i11 = 0;
            if (str.charAt(0) == '1') {
                zzjj[] zzjjVarArrValues = zzjj.values();
                int length = zzjjVarArrValues.length;
                int i12 = 1;
                while (i11 < length) {
                    enumMap.put((EnumMap) zzjjVarArrValues[i11], (zzjj) zzam.zza(str.charAt(i12)));
                    i11++;
                    i12++;
                }
                return new C10537l(enumMap);
            }
        }
        return new C10537l();
    }

    /* renamed from: a */
    public final zzam m37172a(zzjj zzjjVar) {
        zzam zzamVar = (zzam) this.f31892a.get(zzjjVar);
        return zzamVar == null ? zzam.UNSET : zzamVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37173b(com.google.android.gms.measurement.internal.zzjj r3, int r4) {
        /*
            r2 = this;
            com.google.android.gms.measurement.internal.zzam r0 = com.google.android.gms.measurement.internal.zzam.UNSET
            r1 = -30
            if (r4 == r1) goto L1e
            r1 = -20
            if (r4 == r1) goto L1b
            r1 = -10
            if (r4 == r1) goto L18
            if (r4 == 0) goto L1b
            r1 = 30
            if (r4 == r1) goto L15
            goto L20
        L15:
            com.google.android.gms.measurement.internal.zzam r0 = com.google.android.gms.measurement.internal.zzam.INITIALIZATION
            goto L20
        L18:
            com.google.android.gms.measurement.internal.zzam r0 = com.google.android.gms.measurement.internal.zzam.MANIFEST
            goto L20
        L1b:
            com.google.android.gms.measurement.internal.zzam r0 = com.google.android.gms.measurement.internal.zzam.API
            goto L20
        L1e:
            com.google.android.gms.measurement.internal.zzam r0 = com.google.android.gms.measurement.internal.zzam.TCF
        L20:
            java.util.EnumMap r4 = r2.f31892a
            r4.put(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10537l.m37173b(com.google.android.gms.measurement.internal.zzjj, int):void");
    }

    /* renamed from: c */
    public final void m37174c(zzjj zzjjVar, zzam zzamVar) {
        this.f31892a.put((EnumMap) zzjjVar, (zzjj) zzamVar);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("1");
        for (zzjj zzjjVar : zzjj.values()) {
            zzam zzamVar = (zzam) this.f31892a.get(zzjjVar);
            if (zzamVar == null) {
                zzamVar = zzam.UNSET;
            }
            sb2.append(zzamVar.zzb());
        }
        return sb2.toString();
    }

    public C10537l(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(zzjj.class);
        this.f31892a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
