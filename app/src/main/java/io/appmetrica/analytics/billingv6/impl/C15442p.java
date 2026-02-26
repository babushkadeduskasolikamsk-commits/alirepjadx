package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PurchaseHistoryResponseListener;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import java.util.List;

/* renamed from: io.appmetrica.analytics.billingv6.impl.p */
/* loaded from: classes5.dex */
public final class C15442p implements PurchaseHistoryResponseListener {

    /* renamed from: a */
    public final BillingConfig f45657a;

    /* renamed from: b */
    public final BillingClient f45658b;

    /* renamed from: c */
    public final UtilsProvider f45659c;

    /* renamed from: d */
    public final String f45660d;

    /* renamed from: e */
    public final C15433g f45661e;

    public C15442p(BillingConfig billingConfig, BillingClient billingClient, UtilsProvider utilsProvider, String str, C15433g c15433g) {
        this.f45657a = billingConfig;
        this.f45658b = billingClient;
        this.f45659c = utilsProvider;
        this.f45660d = str;
        this.f45661e = c15433g;
    }

    public final void onPurchaseHistoryResponse(BillingResult billingResult, List list) {
        this.f45659c.getWorkerExecutor().execute(new C15438l(this, billingResult, list));
    }
}
