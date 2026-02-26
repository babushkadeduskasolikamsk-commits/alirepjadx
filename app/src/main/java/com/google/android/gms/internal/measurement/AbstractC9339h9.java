package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.measurement.h9 */
/* loaded from: classes5.dex */
public abstract class AbstractC9339h9 implements InterfaceC9391kb {
    /* renamed from: f */
    public static void m34988f(List list, int i11) {
        int size = list.size() - i11;
        StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 26);
        sb2.append("Element at index ");
        sb2.append(size);
        sb2.append(" is null.");
        String string = sb2.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i11) {
                throw new NullPointerException(string);
            }
            list.remove(size2);
        }
    }

    /* renamed from: l */
    public static void m34989l(Iterable iterable, List list) {
        Charset charset = AbstractC9576va.f29355a;
        iterable.getClass();
        if (iterable instanceof InterfaceC9592wa) {
            List listZza = ((InterfaceC9592wa) iterable).zza();
            InterfaceC9592wa interfaceC9592wa = (InterfaceC9592wa) list;
            int size = list.size();
            for (Object obj : listZza) {
                if (obj == null) {
                    int size2 = interfaceC9592wa.size() - size;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(size2).length() + 26);
                    sb2.append("Element at index ");
                    sb2.append(size2);
                    sb2.append(" is null.");
                    String string = sb2.toString();
                    int size3 = interfaceC9592wa.size();
                    while (true) {
                        size3--;
                        if (size3 < size) {
                            throw new NullPointerException(string);
                        }
                        interfaceC9592wa.remove(size3);
                    }
                } else if (obj instanceof zzlg) {
                    interfaceC9592wa.zzb();
                } else if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    zzlg.zzh(bArr, 0, bArr.length);
                    interfaceC9592wa.zzb();
                } else {
                    interfaceC9592wa.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof InterfaceC9527sb) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size4 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size4);
            } else if (list instanceof C9561ub) {
                ((C9561ub) list).m35641f(list.size() + size4);
            }
        }
        int size5 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    m34988f(list, size5);
                }
                list.add(obj2);
            }
            return;
        }
        List list2 = (List) iterable;
        int size6 = list2.size();
        for (int i11 = 0; i11 < size6; i11++) {
            Object obj3 = list2.get(i11);
            if (obj3 == null) {
                m34988f(list, size5);
            }
            list.add(obj3);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9391kb
    /* renamed from: Y1 */
    public final /* synthetic */ InterfaceC9391kb mo34990Y1(byte[] bArr, C9255ca c9255ca) {
        return mo34992j(bArr, 0, bArr.length, c9255ca);
    }

    /* renamed from: h */
    public abstract AbstractC9339h9 mo34991h(byte[] bArr, int i11, int i12);

    /* renamed from: j */
    public abstract AbstractC9339h9 mo34992j(byte[] bArr, int i11, int i12, C9255ca c9255ca);

    @Override // com.google.android.gms.internal.measurement.InterfaceC9391kb
    /* renamed from: x0 */
    public final /* synthetic */ InterfaceC9391kb mo34993x0(byte[] bArr) {
        return mo34991h(bArr, 0, bArr.length);
    }
}
