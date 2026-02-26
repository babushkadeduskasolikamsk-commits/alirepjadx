package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* renamed from: io.appmetrica.analytics.impl.Le */
/* loaded from: classes6.dex */
public final class C15772Le implements Converter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Integer fromModel(@NonNull EnumC15861P7 enumC15861P7) {
        int iOrdinal = enumC15861P7.ordinal();
        if (iOrdinal == 1) {
            return 1;
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? 0 : 2;
        }
        return 3;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final EnumC15861P7 toModel(@NonNull Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            return EnumC15861P7.f46652c;
        }
        if (iIntValue == 2) {
            return EnumC15861P7.f46654e;
        }
        if (iIntValue != 3) {
            return EnumC15861P7.f46651b;
        }
        return EnumC15861P7.f46653d;
    }
}
