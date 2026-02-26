package b00;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC8910d;
import d00.AbstractC13910m;
import f10.InterfaceC14400e;
import p315j$.util.Objects;

/* renamed from: b00.l0 */
/* loaded from: classes5.dex */
public final class C3175l0 implements AbstractC8910d.b, AbstractC8910d.c {

    /* renamed from: a */
    public final /* synthetic */ C3183n0 f11466a;

    public /* synthetic */ C3175l0(C3183n0 c3183n0, byte[] bArr) {
        Objects.requireNonNull(c3183n0);
        this.f11466a = c3183n0;
    }

    @Override // b00.InterfaceC3146e
    public final void onConnected(Bundle bundle) {
        C3183n0 c3183n0 = this.f11466a;
        ((InterfaceC14400e) AbstractC13910m.m49335l(c3183n0.m14775E())).mo50773n(new BinderC3171k0(c3183n0));
    }

    @Override // b00.InterfaceC3178m
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        C3183n0 c3183n0 = this.f11466a;
        c3183n0.m14772B().lock();
        try {
            if (c3183n0.m14794w(connectionResult)) {
                c3183n0.m14793v();
                c3183n0.m14791t();
            } else {
                c3183n0.m14795x(connectionResult);
            }
            this.f11466a.m14772B().unlock();
        } catch (Throwable th2) {
            this.f11466a.m14772B().unlock();
            throw th2;
        }
    }

    @Override // b00.InterfaceC3146e
    public final void onConnectionSuspended(int i11) {
    }
}
