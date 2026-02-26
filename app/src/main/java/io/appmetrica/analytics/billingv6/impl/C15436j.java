package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.QueryPurchasesParams;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.billingv6.impl.j */
/* loaded from: classes5.dex */
public final class C15436j extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ C15437k f45638a;

    /* renamed from: b */
    public final /* synthetic */ C15444r f45639b;

    public C15436j(C15437k c15437k, C15444r c15444r) {
        this.f45638a = c15437k;
        this.f45639b = c15444r;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        if (this.f45638a.f45641b.isReady()) {
            this.f45638a.f45641b.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(this.f45638a.f45640a).build(), this.f45639b);
        } else {
            this.f45638a.f45642c.getWorkerExecutor().execute(new C15435i(this.f45638a, this.f45639b));
        }
    }
}
