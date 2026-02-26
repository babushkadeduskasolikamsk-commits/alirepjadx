package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* renamed from: io.appmetrica.analytics.impl.im */
/* loaded from: classes6.dex */
public final class C16340im implements InterfaceC16591sn {
    @Override // io.appmetrica.analytics.impl.InterfaceC16591sn
    @NonNull
    /* renamed from: a */
    public final byte[] mo53700a(@NonNull C15718J8 c15718j8, @NonNull C15798Mg c15798Mg) {
        return !TextUtils.isEmpty(c15718j8.f46319b) ? StringUtils.getUTF8Bytes(c15718j8.f46319b) : new byte[0];
    }
}
