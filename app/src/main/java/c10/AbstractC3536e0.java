package c10;

import d00.AbstractC13910m;

/* renamed from: c10.e0 */
/* loaded from: classes5.dex */
public abstract class AbstractC3536e0 {
    /* renamed from: a */
    public static int m15512a(int i11) {
        boolean z11;
        if (i11 == 0 || i11 == 1) {
            z11 = true;
        } else if (i11 == 2) {
            i11 = 2;
            z11 = true;
        } else {
            z11 = false;
        }
        AbstractC13910m.m49326c(z11, "granularity %d must be a Granularity.GRANULARITY_* constant", Integer.valueOf(i11));
        return i11;
    }

    /* renamed from: b */
    public static String m15513b(int i11) {
        if (i11 == 0) {
            return "GRANULARITY_PERMISSION_LEVEL";
        }
        if (i11 == 1) {
            return "GRANULARITY_COARSE";
        }
        if (i11 == 2) {
            return "GRANULARITY_FINE";
        }
        throw new IllegalArgumentException();
    }
}
