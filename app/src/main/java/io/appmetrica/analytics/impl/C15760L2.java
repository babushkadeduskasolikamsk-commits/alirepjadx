package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* renamed from: io.appmetrica.analytics.impl.L2 */
/* loaded from: classes6.dex */
public final class C15760L2 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16145b2 fromModel(@NonNull C15808N2 c15808n2) {
        C16145b2 c16145b2 = new C16145b2();
        EnumC15784M2 enumC15784M2 = c15808n2.f46572a;
        if (enumC15784M2 != null) {
            int iOrdinal = enumC15784M2.ordinal();
            if (iOrdinal == 0) {
                c16145b2.f47359a = 1;
            } else if (iOrdinal == 1) {
                c16145b2.f47359a = 2;
            } else if (iOrdinal == 2) {
                c16145b2.f47359a = 3;
            } else if (iOrdinal == 3) {
                c16145b2.f47359a = 4;
            } else if (iOrdinal == 4) {
                c16145b2.f47359a = 5;
            }
        }
        Boolean bool = c15808n2.f46573b;
        if (bool != null) {
            if (bool.booleanValue()) {
                c16145b2.f47360b = 1;
                return c16145b2;
            }
            c16145b2.f47360b = 0;
        }
        return c16145b2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15808N2 toModel(@NonNull C16145b2 c16145b2) {
        EnumC15784M2 enumC15784M2;
        int i11 = c16145b2.f47359a;
        Boolean bool = null;
        if (i11 == 1) {
            enumC15784M2 = EnumC15784M2.ACTIVE;
        } else if (i11 == 2) {
            enumC15784M2 = EnumC15784M2.WORKING_SET;
        } else if (i11 == 3) {
            enumC15784M2 = EnumC15784M2.FREQUENT;
        } else if (i11 != 4) {
            enumC15784M2 = i11 != 5 ? null : EnumC15784M2.RESTRICTED;
        } else {
            enumC15784M2 = EnumC15784M2.RARE;
        }
        int i12 = c16145b2.f47360b;
        if (i12 == 0) {
            bool = Boolean.FALSE;
        } else if (i12 == 1) {
            bool = Boolean.TRUE;
        }
        return new C15808N2(enumC15784M2, bool);
    }
}
