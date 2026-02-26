package p733x5;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.AbstractC3018e;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anetwork.channel.http.NetworkSdkSetting;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p315j$.util.concurrent.ConcurrentHashMap;
import p485p5.C20063g;
import p508q5.AbstractC20367b;
import p601s5.C21434g;
import p698w5.AbstractC22676a;

/* renamed from: x5.b */
/* loaded from: classes3.dex */
public abstract class AbstractC22916b {

    /* renamed from: a */
    public static volatile boolean f67836a = true;

    /* renamed from: b */
    public static volatile boolean f67837b = true;

    /* renamed from: c */
    public static volatile boolean f67838c = true;

    /* renamed from: d */
    public static volatile int f67839d = 5;

    /* renamed from: e */
    public static volatile boolean f67840e = true;

    /* renamed from: f */
    public static volatile boolean f67841f = true;

    /* renamed from: g */
    public static volatile boolean f67842g = false;

    /* renamed from: h */
    public static volatile long f67843h = 0;

    /* renamed from: i */
    public static volatile boolean f67844i = false;

    /* renamed from: j */
    public static volatile ConcurrentHashMap f67845j;

    /* renamed from: k */
    public static volatile CopyOnWriteArrayList f67846k;

    /* renamed from: l */
    public static final List f67847l = new ArrayList();

    /* renamed from: m */
    public static volatile int f67848m = 10000;

    /* renamed from: n */
    public static volatile boolean f67849n = true;

    /* renamed from: o */
    public static volatile boolean f67850o = false;

    /* renamed from: p */
    public static volatile int f67851p = 60000;

    /* renamed from: q */
    public static volatile CopyOnWriteArrayList f67852q = null;

    /* renamed from: r */
    public static volatile ConcurrentHashMap f67853r = null;

    /* renamed from: s */
    public static volatile boolean f67854s = true;

    /* renamed from: t */
    public static volatile boolean f67855t = false;

    /* renamed from: u */
    public static volatile InterfaceC22915a f67856u;

    /* renamed from: A */
    public static void m72592A(boolean z11) {
        f67841f = z11;
    }

    /* renamed from: B */
    public static void m72593B(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            f67852q = null;
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray(Constants.KEY_HOST);
            int length = jSONArray.length();
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            for (int i11 = 0; i11 < length; i11++) {
                String string = jSONArray.getString(i11);
                if (AbstractC20367b.m65193a(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f67852q = copyOnWriteArrayList;
        } catch (JSONException e11) {
            ALog.m14358d("anet.NetworkConfigCenter", "parse hosts failed", null, e11, new Object[0]);
        }
    }

    /* renamed from: C */
    public static void m72594C(InterfaceC22915a interfaceC22915a) {
        if (f67856u != null) {
            f67856u.mo49470b();
        }
        if (interfaceC22915a != null) {
            interfaceC22915a.mo49469a();
        }
        f67856u = interfaceC22915a;
    }

    /* renamed from: D */
    public static void m72595D(boolean z11) {
        f67854s = z11;
    }

    /* renamed from: E */
    public static void m72596E(int i11) {
        f67848m = i11;
    }

    /* renamed from: F */
    public static void m72597F(boolean z11) {
        f67849n = z11;
    }

    /* renamed from: G */
    public static void m72598G(boolean z11) {
        ALog.m14360f("anet.NetworkConfigCenter", "[setSSLEnabled]", null, "enable", Boolean.valueOf(z11));
        f67836a = z11;
    }

    /* renamed from: H */
    public static void m72599H(boolean z11) {
        ALog.m14360f("anet.NetworkConfigCenter", "[setSpdyEnabled]", null, "enable", Boolean.valueOf(z11));
        f67837b = z11;
    }

    /* renamed from: I */
    public static void m72600I(String str) throws JSONException {
        if (ALog.m14361g(2)) {
            ALog.m14360f("anet.NetworkConfigCenter", "updateRequestWhiteList", null, "White List", str);
        }
        if (TextUtils.isEmpty(str)) {
            f67846k = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            for (int i11 = 0; i11 < length; i11++) {
                String string = jSONArray.getString(i11);
                if (!string.isEmpty()) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f67846k = copyOnWriteArrayList;
        } catch (JSONException e11) {
            ALog.m14358d("anet.NetworkConfigCenter", "parse bizId failed", null, e11, new Object[0]);
        }
    }

    /* renamed from: J */
    public static void m72601J(String str) throws JSONException {
        if (ALog.m14361g(2)) {
            ALog.m14360f("anet.NetworkConfigCenter", "updateWhiteUrlList", null, "White List", str);
        }
        if (TextUtils.isEmpty(str)) {
            f67845j = null;
            return;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                try {
                    if ("*".equals(obj)) {
                        concurrentHashMap.put(next, f67847l);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i11 = 0; i11 < length; i11++) {
                            Object obj2 = jSONArray.get(i11);
                            if (obj2 instanceof String) {
                                arrayList.add((String) obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            concurrentHashMap.put(next, arrayList);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
        } catch (JSONException e11) {
            ALog.m14358d("anet.NetworkConfigCenter", "parse jsonObject failed", null, e11, new Object[0]);
        }
        f67845j = concurrentHashMap;
    }

    /* renamed from: a */
    public static int m72602a() {
        return f67851p;
    }

    /* renamed from: b */
    public static int m72603b() {
        return f67848m;
    }

    /* renamed from: c */
    public static int m72604c() {
        return f67839d;
    }

    /* renamed from: d */
    public static void m72605d() {
        f67843h = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).getLong("Cache.Flag", 0L);
    }

    /* renamed from: e */
    public static boolean m72606e() {
        return f67840e && f67842g;
    }

    /* renamed from: f */
    public static boolean m72607f() {
        return f67844i;
    }

    /* renamed from: g */
    public static boolean m72608g() {
        return f67855t;
    }

    /* renamed from: h */
    public static boolean m72609h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = f67846k;
        if (f67846k == null) {
            return false;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (str.equalsIgnoreCase((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public static boolean m72610i() {
        return f67850o;
    }

    /* renamed from: j */
    public static boolean m72611j() {
        return f67841f;
    }

    /* renamed from: k */
    public static boolean m72612k() {
        return f67840e;
    }

    /* renamed from: l */
    public static boolean m72613l() {
        return f67838c;
    }

    /* renamed from: m */
    public static boolean m72614m() {
        return f67854s;
    }

    /* renamed from: n */
    public static boolean m72615n(RequestStatistic requestStatistic) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (requestStatistic == null || (copyOnWriteArrayList = f67852q) == null || TextUtils.isEmpty(requestStatistic.host)) {
            return false;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (requestStatistic.host.equalsIgnoreCase((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: o */
    public static boolean m72616o() {
        return f67849n;
    }

    /* renamed from: p */
    public static boolean m72617p() {
        return f67836a;
    }

    /* renamed from: q */
    public static boolean m72618q() {
        return f67837b;
    }

    /* renamed from: r */
    public static boolean m72619r(C21434g c21434g) {
        ConcurrentHashMap concurrentHashMap;
        List list;
        if (c21434g == null || (concurrentHashMap = f67853r) == null || (list = (List) concurrentHashMap.get(c21434g.m68821d())) == null) {
            return false;
        }
        if (list == f67847l) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (c21434g.m68824h().startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: s */
    public static boolean m72620s(C21434g c21434g) {
        ConcurrentHashMap concurrentHashMap;
        List list;
        if (c21434g == null || (concurrentHashMap = f67845j) == null || (list = (List) concurrentHashMap.get(c21434g.m68821d())) == null) {
            return false;
        }
        if (list == f67847l) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (c21434g.m68824h().startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: t */
    public static void m72621t(String str) throws JSONException {
        if (AbstractC3018e.m14186j()) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i11 = 0; i11 < length; i11++) {
                    String string = jSONArray.getString(i11);
                    if (AbstractC20367b.m65193a(string)) {
                        arrayList.add(string);
                    }
                }
                C20063g.m64379f().m64380a(arrayList);
            } catch (JSONException e11) {
                ALog.m14358d("anet.NetworkConfigCenter", "parse hosts failed", null, e11, new Object[0]);
            }
        }
    }

    /* renamed from: u */
    public static void m72622u(int i11) {
        f67851p = i11;
    }

    /* renamed from: v */
    public static void m72623v(boolean z11) {
        f67844i = z11;
    }

    /* renamed from: w */
    public static void m72624w(boolean z11) {
        f67855t = z11;
    }

    /* renamed from: x */
    public static void m72625x(long j11) {
        if (j11 != f67843h) {
            ALog.m14360f("anet.NetworkConfigCenter", "set cache flag", null, "old", Long.valueOf(f67843h), "new", Long.valueOf(j11));
            f67843h = j11;
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            editorEdit.putLong("Cache.Flag", f67843h);
            editorEdit.apply();
            AbstractC22676a.m72234b();
        }
    }

    /* renamed from: y */
    public static void m72626y(String str) throws JSONException {
        if (ALog.m14361g(2)) {
            ALog.m14360f("anet.NetworkConfigCenter", "setDegradeRequestList", null, "Degrade List", str);
        }
        if (TextUtils.isEmpty(str)) {
            f67853r = null;
            return;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                try {
                    if ("*".equals(obj)) {
                        concurrentHashMap.put(next, f67847l);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i11 = 0; i11 < length; i11++) {
                            Object obj2 = jSONArray.get(i11);
                            if (obj2 instanceof String) {
                                arrayList.add((String) obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            concurrentHashMap.put(next, arrayList);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
        } catch (JSONException e11) {
            ALog.m14358d("anet.NetworkConfigCenter", "parse jsonObject failed", null, e11, new Object[0]);
        }
        f67853r = concurrentHashMap;
    }

    /* renamed from: z */
    public static void m72627z(boolean z11) {
        f67850o = z11;
    }
}
