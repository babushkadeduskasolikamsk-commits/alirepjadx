package g50;

import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.internal.C12249b;
import f50.C14432e;
import i50.AbstractC15320d;
import i50.AbstractC15321e;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: g50.a */
/* loaded from: classes5.dex */
public class C14752a {

    /* renamed from: a */
    public C14432e f43641a;

    /* renamed from: b */
    public C14432e f43642b;

    public C14752a(C14432e c14432e, C14432e c14432e2) {
        this.f43641a = c14432e;
        this.f43642b = c14432e2;
    }

    /* renamed from: a */
    public static C14752a m51909a(C14432e c14432e, C14432e c14432e2) {
        return new C14752a(c14432e, c14432e2);
    }

    /* renamed from: d */
    public static String m51910d(C14432e c14432e, String str) {
        C12249b c12249bM50835f = c14432e.m50835f();
        if (c12249bM50835f == null) {
            return null;
        }
        try {
            return c12249bM50835f.m44204g().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public AbstractC15321e m51911b(C12249b c12249b) {
        JSONArray jSONArrayM44207j = c12249b.m44207j();
        long jM44208k = c12249b.m44208k();
        HashSet hashSet = new HashSet();
        for (int i11 = 0; i11 < jSONArrayM44207j.length(); i11++) {
            try {
                JSONObject jSONObject = jSONArrayM44207j.getJSONObject(i11);
                String string = jSONObject.getString("rolloutId");
                JSONArray jSONArray = jSONObject.getJSONArray("affectedParameterKeys");
                if (jSONArray.length() > 1) {
                    String.format("Rollout has multiple affected parameter keys.Only the first key will be included in RolloutsState. rolloutId: %s, affectedParameterKeys: %s", string, jSONArray);
                }
                String strOptString = jSONArray.optString(0, "");
                hashSet.add(AbstractC15320d.m53305a().mo53301d(string).mo53303f(jSONObject.getString("variantId")).mo53299b(strOptString).mo53300c(m51912c(strOptString)).mo53302e(jM44208k).mo53298a());
            } catch (JSONException e11) {
                throw new FirebaseRemoteConfigClientException("Exception parsing rollouts metadata to create RolloutsState.", e11);
            }
        }
        return AbstractC15321e.m53306a(hashSet);
    }

    /* renamed from: c */
    public final String m51912c(String str) {
        String strM51910d = m51910d(this.f43641a, str);
        if (strM51910d != null) {
            return strM51910d;
        }
        String strM51910d2 = m51910d(this.f43642b, str);
        return strM51910d2 != null ? strM51910d2 : "";
    }
}
