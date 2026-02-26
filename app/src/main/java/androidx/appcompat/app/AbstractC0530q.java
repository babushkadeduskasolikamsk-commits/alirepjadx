package androidx.appcompat.app;

import androidx.core.os.C1591i;
import java.util.LinkedHashSet;
import java.util.Locale;

/* renamed from: androidx.appcompat.app.q */
/* loaded from: classes3.dex */
public abstract class AbstractC0530q {
    /* renamed from: a */
    public static C1591i m1575a(C1591i c1591i, C1591i c1591i2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i11 = 0;
        while (i11 < c1591i.m7089g() + c1591i2.m7089g()) {
            Locale localeM7087d = i11 < c1591i.m7089g() ? c1591i.m7087d(i11) : c1591i2.m7087d(i11 - c1591i.m7089g());
            if (localeM7087d != null) {
                linkedHashSet.add(localeM7087d);
            }
            i11++;
        }
        return C1591i.m7082a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    /* renamed from: b */
    public static C1591i m1576b(C1591i c1591i, C1591i c1591i2) {
        return (c1591i == null || c1591i.m7088f()) ? C1591i.m7085e() : m1575a(c1591i, c1591i2);
    }
}
