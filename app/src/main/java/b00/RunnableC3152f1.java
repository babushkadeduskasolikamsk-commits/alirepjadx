package b00;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import p315j$.util.Objects;

/* renamed from: b00.f1 */
/* loaded from: classes5.dex */
public final class RunnableC3152f1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ConnectionResult f11428a;

    /* renamed from: b */
    public final /* synthetic */ C3156g1 f11429b;

    public RunnableC3152f1(C3156g1 c3156g1, ConnectionResult connectionResult) {
        this.f11428a = connectionResult;
        Objects.requireNonNull(c3156g1);
        this.f11429b = c3156g1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3156g1 c3156g1 = this.f11429b;
        C3144d1 c3144d1 = (C3144d1) c3156g1.f11437f.m14682d().get(c3156g1.m14712g());
        if (c3144d1 == null) {
            return;
        }
        if (!this.f11428a.m33989x0()) {
            c3144d1.m14650q(this.f11428a, null);
            return;
        }
        c3156g1.m14713h(true);
        if (c3156g1.m14711f().mo34030k()) {
            c3156g1.m14710e();
            return;
        }
        try {
            c3156g1.m14711f().m34032m(null, c3156g1.m14711f().mo34031l());
        } catch (SecurityException e11) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e11);
            this.f11429b.m14711f().mo34025e("Failed to get service from broker.");
            c3144d1.m14650q(new ConnectionResult(10), null);
        }
    }
}
