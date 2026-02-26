package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.QueryProductDetailsParams;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* renamed from: io.appmetrica.analytics.billingv6.impl.o */
/* loaded from: classes5.dex */
public final class C15441o extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ C15442p f45654a;

    /* renamed from: b */
    public final /* synthetic */ List f45655b;

    /* renamed from: c */
    public final /* synthetic */ C15437k f45656c;

    public C15441o(C15442p c15442p, List list, C15437k c15437k) {
        this.f45654a = c15442p;
        this.f45655b = list;
        this.f45656c = c15437k;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        if (!this.f45654a.f45658b.isReady()) {
            this.f45654a.f45659c.getWorkerExecutor().execute(new C15440n(this.f45654a, this.f45656c));
            return;
        }
        BillingClient billingClient = this.f45654a.f45658b;
        QueryProductDetailsParams.Builder builderNewBuilder = QueryProductDetailsParams.newBuilder();
        List list = this.f45655b;
        C15442p c15442p = this.f45654a;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(QueryProductDetailsParams.Product.newBuilder().setProductId((String) it.next()).setProductType(c15442p.f45660d).build());
        }
        billingClient.queryProductDetailsAsync(builderNewBuilder.setProductList(arrayList).build(), this.f45656c);
    }
}
