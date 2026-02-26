package com.alibaba.aliexpress.gundam.ocean.mtop;

import android.content.Context;
import android.text.TextUtils;
import com.aliexpress.service.utils.AbstractC8190i;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.Properties;

/* renamed from: com.alibaba.aliexpress.gundam.ocean.mtop.a */
/* loaded from: classes.dex */
public class C4066a {

    /* renamed from: d */
    public static C4066a f13876d;

    /* renamed from: b */
    public Map f13878b;

    /* renamed from: a */
    public Properties f13877a = new Properties();

    /* renamed from: c */
    public String f13879c = "route_api.properties";

    /* renamed from: c */
    public static synchronized C4066a m17090c() {
        try {
            if (f13876d == null) {
                f13876d = new C4066a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f13876d;
    }

    /* renamed from: f */
    public static boolean m17091f(String str, String str2) {
        return (str == null || !str.startsWith("mtop.") || str2 == null || TextUtils.isDigitsOnly(str2)) ? false : true;
    }

    /* renamed from: a */
    public final String m17092a(String str, String str2) {
        return str + "/" + str2;
    }

    /* renamed from: b */
    public String m17093b(String str, String str2) {
        String strM17092a = m17092a(str, str2);
        Map map = this.f13878b;
        return map != null ? (String) map.get(strM17092a) : this.f13877a.getProperty(strM17092a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.content.res.AssetManager] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.io.InputStream] */
    /* renamed from: d */
    public boolean m17094d(Context context) throws Throwable {
        InputStreamReader inputStreamReader;
        Throwable th2;
        InputStreamReader inputStreamReader2;
        IOException e11;
        if (this.f13879c == null) {
            return false;
        }
        ?? assets = context.getAssets();
        try {
            try {
                assets = assets.open(this.f13879c);
            } catch (IOException e12) {
                inputStreamReader2 = null;
                e11 = e12;
                assets = 0;
            } catch (Throwable th3) {
                inputStreamReader = null;
                th2 = th3;
                assets = 0;
            }
            try {
                inputStreamReader2 = new InputStreamReader((InputStream) assets, Charset.defaultCharset());
            } catch (IOException e13) {
                inputStreamReader2 = null;
                e11 = e13;
            } catch (Throwable th4) {
                inputStreamReader = null;
                th2 = th4;
                if (inputStreamReader != null) {
                    try {
                        inputStreamReader.close();
                    } catch (Exception e14) {
                        AbstractC8190i.m30866d("", e14, new Object[0]);
                        throw th2;
                    }
                }
                if (assets != 0) {
                    assets.close();
                }
                throw th2;
            }
            try {
                this.f13877a.load(inputStreamReader2);
                try {
                    inputStreamReader2.close();
                    if (assets == 0) {
                        return true;
                    }
                    assets.close();
                    return true;
                } catch (Exception e15) {
                    AbstractC8190i.m30866d("", e15, new Object[0]);
                    return true;
                }
            } catch (IOException e16) {
                e11 = e16;
                AbstractC8190i.m30864b("Network.GdmApiEngineCfgBusiness", "load web page rule error", e11, new Object[0]);
                if (inputStreamReader2 != null) {
                    try {
                        inputStreamReader2.close();
                    } catch (Exception e17) {
                        AbstractC8190i.m30866d("", e17, new Object[0]);
                        return false;
                    }
                }
                if (assets != 0) {
                    assets.close();
                }
                return false;
            }
        } catch (Throwable th5) {
            th2 = th5;
        }
    }

    /* renamed from: e */
    public boolean m17095e(String str, String str2) {
        Map map = this.f13878b;
        return map != null ? ((String) map.get(m17092a(str, str2))) != null : this.f13877a.getProperty(m17092a(str, str2)) != null;
    }

    /* renamed from: g */
    public void m17096g(Map map) {
        if (map != null) {
            this.f13878b = map;
        }
    }
}
