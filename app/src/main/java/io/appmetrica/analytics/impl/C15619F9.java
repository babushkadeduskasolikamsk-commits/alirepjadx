package io.appmetrica.analytics.impl;

import android.util.Base64;

/* renamed from: io.appmetrica.analytics.impl.F9 */
/* loaded from: classes6.dex */
public final class C15619F9 implements InterfaceC15543C8 {
    @Override // io.appmetrica.analytics.impl.InterfaceC15543C8
    /* renamed from: a */
    public final C16676w8 mo53704a(C15954T5 c15954t5) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15543C8
    /* renamed from: a */
    public final byte[] mo53705a(byte[] bArr) {
        try {
            return Base64.decode(bArr, 0);
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    /* renamed from: a */
    public final EnumC15593E8 m53801a() {
        return EnumC15593E8.EXTERNALLY_ENCRYPTED_EVENT_CRYPTER;
    }
}
