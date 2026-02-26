package u30;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;
import t30.C21734g;
import v30.InterfaceC22362a;
import v30.InterfaceC22363b;

/* renamed from: u30.d */
/* loaded from: classes.dex */
public class C21991d implements InterfaceC21989b, InterfaceC22363b {

    /* renamed from: a */
    public InterfaceC22362a f65455a;

    /* renamed from: b */
    public static String m70163b(String str, Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // v30.InterfaceC22363b
    /* renamed from: a */
    public void mo68723a(InterfaceC22362a interfaceC22362a) {
        this.f65455a = interfaceC22362a;
        C21734g.m69545f().m69547b("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // u30.InterfaceC21989b
    public void onEvent(String str, Bundle bundle) {
        InterfaceC22362a interfaceC22362a = this.f65455a;
        if (interfaceC22362a != null) {
            try {
                interfaceC22362a.mo43342a("$A$:" + m70163b(str, bundle));
            } catch (JSONException unused) {
                C21734g.m69545f().m69555k("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }
}
