package p692w;

import java.util.Hashtable;
import org.json.JSONObject;

/* renamed from: w.a */
/* loaded from: classes3.dex */
public class C22602a {
    public C22604c mAppinfo;
    public Hashtable<String, a> mResfileMap = new Hashtable<>();

    /* renamed from: tk */
    public String f67207tk;

    /* renamed from: w.a$a */
    public class a {
        public JSONObject headers;
        public String path;
        public String url;

        /* renamed from: v */
        public String f67209v;

        public a() {
        }
    }

    public C22604c getAppInfo() {
        return this.mAppinfo;
    }

    public a getResfileInfo(String str) {
        Hashtable<String, a> hashtable = this.mResfileMap;
        if (hashtable == null || !hashtable.containsKey(str)) {
            return null;
        }
        return this.mResfileMap.get(str);
    }

    public void setAppInfo(C22604c c22604c) {
        this.mAppinfo = c22604c;
    }
}
