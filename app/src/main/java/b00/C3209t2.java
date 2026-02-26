package b00;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.locks.Lock;
import p315j$.util.Objects;

/* renamed from: b00.t2 */
/* loaded from: classes5.dex */
public final class C3209t2 implements InterfaceC3176l1 {

    /* renamed from: a */
    public final /* synthetic */ C3217v2 f11564a;

    public /* synthetic */ C3209t2(C3217v2 c3217v2, byte[] bArr) {
        Objects.requireNonNull(c3217v2);
        this.f11564a = c3217v2;
    }

    @Override // b00.InterfaceC3176l1
    /* renamed from: a */
    public final void mo14752a(Bundle bundle) {
        C3217v2 c3217v2 = this.f11564a;
        c3217v2.m14866y().lock();
        try {
            c3217v2.m14858q(bundle);
            c3217v2.m14861t(ConnectionResult.f28102e);
            c3217v2.m14856o();
        } finally {
            this.f11564a.m14866y().unlock();
        }
    }

    @Override // b00.InterfaceC3176l1
    /* renamed from: b */
    public final void mo14753b(ConnectionResult connectionResult) {
        C3217v2 c3217v2 = this.f11564a;
        c3217v2.m14866y().lock();
        try {
            c3217v2.m14861t(connectionResult);
            c3217v2.m14856o();
        } finally {
            this.f11564a.m14866y().unlock();
        }
    }

    @Override // b00.InterfaceC3176l1
    /* renamed from: c */
    public final void mo14754c(int i11, boolean z11) {
        Lock lockM14866y;
        C3217v2 c3217v2 = this.f11564a;
        c3217v2.m14866y().lock();
        try {
            if (c3217v2.m14864w() || c3217v2.m14862u() == null || !c3217v2.m14862u().m33989x0()) {
                c3217v2.m14865x(false);
                c3217v2.m14857p(i11, z11);
                lockM14866y = c3217v2.m14866y();
            } else {
                c3217v2.m14865x(true);
                c3217v2.m14860s().onConnectionSuspended(i11);
                lockM14866y = this.f11564a.m14866y();
            }
            lockM14866y.unlock();
        } catch (Throwable th2) {
            this.f11564a.m14866y().unlock();
            throw th2;
        }
    }
}
