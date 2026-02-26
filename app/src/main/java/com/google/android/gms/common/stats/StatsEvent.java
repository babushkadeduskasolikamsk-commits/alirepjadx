package com.google.android.gms.common.stats;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

@KeepForSdk
@Deprecated
/* loaded from: classes5.dex */
public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {
    /* renamed from: i */
    public abstract long mo34198i();

    /* renamed from: k */
    public abstract int mo34199k();

    /* renamed from: t */
    public abstract String mo34200t();

    public final String toString() {
        long jMo34198i = mo34198i();
        int iMo34199k = mo34199k();
        String strMo34200t = mo34200t();
        int length = String.valueOf(jMo34198i).length();
        StringBuilder sb2 = new StringBuilder(length + 1 + String.valueOf(iMo34199k).length() + 3 + strMo34200t.length());
        sb2.append(jMo34198i);
        sb2.append("\t");
        sb2.append(iMo34199k);
        sb2.append("\t-1");
        sb2.append(strMo34200t);
        return sb2.toString();
    }
}
