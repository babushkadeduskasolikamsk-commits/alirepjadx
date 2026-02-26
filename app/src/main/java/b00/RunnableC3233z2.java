package b00;

import android.os.Bundle;
import p315j$.util.Objects;

/* renamed from: b00.z2 */
/* loaded from: classes5.dex */
public final class RunnableC3233z2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC3162i f11632a;

    /* renamed from: b */
    public final /* synthetic */ String f11633b;

    /* renamed from: c */
    public final /* synthetic */ C3132a3 f11634c;

    public RunnableC3233z2(C3132a3 c3132a3, AbstractC3162i abstractC3162i, String str) {
        this.f11632a = abstractC3162i;
        this.f11633b = str;
        Objects.requireNonNull(c3132a3);
        this.f11634c = c3132a3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        C3132a3 c3132a3 = this.f11634c;
        if (c3132a3.m14596k() > 0) {
            AbstractC3162i abstractC3162i = this.f11632a;
            if (c3132a3.m14597l() != null) {
                bundle = c3132a3.m14597l().getBundle(this.f11633b);
            } else {
                bundle = null;
            }
            abstractC3162i.mo14725f(bundle);
        }
        if (c3132a3.m14596k() >= 2) {
            this.f11632a.mo14729j();
        }
        if (c3132a3.m14596k() >= 3) {
            this.f11632a.mo14727h();
        }
        if (c3132a3.m14596k() >= 4) {
            this.f11632a.mo14730k();
        }
        if (c3132a3.m14596k() >= 5) {
            this.f11632a.m14726g();
        }
    }
}
