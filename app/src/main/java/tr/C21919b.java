package tr;

import android.app.Application;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.imagestrategy.util.AEImageUrlStrategy;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;

/* renamed from: tr.b */
/* loaded from: classes.dex */
public class C21919b {

    /* renamed from: c */
    public static HashMap f65251c;

    /* renamed from: d */
    public static C21919b f65252d;

    /* renamed from: a */
    public Application f65253a;

    /* renamed from: b */
    public InterfaceC21918a f65254b;

    static {
        HashMap map = new HashMap();
        f65251c = map;
        map.put("globalSwitch", "1");
        f65251c.put("domainSwitch", "1");
        f65251c.put("modules", "detail,default,search,home");
        f65251c.put("detail", "{ \"highNetQ\": \"q90\", \"lowNetQ\": \"q50\", \"highNetSharpen\": \"\", \"lowNetSharpen\": \"\", \"highNetScale\": \"1\", \"normalNetScale\": \"0.7\",\"lowNetScale\": \"0.7\", \"useWebP\": 1 }");
        f65252d = null;
    }

    public C21919b(Application application, InterfaceC21918a interfaceC21918a) {
        this.f65253a = application;
        this.f65254b = interfaceC21918a;
        AEImageUrlStrategy.m29994p().m30029s(this.f65253a);
    }

    /* renamed from: b */
    public static C21919b m69977b() {
        return f65252d;
    }

    /* renamed from: d */
    public static C21919b m69978d(Application application, InterfaceC21918a interfaceC21918a) {
        if (f65252d == null) {
            f65252d = new C21919b(application, interfaceC21918a);
        }
        return f65252d;
    }

    /* renamed from: a */
    public synchronized void m69979a() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f65253a);
        String string = defaultSharedPreferences.getString("image_strategy_cdnImageSizes", (String) f65251c.get("cdnImageSizes"));
        String string2 = defaultSharedPreferences.getString("image_strategy_cdn10000Width", (String) f65251c.get("cdn10000Width"));
        String string3 = defaultSharedPreferences.getString("image_strategy_cdn10000Height", (String) f65251c.get("cdn10000Height"));
        String string4 = defaultSharedPreferences.getString("image_strategy_xzcdnImageSizes", (String) f65251c.get("xzcdnImageSizes"));
        String string5 = defaultSharedPreferences.getString("image_strategy_domainDest", (String) f65251c.get("domainDest"));
        String string6 = defaultSharedPreferences.getString("image_strategy_domainSwitch", (String) f65251c.get("domainSwitch"));
        String string7 = defaultSharedPreferences.getString("image_strategy_globalSwitch", (String) f65251c.get("globalSwitch"));
        String string8 = defaultSharedPreferences.getString("image_strategy_aliCdnDomain", (String) f65251c.get("aliCdnDomain"));
        String string9 = defaultSharedPreferences.getString("image_strategy_exactExcludeDomain", (String) f65251c.get("exactExcludeDomain"));
        String string10 = defaultSharedPreferences.getString("image_strategy_fuzzyExcludePath", (String) f65251c.get("fuzzyExcludePath"));
        String string11 = defaultSharedPreferences.getString("image_strategy_domainConvertExcludePath", (String) f65251c.get("domainConvertExcludePath"));
        String string12 = defaultSharedPreferences.getString("image_strategy_modules", (String) f65251c.get("modules"));
        String string13 = defaultSharedPreferences.getString("image_strategy_levelModelImageSizes", "");
        String string14 = defaultSharedPreferences.getString("image_strategy_levelModelXZImageSizes", "");
        AEImageUrlStrategy.m29994p().m30030t(m69986j(string), m69986j(string2), m69986j(string3), m69986j(string4), m69986j(string13), m69986j(string14), m69985i(string12), string5, m69987k(string11), m69987k(string8), m69987k(string9), m69987k(string10), m69982f(string7), m69982f(string6), defaultSharedPreferences.getString("image_strategy_levelRatio", ""), true);
    }

    /* renamed from: c */
    public InterfaceC21918a m69980c() {
        return this.f65254b;
    }

    /* renamed from: e */
    public synchronized void m69981e() {
        try {
            String strMo29871b = this.f65254b.mo29871b("android_image_strategy_config", "cdnImageSizes", "");
            String strMo29871b2 = this.f65254b.mo29871b("android_image_strategy_config", "cdn10000Width", "");
            String strMo29871b3 = this.f65254b.mo29871b("android_image_strategy_config", "cdn10000Height", "");
            String strMo29871b4 = this.f65254b.mo29871b("android_image_strategy_config", "xzcdnImageSizes", "");
            String strMo29871b5 = this.f65254b.mo29871b("android_image_strategy_config", "levelModelImageSizes", "");
            String strMo29871b6 = this.f65254b.mo29871b("android_image_strategy_config", "levelModelXZImageSizes", "");
            String strMo29871b7 = this.f65254b.mo29871b("android_image_strategy_config", "domainDest", "");
            String strMo29871b8 = this.f65254b.mo29871b("android_image_strategy_config", "aliCdnDomain", "");
            String strMo29871b9 = this.f65254b.mo29871b("android_image_strategy_config", "exactExcludeDomain", "");
            String strMo29871b10 = this.f65254b.mo29871b("android_image_strategy_config", "fuzzyExcludePath", "");
            String strMo29871b11 = this.f65254b.mo29871b("android_image_strategy_config", "domainConvertExcludePath", "");
            String strMo29871b12 = this.f65254b.mo29871b("android_image_strategy_config", "levelRatio", "");
            String strMo29871b13 = this.f65254b.mo29871b("android_image_strategy_config", "domainSwitch", (String) f65251c.get("domainSwitch"));
            String strMo29871b14 = this.f65254b.mo29871b("android_image_strategy_config", "globalSwitch", (String) f65251c.get("globalSwitch"));
            String strMo29871b15 = this.f65254b.mo29871b("android_image_strategy_config", "modules", (String) f65251c.get("modules"));
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.f65253a).edit();
            editorEdit.putString("image_strategy_cdnImageSizes", strMo29871b);
            editorEdit.putString("image_strategy_cdn10000Width", strMo29871b2);
            editorEdit.putString("image_strategy_cdn10000Height", strMo29871b3);
            editorEdit.putString("image_strategy_xzcdnImageSizes", strMo29871b4);
            editorEdit.putString("image_strategy_levelModelImageSizes", strMo29871b5);
            editorEdit.putString("image_strategy_levelModelXZImageSizes", strMo29871b6);
            editorEdit.putString("image_strategy_domainDest", strMo29871b7);
            editorEdit.putString("image_strategy_domainSwitch", strMo29871b13);
            editorEdit.putString("image_strategy_globalSwitch", strMo29871b14);
            editorEdit.putString("image_strategy_aliCdnDomain", strMo29871b8);
            editorEdit.putString("image_strategy_exactExcludeDomain", strMo29871b9);
            String str = strMo29871b10;
            editorEdit.putString("image_strategy_fuzzyExcludePath", str);
            editorEdit.putString("image_strategy_domainConvertExcludePath", strMo29871b11);
            editorEdit.putString("image_strategy_modules", strMo29871b15);
            editorEdit.putString("image_strategy_levelRatio", strMo29871b12);
            String[] strArrSplit = strMo29871b15.split(",");
            int i11 = 0;
            while (i11 < strArrSplit.length) {
                InterfaceC21918a interfaceC21918a = this.f65254b;
                int i12 = i11;
                String[] strArr = strArrSplit;
                String str2 = strArr[i12];
                editorEdit.putString("image_strategy_" + strArr[i12], interfaceC21918a.mo29871b("android_image_strategy_config", str2, (String) f65251c.get(str2)));
                i11 = i12 + 1;
                strArrSplit = strArr;
                str = str;
            }
            editorEdit.apply();
            AEImageUrlStrategy.m29994p().m30030t(m69986j(strMo29871b), m69986j(strMo29871b2), m69986j(strMo29871b3), m69986j(strMo29871b4), m69986j(strMo29871b5), m69986j(strMo29871b6), m69985i(strMo29871b15), strMo29871b7, m69987k(strMo29871b11), m69987k(strMo29871b8), m69987k(strMo29871b9), m69987k(str), m69982f(strMo29871b14), m69982f(strMo29871b13), strMo29871b12, true);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: f */
    public final boolean m69982f(String str) {
        return MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str) || "1".equals(str);
    }

    /* renamed from: g */
    public final double m69983g(String str) {
        try {
            return Double.parseDouble(str);
        } catch (Exception unused) {
            return 1.0d;
        }
    }

    /* renamed from: h */
    public final int m69984h(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: i */
    public final HashMap m69985i(String str) {
        JSONObject object;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(",");
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            String string = PreferenceManager.getDefaultSharedPreferences(this.f65253a).getString("image_strategy_" + strArrSplit[i11], (String) f65251c.get(strArrSplit[i11]));
            if (!TextUtils.isEmpty(string)) {
                try {
                    object = JSON.parseObject(string);
                } catch (Exception e11) {
                    e11.printStackTrace();
                    object = null;
                }
                if (object != null) {
                    AEImageUrlStrategy.ServiceImageSwitch serviceImageSwitch = new AEImageUrlStrategy.ServiceImageSwitch();
                    serviceImageSwitch.m30045i(strArrSplit[i11]);
                    serviceImageSwitch.m30053q(m69982f(object.getString("useWebP")));
                    serviceImageSwitch.m30046j(object.getString("highNetQ"));
                    serviceImageSwitch.m30049m(object.getString("lowNetQ"));
                    serviceImageSwitch.m30048l(object.getString("highNetSharpen"));
                    serviceImageSwitch.m30051o(object.getString("lowNetSharpen"));
                    serviceImageSwitch.m30047k(m69983g(object.getString("highNetScale")));
                    serviceImageSwitch.m30052p(m69983g(object.getString("normalNetScale")));
                    serviceImageSwitch.m30050n(m69983g(object.getString("lowNetScale")));
                    map.put(strArrSplit[i11], serviceImageSwitch);
                }
            }
        }
        return map;
    }

    /* renamed from: j */
    public final int[] m69986j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(",");
        int length = strArrSplit.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = m69984h(strArrSplit[i11]);
        }
        return iArr;
    }

    /* renamed from: k */
    public final String[] m69987k(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.split(",");
    }
}
