package za0;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.flowcontrol.FlowControl;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.AbstractC19213c;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.cache.domain.ApiCacheDo;
import mtopsdk.mtop.cache.domain.AppConfigDo;
import mtopsdk.mtop.util.AbstractC19230d;
import nb0.C19418a;
import org.json.JSONArray;
import org.json.JSONObject;
import p315j$.util.concurrent.ConcurrentHashMap;
import ya0.AbstractC23171c;

/* renamed from: za0.a */
/* loaded from: classes3.dex */
public class C23378a {

    /* renamed from: c */
    public static String f69647c = "";

    /* renamed from: d */
    public static C23378a f69648d;

    /* renamed from: a */
    public ConcurrentHashMap f69649a = new ConcurrentHashMap();

    /* renamed from: b */
    public Set f69650b = new HashSet();

    /* renamed from: za0.a$a */
    /* loaded from: classes6.dex */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f69651a;

        /* renamed from: b */
        public final /* synthetic */ String f69652b;

        public a(Context context, String str) {
            this.f69651a = context;
            this.f69652b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (TextUtils.isEmpty(C23378a.f69647c)) {
                    String unused = C23378a.f69647c = this.f69651a.getExternalFilesDir(null).getAbsoluteFile() + "/mtop";
                }
                AbstractC19213c.m61581n(C23378a.this.f69649a, new File(C23378a.f69647c), "apiCacheConf");
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m61551i("mtopsdk.AppConfigManager", this.f69652b, "[storeApiCacheDoMap] save apiCacheConf succeed.");
                }
            } catch (Exception e11) {
                TBSdkLog.m61548f("mtopsdk.AppConfigManager", this.f69652b, "[storeApiCacheDoMap] save apiCacheConf error.", e11);
            }
        }
    }

    /* renamed from: e */
    public static C23378a m74001e() {
        if (f69648d == null) {
            synchronized (C23378a.class) {
                try {
                    if (f69648d == null) {
                        f69648d = new C23378a();
                    }
                } finally {
                }
            }
        }
        return f69648d;
    }

    /* renamed from: c */
    public void m74002c(String str, ApiCacheDo apiCacheDo) {
        if (AbstractC23171c.m73456c(str) || apiCacheDo == null) {
            return;
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.m61544b("mtopsdk.AppConfigManager", "[addApiCacheDoToGroup] apiCacheDo:" + apiCacheDo);
        }
        this.f69649a.put(str, apiCacheDo);
    }

    /* renamed from: d */
    public ApiCacheDo m74003d(String str) {
        if (AbstractC23171c.m73456c(str)) {
            return null;
        }
        return (ApiCacheDo) this.f69649a.get(str);
    }

    /* renamed from: f */
    public boolean m74004f(String str) {
        return this.f69650b.contains(str);
    }

    /* renamed from: g */
    public boolean m74005g(String str, String str2) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clientCache");
            if (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("clientCacheAppConfList")) == null) {
                return false;
            }
            for (int length = jSONArrayOptJSONArray.length() - 1; length >= 0; length--) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(length);
                if (jSONObjectOptJSONObject2 != null) {
                    String strOptString = jSONObjectOptJSONObject2.optString(MtopJSBridge.MtopJSParam.API);
                    String strOptString2 = jSONObjectOptJSONObject2.optString(MtopJSBridge.MtopJSParam.f38572V);
                    String strOptString3 = jSONObjectOptJSONObject2.optString("block");
                    String strM73455b = AbstractC23171c.m73455b(strOptString, strOptString2);
                    ApiCacheDo apiCacheDoM74003d = m74001e().m74003d(strM73455b);
                    if (apiCacheDoM74003d != null) {
                        apiCacheDoM74003d.blockName = strOptString3;
                    } else {
                        m74001e().m74002c(strM73455b, new ApiCacheDo(strOptString, strOptString2, strOptString3));
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("unit");
            if (jSONObjectOptJSONObject3 != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("tradeUnitApiList")) != null) {
                HashSet hashSet = new HashSet();
                for (int length2 = jSONArrayOptJSONArray2.length() - 1; length2 >= 0; length2--) {
                    JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(length2);
                    if (jSONObjectOptJSONObject4 != null) {
                        hashSet.add(AbstractC23171c.m73455b(jSONObjectOptJSONObject4.optString(MtopJSBridge.MtopJSParam.API), jSONObjectOptJSONObject4.optString(MtopJSBridge.MtopJSParam.f38572V)));
                    }
                }
                this.f69650b = hashSet;
            }
            return true;
        } catch (Exception e11) {
            TBSdkLog.m61548f("mtopsdk.AppConfigManager", str2, "[parseAppConfig]parse appConf node error.", e11);
            return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* renamed from: h */
    public void m74006h(String str, ApiCacheDo apiCacheDo) {
        if (str == null || apiCacheDo == null) {
            return;
        }
        for (String str2 : str.split(",")) {
            try {
                if ("of=on".equalsIgnoreCase(str2)) {
                    apiCacheDo.offline = true;
                } else if ("private=false".equalsIgnoreCase(str2)) {
                    apiCacheDo.privateScope = false;
                } else if (str2.contains("kt=")) {
                    String strSubstring = str2.substring(3);
                    switch (strSubstring.hashCode()) {
                        case 64897:
                            if (strSubstring.equals(FlowControl.SERVICE_ALL)) {
                                apiCacheDo.cacheKeyType = FlowControl.SERVICE_ALL;
                                break;
                            } else {
                                break;
                            }
                        case 69104:
                            if (strSubstring.equals("EXC")) {
                                apiCacheDo.cacheKeyType = "EXC";
                                break;
                            } else {
                                break;
                            }
                        case 72638:
                            if (strSubstring.equals("INC")) {
                                apiCacheDo.cacheKeyType = "INC";
                                break;
                            } else {
                                break;
                            }
                        case 2402104:
                            if (strSubstring.equals("NONE")) {
                                apiCacheDo.cacheKeyType = "NONE";
                                break;
                            } else {
                                break;
                            }
                    }
                } else {
                    if (str2.contains("ks=")) {
                        apiCacheDo.cacheKeyItems = Arrays.asList(str2.substring(3).split("\\|"));
                    }
                    apiCacheDo.cacheControlHeader = str;
                }
            } catch (Exception unused) {
                TBSdkLog.m61559q("mtopsdk.AppConfigManager", "[parseCacheControlHeader] parse item in CacheControlHeader error.item =" + str2 + ",CacheControlHeader=" + str);
            }
        }
    }

    /* renamed from: i */
    public void m74007i(C19418a c19418a) {
        if (c19418a == null) {
            return;
        }
        try {
            File file = new File(c19418a.f56980e.getExternalFilesDir(null).getAbsoluteFile() + "/mtop");
            AppConfigDo appConfigDo = (AppConfigDo) AbstractC19213c.m61580m(file, "appConf");
            if (appConfigDo != null && AbstractC23171c.m73458e(appConfigDo.appConf) && appConfigDo.appConfigVersion > c19418a.f56995t) {
                synchronized (c19418a.f56996u) {
                    try {
                        if (appConfigDo.appConfigVersion > c19418a.f56995t && m74001e().m74005g(appConfigDo.appConf, "")) {
                            c19418a.f56995t = appConfigDo.appConfigVersion;
                            TBSdkLog.m61550h("mtopsdk.AppConfigManager", "[reloadAppConfig] reload appConf succeed. appConfVersion=" + c19418a.f56995t);
                        }
                    } finally {
                    }
                }
            }
            Map map = (Map) AbstractC19213c.m61580m(file, "apiCacheConf");
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    ApiCacheDo apiCacheDo = (ApiCacheDo) entry.getValue();
                    ApiCacheDo apiCacheDo2 = (ApiCacheDo) this.f69649a.get(str);
                    if (apiCacheDo2 == null) {
                        this.f69649a.put(str, apiCacheDo);
                        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.m61550h("mtopsdk.AppConfigManager", "[reloadAppConfig] add apiCacheDo config,apiKey=" + str);
                        }
                    } else if (!apiCacheDo2.equals(apiCacheDo)) {
                        apiCacheDo2.cacheControlHeader = apiCacheDo.cacheControlHeader;
                        apiCacheDo2.privateScope = apiCacheDo.privateScope;
                        apiCacheDo2.offline = apiCacheDo.offline;
                        apiCacheDo2.cacheKeyType = apiCacheDo.cacheKeyType;
                        apiCacheDo2.cacheKeyItems = apiCacheDo.cacheKeyItems;
                        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.m61550h("mtopsdk.AppConfigManager", "[reloadAppConfig] update apiCacheDo config,apiKey=" + str);
                        }
                    }
                }
            }
        } catch (Exception unused) {
            TBSdkLog.m61546d("mtopsdk.AppConfigManager", "[reloadAppConfig] reload appConf file error.");
        }
    }

    /* renamed from: j */
    public void m74008j(Context context, String str) {
        AbstractC19230d.m61686e(new a(context, str));
    }
}
