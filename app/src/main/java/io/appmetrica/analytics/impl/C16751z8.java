package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* renamed from: io.appmetrica.analytics.impl.z8 */
/* loaded from: classes6.dex */
public final class C16751z8 implements InterfaceC16591sn {

    /* renamed from: a */
    public final C15568D8 f48924a;

    public C16751z8() {
        this(new C15568D8());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16591sn
    @NonNull
    /* renamed from: a */
    public final byte[] mo53700a(@NonNull C15718J8 c15718j8, @NonNull C15798Mg c15798Mg) {
        String str = c15718j8.f46319b;
        return ((InterfaceC15543C8) this.f48924a.f45997a.m55208a(c15718j8.f46332o)).mo53705a(str != null ? StringUtils.getUTF8Bytes(str) : new byte[0]);
    }

    public C16751z8(C15568D8 c15568d8) {
        this.f48924a = c15568d8;
    }
}
