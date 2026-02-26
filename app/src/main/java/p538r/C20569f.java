package p538r;

import android.annotation.SuppressLint;
import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.packageapp.zipapp.data.ZipUpdateInfoEnum;
import android.taobao.windvane.packageapp.zipapp.data.ZipUpdateTypeEnum;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.aliexpress.module.share.service.ShareConstants;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import com.taobao.zcache.ZCacheManager;
import com.taobao.zcache.model.ZCacheResourceResponse;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p173e0.C14105c;
import p202f.C14319a;
import p235g0.AbstractC14671l;
import p235g0.AbstractC14673n;
import p317j0.C17378k;
import p418n.AbstractC19260a;
import p502q.C20327n;
import p502q.InterfaceC20329p;
import p595s.C21327d;
import p610t.C21653a;
import p610t.C21655c;
import p662v.C22309a;
import p662v.C22310b;
import p662v.C22314f;
import p692w.C22604c;
import p692w.C22606e;
import p764y.C23077a;
import p764y.C23078b;
import p764y.C23081e;
import p764y.C23082f;
import p764y.C23084h;

/* renamed from: r.f */
/* loaded from: classes.dex */
public class C20569f {
    public static final String TAG = "PackageApp-Runtime";

    /* renamed from: r.f$a */
    /* loaded from: classes3.dex */
    public static class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f60598a;

        public a(String str, b bVar) {
            this.f60598a = str;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            C20569f.getZCacheResourceResponse(this.f60598a);
            throw null;
        }
    }

    /* renamed from: r.f$b */
    /* loaded from: classes3.dex */
    public interface b {
    }

    /* renamed from: a */
    public static String m65766a(String str, String str2) {
        int i11 = 0;
        while ('/' == str2.charAt(i11)) {
            i11++;
        }
        if (i11 != 0) {
            str2 = str2.substring(i11);
        }
        return str + "/" + str2;
    }

    /* renamed from: b */
    public static boolean m65767b(String str) {
        double appSample = C23081e.getInstance().getAppSample(str);
        double dRandom = Math.random();
        if (dRandom >= appSample) {
            if (!AbstractC14671l.m51726h()) {
                return false;
            }
            AbstractC14671l.m51719a(TAG, "采样率不满足要求，不对【" + str + "】进行校验 当前配置采样率为: " + appSample + "  获取的随机值为:" + dRandom);
            return false;
        }
        if (!AbstractC14671l.m51726h()) {
            return true;
        }
        AbstractC14671l.m51719a(TAG, "采样率满足要求，对【" + str + "】进行校验 当前配置采样率为: " + appSample + "  获取的随机值为:" + dRandom);
        return true;
    }

    public static boolean canSupportPackageApp(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.contains(OConstant.HTTP)) {
                str = str.replace("https", OConstant.HTTP);
            } else {
                str = "http:" + str;
            }
        }
        String locPathByUrl = C23084h.getLocPathByUrl(str);
        if (TextUtils.isEmpty(locPathByUrl)) {
            return false;
        }
        return new File(locPathByUrl).exists();
    }

    public static C22604c getAppInfoByUrl(String str) {
        String zipAppName = C22314f.getInstance().getZipAppName(str);
        if (zipAppName == null) {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a(TAG, "PackageappforDebug :appName==null[" + str + "]");
            }
            return null;
        }
        try {
            C22604c appInfo = C22309a.getLocGlobalConfig().getAppInfo(zipAppName);
            if (appInfo != null) {
                return appInfo;
            }
            if (C0301a.f761b.f42345E) {
                C22604c c22604c = new C22604c();
                c22604c.name = zipAppName;
                c22604c.isOptional = true;
                C22309a.updateGlobalConfig(c22604c, null, false);
                C20564a.getInstance().resetConfig();
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51719a(TAG, "PackageappforDebug :autoRegist [" + zipAppName + "]");
                }
            }
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a(TAG, "PackageappforDebug :appInfo==null[" + str + "]");
            }
            return null;
        } catch (Exception e11) {
            AbstractC14671l.m51722d(TAG, "PackageappforDebug 通过url获取APPinfo异常ul: [" + str + "  appName:" + zipAppName + "],errorMag:" + e11.getMessage());
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"NewApi"})
    public static WebResourceResponse getResourceResponse(String str, C22604c c22604c) {
        WebResourceResponse webResourceResponse;
        String strM51754j;
        long jCurrentTimeMillis;
        String strIsAvailable;
        String str2;
        long jCurrentTimeMillis2;
        JSONObject jSONObject;
        String str3 = "unknown-0";
        try {
            jCurrentTimeMillis = System.currentTimeMillis();
            strM51754j = AbstractC14673n.m51754j(str);
            try {
                strIsAvailable = isAvailable(strM51754j, c22604c);
                if (c22604c != null) {
                    c22604c.errorCode = C23084h.getErrorCode(strIsAvailable);
                    if (TextUtils.isEmpty(c22604c.mappingUrl)) {
                        c22604c.errorCode = "403";
                    }
                }
            } catch (Exception e11) {
                e = e11;
                webResourceResponse = null;
            }
        } catch (Exception e12) {
            e = e12;
            webResourceResponse = null;
            strM51754j = str;
        }
        try {
            if (c22604c == null || strIsAvailable != null) {
                if (C20327n.getPackageMonitorInterface() != null) {
                    InterfaceC20329p packageMonitorInterface = C20327n.getPackageMonitorInterface();
                    if (c22604c == null) {
                        str2 = "unknown-0";
                    } else {
                        str2 = c22604c.name + "-0";
                    }
                    packageMonitorInterface.commitPackageVisitError(str2, strM51754j, strIsAvailable);
                }
                return null;
            }
            if (c22604c.status != C23082f.ZIP_REMOVED) {
                String urlSuffix = C23084h.parseUrlSuffix(c22604c, strM51754j);
                if (C23081e.getInstance().getAppResInfo(c22604c, strM51754j) == null) {
                    c22604c.errorCode = ShareConstants.PARAMS_INVALID;
                }
                if (urlSuffix != null) {
                    byte[] zipAppResByte = C20572i.getInstance().readZipAppResByte(c22604c, urlSuffix, false);
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    String strM51746b = AbstractC14673n.m51746b(strM51754j);
                    if (zipAppResByte == null || zipAppResByte.length <= 0) {
                        c22604c.errorCode = "407";
                        if (-1 != strM51754j.indexOf("??") || C20327n.getPackageMonitorInterface() == null) {
                            return null;
                        }
                        C21653a c21653a = C21655c.getInstance().getInfoMap().get(c22604c.name);
                        if (C23081e.getInstance().getAppResInfo(c22604c, strM51754j) == null) {
                            C20327n.getPackageMonitorInterface().commitPackageVisitError(c22604c.name + "-0", strM51754j, "12");
                            AbstractC14671l.m51722d(TAG, "PackageappforDebug 入口:不在预加载包中[" + strM51754j + "]");
                            return null;
                        }
                        if (c21653a.failCount > 100) {
                            c21653a.needReinstall = true;
                        }
                        AbstractC14671l.m51722d(TAG, "PackageappforDebug 入口:未命中[" + strM51754j + "]");
                        C20327n.getPackageMonitorInterface().commitPackageVisitError(c22604c.name + "-0", strM51754j, "12");
                        return null;
                    }
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(zipAppResByte);
                    if (m65767b(c22604c.name)) {
                        webResourceResponse = null;
                        if (!C23081e.getInstance().isFileSecrity(strM51754j, zipAppResByte, C20572i.getInstance().getZipResAbsolutePath(c22604c, C23082f.APP_RES_NAME, false), c22604c.name)) {
                            if (C20327n.getPackageMonitorInterface() != null) {
                                C20327n.getPackageMonitorInterface().commitPackageVisitError(c22604c.name + "-0", strM51754j, "10");
                            }
                            return null;
                        }
                        jCurrentTimeMillis2 = System.currentTimeMillis();
                    } else {
                        webResourceResponse = null;
                        jCurrentTimeMillis2 = 0;
                    }
                    AbstractC14671l.m51722d(TAG, "PackageappforDebug  入口:命中[" + strM51754j + "]");
                    long j11 = jCurrentTimeMillis3 - jCurrentTimeMillis;
                    long j12 = jCurrentTimeMillis2 != 0 ? jCurrentTimeMillis2 - jCurrentTimeMillis3 : 0L;
                    if (C20327n.getPackageMonitorInterface() != null) {
                        C20327n.getPackageMonitorInterface().commitPackageVisitInfo(c22604c.name, jCurrentTimeMillis2 == 0 ? "false" : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, j11 + j12, 0L, j11, j12, c22604c.installedSeq);
                        C20327n.getPackageMonitorInterface().commitPackageVisitSuccess(c22604c.name, c22604c.installedSeq);
                    }
                    WebResourceResponse webResourceResponse2 = new WebResourceResponse(strM51746b, C23082f.DEFAULT_ENCODING, byteArrayInputStream);
                    C23077a appResInfo = C23081e.getInstance().getAppResInfo(c22604c, strM51754j);
                    if (appResInfo != null && (jSONObject = appResInfo.mHeaders) != null) {
                        try {
                            webResourceResponse2.setResponseHeaders(C23084h.toMap(jSONObject));
                            return webResourceResponse2;
                        } catch (Exception e13) {
                            AbstractC14671l.m51739u(TAG, "JSON to Map error ： " + e13.getMessage());
                        }
                    }
                    return webResourceResponse2;
                }
            }
            return null;
        } catch (Exception e14) {
            e = e14;
            if (C20327n.getPackageMonitorInterface() != null) {
                InterfaceC20329p packageMonitorInterface2 = C20327n.getPackageMonitorInterface();
                if (c22604c != null) {
                    str3 = c22604c.name + "-0";
                }
                packageMonitorInterface2.commitPackageVisitError(str3, e.getMessage(), "9");
            }
            AbstractC14671l.m51722d(TAG, "PackageappforDebug 入口:访问本地zip资源失败 [" + strM51754j + "]" + e.getMessage());
            return webResourceResponse;
        }
    }

    public static C17378k getWrapResourceResponse(String str, C22606e.a aVar) {
        WebResourceResponse zcacheResourceResponse = getZcacheResourceResponse(str, aVar);
        if (zcacheResourceResponse != null) {
            return new C17378k(zcacheResourceResponse.getMimeType(), zcacheResourceResponse.getEncoding(), zcacheResourceResponse.getData(), zcacheResourceResponse.getResponseHeaders());
        }
        return null;
    }

    public static void getZCacheResourceResponse(String str, b bVar) {
        C14105c.m49823d().m49824a(new a(str, bVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"NewApi"})
    public static WebResourceResponse getZcacheResourceResponse(String str, C22606e.a aVar) {
        WebResourceResponse webResourceResponse;
        long jCurrentTimeMillis;
        C22604c appInfo;
        String strIsAvailable;
        String str2;
        long j11;
        long jCurrentTimeMillis2;
        JSONObject jSONObject;
        if (aVar == null) {
            return null;
        }
        try {
            jCurrentTimeMillis = System.currentTimeMillis();
            appInfo = C22309a.getLocGlobalConfig().getAppInfo(aVar.appName);
            strIsAvailable = isAvailable(str, appInfo);
        } catch (Exception e11) {
            e = e11;
            webResourceResponse = null;
        }
        try {
            if (appInfo == null || strIsAvailable != null) {
                if (C20327n.getPackageMonitorInterface() != null) {
                    InterfaceC20329p packageMonitorInterface = C20327n.getPackageMonitorInterface();
                    if (appInfo == null) {
                        str2 = "unknown-0";
                    } else {
                        str2 = appInfo.name + "-0";
                    }
                    packageMonitorInterface.commitPackageVisitError(str2, str, strIsAvailable);
                }
                aVar.errorCode = C23084h.getErrorCode(strIsAvailable);
                if (appInfo == null) {
                    aVar.errorCode = "401";
                }
                return null;
            }
            byte[] bArrM61818f = AbstractC19260a.m61818f(aVar.path);
            String strM51747c = AbstractC14673n.m51747c(str);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            if (bArrM61818f == null || bArrM61818f.length <= 0) {
                aVar.errorCode = "407";
                if (-1 != str.indexOf("??")) {
                    return null;
                }
                if (C20327n.getPackageMonitorInterface() != null) {
                    if (C23081e.getInstance().getAppResInfo(appInfo, str) != null) {
                        C21655c.getInstance().getInfoMap().get(appInfo.name).needReinstall = true;
                        C20327n.getPackageMonitorInterface().commitPackageVisitError(appInfo.name + "-0", str, "12");
                    } else {
                        C20327n.getPackageMonitorInterface().commitPackageVisitError(appInfo.name + "-0", str, "12");
                    }
                }
                AbstractC14671l.m51722d(TAG, "ZcacheforDebug :命中url 但本地文件读取失败：文件流为空[" + str + "]");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM61818f);
            if (m65767b(appInfo.name)) {
                webResourceResponse = null;
                j11 = 0;
                if (!C23081e.getInstance().isFileSecrity(str, bArrM61818f, aVar.path, appInfo.name)) {
                    if (C20327n.getPackageMonitorInterface() != null) {
                        C20327n.getPackageMonitorInterface().commitPackageVisitError(appInfo.name + "-0", str, "10");
                    }
                    return null;
                }
                jCurrentTimeMillis2 = System.currentTimeMillis();
            } else {
                webResourceResponse = null;
                j11 = 0;
                jCurrentTimeMillis2 = 0;
            }
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a(TAG, "ZcacheforDebug :命中[" + str + "]");
            }
            long j12 = jCurrentTimeMillis3 - jCurrentTimeMillis;
            long j13 = jCurrentTimeMillis2 == j11 ? j11 : jCurrentTimeMillis2 - jCurrentTimeMillis3;
            if (C20327n.getPackageMonitorInterface() != null) {
                C20327n.getPackageMonitorInterface().commitPackageVisitInfo(appInfo.name, jCurrentTimeMillis2 == j11 ? "false" : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, j12 + j13, 0L, j12, j13, appInfo.installedSeq);
                C20327n.getPackageMonitorInterface().commitPackageVisitSuccess(appInfo.name, appInfo.installedSeq);
            }
            WebResourceResponse webResourceResponse2 = new WebResourceResponse(strM51747c, C23082f.DEFAULT_ENCODING, byteArrayInputStream);
            C23077a appResInfo = C23081e.getInstance().getAppResInfo(appInfo, str);
            if (appResInfo != null && (jSONObject = appResInfo.mHeaders) != null) {
                try {
                    webResourceResponse2.setResponseHeaders(C23084h.toMap(jSONObject));
                    return webResourceResponse2;
                } catch (Exception e12) {
                    AbstractC14671l.m51739u(TAG, "JSON to Map error ： " + e12.getMessage());
                }
            }
            return webResourceResponse2;
        } catch (Exception e13) {
            e = e13;
            if (C20327n.getPackageMonitorInterface() != null) {
                C20327n.getPackageMonitorInterface().commitPackageVisitError(aVar.appName + "-" + aVar.seq, e.getMessage(), "9");
            }
            AbstractC14671l.m51722d(TAG, "ZcacheforDebug 入口:访问本地zip资源失败 [" + str + "]" + e.getMessage());
            return webResourceResponse;
        }
    }

    public static String isAvailable(String str, C22604c c22604c) {
        if (c22604c == null) {
            return InterfaceC20329p.NOT_INSTALL_FAILED;
        }
        if (c22604c.status == C23082f.ZIP_REMOVED) {
            C21653a c21653a = C21655c.getInstance().getInfoMap().get(c22604c.name);
            if (c21653a == null || c21653a.count < 1.0d) {
                return "24";
            }
            c22604c.status = C23082f.ZIP_NEWEST;
            return "24";
        }
        if (c22604c.getInfo() == ZipUpdateInfoEnum.ZIP_UPDATE_INFO_DELETE) {
            return InterfaceC20329p.ZIP_REMOVED_BY_CONFIG;
        }
        if (c22604c.installedSeq == 0) {
            return c22604c.f67216s == 0 ? InterfaceC20329p.ZIP_CONFIG_EMPTY_FAILED : InterfaceC20329p.NOT_INSTALL_FAILED;
        }
        if (C0301a.f761b.f42371d == 0) {
            return "23";
        }
        if (c22604c.getUpdateType() == ZipUpdateTypeEnum.ZIP_APP_TYPE_ONLINE) {
            return "22";
        }
        if (c22604c.getUpdateType() != ZipUpdateTypeEnum.ZIP_APP_TYPE_FORCE || c22604c.installedSeq == c22604c.f67216s) {
            return null;
        }
        return "21";
    }

    public static boolean isLocalVisit(String str) {
        String zipAppName = C22314f.getInstance().getZipAppName(str);
        if (zipAppName != null) {
            return isAvailable(str, C22309a.getLocGlobalConfig().getAppInfo(zipAppName)) == null;
        }
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a(TAG, "PackageappforDebug :appName==null[" + str + "]");
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.webkit.WebResourceResponse makeComboRes(java.lang.String r34, p764y.C23078b r35, java.util.Map<java.lang.String, java.lang.String> r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 723
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p538r.C20569f.makeComboRes(java.lang.String, y.b, java.util.Map):android.webkit.WebResourceResponse");
    }

    public static void registerApp(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        WVResult wVResult = new WVResult();
        try {
            String strOptString = new JSONObject(str).optString("appName");
            C22604c c22604c = new C22604c();
            c22604c.name = strOptString;
            c22604c.isOptional = true;
            C22309a.updateGlobalConfig(c22604c, null, false);
            wVCallBackContext.success();
        } catch (JSONException unused) {
            AbstractC14671l.m51722d(TAG, "param parse to JSON error, param=" + str);
            wVResult.setResult("HY_PARAM_ERR");
            wVCallBackContext.error(wVResult);
        }
    }

    public static C22310b getZCacheResourceResponse(String str) throws Throwable {
        String str2;
        C17378k wrapResourceResponse;
        String str3;
        long j11;
        if (C0301a.f761b.f42371d == 0) {
            AbstractC14671l.m51727i(TAG, "packageApp is closed");
            return null;
        }
        String strM51754j = AbstractC14673n.m51754j(str);
        C21327d.getInstance().triggerZCacheConfig();
        if ("3".equals(C14319a.f42266x)) {
            ZCacheResourceResponse zCacheResource = ZCacheManager.instance().getZCacheResource(strM51754j);
            C22310b c22310b = new C22310b();
            if (zCacheResource == null) {
                AbstractC14671l.m51727i("ZCache", "weex use ZCache 3.0, url=[" + strM51754j + "], with response=[null]");
                return c22310b;
            }
            AbstractC14671l.m51727i("ZCache", "weex use ZCache 3.0, url=[" + strM51754j + "], with response:[" + zCacheResource.isSuccess + "]");
            c22310b.encoding = zCacheResource.encoding;
            c22310b.headers = zCacheResource.headers;
            c22310b.inputStream = zCacheResource.inputStream;
            c22310b.isSuccess = zCacheResource.isSuccess;
            c22310b.mimeType = zCacheResource.mimeType;
            return c22310b;
        }
        String strM51745a = AbstractC14673n.m51745a(strM51754j);
        C22606e.a aVarIsZcacheUrl = C22309a.getLocGlobalConfig().isZcacheUrl(strM51745a);
        if (aVarIsZcacheUrl != null) {
            wrapResourceResponse = getWrapResourceResponse(strM51745a, aVarIsZcacheUrl);
            str3 = aVarIsZcacheUrl.appName;
            j11 = aVarIsZcacheUrl.seq;
            str2 = aVarIsZcacheUrl.errorCode;
            aVarIsZcacheUrl.errorCode = null;
        } else {
            str2 = "0";
            wrapResourceResponse = null;
            str3 = null;
            j11 = 0;
        }
        if (wrapResourceResponse != null) {
            C22310b c22310b2 = new C22310b();
            c22310b2.isSuccess = true;
            c22310b2.inputStream = wrapResourceResponse.f50343c;
            c22310b2.mimeType = wrapResourceResponse.f50341a;
            c22310b2.encoding = wrapResourceResponse.f50342b;
            c22310b2.headers = wrapResourceResponse.f50344d;
            c22310b2.insertZCacheInfo(str3, j11, str2);
            return c22310b2;
        }
        C22604c appInfoByUrl = getAppInfoByUrl(strM51745a);
        if (appInfoByUrl != null) {
            wrapResourceResponse = getWrapResourceResponse(strM51745a, appInfoByUrl);
            str3 = appInfoByUrl.name;
            j11 = appInfoByUrl.f67216s;
            str2 = appInfoByUrl.errorCode;
            appInfoByUrl.errorCode = null;
        }
        String zipAppName = C22314f.getInstance().getZipAppName(strM51745a);
        if (zipAppName != null && C22309a.getLocGlobalConfig().getAppInfo(zipAppName) == null) {
            str2 = "401";
        }
        if (wrapResourceResponse != null) {
            C22310b c22310b3 = new C22310b();
            c22310b3.isSuccess = true;
            c22310b3.inputStream = wrapResourceResponse.f50343c;
            c22310b3.mimeType = wrapResourceResponse.f50341a;
            c22310b3.encoding = wrapResourceResponse.f50342b;
            c22310b3.headers = wrapResourceResponse.f50344d;
            c22310b3.insertZCacheInfo(str3, j11, str2);
            return c22310b3;
        }
        C23078b c23078b = new C23078b();
        WebResourceResponse webResourceResponseMakeComboRes = makeComboRes(strM51745a, c23078b, new HashMap());
        if (webResourceResponseMakeComboRes == null) {
            if (TextUtils.isEmpty(str3) || ShareConstants.PARAMS_INVALID.equals(str2)) {
                return null;
            }
            C22310b c22310b4 = new C22310b();
            c22310b4.isSuccess = false;
            c22310b4.insertZCacheInfo(str3, j11, str2);
            return c22310b4;
        }
        String str4 = c23078b.appName;
        if (str4 == null) {
            str4 = "COMBO";
        }
        long j12 = c23078b.seq;
        if (j12 != 0) {
            j11 = j12;
        }
        C22310b c22310b5 = new C22310b();
        c22310b5.isSuccess = true;
        c22310b5.inputStream = webResourceResponseMakeComboRes.getData();
        c22310b5.mimeType = webResourceResponseMakeComboRes.getMimeType();
        c22310b5.encoding = webResourceResponseMakeComboRes.getEncoding();
        c22310b5.headers = webResourceResponseMakeComboRes.getResponseHeaders();
        c22310b5.insertZCacheInfo(str4, j11, str2);
        return c22310b5;
    }

    public static C17378k getWrapResourceResponse(String str, C22604c c22604c) {
        WebResourceResponse resourceResponse = getResourceResponse(str, c22604c);
        if (resourceResponse != null) {
            return new C17378k(resourceResponse.getMimeType(), resourceResponse.getEncoding(), resourceResponse.getData(), resourceResponse.getResponseHeaders());
        }
        return null;
    }
}
