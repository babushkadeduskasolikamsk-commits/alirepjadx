package b00;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.common.api.internal.AbstractC8917a;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: b00.o0 */
/* loaded from: classes5.dex */
public final class C3187o0 implements InterfaceC3207t0 {

    /* renamed from: a */
    public final C3219w0 f11511a;

    public C3187o0(C3219w0 c3219w0) {
        this.f11511a = c3219w0;
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: a */
    public final boolean mo14611a() {
        return true;
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: b */
    public final void mo14612b() throws Throwable {
        this.f11511a.m14869h();
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: c */
    public final AbstractC8917a mo14613c(AbstractC8917a abstractC8917a) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: e */
    public final void mo14615e() {
        C3219w0 c3219w0 = this.f11511a;
        Iterator it = c3219w0.f11597k.values().iterator();
        while (it.hasNext()) {
            ((C8907a.f) it.next()).disconnect();
        }
        c3219w0.f11605s.f11549p = Collections.EMPTY_SET;
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: d */
    public final void mo14614d(Bundle bundle) {
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: f */
    public final void mo14616f(int i11) {
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: g */
    public final void mo14617g(ConnectionResult connectionResult, C8907a c8907a, boolean z11) {
    }
}
