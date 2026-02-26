package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.internal.p305io.Base64Utils;

/* renamed from: io.appmetrica.analytics.impl.Om */
/* loaded from: classes6.dex */
public final class C15852Om implements InterfaceC16591sn {

    /* renamed from: a */
    public final C15568D8 f46645a;

    public C15852Om() {
        this(new C15568D8());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16591sn
    @NonNull
    /* renamed from: a */
    public final byte[] mo53700a(@NonNull C15718J8 c15718j8, @NonNull C15798Mg c15798Mg) {
        byte[] bArrDecompressBase64GzipAsBytes = new byte[0];
        try {
            bArrDecompressBase64GzipAsBytes = Base64Utils.decompressBase64GzipAsBytes(c15718j8.f46319b);
        } catch (Throwable unused) {
        }
        byte[] bArrMo53705a = ((InterfaceC15543C8) this.f46645a.f45997a.m55208a(c15718j8.f46332o)).mo53705a(bArrDecompressBase64GzipAsBytes);
        return bArrMo53705a == null ? new byte[0] : bArrMo53705a;
    }

    public C15852Om(C15568D8 c15568d8) {
        this.f46645a = c15568d8;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public final C15568D8 m54134a() {
        return this.f46645a;
    }
}
