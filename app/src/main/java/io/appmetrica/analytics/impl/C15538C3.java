package io.appmetrica.analytics.impl;

import android.util.Base64;
import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.C3 */
/* loaded from: classes6.dex */
public final class C15538C3 implements InterfaceC16591sn {

    /* renamed from: a */
    public final C15568D8 f45951a;

    public C15538C3() {
        this(new C15568D8());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16591sn
    @NonNull
    /* renamed from: a */
    public final byte[] mo53700a(@NonNull C15718J8 c15718j8, @NonNull C15798Mg c15798Mg) {
        byte[] bArrDecode = new byte[0];
        String str = c15718j8.f46319b;
        if (str != null) {
            try {
                bArrDecode = Base64.decode(str, 0);
            } catch (Throwable unused) {
            }
        }
        C15568D8 c15568d8 = this.f45951a;
        return ((InterfaceC15543C8) c15568d8.f45997a.m55208a(c15718j8.f46332o)).mo53705a(bArrDecode);
    }

    public C15538C3(C15568D8 c15568d8) {
        this.f45951a = c15568d8;
    }
}
