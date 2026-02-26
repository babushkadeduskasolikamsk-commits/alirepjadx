package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.W9 */
/* loaded from: classes6.dex */
public enum EnumC16030W9 {
    UNKNOWN(0),
    FIRST_OCCURRENCE(1),
    NON_FIRST_OCCURENCE(2);


    /* renamed from: a */
    public final int f47019a;

    EnumC16030W9(int i11) {
        this.f47019a = i11;
    }

    /* renamed from: a */
    public static EnumC16030W9 m54382a(Integer num) {
        if (num != null) {
            for (EnumC16030W9 enumC16030W9 : values()) {
                if (enumC16030W9.f47019a == num.intValue()) {
                    return enumC16030W9;
                }
            }
        }
        return UNKNOWN;
    }
}
