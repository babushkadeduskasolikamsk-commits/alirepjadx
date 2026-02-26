package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.p117my.tracker.obfuscated.C12691m;
import com.p117my.tracker.obfuscated.C12692m0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.my.tracker.obfuscated.q0 */
/* loaded from: classes.dex */
public final class C12708q0 {

    /* renamed from: a */
    final Context f38309a;

    /* renamed from: b */
    final C12691m f38310b;

    /* renamed from: c */
    final C12691m.b f38311c = new C12691m.b() { // from class: com.my.tracker.obfuscated.z2
        @Override // com.p117my.tracker.obfuscated.C12691m.b
        /* renamed from: a */
        public final void mo46230a(List list) {
            this.f38434a.m46393b(list);
        }
    };

    /* renamed from: com.my.tracker.obfuscated.q0$a */
    /* loaded from: classes5.dex */
    public final class a implements C12692m0.b {

        /* renamed from: a */
        private final List<C12712r0> f38312a;

        public a(List<C12712r0> list) {
            this.f38312a = list;
        }

        @Override // com.p117my.tracker.obfuscated.C12692m0.b
        /* renamed from: a */
        public void mo46244a(int i11, final Map<String, JSONObject> map) {
            if (i11 == 1) {
                C12728v0.m46443b("PurchaseHandler error: can't retrieve information about products");
            } else {
                C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.b3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f37907a.m46395a(map);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m46395a(Map map) {
            for (C12712r0 c12712r0 : this.f38312a) {
                c12712r0.m46399a((JSONObject) map.get(c12712r0.m46402c()));
            }
            C12708q0.this.f38310b.m46223b(this.f38312a);
        }
    }

    private C12708q0(C12691m c12691m, Context context) {
        this.f38310b = c12691m;
        this.f38309a = context.getApplicationContext();
    }

    /* renamed from: a */
    public static C12708q0 m46383a(C12691m c12691m, Context context) {
        return new C12708q0(c12691m, context);
    }

    /* renamed from: b */
    public void m46393b(List<C12712r0> list) {
        C12728v0.m46439a("PurchaseHandler: processing raw purchases");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C12712r0 c12712r0 : list) {
            String strM46402c = c12712r0.m46402c();
            if (c12712r0.m46406g()) {
                C12728v0.m46439a("PurchaseHandler: inapp raw purchase, product id: " + strM46402c);
                arrayList2.add(c12712r0);
            } else {
                C12728v0.m46439a("PurchaseHandler: subs raw purchase, product id: " + strM46402c);
                arrayList.add(c12712r0);
            }
        }
        m46391a((List<C12712r0>) arrayList, false);
        m46391a((List<C12712r0>) arrayList2, true);
    }

    /* renamed from: a */
    public void m46388a() {
        this.f38310b.m46208a(this.f38311c);
    }

    /* renamed from: a */
    public void m46389a(int i11, Intent intent) {
        if (i11 != -1) {
            C12728v0.m46439a("PurchaseHandler: result code isn't equal to RESULT_OK");
            return;
        }
        if (intent == null) {
            C12728v0.m46439a("PurchaseHandler: empty intent has been received");
            return;
        }
        final String stringExtra = intent.getStringExtra("INAPP_PURCHASE_DATA");
        if (TextUtils.isEmpty(stringExtra)) {
            C12728v0.m46439a("PurchaseHandler: empty purchase data in intent");
            return;
        }
        final String stringExtra2 = intent.getStringExtra("INAPP_DATA_SIGNATURE");
        if (stringExtra2 == null) {
            C12728v0.m46439a("PurchaseHandler: null data signature in intent");
        } else {
            C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.a3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f37882a.m46385a(stringExtra, stringExtra2);
                }
            });
        }
    }

    /* renamed from: a */
    public void m46390a(int i11, final List<Object> list) {
        if (i11 != 0) {
            C12728v0.m46439a("PurchaseHandler: response code isn't equal to BILLING_OK_RESPONSE_CODE");
            return;
        }
        if (list == null || list.isEmpty()) {
            C12728v0.m46439a("PurchaseHandler: null or empty purchases list has been received");
        } else if (C12692m0.f38079g.booleanValue()) {
            C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.y2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f38425a.m46386a(list);
                }
            });
        } else {
            C12728v0.m46443b("PurchaseHandler error: classes com.android.billingclient:billing aren't found");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46385a(String str, String str2) {
        C12712r0 c12712r0M46396a = C12712r0.m46396a(str, str2, C12724u0.m46431a());
        if (c12712r0M46396a == null) {
            return;
        }
        this.f38310b.m46215a(Collections.singletonList(c12712r0M46396a), this.f38311c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46386a(List list) {
        C12728v0.m46439a("PurchaseHandler: iterating over unchecked list of objects");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C12712r0 c12712r0M46232a = C12692m0.m46232a(it.next());
            if (c12712r0M46232a == null) {
                C12728v0.m46439a("PurchaseHandler: null purchase data after processing");
            } else {
                arrayList.add(c12712r0M46232a);
            }
        }
        if (arrayList.isEmpty()) {
            C12728v0.m46439a("PurchaseHandler: skip empty purchases list");
        } else {
            this.f38310b.m46215a(arrayList, this.f38311c);
        }
    }

    /* renamed from: a */
    public void m46391a(List<C12712r0> list, boolean z11) {
        if (!list.isEmpty()) {
            C12692m0.m46236a(list, z11, new a(list), this.f38309a);
        } else if (z11) {
            C12728v0.m46439a("PurchaseHandler: empty inapp raw purchases list");
        } else {
            C12728v0.m46439a("PurchaseHandler: empty subs raw purchases list");
        }
    }

    /* renamed from: a */
    public void m46392a(JSONObject jSONObject, JSONObject jSONObject2, String str, Map<String, String> map) {
        this.f38310b.m46216a(jSONObject, jSONObject2, str, map);
    }
}
