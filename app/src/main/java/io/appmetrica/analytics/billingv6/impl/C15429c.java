package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.QueryPurchaseHistoryParams;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.billingv6.impl.c */
/* loaded from: classes5.dex */
public final class C15429c extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ C15430d f45619a;

    /* renamed from: b */
    public final /* synthetic */ String f45620b;

    /* renamed from: c */
    public final /* synthetic */ C15442p f45621c;

    public C15429c(C15430d c15430d, String str, C15442p c15442p) {
        this.f45619a = c15430d;
        this.f45620b = str;
        this.f45621c = c15442p;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        if (this.f45619a.f45623b.isReady()) {
            this.f45619a.f45623b.queryPurchaseHistoryAsync(QueryPurchaseHistoryParams.newBuilder().setProductType(this.f45620b).build(), this.f45621c);
        } else {
            this.f45619a.f45624c.getWorkerExecutor().execute(new C15428b(this.f45619a, this.f45621c));
        }
    }
}
