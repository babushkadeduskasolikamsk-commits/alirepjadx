package w30;

import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import t30.C21734g;

/* renamed from: w30.e */
/* loaded from: classes.dex */
public class C22635e {

    /* renamed from: a */
    public final Map f67282a = new HashMap();

    /* renamed from: b */
    public final int f67283b;

    /* renamed from: c */
    public final int f67284c;

    public C22635e(int i11, int i12) {
        this.f67283b = i11;
        this.f67284c = i12;
    }

    /* renamed from: c */
    public static String m72070c(String str, int i11) {
        if (str == null) {
            return str;
        }
        String strTrim = str.trim();
        return strTrim.length() > i11 ? strTrim.substring(0, i11) : strTrim;
    }

    /* renamed from: a */
    public synchronized Map m72071a() {
        return Collections.unmodifiableMap(new HashMap(this.f67282a));
    }

    /* renamed from: b */
    public final String m72072b(String str) {
        if (str != null) {
            return m72070c(str, this.f67284c);
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    /* renamed from: d */
    public synchronized boolean m72073d(String str, String str2) {
        String strM72072b = m72072b(str);
        if (this.f67282a.size() >= this.f67283b && !this.f67282a.containsKey(strM72072b)) {
            C21734g.m69545f().m69555k("Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f67283b);
            return false;
        }
        String strM72070c = m72070c(str2, this.f67284c);
        if (CommonUtils.m43141z((String) this.f67282a.get(strM72072b), strM72070c)) {
            return false;
        }
        Map map = this.f67282a;
        if (str2 == null) {
            strM72070c = "";
        }
        map.put(strM72072b, strM72070c);
        return true;
    }

    /* renamed from: e */
    public synchronized void m72074e(Map map) {
        try {
            int i11 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String strM72072b = m72072b((String) entry.getKey());
                if (this.f67282a.size() < this.f67283b || this.f67282a.containsKey(strM72072b)) {
                    String str = (String) entry.getValue();
                    this.f67282a.put(strM72072b, str == null ? "" : m72070c(str, this.f67284c));
                } else {
                    i11++;
                }
            }
            if (i11 > 0) {
                C21734g.m69545f().m69555k("Ignored " + i11 + " entries when adding custom keys. Maximum allowable: " + this.f67283b);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
