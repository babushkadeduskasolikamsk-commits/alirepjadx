package b00;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC8910d;
import com.google.android.gms.common.api.C8907a;
import d00.AbstractC13910m;

/* renamed from: b00.q2 */
/* loaded from: classes5.dex */
public final class C3197q2 implements AbstractC8910d.b, AbstractC8910d.c {

    /* renamed from: a */
    public final C8907a f11527a;

    /* renamed from: g */
    public final boolean f11528g;

    /* renamed from: h */
    public InterfaceC3201r2 f11529h;

    public C3197q2(C8907a c8907a, boolean z11) {
        this.f11527a = c8907a;
        this.f11528g = z11;
    }

    /* renamed from: a */
    public final void m14815a(InterfaceC3201r2 interfaceC3201r2) {
        this.f11529h = interfaceC3201r2;
    }

    /* renamed from: b */
    public final InterfaceC3201r2 m14816b() {
        AbstractC13910m.m49336m(this.f11529h, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        return this.f11529h;
    }

    @Override // b00.InterfaceC3146e
    public final void onConnected(Bundle bundle) {
        m14816b().onConnected(bundle);
    }

    @Override // b00.InterfaceC3178m
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        m14816b().mo14654u(connectionResult, this.f11527a, this.f11528g);
    }

    @Override // b00.InterfaceC3146e
    public final void onConnectionSuspended(int i11) {
        m14816b().onConnectionSuspended(i11);
    }
}
