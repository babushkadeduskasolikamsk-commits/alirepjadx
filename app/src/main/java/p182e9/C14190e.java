package p182e9;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;
import p315j$.util.DesugarCollections;
import p808z8.C23353d;

/* renamed from: e9.e */
/* loaded from: classes4.dex */
public class C14190e implements C23353d.a {

    /* renamed from: b */
    public static C14190e f41937b;

    /* renamed from: a */
    public Map f41938a = DesugarCollections.synchronizedMap(new HashMap());

    public C14190e() {
        C23353d.m73898h().m73905k("loglevel", this);
        mo49524a("loglevel", C23353d.m73898h().m73902g("loglevel"));
    }

    /* renamed from: c */
    public static synchronized C14190e m50184c() {
        try {
            if (f41937b == null) {
                f41937b = new C14190e();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f41937b;
    }

    @Override // p808z8.C23353d.a
    /* renamed from: a */
    public void mo49524a(String str, String str2) {
        this.f41938a.clear();
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString)) {
                    this.f41938a.put(next, strOptString);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public String m50185b(String str) {
        return (String) this.f41938a.get(str);
    }

    /* renamed from: d */
    public String m50186d(String str) {
        String strM50185b = m50185b(str);
        return !TextUtils.isEmpty(strM50185b) ? strM50185b : "3";
    }
}
