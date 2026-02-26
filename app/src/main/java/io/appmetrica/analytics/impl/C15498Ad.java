package io.appmetrica.analytics.impl;

import kotlin.NoWhenBranchMatchedException;

/* renamed from: io.appmetrica.analytics.impl.Ad */
/* loaded from: classes6.dex */
public final class C15498Ad {
    /* renamed from: a */
    public static final C16702x9 m53639a(C15498Ad c15498Ad, EnumC15594E9 enumC15594E9) {
        int i11;
        c15498Ad.getClass();
        C16702x9 c16702x9 = new C16702x9();
        int iOrdinal = enumC15594E9.ordinal();
        if (iOrdinal != 0) {
            i11 = 1;
            if (iOrdinal != 1) {
                i11 = 2;
                if (iOrdinal != 2) {
                    i11 = 3;
                    if (iOrdinal != 3) {
                        i11 = 4;
                        if (iOrdinal != 4) {
                            i11 = 5;
                            if (iOrdinal != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                    }
                }
            }
        } else {
            i11 = 0;
        }
        c16702x9.f48857a = i11;
        return c16702x9;
    }
}
