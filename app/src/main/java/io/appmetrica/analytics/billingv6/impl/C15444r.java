package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PurchasesResponseListener;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: io.appmetrica.analytics.billingv6.impl.r */
/* loaded from: classes5.dex */
public final class C15444r implements PurchasesResponseListener {

    /* renamed from: a */
    public final UtilsProvider f45665a;

    /* renamed from: b */
    public final Function0 f45666b;

    /* renamed from: c */
    public final List f45667c;

    /* renamed from: d */
    public final List f45668d;

    /* renamed from: e */
    public final C15433g f45669e;

    public C15444r(UtilsProvider utilsProvider, Function0 function0, List list, List list2, C15433g c15433g) {
        this.f45665a = utilsProvider;
        this.f45666b = function0;
        this.f45667c = list;
        this.f45668d = list2;
        this.f45669e = c15433g;
    }

    public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
        this.f45665a.getWorkerExecutor().execute(new C15443q(this, billingResult, list));
    }
}
