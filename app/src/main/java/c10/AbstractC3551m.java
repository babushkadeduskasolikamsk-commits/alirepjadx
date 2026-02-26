package c10;

import d00.AbstractC13910m;

/* renamed from: c10.m */
/* loaded from: classes5.dex */
public abstract class AbstractC3551m {
    /* renamed from: a */
    public static int m15523a(int i11) {
        boolean z11;
        if (i11 == 100 || i11 == 102 || i11 == 104) {
            z11 = true;
        } else if (i11 == 105) {
            i11 = 105;
            z11 = true;
        } else {
            z11 = false;
        }
        AbstractC13910m.m49326c(z11, "priority %d must be a Priority.PRIORITY_* constant", Integer.valueOf(i11));
        return i11;
    }

    /* renamed from: b */
    public static String m15524b(int i11) {
        if (i11 == 100) {
            return "HIGH_ACCURACY";
        }
        if (i11 == 102) {
            return "BALANCED_POWER_ACCURACY";
        }
        if (i11 == 104) {
            return "LOW_POWER";
        }
        if (i11 == 105) {
            return "PASSIVE";
        }
        throw new IllegalArgumentException();
    }
}
