package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PurchaseHistoryRecord;
import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import io.appmetrica.analytics.billinginterface.internal.ProductType;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.appmetrica.analytics.billingv6.impl.l */
/* loaded from: classes5.dex */
public final class C15438l extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ C15442p f45646a;

    /* renamed from: b */
    public final /* synthetic */ BillingResult f45647b;

    /* renamed from: c */
    public final /* synthetic */ List f45648c;

    public C15438l(C15442p c15442p, BillingResult billingResult, List list) {
        this.f45646a = c15442p;
        this.f45647b = billingResult;
        this.f45648c = list;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C15442p c15442p = this.f45646a;
        BillingResult billingResult = this.f45647b;
        List<PurchaseHistoryRecord> list = this.f45648c;
        c15442p.getClass();
        if (billingResult.getResponseCode() == 0 && list != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (PurchaseHistoryRecord purchaseHistoryRecord : list) {
                for (String str : purchaseHistoryRecord.getProducts()) {
                    String str2 = c15442p.f45660d;
                    BillingInfo billingInfo = new BillingInfo(Intrinsics.areEqual(str2, "inapp") ? ProductType.INAPP : Intrinsics.areEqual(str2, "subs") ? ProductType.SUBS : ProductType.UNKNOWN, str, purchaseHistoryRecord.getPurchaseToken(), purchaseHistoryRecord.getPurchaseTime(), 0L);
                    linkedHashMap.put(billingInfo.productId, billingInfo);
                }
            }
            Map<String, BillingInfo> billingInfoToUpdate = c15442p.f45659c.getUpdatePolicy().getBillingInfoToUpdate(c15442p.f45657a, linkedHashMap, c15442p.f45659c.getBillingInfoManager());
            if (billingInfoToUpdate.isEmpty()) {
                C15446t.m53588a(linkedHashMap, billingInfoToUpdate, c15442p.f45660d, c15442p.f45659c.getBillingInfoManager());
            } else {
                List list2 = CollectionsKt.toList(billingInfoToUpdate.keySet());
                C15439m c15439m = new C15439m(linkedHashMap, billingInfoToUpdate, c15442p);
                String str3 = c15442p.f45660d;
                BillingClient billingClient = c15442p.f45658b;
                UtilsProvider utilsProvider = c15442p.f45659c;
                C15433g c15433g = c15442p.f45661e;
                C15437k c15437k = new C15437k(str3, billingClient, utilsProvider, c15439m, list, c15433g);
                c15433g.f45632c.add(c15437k);
                c15442p.f45659c.getUiExecutor().execute(new C15441o(c15442p, list2, c15437k));
            }
        }
        C15442p c15442p2 = this.f45646a;
        c15442p2.f45661e.m53587a(c15442p2);
    }
}
