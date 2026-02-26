package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.r5 */
/* loaded from: classes5.dex */
public abstract class AbstractC9504r5 {
    /* renamed from: a */
    public static void m35511a(String str, int i11, List list) {
        if (list.size() != i11) {
            throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", str, Integer.valueOf(i11), Integer.valueOf(list.size())));
        }
    }

    /* renamed from: b */
    public static void m35512b(String str, int i11, List list) {
        if (list.size() < i11) {
            throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", str, Integer.valueOf(i11), Integer.valueOf(list.size())));
        }
    }

    /* renamed from: c */
    public static void m35513c(String str, int i11, List list) {
        if (list.size() > i11) {
            throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", str, Integer.valueOf(i11), Integer.valueOf(list.size())));
        }
    }

    /* renamed from: d */
    public static boolean m35514d(InterfaceC9498r interfaceC9498r) {
        if (interfaceC9498r == null) {
            return false;
        }
        Double dMo34915d = interfaceC9498r.mo34915d();
        return !dMo34915d.isNaN() && dMo34915d.doubleValue() >= 0.0d && dMo34915d.equals(Double.valueOf(Math.floor(dMo34915d.doubleValue())));
    }

    /* renamed from: e */
    public static zzbk m35515e(String str) {
        zzbk zzbkVarZza = null;
        if (str != null && !str.isEmpty()) {
            zzbkVarZza = zzbk.zza(Integer.parseInt(str));
        }
        if (zzbkVarZza != null) {
            return zzbkVarZza;
        }
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", str));
    }

    /* renamed from: f */
    public static boolean m35516f(InterfaceC9498r interfaceC9498r, InterfaceC9498r interfaceC9498r2) {
        if (!interfaceC9498r.getClass().equals(interfaceC9498r2.getClass())) {
            return false;
        }
        if ((interfaceC9498r instanceof C9581w) || (interfaceC9498r instanceof C9464p)) {
            return true;
        }
        if (!(interfaceC9498r instanceof C9362j)) {
            return interfaceC9498r instanceof C9565v ? interfaceC9498r.mo34914c().equals(interfaceC9498r2.mo34914c()) : interfaceC9498r instanceof C9312g ? interfaceC9498r.mo34916e().equals(interfaceC9498r2.mo34916e()) : interfaceC9498r == interfaceC9498r2;
        }
        if (Double.isNaN(interfaceC9498r.mo34915d().doubleValue()) || Double.isNaN(interfaceC9498r2.mo34915d().doubleValue())) {
            return false;
        }
        return interfaceC9498r.mo34915d().equals(interfaceC9498r2.mo34915d());
    }

    /* renamed from: g */
    public static int m35517g(double d11) {
        if (Double.isNaN(d11) || Double.isInfinite(d11) || d11 == 0.0d) {
            return 0;
        }
        return (int) (((d11 > 0.0d ? 1 : -1) * Math.floor(Math.abs(d11))) % 4.294967296E9d);
    }

    /* renamed from: h */
    public static long m35518h(double d11) {
        return m35517g(d11) & 4294967295L;
    }

    /* renamed from: i */
    public static double m35519i(double d11) {
        if (Double.isNaN(d11)) {
            return 0.0d;
        }
        if (Double.isInfinite(d11) || d11 == 0.0d || d11 == 0.0d) {
            return d11;
        }
        return (d11 > 0.0d ? 1 : -1) * Math.floor(Math.abs(d11));
    }

    /* renamed from: j */
    public static Object m35520j(InterfaceC9498r interfaceC9498r) {
        if (InterfaceC9498r.f29285a0.equals(interfaceC9498r)) {
            return null;
        }
        if (InterfaceC9498r.f29284U.equals(interfaceC9498r)) {
            return "";
        }
        if (interfaceC9498r instanceof C9447o) {
            return m35521k((C9447o) interfaceC9498r);
        }
        if (!(interfaceC9498r instanceof C9295f)) {
            return !interfaceC9498r.mo34915d().isNaN() ? interfaceC9498r.mo34915d() : interfaceC9498r.mo34914c();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((C9295f) interfaceC9498r).iterator();
        while (it.hasNext()) {
            Object objM35520j = m35520j((InterfaceC9498r) it.next());
            if (objM35520j != null) {
                arrayList.add(objM35520j);
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    public static Map m35521k(C9447o c9447o) {
        HashMap map = new HashMap();
        for (String str : c9447o.m35269a()) {
            Object objM35520j = m35520j(c9447o.mo34913b(str));
            if (objM35520j != null) {
                map.put(str, objM35520j);
            }
        }
        return map;
    }

    /* renamed from: l */
    public static int m35522l(C9486q4 c9486q4) {
        int iM35517g = m35517g(c9486q4.m35427h("runtime.counter").mo34915d().doubleValue() + 1.0d);
        if (iM35517g > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        c9486q4.m35424e("runtime.counter", new C9362j(Double.valueOf(iM35517g)));
        return iM35517g;
    }
}
