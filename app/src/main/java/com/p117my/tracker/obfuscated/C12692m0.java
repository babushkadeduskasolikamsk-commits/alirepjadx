package com.p117my.tracker.obfuscated;

import android.content.Context;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.SkuDetails;
import com.android.billingclient.api.SkuDetailsParams;
import com.android.billingclient.api.SkuDetailsResponseListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: com.my.tracker.obfuscated.m0 */
/* loaded from: classes5.dex */
public final class C12692m0 {

    /* renamed from: g */
    public static final Boolean f38079g;

    /* renamed from: h */
    private static final Set<C12692m0> f38080h;

    /* renamed from: b */
    private final List<String> f38082b;

    /* renamed from: c */
    private final String f38083c;

    /* renamed from: e */
    private final b f38085e;

    /* renamed from: f */
    private final BillingClient f38086f;

    /* renamed from: a */
    private final AtomicBoolean f38081a = new AtomicBoolean();

    /* renamed from: d */
    final BillingClientStateListener f38084d = new a();

    /* renamed from: com.my.tracker.obfuscated.m0$a */
    public class a implements BillingClientStateListener {

        /* renamed from: a */
        final AtomicInteger f38087a = new AtomicInteger(0);

        public a() {
        }

        public void onBillingServiceDisconnected() {
            if (this.f38087a.incrementAndGet() >= 3 || !C12692m0.this.m46242c()) {
                C12728v0.m46439a("ProductHelper: exceeded numbers of billing client connection attempts");
                C12692m0.this.f38085e.mo46244a(1, Collections.EMPTY_MAP);
                C12692m0.this.m46240a();
            }
        }

        public void onBillingSetupFinished(BillingResult billingResult) {
            if (billingResult == null || billingResult.getResponseCode() != 0) {
                C12728v0.m46439a("ProductHelper: error while connecting with billing client");
                onBillingServiceDisconnected();
            } else {
                C12728v0.m46439a("ProductHelper: connection with billing client has been established");
                this.f38087a.set(0);
                C12692m0.this.m46241b();
            }
        }
    }

    /* renamed from: com.my.tracker.obfuscated.m0$b */
    public interface b {
        /* renamed from: a */
        void mo46244a(int i11, Map<String, JSONObject> map);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    static {
        /*
            java.lang.Class<com.android.billingclient.api.Purchase> r0 = com.android.billingclient.api.Purchase.class
            java.lang.String r1 = "com.android.billingclient.api.Purchase"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L1e
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto L1e
            java.lang.Class<com.android.billingclient.api.BillingClient> r0 = com.android.billingclient.api.BillingClient.class
            java.lang.String r1 = "com.android.billingclient.api.BillingClient"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L1e
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto L1e
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            com.p117my.tracker.obfuscated.C12692m0.f38079g = r1
            if (r0 == 0) goto L2f
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
        L2c:
            com.p117my.tracker.obfuscated.C12692m0.f38080h = r0
            goto L32
        L2f:
            java.util.Set r0 = java.util.Collections.EMPTY_SET
            goto L2c
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p117my.tracker.obfuscated.C12692m0.<clinit>():void");
    }

    private C12692m0(List<String> list, String str, b bVar, Context context) {
        this.f38082b = list;
        this.f38085e = bVar;
        this.f38086f = BillingClient.newBuilder(context).setListener(new PurchasesUpdatedListener() { // from class: com.my.tracker.obfuscated.t2
        }).enablePendingPurchases().build();
        this.f38083c = str;
    }

    /* renamed from: c */
    private /* synthetic */ void m46239c(final BillingResult billingResult, final List list) {
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.r2
            @Override // java.lang.Runnable
            public final void run() {
                this.f38331a.m46237b(billingResult, list);
            }
        });
        m46240a();
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void m46237b(BillingResult billingResult, List<SkuDetails> list) {
        if (!this.f38081a.compareAndSet(false, true)) {
            C12728v0.m46439a("ProductHelper: skuDetails has already been received");
            return;
        }
        int responseCode = billingResult != null ? billingResult.getResponseCode() : 6;
        if (responseCode != 0) {
            C12728v0.m46439a("ProductHelper: getSkuDetails completed with errorCode: " + responseCode + ", message: " + (billingResult != null ? billingResult.getDebugMessage() : "{empty message}"));
            this.f38085e.mo46244a(1, Collections.EMPTY_MAP);
            return;
        }
        if (list == null || list.isEmpty()) {
            C12728v0.m46439a("ProductHelper: null list of skuDetail has been received");
            this.f38085e.mo46244a(0, Collections.EMPTY_MAP);
            return;
        }
        HashMap map = new HashMap();
        C12728v0.m46439a("ProductHelper: populating map of skuDetails data");
        for (SkuDetails skuDetails : list) {
            try {
                map.put(skuDetails.getSku(), new JSONObject(skuDetails.getOriginalJson()));
            } catch (Throwable th2) {
                C12728v0.m46444b("ProductHelper error: exception while parsing skuData", th2);
            }
        }
        this.f38085e.mo46244a(0, map);
    }

    /* renamed from: b */
    public void m46241b() {
        try {
            C12728v0.m46439a("ProductHelper: querying for " + this.f38083c);
            this.f38086f.querySkuDetailsAsync(SkuDetailsParams.newBuilder().setSkusList(this.f38082b).setType(this.f38083c).build(), new SkuDetailsResponseListener() { // from class: com.my.tracker.obfuscated.q2
            });
        } catch (Throwable th2) {
            C12728v0.m46444b("ProductHelper error: exception while querying details for " + this.f38083c, th2);
            m46240a();
        }
    }

    /* renamed from: c */
    public boolean m46242c() {
        try {
            C12728v0.m46439a("ProductHelper: start connection with billing client");
            this.f38086f.startConnection(this.f38084d);
            f38080h.add(this);
            return true;
        } catch (Throwable th2) {
            C12728v0.m46444b("ProductHelper error: exception while start connection:", th2);
            return false;
        }
    }

    /* renamed from: a */
    public static C12712r0 m46232a(Object obj) {
        if (!f38079g.booleanValue()) {
            C12728v0.m46443b("ProductHelper: purchase helper is disabled");
            return null;
        }
        try {
            if (obj instanceof Purchase) {
                Purchase purchase = (Purchase) obj;
                return C12712r0.m46396a(purchase.getOriginalJson(), purchase.getSignature(), C12724u0.m46431a());
            }
        } catch (Throwable th2) {
            C12728v0.m46444b("ProductHelper error: exception occurred while processing uncasted object", th2);
        }
        return null;
    }

    /* renamed from: a */
    public void m46240a() {
        try {
            C12728v0.m46439a("ProductHelper: end connection with billing client");
            f38080h.remove(this);
            this.f38086f.endConnection();
        } catch (Throwable th2) {
            C12728v0.m46444b("ProductHelper error: exception while end connection:", th2);
        }
    }

    /* renamed from: a */
    private static /* synthetic */ void m46233a(BillingResult billingResult, List list) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m46235a(List list, String str, b bVar, Context context) {
        C12692m0 c12692m0;
        try {
            c12692m0 = new C12692m0(list, str, bVar, context);
        } catch (Throwable th2) {
            C12728v0.m46444b("ProductHelper error: error while creating ProductHelper", th2);
        }
        if (c12692m0.m46242c()) {
            return;
        }
        c12692m0.m46240a();
        bVar.mo46244a(1, Collections.EMPTY_MAP);
    }

    /* renamed from: a */
    public static void m46236a(List<C12712r0> list, boolean z11, final b bVar, final Context context) {
        if (list.isEmpty()) {
            C12728v0.m46439a("ProductHelper: empty purchases list");
            bVar.mo46244a(0, Collections.EMPTY_MAP);
            return;
        }
        final String str = z11 ? "subs" : "inapp";
        final ArrayList arrayList = new ArrayList();
        Iterator<C12712r0> it = list.iterator();
        while (it.hasNext()) {
            String strM46402c = it.next().m46402c();
            if (!arrayList.contains(strM46402c)) {
                arrayList.add(strM46402c);
            }
        }
        C12650d.m45996c(new Runnable() { // from class: com.my.tracker.obfuscated.s2
            @Override // java.lang.Runnable
            public final void run() {
                C12692m0.m46235a(arrayList, str, bVar, context);
            }
        });
    }
}
