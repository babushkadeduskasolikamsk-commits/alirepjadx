package com.google.android.gms.internal.measurement;

import android.support.v4.media.AbstractC0272a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.measurement.ha */
/* loaded from: classes5.dex */
public final class C9340ha {

    /* renamed from: d */
    public static final C9340ha f29083d = new C9340ha(true);

    /* renamed from: a */
    public final AbstractC9291ec f29084a = new C9641zb();

    /* renamed from: b */
    public boolean f29085b;

    /* renamed from: c */
    public boolean f29086c;

    public C9340ha() {
    }

    /* renamed from: c */
    public static void m34994c(AbstractC9607x9 abstractC9607x9, zzos zzosVar, int i11, Object obj) {
        if (zzosVar == zzos.zzj) {
            InterfaceC9408lb interfaceC9408lb = (InterfaceC9408lb) obj;
            AbstractC9576va.m35844d(interfaceC9408lb);
            abstractC9607x9.mo36113i(i11, 3);
            interfaceC9408lb.mo35149d(abstractC9607x9);
            abstractC9607x9.mo36113i(i11, 4);
            return;
        }
        abstractC9607x9.mo36113i(i11, zzosVar.zzb());
        zzot zzotVar = zzot.INT;
        switch (zzosVar.ordinal()) {
            case 0:
                abstractC9607x9.mo36108A(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                abstractC9607x9.mo36129y(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                abstractC9607x9.mo36130z(((Long) obj).longValue());
                break;
            case 3:
                abstractC9607x9.mo36130z(((Long) obj).longValue());
                break;
            case 4:
                abstractC9607x9.mo36127w(((Integer) obj).intValue());
                break;
            case 5:
                abstractC9607x9.mo36108A(((Long) obj).longValue());
                break;
            case 6:
                abstractC9607x9.mo36129y(((Integer) obj).intValue());
                break;
            case 7:
                abstractC9607x9.mo36126v(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof zzlg)) {
                    abstractC9607x9.mo36110C((String) obj);
                    break;
                } else {
                    abstractC9607x9.mo36122r((zzlg) obj);
                    break;
                }
            case 9:
                ((InterfaceC9408lb) obj).mo35149d(abstractC9607x9);
                break;
            case 10:
                abstractC9607x9.mo36125u((InterfaceC9408lb) obj);
                break;
            case 11:
                if (!(obj instanceof zzlg)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC9607x9.mo36123s(bArr, 0, bArr.length);
                    break;
                } else {
                    abstractC9607x9.mo36122r((zzlg) obj);
                    break;
                }
            case 12:
                abstractC9607x9.mo36128x(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof InterfaceC9492qa)) {
                    abstractC9607x9.mo36127w(((Integer) obj).intValue());
                    break;
                } else {
                    abstractC9607x9.mo36127w(((InterfaceC9492qa) obj).zza());
                    break;
                }
            case 14:
                abstractC9607x9.mo36129y(((Integer) obj).intValue());
                break;
            case 15:
                abstractC9607x9.mo36108A(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                abstractC9607x9.mo36128x((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                abstractC9607x9.mo36130z((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    /* renamed from: d */
    public static int m34995d(zzos zzosVar, int i11, Object obj) {
        int iM36160E = AbstractC9607x9.m36160E(i11 << 3);
        if (zzosVar == zzos.zzj) {
            AbstractC9576va.m35844d((InterfaceC9408lb) obj);
            iM36160E += iM36160E;
        }
        return iM36160E + m34996e(zzosVar, obj);
    }

    /* renamed from: e */
    public static int m34996e(zzos zzosVar, Object obj) {
        int iZzc;
        int iM36160E;
        zzos zzosVar2 = zzos.zza;
        zzot zzotVar = zzot.INT;
        switch (zzosVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                Logger logger = AbstractC9607x9.f29379b;
                return 8;
            case 1:
                ((Float) obj).getClass();
                Logger logger2 = AbstractC9607x9.f29379b;
                return 4;
            case 2:
                return AbstractC9607x9.m36161a(((Long) obj).longValue());
            case 3:
                return AbstractC9607x9.m36161a(((Long) obj).longValue());
            case 4:
                return AbstractC9607x9.m36161a(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                Logger logger3 = AbstractC9607x9.f29379b;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                Logger logger4 = AbstractC9607x9.f29379b;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                Logger logger5 = AbstractC9607x9.f29379b;
                return 1;
            case 8:
                if (!(obj instanceof zzlg)) {
                    return AbstractC9607x9.m36162b((String) obj);
                }
                Logger logger6 = AbstractC9607x9.f29379b;
                iZzc = ((zzlg) obj).zzc();
                iM36160E = AbstractC9607x9.m36160E(iZzc);
                break;
            case 9:
                return ((InterfaceC9408lb) obj).mo35147a();
            case 10:
                return AbstractC9607x9.m36163c((InterfaceC9408lb) obj);
            case 11:
                if (!(obj instanceof zzlg)) {
                    Logger logger7 = AbstractC9607x9.f29379b;
                    iZzc = ((byte[]) obj).length;
                    iM36160E = AbstractC9607x9.m36160E(iZzc);
                    break;
                } else {
                    Logger logger8 = AbstractC9607x9.f29379b;
                    iZzc = ((zzlg) obj).zzc();
                    iM36160E = AbstractC9607x9.m36160E(iZzc);
                    break;
                }
            case 12:
                return AbstractC9607x9.m36160E(((Integer) obj).intValue());
            case 13:
                return obj instanceof InterfaceC9492qa ? AbstractC9607x9.m36161a(((InterfaceC9492qa) obj).zza()) : AbstractC9607x9.m36161a(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                Logger logger9 = AbstractC9607x9.f29379b;
                return 4;
            case 15:
                ((Long) obj).getClass();
                Logger logger10 = AbstractC9607x9.f29379b;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return AbstractC9607x9.m36160E((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return AbstractC9607x9.m36161a((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iM36160E + iZzc;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043 A[RETURN] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m34997f(com.google.android.gms.internal.measurement.InterfaceC9323ga r4, java.lang.Object r5) {
        /*
            com.google.android.gms.internal.measurement.zzos r0 = r4.zzb()
            java.nio.charset.Charset r1 = com.google.android.gms.internal.measurement.AbstractC9576va.f29355a
            r5.getClass()
            com.google.android.gms.internal.measurement.zzos r1 = com.google.android.gms.internal.measurement.zzos.zza
            com.google.android.gms.internal.measurement.zzot r1 = com.google.android.gms.internal.measurement.zzot.INT
            com.google.android.gms.internal.measurement.zzot r0 = r0.zza()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L3f;
                case 1: goto L3c;
                case 2: goto L39;
                case 3: goto L36;
                case 4: goto L33;
                case 5: goto L30;
                case 6: goto L27;
                case 7: goto L1e;
                case 8: goto L19;
                default: goto L18;
            }
        L18:
            goto L44
        L19:
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.InterfaceC9408lb
            if (r0 == 0) goto L44
            return
        L1e:
            boolean r0 = r5 instanceof java.lang.Integer
            if (r0 != 0) goto L26
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.InterfaceC9492qa
            if (r0 == 0) goto L44
        L26:
            return
        L27:
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.zzlg
            if (r0 != 0) goto L2f
            boolean r0 = r5 instanceof byte[]
            if (r0 == 0) goto L44
        L2f:
            return
        L30:
            boolean r0 = r5 instanceof java.lang.String
            goto L41
        L33:
            boolean r0 = r5 instanceof java.lang.Boolean
            goto L41
        L36:
            boolean r0 = r5 instanceof java.lang.Double
            goto L41
        L39:
            boolean r0 = r5 instanceof java.lang.Float
            goto L41
        L3c:
            boolean r0 = r5 instanceof java.lang.Long
            goto L41
        L3f:
            boolean r0 = r5 instanceof java.lang.Integer
        L41:
            if (r0 == 0) goto L44
            return
        L44:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r4.zza()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.google.android.gms.internal.measurement.zzos r4 = r4.zzb()
            com.google.android.gms.internal.measurement.zzot r4 = r4.zza()
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getName()
            r2 = 3
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r1
            r1 = 1
            r2[r1] = r4
            r4 = 2
            r2[r4] = r5
            java.lang.String r4 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r4 = java.lang.String.format(r4, r2)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C9340ha.m34997f(com.google.android.gms.internal.measurement.ga, java.lang.Object):void");
    }

    /* renamed from: a */
    public final void m34998a() {
        if (this.f29085b) {
            return;
        }
        AbstractC9291ec abstractC9291ec = this.f29084a;
        int iM34897c = abstractC9291ec.m34897c();
        for (int i11 = 0; i11 < iM34897c; i11++) {
            Object value = abstractC9291ec.m34898d(i11).getValue();
            if (value instanceof AbstractC9458oa) {
                ((AbstractC9458oa) value).m35340n();
            }
        }
        Iterator it = abstractC9291ec.m34899e().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof AbstractC9458oa) {
                ((AbstractC9458oa) value2).m35340n();
            }
        }
        abstractC9291ec.mo34895a();
        this.f29085b = true;
    }

    /* renamed from: b */
    public final void m34999b(InterfaceC9323ga interfaceC9323ga, Object obj) {
        if (!interfaceC9323ga.m34959d()) {
            m34997f(interfaceC9323ga, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i11 = 0; i11 < size; i11++) {
                Object obj2 = list.get(i11);
                m34997f(interfaceC9323ga, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        this.f29084a.put(interfaceC9323ga, obj);
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        C9340ha c9340ha = new C9340ha();
        AbstractC9291ec abstractC9291ec = this.f29084a;
        int iM34897c = abstractC9291ec.m34897c();
        for (int i11 = 0; i11 < iM34897c; i11++) {
            Map.Entry entryM34898d = abstractC9291ec.m34898d(i11);
            AbstractC0272a.m854a(((C9240bc) entryM34898d).m34788a());
            c9340ha.m34999b(null, entryM34898d.getValue());
        }
        for (Map.Entry entry : abstractC9291ec.m34899e()) {
            AbstractC0272a.m854a(entry.getKey());
            c9340ha.m34999b(null, entry.getValue());
        }
        c9340ha.f29086c = this.f29086c;
        return c9340ha;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C9340ha) {
            return this.f29084a.equals(((C9340ha) obj).f29084a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f29084a.hashCode();
    }

    public C9340ha(boolean z11) {
        m34998a();
        m34998a();
    }
}
