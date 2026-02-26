package p764y;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.packageapp.zipapp.data.ZipAppTypeEnum;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.adjust.sdk.Constants;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import com.taobao.zcache.ZCacheManager;
import com.taobao.zcache.model.ZCacheResourceResponse;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p202f.C14319a;
import p235g0.AbstractC14661b;
import p235g0.AbstractC14671l;
import p235g0.AbstractC14673n;
import p317j0.C17378k;
import p418n.AbstractC19260a;
import p502q.C20327n;
import p538r.C20568e;
import p538r.C20569f;
import p538r.C20572i;
import p595s.C21327d;
import p662v.C22309a;
import p662v.C22311c;
import p692w.C22602a;
import p692w.C22602a.a;
import p692w.C22604c;
import p692w.C22606e;
import p764y.C23079c;

/* renamed from: y.h */
/* loaded from: classes.dex */
public class C23084h {
    public static String ZIP_APP_PATH = "app";

    public static String getErrorCode(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.getClass();
        switch (str) {
        }
        return null;
    }

    public static InputStream getInputStreamByUrl(String str) throws Throwable {
        if (C0301a.f761b.f42371d == 0) {
            AbstractC14671l.m51727i("ZipAppUtils", "packageApp is closed");
            return null;
        }
        String strM51745a = AbstractC14673n.m51745a(AbstractC14673n.m51754j(str));
        C21327d.getInstance().triggerZCacheConfig();
        if ("3".equals(C14319a.f42266x)) {
            ZCacheResourceResponse zCacheResource = ZCacheManager.instance().getZCacheResource(strM51745a);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getInputStreamByUrl，url=[");
            sb2.append(strM51745a);
            sb2.append("], with response=[");
            sb2.append(zCacheResource != null && zCacheResource.isSuccess);
            sb2.append("]");
            AbstractC14671l.m51727i("ZCache", sb2.toString());
            if (zCacheResource == null || !zCacheResource.isSuccess) {
                return null;
            }
            return zCacheResource.inputStream;
        }
        C22604c appInfoByUrl = C20569f.getAppInfoByUrl(strM51745a);
        C17378k wrapResourceResponse = appInfoByUrl != null ? C20569f.getWrapResourceResponse(strM51745a, appInfoByUrl) : null;
        if (wrapResourceResponse != null) {
            return wrapResourceResponse.f50343c;
        }
        C22606e.a aVarIsZcacheUrl = C22309a.getLocGlobalConfig().isZcacheUrl(strM51745a);
        if (aVarIsZcacheUrl != null) {
            wrapResourceResponse = C20569f.getWrapResourceResponse(strM51745a, aVarIsZcacheUrl);
        }
        if (wrapResourceResponse != null) {
            return wrapResourceResponse.f50343c;
        }
        try {
            WebResourceResponse webResourceResponseMakeComboRes = C20569f.makeComboRes(strM51745a, null, new HashMap());
            if (webResourceResponseMakeComboRes != null) {
                return webResourceResponseMakeComboRes.getData();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String getLocPathByUrl(String str, boolean z11) {
        if (C14319a.f42267y == null) {
            AbstractC14671l.m51722d("ZipAppUtils", "WindVane is not init");
            return null;
        }
        if (C0301a.f761b.f42371d == 0) {
            AbstractC14671l.m51727i("ZipAppUtils", "packageApp is closed");
            return null;
        }
        String strM51745a = AbstractC14673n.m51745a(AbstractC14673n.m51754j(str));
        C22604c appInfoByUrl = C20569f.getAppInfoByUrl(strM51745a);
        if (appInfoByUrl != null) {
            if (z11 && appInfoByUrl.installedSeq != appInfoByUrl.f67216s) {
                AbstractC14671l.m51727i("ZipAppUtils", strM51745a + " is not installed newest app");
                return null;
            }
            String urlSuffix = parseUrlSuffix(appInfoByUrl, strM51745a);
            if (urlSuffix != null) {
                return C20572i.getInstance().getZipResAbsolutePath(appInfoByUrl, urlSuffix, false);
            }
        }
        C22606e.a aVarIsZcacheUrl = C22309a.getLocGlobalConfig().isZcacheUrl(strM51745a);
        if (aVarIsZcacheUrl != null) {
            return aVarIsZcacheUrl.path;
        }
        return null;
    }

    public static String getStreamByUrl(String str) throws Throwable {
        InputStream inputStreamByUrl = getInputStreamByUrl(str);
        if (inputStreamByUrl == null) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = inputStreamByUrl.read(bArr);
                if (i11 == -1) {
                    return byteArrayOutputStream.toString(Constants.ENCODING);
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean isNeedPreInstall(Context context) {
        String strM51680j = AbstractC14661b.m51680j("WVpackageApp", "wvttid", "");
        String strM50511g = C14319a.m50505e().m50511g();
        boolean z11 = (strM50511g == null || strM51680j.equals(strM50511g)) ? false : true;
        if (!z11) {
            return z11;
        }
        AbstractC14661b.m51683m("WVpackageApp", "wvttid", strM50511g);
        return true;
    }

    public static C22602a parseAppResConfig(String str, boolean z11) {
        try {
            C23079c.a config = C23079c.parseConfig(str, z11, true);
            if (config == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            C22602a c22602a = new C22602a();
            c22602a.f67207tk = config.f68454tk;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                if (next != null && jSONObject2 != null) {
                    C22602a.a aVar = c22602a.new a();
                    aVar.path = next;
                    aVar.f67209v = jSONObject2.getString(MtopJSBridge.MtopJSParam.f38572V);
                    aVar.url = jSONObject2.getString("url");
                    aVar.headers = jSONObject2.optJSONObject(ANetBridge.KEY_HEADER);
                    c22602a.mResfileMap.put(next, aVar);
                }
            }
            return c22602a;
        } catch (Exception e11) {
            AbstractC14671l.m51722d("ZipAppUtils", "parseAppResConfig Exception:" + e11.getMessage());
            return null;
        }
    }

    public static synchronized String parseGlobalConfig2String(C22606e c22606e) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(MtopJSBridge.MtopJSParam.f38572V, c22606e.f67225v);
                jSONObject.put("i", c22606e.f67224i);
                JSONObject jSONObject2 = new JSONObject();
                Map<String, C22604c> appsTable = c22606e.getAppsTable();
                for (String str : appsTable.keySet()) {
                    C22604c c22604c = appsTable.get(str);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(MtopJSBridge.MtopJSParam.f38572V, c22604c.f67218v);
                    jSONObject3.put("f", c22604c.f67215f);
                    jSONObject3.put("z", c22604c.f67219z);
                    jSONObject3.put("s", c22604c.f67216s);
                    jSONObject3.put("t", c22604c.f67217t);
                    jSONObject3.put("status", c22604c.status);
                    jSONObject3.put("mappingUrl", c22604c.mappingUrl);
                    jSONObject3.put("installedSeq", c22604c.installedSeq);
                    jSONObject3.put("installedVersion", c22604c.installedVersion);
                    jSONObject3.put("isOptional", c22604c.isOptional);
                    jSONObject3.put("isPreViewApp", c22604c.isPreViewApp);
                    jSONObject3.put("name", c22604c.name);
                    jSONObject3.put("folders", c22604c.folders);
                    jSONObject2.put(str, jSONObject3);
                }
                jSONObject.put("apps", jSONObject2);
                string = jSONObject.toString();
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51737s("parseGlobalConfig2String", string);
                }
            } catch (Exception e11) {
                AbstractC14671l.m51740v("ZipAppUtils", "Exception on parseConfig", e11, new Object[0]);
                return null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return string;
    }

    public static Hashtable<String, Hashtable<String, String>> parsePrefixes(String str) {
        Hashtable<String, Hashtable<String, String>> hashtable = new Hashtable<>();
        int i11 = 0;
        if (str == null) {
            C20568e.getInstance().updateCount = 0;
            return hashtable;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject != null) {
                    Hashtable<String, String> hashtable2 = new Hashtable<>();
                    Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        hashtable2.put(next2, jSONObjectOptJSONObject.getString(next2));
                        i11++;
                    }
                    hashtable.put(next, hashtable2);
                }
            }
        } catch (Exception e11) {
            AbstractC14671l.m51722d("ZipAppUtils", "parse prefixes Exception:" + e11.getMessage());
        }
        C20568e.getInstance().updateCount = i11;
        return hashtable;
    }

    public static C22606e parseString2GlobalConfig(String str) {
        String next;
        JSONObject jSONObject;
        ArrayList<String> arrayList;
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51737s("parseString2GlobalConfig", str);
        }
        C22606e c22606e = new C22606e();
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            String strOptString = jSONObject2.optString(MtopJSBridge.MtopJSParam.f38572V, "");
            if (TextUtils.isEmpty(strOptString)) {
                c22606e.f67225v = "";
            } else {
                c22606e.f67225v = strOptString;
                c22606e.f67224i = jSONObject2.optString("i", "0");
                if (jSONObject2.optJSONObject("zcache") != null) {
                    c22606e.f67225v = "0";
                    return c22606e;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("apps");
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext() && (jSONObject = jSONObjectOptJSONObject.getJSONObject((next = itKeys.next()))) != null) {
                    C22604c c22604c = new C22604c();
                    c22604c.f67215f = jSONObject.optLong("f", 5L);
                    c22604c.f67218v = jSONObject.optString(MtopJSBridge.MtopJSParam.f38572V, "");
                    c22604c.f67216s = jSONObject.optLong("s", 0L);
                    c22604c.f67217t = jSONObject.optLong("t", 5L);
                    c22604c.f67219z = jSONObject.optString("z", "");
                    c22604c.isOptional = jSONObject.optBoolean("isOptional", false);
                    c22604c.isPreViewApp = jSONObject.optBoolean("isPreViewApp", false);
                    c22604c.installedSeq = jSONObject.optLong("installedSeq", 0L);
                    c22604c.installedVersion = jSONObject.optString("installedVersion", "0.0");
                    c22604c.status = jSONObject.optInt("status", 0);
                    c22604c.name = next;
                    String strOptString2 = jSONObject.optString("folders", "");
                    try {
                        if (!TextUtils.isEmpty(strOptString2) && strOptString2.length() > 3) {
                            c22604c.folders = new ArrayList<>(Arrays.asList(strOptString2.substring(1, strOptString2.lastIndexOf("]")).split(AVFSCacheConstants.COMMA_SEP)));
                            AbstractC14671l.m51722d("Folders", "new folder for " + next + ": " + strOptString2);
                        }
                    } catch (Exception unused) {
                        AbstractC14671l.m51722d("ZipAppUtils", "failed to parse folders : " + next);
                    }
                    c22604c.mappingUrl = jSONObject.optString("mappingUrl", "");
                    if (c22604c.getAppType() == ZipAppTypeEnum.ZIP_APP_TYPE_ZCACHE2 && (TextUtils.isEmpty(c22604c.mappingUrl) || (arrayList = c22604c.folders) == null || arrayList.size() == 0)) {
                        C22311c.parseUrlMappingInfo(c22604c, false, true);
                    }
                    if (TextUtils.isEmpty(c22604c.mappingUrl) && c22604c.getAppType() == ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP) {
                        c22604c.mappingUrl = "//h5." + C14319a.f42264v.getValue() + ".taobao.com/app/" + c22604c.name + "/";
                    }
                    c22606e.putAppInfo2Table(next, c22604c);
                }
            }
        } catch (Exception unused2) {
        }
        return c22606e;
    }

    public static String parseUrlSuffix(C22604c c22604c, String str) {
        if (str != null && c22604c != null) {
            String strReplaceFirst = str.replaceFirst("http:", "").replaceFirst("https:", "");
            if (TextUtils.isEmpty(c22604c.mappingUrl)) {
                if (C20327n.getPackageMonitorInterface() != null && c22604c.installedSeq != 0) {
                    C20327n.getPackageMonitorInterface().commitPackageVisitError(c22604c.name + "-0", c22604c.f67216s + "/" + c22604c.installedSeq + StringUtils.PROCESS_POSTFIX_DELIMITER + str, "13");
                }
                return null;
            }
            ArrayList<String> arrayList = c22604c.folders;
            if (arrayList == null || arrayList.size() == 0) {
                if (!strReplaceFirst.startsWith(c22604c.mappingUrl)) {
                    if (C20327n.getPackageMonitorInterface() != null) {
                        C20327n.getPackageMonitorInterface().commitPackageVisitError(c22604c.name + "-0", str, "14");
                    }
                }
                Uri.parse(str).getPath();
                return str.substring(str.indexOf(c22604c.mappingUrl) + c22604c.mappingUrl.length());
            }
            for (int i11 = 0; i11 < c22604c.folders.size(); i11++) {
                if (strReplaceFirst.startsWith(c22604c.mappingUrl + c22604c.folders.get(i11))) {
                    Uri.parse(str).getPath();
                    return str.substring(str.indexOf(c22604c.mappingUrl) + c22604c.mappingUrl.length());
                }
            }
        }
        return null;
    }

    public static Hashtable<String, ArrayList<String>> parseZcacheConfig(String str) {
        Hashtable<String, ArrayList<String>> hashtable = new Hashtable<>();
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        ArrayList<String> arrayList = new ArrayList<>();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i11 = 0; i11 < length; i11++) {
                            arrayList.add(jSONArrayOptJSONArray.getString(i11));
                        }
                        hashtable.put(next, arrayList);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return hashtable;
    }

    public static String parseZcacheMap2String(Hashtable<String, ArrayList<String>> hashtable) {
        return new JSONObject(hashtable).toString();
    }

    public static boolean savaZcacheMapToLoc(Hashtable<String, ArrayList<String>> hashtable) {
        if (hashtable != null) {
            try {
                String zcacheMap2String = parseZcacheMap2String(hashtable);
                AbstractC14671l.m51719a("ZipAppUtils", "ZcacheMap : " + zcacheMap2String);
                return C20572i.getInstance().saveZcacheConfig(zcacheMap2String.getBytes(), false);
            } catch (Exception e11) {
                e11.printStackTrace();
                AbstractC14671l.m51722d("ZipAppUtils", "Zcache 本地配置保存异常失败:" + e11.toString());
            }
        }
        return false;
    }

    public static List<Object> toList(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            Object map = jSONArray.get(i11);
            if (map instanceof JSONArray) {
                map = toList((JSONArray) map);
            } else if (map instanceof JSONObject) {
                map = toMap((JSONObject) map);
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    public static Map<String, Object> toMap(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object map2 = jSONObject.get(next);
            if (map2 instanceof JSONArray) {
                map2 = toList((JSONArray) map2);
            } else if (map2 instanceof JSONObject) {
                map2 = toMap((JSONObject) map2);
            }
            map.put(next, map2);
        }
        return map;
    }

    public static String getStreamByUrl(String str, String str2) {
        C22604c appInfoByUrl;
        String str3 = null;
        if (C14319a.f42267y != null && str != null && str2 != null) {
            String strM51745a = AbstractC14673n.m51745a(AbstractC14673n.m51754j(str2));
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append(C14319a.f42267y.getFilesDir().getAbsolutePath());
            String str4 = File.separator;
            sb2.append(str4);
            sb2.append(C23082f.ZIPAPP_ROOT_APPS_DIR);
            sb2.append(str4 + str);
            String[] list = new File(sb2.toString()).list();
            if (list == null) {
                return null;
            }
            sb2.append(str4);
            sb2.append(list[0]);
            sb2.append(strM51745a.contains(str) ? strM51745a.substring(strM51745a.indexOf(str) + str.length()) : null);
            if (TextUtils.isEmpty(sb2)) {
                return null;
            }
            try {
                String str5 = new String(AbstractC19260a.m61818f(sb2.toString()), Constants.ENCODING);
                try {
                    if (C20327n.getPackageMonitorInterface() == null || (appInfoByUrl = C20569f.getAppInfoByUrl(strM51745a)) == null) {
                        return str5;
                    }
                    C20327n.getPackageMonitorInterface().commitPackageVisitSuccess(appInfoByUrl.name, appInfoByUrl.installedSeq);
                    return str5;
                } catch (Exception unused) {
                    str3 = str5;
                    if (C20327n.getPackageMonitorInterface() != null) {
                        C20327n.getPackageMonitorInterface().commitPackageWarning(str, strM51745a);
                    }
                    return str3;
                }
            } catch (Exception unused2) {
            }
        } else {
            AbstractC14671l.m51722d("ZipAppUtils", "WindVane is not init or param is null");
            return null;
        }
    }

    public static String getLocPathByUrl(String str) {
        return getLocPathByUrl(str, false);
    }
}
