package com.google.android.gms.internal.auth;

import java.util.Comparator;
import kotlin.UByte;

/* renamed from: com.google.android.gms.internal.auth.d1 */
/* loaded from: classes5.dex */
public final class C8993d1 implements Comparator {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        zzee zzeeVar = (zzee) obj;
        zzee zzeeVar2 = (zzee) obj2;
        C8987c1 c8987c1 = new C8987c1(zzeeVar);
        C8987c1 c8987c12 = new C8987c1(zzeeVar2);
        while (c8987c1.hasNext() && c8987c12.hasNext()) {
            int iCompareTo = Integer.valueOf(c8987c1.zza() & UByte.MAX_VALUE).compareTo(Integer.valueOf(c8987c12.zza() & UByte.MAX_VALUE));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return Integer.valueOf(zzeeVar.zzd()).compareTo(Integer.valueOf(zzeeVar2.zzd()));
    }
}
