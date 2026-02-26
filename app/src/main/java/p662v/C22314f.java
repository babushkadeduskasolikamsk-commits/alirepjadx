package p662v;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import com.aliexpress.module.share.service.ShareConstants;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Hashtable;
import org.json.JSONObject;
import p235g0.AbstractC14661b;
import p235g0.AbstractC14671l;
import p538r.C20568e;
import p764y.C23084h;

/* renamed from: v.f */
/* loaded from: classes3.dex */
public class C22314f {
    public static final String DATA_KEY = "WVZipPrefixesData";
    public static final String SPNAME = "WVZipPrefixes";

    /* renamed from: d */
    public static C22314f f66359d;

    /* renamed from: a */
    public String f66360a = "PackageApp-ZipPrefixesManager";

    /* renamed from: b */
    public Hashtable f66361b = null;

    /* renamed from: c */
    public HashSet f66362c = null;
    public String prefix = "{}";

    public static C22314f getInstance() {
        if (f66359d == null) {
            synchronized (C22314f.class) {
                try {
                    if (f66359d == null) {
                        C22314f c22314f = new C22314f();
                        f66359d = c22314f;
                        c22314f.m71200a();
                    }
                } finally {
                }
            }
        }
        return f66359d;
    }

    /* renamed from: a */
    public final void m71200a() {
        String strM51680j = AbstractC14661b.m51680j(SPNAME, DATA_KEY, "");
        if (TextUtils.isEmpty(strM51680j)) {
            AbstractC14671l.m51739u("ZipPrefixesManager", "zipPrefixes readFile is empty data");
            return;
        }
        Hashtable<String, Hashtable<String, String>> prefixes = C23084h.parsePrefixes(strM51680j);
        this.f66361b = prefixes;
        if (prefixes != null && prefixes.size() > 0) {
            m71201b();
            AbstractC14671l.m51727i("ZipPrefixesManager", "zipPrefixes parse success");
        } else {
            AbstractC14671l.m51739u("ZipPrefixesManager", "zipPrefixes parse failed");
            C20568e.getInstance().resetConfig();
            AbstractC14661b.m51683m("wv_main_config", "prefixes", "0");
        }
    }

    /* renamed from: b */
    public final synchronized void m71201b() {
        try {
            Hashtable hashtable = this.f66361b;
            if (hashtable == null || hashtable.size() <= 0) {
                HashSet hashSet = this.f66362c;
                if (hashSet != null) {
                    hashSet.clear();
                }
            } else {
                if (this.f66362c == null) {
                    this.f66362c = new HashSet();
                }
                Enumeration enumerationKeys = this.f66361b.keys();
                while (enumerationKeys.hasMoreElements()) {
                    Hashtable hashtable2 = (Hashtable) this.f66361b.get((String) enumerationKeys.nextElement());
                    if (hashtable2 != null) {
                        this.f66362c.addAll(hashtable2.values());
                    }
                }
                AbstractC14671l.m51727i(this.f66360a, this.f66362c.toString());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void clear() {
        Hashtable hashtable = this.f66361b;
        if (hashtable != null) {
            hashtable.clear();
        }
    }

    public String getZipAppName(String str) {
        Hashtable hashtable = this.f66361b;
        if (hashtable != null && hashtable.size() != 0 && !TextUtils.isEmpty(str)) {
            String strReplaceFirst = str.replaceFirst("http:", "").replaceFirst("https:", "");
            Enumeration enumerationKeys = this.f66361b.keys();
            if (enumerationKeys != null) {
                while (enumerationKeys.hasMoreElements()) {
                    String str2 = (String) enumerationKeys.nextElement();
                    if (strReplaceFirst.startsWith(str2)) {
                        String strReplaceFirst2 = strReplaceFirst.replaceFirst(str2, "");
                        Hashtable hashtable2 = (Hashtable) this.f66361b.get(str2);
                        if (hashtable2 == null) {
                            continue;
                        } else {
                            if (hashtable2.containsKey("*")) {
                                return (String) hashtable2.get("*");
                            }
                            Enumeration enumerationKeys2 = hashtable2.keys();
                            boolean z11 = false;
                            while (enumerationKeys2.hasMoreElements()) {
                                String str3 = (String) enumerationKeys2.nextElement();
                                if ("".equals(str3)) {
                                    z11 = true;
                                } else if (str3.endsWith("/")) {
                                    if (strReplaceFirst2.startsWith(str3)) {
                                        return (String) hashtable2.get(str3);
                                    }
                                } else if (strReplaceFirst2.equals(str3)) {
                                    return (String) hashtable2.get(str3);
                                }
                            }
                            if (z11 && !strReplaceFirst2.contains("/")) {
                                return (String) hashtable2.get("");
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public synchronized boolean isAvailableApp(String str) {
        HashSet hashSet = this.f66362c;
        if (hashSet != null && hashSet.size() != 0) {
            return this.f66362c.contains(str);
        }
        return true;
    }

    public synchronized boolean mergePrefixes(Hashtable<String, Hashtable<String, String>> hashtable) {
        try {
            if (this.f66361b == null) {
                this.f66361b = new Hashtable();
            }
            Enumeration<String> enumerationKeys = hashtable.keys();
            while (enumerationKeys.hasMoreElements()) {
                String strNextElement = enumerationKeys.nextElement();
                Hashtable<String, String> hashtable2 = hashtable.get(strNextElement);
                if (!strNextElement.startsWith(WVUtils.URL_SEPARATOR)) {
                    strNextElement = WVUtils.URL_SEPARATOR + strNextElement;
                }
                if (hashtable2.containsKey("*")) {
                    String str = hashtable2.get("*");
                    if (!TextUtils.isEmpty(str)) {
                        if (str.equals(ShareConstants.PARAMS_INVALID)) {
                            this.f66361b.remove(strNextElement);
                            AbstractC14671l.m51727i(this.f66360a, "mergPrefixes : removeAll :" + strNextElement);
                        } else {
                            Hashtable hashtable3 = new Hashtable();
                            hashtable3.put("*", str);
                            this.f66361b.put(strNextElement, hashtable3);
                        }
                    }
                } else {
                    Hashtable hashtable4 = new Hashtable();
                    Hashtable hashtable5 = (Hashtable) this.f66361b.get(strNextElement);
                    if (hashtable5 != null) {
                        Enumeration enumerationKeys2 = hashtable5.keys();
                        while (enumerationKeys2.hasMoreElements()) {
                            String str2 = (String) enumerationKeys2.nextElement();
                            String str3 = (String) hashtable5.get(str2);
                            if (!"*".equals(str2)) {
                                if (str2.startsWith("/")) {
                                    str2.replaceFirst("/", "");
                                }
                                hashtable4.put(str2, str3);
                                AbstractC14671l.m51727i(this.f66360a, "mergPrefixes : retain :" + strNextElement + ";  appPrefix : " + str2);
                            }
                        }
                    }
                    Enumeration<String> enumerationKeys3 = hashtable2.keys();
                    while (enumerationKeys3.hasMoreElements()) {
                        String strNextElement2 = enumerationKeys3.nextElement();
                        String str4 = hashtable2.get(strNextElement2);
                        if (!ShareConstants.PARAMS_INVALID.equals(str4)) {
                            if (strNextElement2.startsWith("/")) {
                                strNextElement2.replaceFirst("/", "");
                            }
                            hashtable4.put(strNextElement2, str4);
                            AbstractC14671l.m51727i(this.f66360a, "mergPrefixes : add :" + strNextElement + ";  appPrefix : " + strNextElement2);
                        } else if (hashtable4.containsKey(strNextElement2)) {
                            hashtable4.remove(strNextElement2);
                            AbstractC14671l.m51727i(this.f66360a, "mergPrefixes : remove :" + strNextElement + ";  appPrefix : " + strNextElement2);
                        }
                    }
                    this.f66361b.put(strNextElement, hashtable4);
                }
            }
            saveLocalPrefixesData();
        } catch (Throwable th2) {
            throw th2;
        }
        return true;
    }

    public synchronized void saveLocalPrefixesData() {
        if (this.f66361b == null) {
            return;
        }
        String string = new JSONObject(this.f66361b).toString();
        AbstractC14661b.m51683m(SPNAME, DATA_KEY, string);
        m71201b();
        AbstractC14671l.m51727i(this.f66360a, "saveLocalPrefixesData : " + string);
    }
}
