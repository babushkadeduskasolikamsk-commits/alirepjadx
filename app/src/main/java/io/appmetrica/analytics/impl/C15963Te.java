package io.appmetrica.analytics.impl;

import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* renamed from: io.appmetrica.analytics.impl.Te */
/* loaded from: classes6.dex */
public final class C15963Te extends C16353ja {
    public C15963Te(int i11) {
        super(i11);
    }

    @Override // io.appmetrica.analytics.impl.C16353ja
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int mo54292b(@Nullable C16092Z c16092z) {
        if (c16092z == null) {
            return 0;
        }
        return StringUtils.getUtf8BytesLength(c16092z.f47157b) + 12;
    }
}
