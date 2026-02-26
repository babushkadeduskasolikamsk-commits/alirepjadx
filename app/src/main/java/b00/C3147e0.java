package b00;

import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C8907a;
import d00.AbstractC13880c;
import d00.AbstractC13910m;
import java.lang.ref.WeakReference;

/* renamed from: b00.e0 */
/* loaded from: classes5.dex */
public final class C3147e0 implements AbstractC13880c.c {

    /* renamed from: a */
    public final WeakReference f11400a;

    /* renamed from: b */
    public final C8907a f11401b;

    /* renamed from: c */
    public final boolean f11402c;

    public C3147e0(C3183n0 c3183n0, C8907a c8907a, boolean z11) {
        this.f11400a = new WeakReference(c3183n0);
        this.f11401b = c8907a;
        this.f11402c = z11;
    }

    @Override // d00.AbstractC13880c.c
    /* renamed from: a */
    public final void mo14664a(ConnectionResult connectionResult) {
        C3183n0 c3183n0 = (C3183n0) this.f11400a.get();
        if (c3183n0 == null) {
            return;
        }
        AbstractC13910m.m49340q(Looper.myLooper() == c3183n0.m14771A().f11605s.mo14733i(), "onReportServiceBinding must be called on the GoogleApiClient handler thread");
        c3183n0.m14772B().lock();
        try {
            if (c3183n0.m14797z(0)) {
                if (!connectionResult.m33989x0()) {
                    c3183n0.m14792u(connectionResult, this.f11401b, this.f11402c);
                }
                if (c3183n0.m14789r()) {
                    c3183n0.m14791t();
                }
            }
        } finally {
            c3183n0.m14772B().unlock();
        }
    }

    /* renamed from: b */
    public final /* synthetic */ boolean m14665b() {
        return this.f11402c;
    }
}
