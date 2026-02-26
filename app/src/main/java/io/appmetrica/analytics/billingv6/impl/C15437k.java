package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetailsResponseListener;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: io.appmetrica.analytics.billingv6.impl.k */
/* loaded from: classes5.dex */
public final class C15437k implements ProductDetailsResponseListener {

    /* renamed from: a */
    public final String f45640a;

    /* renamed from: b */
    public final BillingClient f45641b;

    /* renamed from: c */
    public final UtilsProvider f45642c;

    /* renamed from: d */
    public final Function0 f45643d;

    /* renamed from: e */
    public final List f45644e;

    /* renamed from: f */
    public final C15433g f45645f;

    public C15437k(String str, BillingClient billingClient, UtilsProvider utilsProvider, C15439m c15439m, List list, C15433g c15433g) {
        this.f45640a = str;
        this.f45641b = billingClient;
        this.f45642c = utilsProvider;
        this.f45643d = c15439m;
        this.f45644e = list;
        this.f45645f = c15433g;
    }

    public final void onProductDetailsResponse(BillingResult billingResult, List list) {
        this.f45642c.getWorkerExecutor().execute(new C15434h(this, billingResult, list));
    }
}
