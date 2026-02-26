package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.billingv6.internal.BillingLibraryMonitor$onSessionResumed$1$runSafety$1;

/* renamed from: io.appmetrica.analytics.billingv6.impl.d */
/* loaded from: classes5.dex */
public final class C15430d implements BillingClientStateListener {

    /* renamed from: a */
    public final BillingConfig f45622a;

    /* renamed from: b */
    public final BillingClient f45623b;

    /* renamed from: c */
    public final UtilsProvider f45624c;

    /* renamed from: d */
    public final C15433g f45625d;

    public C15430d(BillingConfig billingConfig, BillingClient billingClient, BillingLibraryMonitor$onSessionResumed$1$runSafety$1 billingLibraryMonitor$onSessionResumed$1$runSafety$1, C15433g c15433g) {
        this.f45622a = billingConfig;
        this.f45623b = billingClient;
        this.f45624c = billingLibraryMonitor$onSessionResumed$1$runSafety$1;
        this.f45625d = c15433g;
    }

    public final void onBillingServiceDisconnected() {
    }

    public final void onBillingSetupFinished(BillingResult billingResult) {
        this.f45624c.getWorkerExecutor().execute(new C15427a(this, billingResult));
    }
}
