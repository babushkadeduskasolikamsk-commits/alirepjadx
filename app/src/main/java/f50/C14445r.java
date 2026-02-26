package f50;

import android.os.Bundle;
import com.google.firebase.remoteconfig.internal.C12249b;
import java.util.HashMap;
import java.util.Map;
import k40.InterfaceC17676b;
import org.json.JSONObject;
import p30.InterfaceC20048a;
import p315j$.util.DesugarCollections;

/* renamed from: f50.r */
/* loaded from: classes.dex */
public class C14445r {

    /* renamed from: a */
    public final InterfaceC17676b f42750a;

    /* renamed from: b */
    public final Map f42751b = DesugarCollections.synchronizedMap(new HashMap());

    public C14445r(InterfaceC17676b interfaceC17676b) {
        this.f42750a = interfaceC17676b;
    }

    /* renamed from: a */
    public void m50865a(String str, C12249b c12249b) {
        JSONObject jSONObjectOptJSONObject;
        InterfaceC20048a interfaceC20048a = (InterfaceC20048a) this.f42750a.get();
        if (interfaceC20048a == null) {
            return;
        }
        JSONObject jSONObjectM44206i = c12249b.m44206i();
        if (jSONObjectM44206i.length() < 1) {
            return;
        }
        JSONObject jSONObjectM44204g = c12249b.m44204g();
        if (jSONObjectM44204g.length() >= 1 && (jSONObjectOptJSONObject = jSONObjectM44206i.optJSONObject(str)) != null) {
            String strOptString = jSONObjectOptJSONObject.optString("choiceId");
            if (strOptString.isEmpty()) {
                return;
            }
            synchronized (this.f42751b) {
                try {
                    if (strOptString.equals(this.f42751b.get(str))) {
                        return;
                    }
                    this.f42751b.put(str, strOptString);
                    Bundle bundle = new Bundle();
                    bundle.putString("arm_key", str);
                    bundle.putString("arm_value", jSONObjectM44204g.optString(str));
                    bundle.putString("personalization_id", jSONObjectOptJSONObject.optString("personalizationId"));
                    bundle.putInt("arm_index", jSONObjectOptJSONObject.optInt("armIndex", -1));
                    bundle.putString("group", jSONObjectOptJSONObject.optString("group"));
                    interfaceC20048a.mo64333a("fp", "personalization_assignment", bundle);
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("_fpid", strOptString);
                    interfaceC20048a.mo64333a("fp", "_fpc", bundle2);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
