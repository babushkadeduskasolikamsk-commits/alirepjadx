package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.InterfaceC10626q8;

/* renamed from: com.google.android.gms.internal.measurement.h3 */
/* loaded from: classes5.dex */
public final class BinderC9333h3 extends AbstractBinderC9247c2 {

    /* renamed from: a */
    public final InterfaceC10626q8 f29081a;

    public BinderC9333h3(InterfaceC10626q8 interfaceC10626q8) {
        this.f29081a = interfaceC10626q8;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9264d2
    /* renamed from: f */
    public final int mo34739f() {
        return System.identityHashCode(this.f29081a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9264d2
    /* renamed from: p */
    public final void mo34740p(String str, String str2, Bundle bundle, long j11) {
        this.f29081a.mo37464a(str, str2, bundle, j11);
    }
}
