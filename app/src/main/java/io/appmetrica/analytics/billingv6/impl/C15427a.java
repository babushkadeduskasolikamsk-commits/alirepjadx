package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import kotlin.collections.CollectionsKt;

/* renamed from: io.appmetrica.analytics.billingv6.impl.a */
/* loaded from: classes5.dex */
public final class C15427a extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ C15430d f45615a;

    /* renamed from: b */
    public final /* synthetic */ BillingResult f45616b;

    public C15427a(C15430d c15430d, BillingResult billingResult) {
        this.f45615a = c15430d;
        this.f45616b = billingResult;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C15430d c15430d = this.f45615a;
        BillingResult billingResult = this.f45616b;
        c15430d.getClass();
        if (billingResult.getResponseCode() != 0) {
            return;
        }
        for (String str : CollectionsKt.listOf((Object[]) new String[]{"inapp", "subs"})) {
            BillingConfig billingConfig = c15430d.f45622a;
            BillingClient billingClient = c15430d.f45623b;
            UtilsProvider utilsProvider = c15430d.f45624c;
            C15433g c15433g = c15430d.f45625d;
            C15442p c15442p = new C15442p(billingConfig, billingClient, utilsProvider, str, c15433g);
            c15433g.f45632c.add(c15442p);
            c15430d.f45624c.getUiExecutor().execute(new C15429c(c15430d, str, c15442p));
        }
    }
}
