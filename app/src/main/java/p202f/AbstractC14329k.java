package p202f;

import android.text.TextUtils;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.json.JSONObject;
import p234g.C14658b;
import p235g0.AbstractC14661b;
import p235g0.AbstractC14671l;

/* renamed from: f.k */
/* loaded from: classes.dex */
public abstract class AbstractC14329k {

    /* renamed from: a */
    public static boolean f42408a;

    /* renamed from: b */
    public static boolean f42409b;

    /* renamed from: c */
    public static boolean f42410c;

    /* renamed from: d */
    public static boolean f42411d;

    /* renamed from: e */
    public static String f42412e;

    /* renamed from: f */
    public static Pattern f42413f;

    /* renamed from: g */
    public static String f42414g;

    /* renamed from: h */
    public static Pattern f42415h;

    /* renamed from: i */
    public static String f42416i;

    /* renamed from: j */
    public static Pattern f42417j;

    /* renamed from: k */
    public static String f42418k;

    /* renamed from: l */
    public static Pattern f42419l;

    /* renamed from: m */
    public static String f42420m;

    /* renamed from: n */
    public static Pattern f42421n;

    /* renamed from: o */
    public static String f42422o;

    static {
        try {
            m50550e(AbstractC14661b.m51679i("WVURLCacheDefault", "wv-data"));
        } catch (Exception unused) {
        }
        f42408a = true;
        f42409b = true;
        f42410c = false;
        f42411d = false;
        f42412e = "^https?:\\/\\/(([^/\\?#]+\\.)*((taobao|tmall|juhuasuan|xiami|amap|taobaocdn|alipay|etao|alibaba|aliyun|alimama|weibo|tanx|laiwang|alicdn|mmstat|yunos|alibaba-inc|alitrip|aliloan|kanbox|wirlesshare|dingtalk|alimei|cnzz|kuaidadi|autonavi|m\\.yintai|polyinno|spdyidea|h5util|h5tool|5945i|miaostreet|1688)\\.com|(tb|tbcdn|weibo|mashort|mybank|ba\\.ugame\\.uc|game\\.uc)\\.cn|(fastidea|juzone)\\.(me|cc)|lwurl\\.to|taobao\\.net|tdd\\.la|yao\\.95095\\.com|tmall\\.hk|ahd\\.so|atb\\.so|mshare\\.cc|juhs\\.me|xianyu\\.mobi)([\\?|#|/].*)?|go(/.*)?)$";
        f42413f = null;
        f42414g = "";
        f42415h = null;
        f42416i = "^((https?:)?\\/\\/([^/\\?#]+\\.)*((5317wan|guahao|wap\\.wandafilm|wrating|alipayobjects|(hft|\\w+app)\\.evergrande|jmt\\.wxcsgd|mpay\\.cx580|mt\\.locojoy|cpa1\\.locojoy|miiee|imaijia)\\.com|(h5\\.edaijia|beta\\.library\\.sh|web\\.chelaile\\.net|app3\\.shmzj\\.gov|bsfw\\.qingdao\\.gov|www\\.hzpolice\\.gov|www\\.sxgajj\\.gov|service\\.zjzwfw\\.gov|people\\.com|hbjg\\.premier-tech)\\.cn|(aliplay|ali\\.hk515)\\.net|tmall\\.pp\\.cc)([\\?|#|/|:].*)?)$";
        f42417j = null;
        f42418k = "";
        f42419l = null;
        f42420m = "";
        f42421n = null;
        f42422o = "0";
    }

    /* renamed from: a */
    public static boolean m50546a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (f42421n == null) {
            if (TextUtils.isEmpty(f42420m)) {
                f42420m = "";
            }
            try {
                f42421n = Pattern.compile(f42420m, 2);
                AbstractC14671l.m51719a("WVServerConfig", "compile pattern allowAccessDomain rule, " + f42420m);
            } catch (PatternSyntaxException e11) {
                AbstractC14671l.m51722d("WVServerConfig", " PatternSyntaxException pattern:" + e11.getMessage());
            }
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                return f42421n.matcher(str).matches();
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m50547b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (f42415h == null) {
            if (TextUtils.isEmpty(f42414g)) {
                f42414g = "";
            }
            try {
                f42415h = Pattern.compile(f42414g, 2);
                AbstractC14671l.m51719a("WVServerConfig", "compile pattern black rule, " + f42414g);
            } catch (PatternSyntaxException e11) {
                AbstractC14671l.m51722d("WVServerConfig", " PatternSyntaxException pattern:" + e11.getMessage());
            }
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                return f42415h.matcher(str).matches();
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m50548c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (f42417j == null) {
            if (TextUtils.isEmpty(f42416i)) {
                f42416i = "^((https?:)?\\/\\/([^/\\?#]+\\.)*((5317wan|guahao|wap\\.wandafilm|wrating|alipayobjects|(hft|\\w+app)\\.evergrande|jmt\\.wxcsgd|mpay\\.cx580|mt\\.locojoy|cpa1\\.locojoy|miiee|imaijia)\\.com|(h5\\.edaijia|beta\\.library\\.sh|web\\.chelaile\\.net|app3\\.shmzj\\.gov|bsfw\\.qingdao\\.gov|www\\.hzpolice\\.gov|www\\.sxgajj\\.gov|service\\.zjzwfw\\.gov|people\\.com|hbjg\\.premier-tech)\\.cn|(aliplay|ali\\.hk515)\\.net|tmall\\.pp\\.cc)([\\?|#|/|:].*)?)$";
            }
            try {
                f42417j = Pattern.compile(f42416i, 2);
                AbstractC14671l.m51719a("WVServerConfig", "compile pattern thirdPartyDomain rule, " + f42416i);
            } catch (PatternSyntaxException e11) {
                AbstractC14671l.m51722d("WVServerConfig", " PatternSyntaxException pattern:" + e11.getMessage());
            }
        }
        try {
            Pattern pattern = f42417j;
            if (pattern != null) {
                return pattern.matcher(str).matches();
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m50549d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (f42413f == null) {
            if (TextUtils.isEmpty(f42412e)) {
                f42412e = "^https?:\\/\\/(([^/\\?#]+\\.)*((taobao|tmall|juhuasuan|xiami|amap|taobaocdn|alipay|etao|alibaba|aliyun|alimama|weibo|tanx|laiwang|alicdn|mmstat|yunos|alibaba-inc|alitrip|aliloan|kanbox|wirlesshare|dingtalk|alimei|cnzz|kuaidadi|autonavi|m\\.yintai|polyinno|spdyidea|h5util|h5tool|5945i|miaostreet|1688)\\.com|(tb|tbcdn|weibo|mashort|mybank|ba\\.ugame\\.uc|game\\.uc)\\.cn|(fastidea|juzone)\\.(me|cc)|lwurl\\.to|taobao\\.net|tdd\\.la|yao\\.95095\\.com|tmall\\.hk|ahd\\.so|atb\\.so|mshare\\.cc|juhs\\.me|xianyu\\.mobi)([\\?|#|/].*)?|go(/.*)?)$";
            }
            try {
                f42413f = Pattern.compile(f42412e, 2);
                AbstractC14671l.m51719a("WVServerConfig", "compile pattern domainPat rule, " + f42412e);
            } catch (PatternSyntaxException e11) {
                AbstractC14671l.m51722d("WVServerConfig", " PatternSyntaxException pattern:" + e11.getMessage());
            }
        }
        try {
            Pattern pattern = f42413f;
            if (pattern != null) {
                return pattern.matcher(str).matches();
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m50550e(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        C14658b c14658b = new C14658b();
        JSONObject jSONObject = c14658b.m51661a(str).f43529a ? c14658b.f43530b : null;
        if (jSONObject == null) {
            return false;
        }
        f42408a = jSONObject.optInt("lock", 0) == 0;
        f42410c = jSONObject.optInt("log") == 1;
        f42411d = jSONObject.optInt("statistics") == 1;
        f42412e = jSONObject.optString("alidomain");
        f42413f = null;
        return true;
    }
}
