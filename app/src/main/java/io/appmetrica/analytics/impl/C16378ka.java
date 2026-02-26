package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* renamed from: io.appmetrica.analytics.impl.ka */
/* loaded from: classes6.dex */
public final class C16378ka extends C16353ja {
    public C16378ka(int i11, int i12) {
        this(i11, new C16403la(i12));
    }

    /* renamed from: a */
    public final int m55044a(@Nullable String str) {
        return StringUtils.getUTF8Bytes(str).length;
    }

    @Override // io.appmetrica.analytics.impl.C16353ja
    /* renamed from: b */
    public final int mo54292b(@Nullable Object obj) {
        return StringUtils.getUTF8Bytes((String) obj).length;
    }

    @VisibleForTesting
    public C16378ka(int i11, @NonNull C16403la c16403la) {
        super(i11, c16403la);
    }
}
