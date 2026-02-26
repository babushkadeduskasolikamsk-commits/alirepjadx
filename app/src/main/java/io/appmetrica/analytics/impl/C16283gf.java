package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.gf */
/* loaded from: classes6.dex */
public final class C16283gf implements InterfaceC16591sn, InterfaceC16651v8 {
    @Override // io.appmetrica.analytics.impl.InterfaceC16651v8
    /* renamed from: a */
    public final int mo54884a(@NonNull EnumC15593E8 enumC15593E8) {
        return 2;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16591sn
    @NonNull
    /* renamed from: a */
    public final byte[] mo53700a(@NonNull C15718J8 c15718j8, @NonNull C15798Mg c15798Mg) {
        return TextUtils.isEmpty(c15718j8.f46319b) ? new byte[0] : Base64.decode(c15718j8.f46319b, 0);
    }
}
