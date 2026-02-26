package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.billingv6.internal.BillingLibraryMonitor$onSessionResumed$1$runSafety$1;
import java.util.LinkedHashSet;

/* renamed from: io.appmetrica.analytics.billingv6.impl.g */
/* loaded from: classes5.dex */
public final class C15433g {

    /* renamed from: a */
    public final BillingClient f45630a;

    /* renamed from: b */
    public final UtilsProvider f45631b;

    /* renamed from: c */
    public final LinkedHashSet f45632c = new LinkedHashSet();

    public C15433g(BillingClient billingClient, BillingLibraryMonitor$onSessionResumed$1$runSafety$1 billingLibraryMonitor$onSessionResumed$1$runSafety$1) {
        this.f45630a = billingClient;
        this.f45631b = billingLibraryMonitor$onSessionResumed$1$runSafety$1;
    }

    /* renamed from: a */
    public final void m53587a(Object obj) {
        this.f45632c.remove(obj);
        if (this.f45632c.size() == 0) {
            this.f45631b.getUiExecutor().execute(new C15432f(this));
        }
    }
}
