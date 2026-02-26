package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.measurement.internal.l8 */
/* loaded from: classes5.dex */
public final class C10546l8 {

    /* renamed from: c */
    public static final C10546l8 f31906c = new C10546l8(null, null, 100);

    /* renamed from: a */
    public final EnumMap f31907a;

    /* renamed from: b */
    public final int f31908b;

    public C10546l8(Boolean bool, Boolean bool2, int i11) {
        EnumMap enumMap = new EnumMap(zzjj.class);
        this.f31907a = enumMap;
        enumMap.put((EnumMap) zzjj.AD_STORAGE, (zzjj) m37193h(null));
        enumMap.put((EnumMap) zzjj.ANALYTICS_STORAGE, (zzjj) m37193h(null));
        this.f31908b = i11;
    }

    /* renamed from: a */
    public static C10546l8 m37188a(zzjh zzjhVar, zzjh zzjhVar2, int i11) {
        EnumMap enumMap = new EnumMap(zzjj.class);
        enumMap.put((EnumMap) zzjj.AD_STORAGE, (zzjj) zzjhVar);
        enumMap.put((EnumMap) zzjj.ANALYTICS_STORAGE, (zzjj) zzjhVar2);
        return new C10546l8(enumMap, -10);
    }

    /* renamed from: d */
    public static String m37189d(int i11) {
        return i11 != -30 ? i11 != -20 ? i11 != -10 ? i11 != 0 ? i11 != 30 ? i11 != 90 ? i11 != 100 ? "OTHER" : "UNKNOWN" : "REMOTE_CONFIG" : "1P_INIT" : "1P_API" : "MANIFEST" : "API" : "TCF";
    }

    /* renamed from: e */
    public static C10546l8 m37190e(Bundle bundle, int i11) {
        if (bundle == null) {
            return new C10546l8(null, null, i11);
        }
        EnumMap enumMap = new EnumMap(zzjj.class);
        for (zzjj zzjjVar : zzji.STORAGE.zzb()) {
            enumMap.put((EnumMap) zzjjVar, (zzjj) m37192g(bundle.getString(zzjjVar.zze)));
        }
        return new C10546l8(enumMap, i11);
    }

    /* renamed from: f */
    public static C10546l8 m37191f(String str, int i11) {
        EnumMap enumMap = new EnumMap(zzjj.class);
        zzjj[] zzjjVarArrZza = zzji.STORAGE.zza();
        for (int i12 = 0; i12 < zzjjVarArrZza.length; i12++) {
            String str2 = str == null ? "" : str;
            zzjj zzjjVar = zzjjVarArrZza[i12];
            int i13 = i12 + 2;
            if (i13 < str2.length()) {
                enumMap.put((EnumMap) zzjjVar, (zzjj) m37195j(str2.charAt(i13)));
            } else {
                enumMap.put((EnumMap) zzjjVar, (zzjj) zzjh.UNINITIALIZED);
            }
        }
        return new C10546l8(enumMap, i11);
    }

    /* renamed from: g */
    public static zzjh m37192g(String str) {
        return str == null ? zzjh.UNINITIALIZED : str.equals("granted") ? zzjh.GRANTED : str.equals("denied") ? zzjh.DENIED : zzjh.UNINITIALIZED;
    }

    /* renamed from: h */
    public static zzjh m37193h(Boolean bool) {
        return bool == null ? zzjh.UNINITIALIZED : bool.booleanValue() ? zzjh.GRANTED : zzjh.DENIED;
    }

    /* renamed from: i */
    public static String m37194i(zzjh zzjhVar) {
        int iOrdinal = zzjhVar.ordinal();
        if (iOrdinal == 2) {
            return "denied";
        }
        if (iOrdinal != 3) {
            return null;
        }
        return "granted";
    }

    /* renamed from: j */
    public static zzjh m37195j(char c11) {
        return c11 != '+' ? c11 != '0' ? c11 != '1' ? zzjh.UNINITIALIZED : zzjh.GRANTED : zzjh.DENIED : zzjh.POLICY;
    }

    /* renamed from: m */
    public static char m37196m(zzjh zzjhVar) {
        if (zzjhVar == null) {
            return '-';
        }
        int iOrdinal = zzjhVar.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? '-' : '1';
        }
        return '0';
    }

    /* renamed from: u */
    public static boolean m37197u(int i11, int i12) {
        int i13 = -30;
        if (i11 == -20) {
            if (i12 == -30) {
                return true;
            }
            i11 = -20;
        }
        if (i11 != -30) {
            i13 = i11;
        } else if (i12 == -20) {
            return true;
        }
        return i13 == i12 || i11 < i12;
    }

    /* renamed from: b */
    public final int m37198b() {
        return this.f31908b;
    }

    /* renamed from: c */
    public final boolean m37199c() {
        Iterator it = this.f31907a.values().iterator();
        while (it.hasNext()) {
            if (((zzjh) it.next()) != zzjh.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10546l8)) {
            return false;
        }
        C10546l8 c10546l8 = (C10546l8) obj;
        for (zzjj zzjjVar : zzji.STORAGE.zzb()) {
            if (this.f31907a.get(zzjjVar) != c10546l8.f31907a.get(zzjjVar)) {
                return false;
            }
        }
        return this.f31908b == c10546l8.f31908b;
    }

    public final int hashCode() {
        Iterator it = this.f31907a.values().iterator();
        int iHashCode = this.f31908b * 17;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((zzjh) it.next()).hashCode();
        }
        return iHashCode;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m37200k() {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "G1"
            r0.<init>(r1)
            com.google.android.gms.measurement.internal.zzji r1 = com.google.android.gms.measurement.internal.zzji.STORAGE
            com.google.android.gms.measurement.internal.zzjj[] r1 = r1.zza()
            int r2 = r1.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L3a
            r4 = r1[r3]
            java.util.EnumMap r5 = r7.f31907a
            java.lang.Object r4 = r5.get(r4)
            com.google.android.gms.measurement.internal.zzjh r4 = (com.google.android.gms.measurement.internal.zzjh) r4
            r5 = 45
            if (r4 == 0) goto L34
            int r4 = r4.ordinal()
            if (r4 == 0) goto L34
            r6 = 1
            if (r4 == r6) goto L32
            r6 = 2
            if (r4 == r6) goto L2f
            r6 = 3
            if (r4 == r6) goto L32
            goto L34
        L2f:
            r5 = 48
            goto L34
        L32:
            r5 = 49
        L34:
            r0.append(r5)
            int r3 = r3 + 1
            goto Lf
        L3a:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10546l8.m37200k():java.lang.String");
    }

    /* renamed from: l */
    public final String m37201l() {
        StringBuilder sb2 = new StringBuilder("G1");
        for (zzjj zzjjVar : zzji.STORAGE.zza()) {
            sb2.append(m37196m((zzjh) this.f31907a.get(zzjjVar)));
        }
        return sb2.toString();
    }

    /* renamed from: n */
    public final Bundle m37202n() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f31907a.entrySet()) {
            String strM37194i = m37194i((zzjh) entry.getValue());
            if (strM37194i != null) {
                bundle.putString(((zzjj) entry.getKey()).zze, strM37194i);
            }
        }
        return bundle;
    }

    /* renamed from: o */
    public final boolean m37203o(zzjj zzjjVar) {
        return ((zzjh) this.f31907a.get(zzjjVar)) != zzjh.DENIED;
    }

    /* renamed from: p */
    public final zzjh m37204p() {
        zzjh zzjhVar = (zzjh) this.f31907a.get(zzjj.AD_STORAGE);
        return zzjhVar == null ? zzjh.UNINITIALIZED : zzjhVar;
    }

    /* renamed from: q */
    public final zzjh m37205q() {
        zzjh zzjhVar = (zzjh) this.f31907a.get(zzjj.ANALYTICS_STORAGE);
        return zzjhVar == null ? zzjh.UNINITIALIZED : zzjhVar;
    }

    /* renamed from: r */
    public final boolean m37206r(C10546l8 c10546l8) {
        EnumMap enumMap = this.f31907a;
        for (zzjj zzjjVar : (zzjj[]) enumMap.keySet().toArray(new zzjj[0])) {
            zzjh zzjhVar = (zzjh) enumMap.get(zzjjVar);
            zzjh zzjhVar2 = (zzjh) c10546l8.f31907a.get(zzjjVar);
            zzjh zzjhVar3 = zzjh.DENIED;
            if (zzjhVar == zzjhVar3 && zzjhVar2 != zzjhVar3) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.C10546l8 m37207s(com.google.android.gms.measurement.internal.C10546l8 r9) {
        /*
            r8 = this;
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<com.google.android.gms.measurement.internal.zzjj> r1 = com.google.android.gms.measurement.internal.zzjj.class
            r0.<init>(r1)
            com.google.android.gms.measurement.internal.zzji r1 = com.google.android.gms.measurement.internal.zzji.STORAGE
            com.google.android.gms.measurement.internal.zzjj[] r1 = r1.zzb()
            int r2 = r1.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L4a
            r4 = r1[r3]
            java.util.EnumMap r5 = r8.f31907a
            java.lang.Object r5 = r5.get(r4)
            com.google.android.gms.measurement.internal.zzjh r5 = (com.google.android.gms.measurement.internal.zzjh) r5
            java.util.EnumMap r6 = r9.f31907a
            java.lang.Object r6 = r6.get(r4)
            com.google.android.gms.measurement.internal.zzjh r6 = (com.google.android.gms.measurement.internal.zzjh) r6
            if (r5 != 0) goto L26
            goto L33
        L26:
            if (r6 == 0) goto L42
            com.google.android.gms.measurement.internal.zzjh r7 = com.google.android.gms.measurement.internal.zzjh.UNINITIALIZED
            if (r5 != r7) goto L2d
            goto L33
        L2d:
            if (r6 == r7) goto L42
            com.google.android.gms.measurement.internal.zzjh r7 = com.google.android.gms.measurement.internal.zzjh.POLICY
            if (r5 != r7) goto L35
        L33:
            r5 = r6
            goto L42
        L35:
            if (r6 == r7) goto L42
            com.google.android.gms.measurement.internal.zzjh r7 = com.google.android.gms.measurement.internal.zzjh.DENIED
            if (r5 == r7) goto L41
            if (r6 != r7) goto L3e
            goto L41
        L3e:
            com.google.android.gms.measurement.internal.zzjh r5 = com.google.android.gms.measurement.internal.zzjh.GRANTED
            goto L42
        L41:
            r5 = r7
        L42:
            if (r5 == 0) goto L47
            r0.put(r4, r5)
        L47:
            int r3 = r3 + 1
            goto Lf
        L4a:
            com.google.android.gms.measurement.internal.l8 r9 = new com.google.android.gms.measurement.internal.l8
            r1 = 100
            r9.<init>(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10546l8.m37207s(com.google.android.gms.measurement.internal.l8):com.google.android.gms.measurement.internal.l8");
    }

    /* renamed from: t */
    public final C10546l8 m37208t(C10546l8 c10546l8) {
        EnumMap enumMap = new EnumMap(zzjj.class);
        for (zzjj zzjjVar : zzji.STORAGE.zzb()) {
            zzjh zzjhVar = (zzjh) this.f31907a.get(zzjjVar);
            if (zzjhVar == zzjh.UNINITIALIZED) {
                zzjhVar = (zzjh) c10546l8.f31907a.get(zzjjVar);
            }
            if (zzjhVar != null) {
                enumMap.put((EnumMap) zzjjVar, (zzjj) zzjhVar);
            }
        }
        return new C10546l8(enumMap, this.f31908b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(m37189d(this.f31908b));
        for (zzjj zzjjVar : zzji.STORAGE.zzb()) {
            sb2.append(",");
            sb2.append(zzjjVar.zze);
            sb2.append("=");
            zzjh zzjhVar = (zzjh) this.f31907a.get(zzjjVar);
            if (zzjhVar == null) {
                zzjhVar = zzjh.UNINITIALIZED;
            }
            sb2.append(zzjhVar);
        }
        return sb2.toString();
    }

    public C10546l8(EnumMap enumMap, int i11) {
        EnumMap enumMap2 = new EnumMap(zzjj.class);
        this.f31907a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f31908b = i11;
    }
}
