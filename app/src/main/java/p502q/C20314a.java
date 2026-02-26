package p502q;

import android.taobao.windvane.config.C0301a;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import io.appmetrica.analytics.impl.C15856P2;
import org.android.agoo.common.Config;
import org.json.JSONObject;
import p202f.C14319a;
import p235g0.AbstractC14660a;
import p235g0.AbstractC14671l;
import p235g0.AbstractC14673n;
import p692w.C22604c;
import p775ya.AbstractC23168a;

/* renamed from: q.a */
/* loaded from: classes.dex */
public class C20314a {
    public static final String JS_ERROR_POINT = "JavaScriptError";
    public static final String MONITOR_POINT_CORE_INIT_TIME = "CoreInitTime";
    public static final String MONITOR_POINT_CORE_TYPE_BY_PV = "CoreTypeByPV";
    public static final String MONITOR_POINT_DIURNAL_OVERVIEW = "DiurnalOverview";
    public static final String MONITOR_POINT_MULTI_PROCESS = "MultiProcess";
    public static final String MONITOR_POINT_PARAM_PARSE_ERROR = "ParamParseError";
    public static final String MONITOR_POINT_WEBVIEW_WRAP_TYPE = "WebViewWrapType";
    public static final String MONITOR_POINT_WEB_CORE_TYPE = "WebViewCoreType";
    public static final String MONITOR_POINT_WEB_CORE_TYPE_BY_PV = "WebViewCoreTypeByPV";
    public static final String MONITOR_POINT_WV_INIT_TIME = "WVInitTime";
    public static final String MONITOR_POINT_ZCACHE_DOWNLOAD_TIME = "ZCacheDownLoadTime";
    public static final String NATIVE_ERROR_POINT = "NativeError";
    public static boolean OFF = false;

    /* renamed from: a */
    public static boolean f59780a = false;

    /* renamed from: a */
    public static Measure m65013a(String str, double d11, double d12) {
        Measure measure = new Measure(str);
        measure.setRange(Double.valueOf(d11), Double.valueOf(d12));
        return measure;
    }

    public static void commitConifgUpdateError(String str, int i11, String str2) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        AbstractC23168a.d.m73447b("WindVane", Config.TAG, str, Integer.toString(i11), str2);
    }

    public static void commitConifgUpdateInfo(String str, int i11, long j11, int i12, int i13) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("name", str);
            dimensionValueSetCreate.setValue("from", Integer.toString(i11));
            dimensionValueSetCreate.setValue("isSuccess", Integer.toString(i12));
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("updateTime", j11);
            measureValueSetCreate.setValue("updateCount", i13);
            AbstractC23168a.f.m73450a("WindVane", Config.TAG, dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor exception");
        }
    }

    public static void commitConifgUpdateSuccess(String str) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        AbstractC23168a.d.m73448c("WindVane", Config.TAG, str);
    }

    public static void commitCoreInitTime(long j11, String str) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("fromType", str);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("initTime", j11);
            AbstractC23168a.f.m73450a("WindVane", MONITOR_POINT_CORE_INIT_TIME, dimensionValueSetCreate, measureValueSetCreate);
        } catch (Throwable unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor commitCoreInitTime exception");
        }
    }

    public static void commitCoreTypeByPV(String str, String str2) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("fromType", str);
            dimensionValueSetCreate.setValue("coreType", str2);
            AbstractC23168a.f.m73450a("WindVane", MONITOR_POINT_CORE_TYPE_BY_PV, dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor commitCoreTypeByPV exception");
        }
    }

    public static void commitEmptyPage(String str, String str2) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        AbstractC14671l.m51739u("AppMonitorUtil", "Webview commitEmptyPage : " + str);
        AbstractC23168a.d.m73447b("WindVane", "PageEmpty", str, OConstant.CODE_POINT_EXP_BIND_SERVICE, str2);
    }

    public static void commitFail(String str, int i11, String str2, String str3) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        AbstractC23168a.d.m73447b("WindVane", str, str3, Integer.toString(i11), str2);
    }

    public static void commitInSecurityHost(String str) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        AbstractC23168a.d.m73446a("WindVane", "insecurityHost", OConstant.CODE_POINT_EXP_BIND_SERVICE, str);
    }

    public static void commitJsBridgeReturn(String str, String str2, String str3, String str4) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("name", str);
            dimensionValueSetCreate.setValue(ANetBridge.RESULT_KEY, str2);
            dimensionValueSetCreate.setValue("message", str3);
            dimensionValueSetCreate.setValue("url", str4);
            AbstractC23168a.f.m73450a("WindVane", "JSBridgeReturn", dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor commitJsBridgeReturn exception");
        }
    }

    public static void commitOffMonitor(String str, String str2, String str3) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        AbstractC23168a.d.m73447b("WindVane", "OffMonitor", str2, str3, str);
    }

    public static void commitPackageAppUpdateError(String str, String str2, String str3) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        AbstractC23168a.d.m73447b("WindVane", "PackageApp", str3, str, str2);
    }

    public static void commitPackageAppUpdateInfo(C22604c c22604c, String str, String str2, long j11, long j12, long j13, long j14) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("appName", c22604c.name);
            dimensionValueSetCreate.setValue("version", c22604c.f67218v);
            dimensionValueSetCreate.setValue("seq", String.valueOf(c22604c.f67216s));
            dimensionValueSetCreate.setValue("online", str);
            dimensionValueSetCreate.setValue("networkSupport", str2);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("updateTime", j11);
            measureValueSetCreate.setValue("downloadTime", j12);
            measureValueSetCreate.setValue("publishTime", j13);
            measureValueSetCreate.setValue("notificationTime", j14);
            AbstractC23168a.f.m73450a("WindVane", "PackageApp", dimensionValueSetCreate, measureValueSetCreate);
            AbstractC14671l.m51727i("AppMonitorUtil", "app publishTime : " + j13 + " online : " + str);
        } catch (Exception unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor exception");
        }
    }

    public static void commitPackageAppUpdateSuccess(String str) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        AbstractC23168a.d.m73448c("WindVane", "PackageApp", str);
    }

    public static void commitPackageAppVisitError(String str, String str2, String str3) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        AbstractC23168a.d.m73447b("WindVane", "PackageAppVisit", str, str3, str2);
    }

    public static void commitPackageAppWarning(String str, String str2) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        AbstractC23168a.d.m73447b("WindVane", "PackageWarning", str, "1", str2);
    }

    public static void commitPackageClearUpInfo(long j11, int i11, int i12, int i13, float f11, int i14, int i15, float f12, int i16) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("cleanCause", String.valueOf(i16));
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("beforeDelSpace", j11);
            measureValueSetCreate.setValue("expectedNum", i11);
            measureValueSetCreate.setValue("installedNum", i12);
            measureValueSetCreate.setValue("willDeleteCount", i13);
            measureValueSetCreate.setValue("customRadio", f11);
            measureValueSetCreate.setValue("noCacheCount", i14);
            measureValueSetCreate.setValue("normalCount", i15);
            measureValueSetCreate.setValue("noCacheRatio", f12);
            AbstractC23168a.f.m73450a("WindVane", "PackageCleanUp", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor commitPackageClearUpInfo exception");
        }
    }

    public static void commitPackageQueueInfo(String str, long j11, long j12) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            if (!TextUtils.isEmpty(str)) {
                dimensionValueSetCreate.setValue("isInitialUpdate", str);
            }
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("updateCount", j11);
            measureValueSetCreate.setValue("successCount", j12);
            AbstractC23168a.f.m73450a("WindVane", "PackageQueue", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor commitPackageQueueInfo exception");
        }
    }

    public static void commitPackageUpdateStartInfo(long j11, long j12) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("t_startTime", j11);
            measureValueSetCreate.setValue("t_endTime", j12);
            AbstractC23168a.f.m73450a("WindVane", "PackageUpdateStart", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor commitPackageUpdateStartInfo exception");
        }
    }

    public static void commitPackageVisitInfo(String str, String str2, long j11, long j12, long j13, long j14, long j15) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("pkgName", str);
            dimensionValueSetCreate.setValue("hasVerifyTime", str2);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("time", j11);
            measureValueSetCreate.setValue("matchTime", j12);
            measureValueSetCreate.setValue("readTime", j13);
            measureValueSetCreate.setValue("verifyTime", j14);
            AbstractC23168a.f.m73450a("WindVane", "PackageAppVisit", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor commitPackageVisitInfo exception");
        }
    }

    public static void commitPackageVisitStartInfo(String str, long j11) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("pkgName", str);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("time", j11);
            AbstractC23168a.f.m73450a("WindVane", "PackageVisitStart", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor commitPackageVisitStartInfo exception");
        }
    }

    public static void commitPackageVisitSuccess(String str, long j11) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            AbstractC23168a.d.m73448c("WindVane", "PackageAppVisit", str + "-" + j11);
        } catch (Exception unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor commitPackageVisitSuccess exception");
        }
    }

    public static void commitParamParseError(String str, String str2, String str3, String str4) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue(MtopJSBridge.MtopJSParam.PAGE_URL, str);
            dimensionValueSetCreate.setValue("crashInfo", str2);
            dimensionValueSetCreate.setValue("params", str3);
            dimensionValueSetCreate.setValue("invokeMethod", str4);
            AbstractC23168a.f.m73450a("WindVane", MONITOR_POINT_PARAM_PARSE_ERROR, dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor paramParseError exception");
        }
    }

    public static void commitPerformanceInfo(C20324k c20324k) {
        JSONObject jSONObject;
        String str = "AppMonitorUtil";
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            try {
                dimensionValueSetCreate.setValue("url", c20324k.url);
                dimensionValueSetCreate.setValue("via", c20324k.args.via);
                dimensionValueSetCreate.setValue("pkgName", c20324k.stat.packageAppName);
                dimensionValueSetCreate.setValue("pkgVersion", c20324k.stat.packageAppVersion);
                dimensionValueSetCreate.setValue("pkgSeq", c20324k.stat.appSeq);
                dimensionValueSetCreate.setValue("fromType", String.valueOf(c20324k.stat.fromType));
                dimensionValueSetCreate.setValue("hasInit", c20324k.isInit ? "1" : "0");
                dimensionValueSetCreate.setValue("isFinished", String.valueOf(c20324k.stat.finish));
                dimensionValueSetCreate.setValue("statusCode", String.valueOf(c20324k.args.statusCode));
                dimensionValueSetCreate.setValue("verifyError", String.valueOf(c20324k.stat.verifyError));
                dimensionValueSetCreate.setValue("protocolType", c20324k.protocolType);
                dimensionValueSetCreate.setValue("inMainProcess", AbstractC14660a.m51668e(C14319a.f42267y) ? "1" : "0");
                MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
                measureValueSetCreate.setValue("verifyResTime", c20324k.stat.verifyResTime);
                measureValueSetCreate.setValue("verifyTime", c20324k.stat.verifyTime);
                measureValueSetCreate.setValue("verifyCacheSize", c20324k.stat.verifyCacheSize);
                measureValueSetCreate.setValue("allVerifyTime", c20324k.stat.allVerifyTime);
                measureValueSetCreate.setValue("initTime", c20324k.init);
                measureValueSetCreate.setValue("tcp", 0.0d);
                measureValueSetCreate.setValue("ssl", 0.0d);
                measureValueSetCreate.setValue("firstByte", c20324k.stat.firstByteTime);
                measureValueSetCreate.setValue("domLoad", c20324k.stat.onDomLoad);
                measureValueSetCreate.setValue("pageLoad", c20324k.stat.onLoad);
                if (TextUtils.isEmpty(c20324k.performanceInfo)) {
                    jSONObject = null;
                } else {
                    String strSubstring = c20324k.performanceInfo;
                    if (strSubstring.startsWith("\"") && strSubstring.endsWith("\"")) {
                        strSubstring = c20324k.performanceInfo.substring(1, strSubstring.length() - 1);
                    }
                    jSONObject = new JSONObject(strSubstring.replace("\\", ""));
                }
                if (jSONObject != null) {
                    measureValueSetCreate.setValue("c", jSONObject.optInt("c", 0));
                    measureValueSetCreate.setValue("dc", jSONObject.optInt("dc", 0));
                    measureValueSetCreate.setValue("dcl", jSONObject.optInt("dcl", 0));
                    measureValueSetCreate.setValue("dl", jSONObject.optInt("dl", 0));
                    measureValueSetCreate.setValue(BaseMonitor.COUNT_POINT_DNS, jSONObject.optInt(BaseMonitor.COUNT_POINT_DNS, 0));
                    measureValueSetCreate.setValue("lee", jSONObject.optInt("lee", 0));
                    measureValueSetCreate.setValue("les", jSONObject.optInt("les", 0));
                    measureValueSetCreate.setValue("req", jSONObject.optInt("req", 0));
                    measureValueSetCreate.setValue("rpe", jSONObject.optInt("rpe", 0));
                    measureValueSetCreate.setValue("rps", jSONObject.optInt("rps", 0));
                    measureValueSetCreate.setValue("scs", jSONObject.optInt("scs", 0));
                }
                int i11 = c20324k.wvAppMonitor;
                String str2 = "H5";
                if (i11 != 1) {
                    if (i11 == 2) {
                        str2 = "H5_2";
                    } else if (i11 == 3) {
                        str2 = "H5_3";
                    } else if (i11 == 4) {
                        str2 = "H5_4";
                    } else if (i11 == 5) {
                        str2 = "H5_5";
                    }
                }
                AbstractC23168a.f.m73450a("WindVane", str2, dimensionValueSetCreate, measureValueSetCreate);
                if (!AbstractC14671l.m51726h() || c20324k.stat == null) {
                    return;
                }
                str = "AppMonitorUtil";
                AbstractC14671l.m51722d(str, "PERFORMANCE : " + c20324k.url + ": pageLoad : " + c20324k.stat.onLoad + " fromType : " + c20324k.stat.fromType);
            } catch (Exception unused) {
                str = "AppMonitorUtil";
                AbstractC14671l.m51727i(str, "AppMonitor exception");
            }
        } catch (Exception unused2) {
        }
    }

    public static void commitRenderType(String str, String str2, String str3, String str4) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("url", str);
            dimensionValueSetCreate.setValue("r_type", str2);
            dimensionValueSetCreate.setValue("process_mode", str3);
            dimensionValueSetCreate.setValue(C15856P2.f46649g, str4);
            AbstractC23168a.f.m73450a("WindVane", MONITOR_POINT_MULTI_PROCESS, dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
        }
    }

    public static void commitResourceSize(String str, String str2) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        AbstractC23168a.d.m73447b("WindVane", "ResourceSize", str, "1", str2);
    }

    public static void commitSecurityWarning(String str, String str2) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        AbstractC23168a.d.m73447b("WindVane", "SecurityWarning", str2, OConstant.CODE_POINT_EXP_BIND_SERVICE, str);
    }

    public static void commitStartTimeInfo(String str, long j11) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            if (!TextUtils.isEmpty(str)) {
                dimensionValueSetCreate.setValue("url", AbstractC14673n.m51754j(str));
            }
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("time", j11);
            AbstractC14671l.m51727i("AppMonitorUtil", "Webview start after : " + j11 + "ms, url : " + AbstractC14673n.m51754j(str));
            AbstractC23168a.f.m73450a("WindVane", "WebViewStart", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor commitStartTimeInfo exception");
        }
    }

    public static void commitStatusCode(String str, String str2, String str3, String str4, String str5) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("url", str);
            dimensionValueSetCreate.setValue("isHTML", str4);
            dimensionValueSetCreate.setValue("statusCode", str3);
            dimensionValueSetCreate.setValue(Constants.REFERRER, str2);
            dimensionValueSetCreate.setValue("bizCode", str5);
            AbstractC23168a.f.m73450a("WindVane", "StatusCode", dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Exception unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor commitStatusCode exception");
        }
    }

    public static void commitSuccess(String str, String str2) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        AbstractC23168a.d.m73448c("WindVane", str, str2);
    }

    public static void commitUCWebviewError(String str, String str2, String str3) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        AbstractC23168a.d.m73447b("WindVane", "WVUcwebview", str3, str, str2);
    }

    public static void commitWVInitTime(long j11, long j12) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("tbInitTime", j12);
            measureValueSetCreate.setValue("wvInitTime", j11);
            AbstractC23168a.f.m73450a("WindVane", MONITOR_POINT_WV_INIT_TIME, DimensionValueSet.create(), measureValueSetCreate);
        } catch (Throwable unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor commitWVInitTime exception");
        }
    }

    public static void commitWVWrapType(String str) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("type", str);
            AbstractC23168a.f.m73450a("WindVane", MONITOR_POINT_WEBVIEW_WRAP_TYPE, dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor commitWVWrapType exception");
        }
    }

    public static void commitWebPerfCheckInfo(String str, long j11, String str2, String str3, String str4) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("url", str);
            dimensionValueSetCreate.setValue("version", str2);
            dimensionValueSetCreate.setValue("bizcode", str3);
            dimensionValueSetCreate.setValue(IWaStat.KEY_VERIFY_RESULT, str4);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("score", j11);
            AbstractC23168a.f.m73450a("WindVane", "WebPerformanceCheck", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor commitPackageUpdateStartInfo exception");
        }
    }

    public static void commitZCacheDiurnalOverview(String str) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("installedApps", str);
            AbstractC23168a.f.m73450a("ZCache", MONITOR_POINT_DIURNAL_OVERVIEW, dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor commitZCacheDiurnalOverview exception");
        }
    }

    public static void commitZCacheDownLoadTime(String str, long j11, long j12, long j13, String str2, boolean z11) {
        if (C0301a.f761b.f42372e == 0 || !f59780a) {
            return;
        }
        try {
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("zcacheDownLoadTime", j12);
            measureValueSetCreate.setValue("zcacheTaskTime", j13);
            measureValueSetCreate.setValue("waitTime", j11);
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("appName", str);
            dimensionValueSetCreate.setValue("msg", str2);
            dimensionValueSetCreate.setValue("isSuccess", z11 ? MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES : "false");
            AbstractC23168a.f.m73450a("ZCache", MONITOR_POINT_ZCACHE_DOWNLOAD_TIME, dimensionValueSetCreate, measureValueSetCreate);
        } catch (Throwable unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor commitZCacheDownLoadTime exception");
        }
    }

    public static void init() {
        try {
            f59780a = false;
            DimensionSet dimensionSetCreate = DimensionSet.create();
            dimensionSetCreate.addDimension("isInitialUpdate");
            MeasureSet measureSetCreate = MeasureSet.create();
            measureSetCreate.addMeasure(m65013a("updateCount", 0.1d, 900.0d));
            measureSetCreate.addMeasure(m65013a("successCount", 0.1d, 900.0d));
            AbstractC23168a.m73440f("WindVane", "PackageQueue", measureSetCreate, dimensionSetCreate);
            DimensionSet dimensionSetCreate2 = DimensionSet.create();
            dimensionSetCreate2.addDimension("pkgName");
            dimensionSetCreate2.addDimension("hasVerifyTime");
            MeasureSet measureSetCreate2 = MeasureSet.create();
            measureSetCreate2.addMeasure(m65013a("time", 0.0d, 60000.0d));
            measureSetCreate2.addMeasure(m65013a("matchTime", 0.0d, 60000.0d));
            measureSetCreate2.addMeasure(m65013a("readTime", 0.0d, 60000.0d));
            measureSetCreate2.addMeasure(m65013a("verifyTime", 0.0d, 60000.0d));
            AbstractC23168a.m73440f("WindVane", "PackageAppVisit", measureSetCreate2, dimensionSetCreate2);
            DimensionSet dimensionSetCreate3 = DimensionSet.create();
            dimensionSetCreate3.addDimension("url");
            dimensionSetCreate3.addDimension("version");
            dimensionSetCreate3.addDimension("bizcode");
            dimensionSetCreate3.addDimension(IWaStat.KEY_VERIFY_RESULT);
            MeasureSet measureSetCreate3 = MeasureSet.create();
            measureSetCreate3.addMeasure(m65013a("score", 0.0d, 100.0d));
            AbstractC23168a.m73440f("WindVane", "WebPerformanceCheck", measureSetCreate3, dimensionSetCreate3);
            DimensionSet dimensionSetCreate4 = DimensionSet.create();
            dimensionSetCreate4.addDimension("pkgName");
            MeasureSet measureSetCreate4 = MeasureSet.create();
            measureSetCreate4.addMeasure(m65013a("time", 0.0d, 4.32E7d));
            AbstractC23168a.m73440f("WindVane", "PackageVisitStart", measureSetCreate4, dimensionSetCreate4);
            DimensionSet dimensionSetCreate5 = DimensionSet.create();
            MeasureSet measureSetCreate5 = MeasureSet.create();
            measureSetCreate5.addMeasure(m65013a("t_startTime", 0.0d, 4.32E7d));
            measureSetCreate5.addMeasure(m65013a("t_endTime", 0.0d, 4.32E7d));
            AbstractC23168a.m73440f("WindVane", "PackageUpdateStart", measureSetCreate5, dimensionSetCreate5);
            DimensionSet dimensionSetCreate6 = DimensionSet.create();
            dimensionSetCreate6.addDimension("cleanCause");
            MeasureSet measureSetCreate6 = MeasureSet.create();
            measureSetCreate6.addMeasure("beforeDelSpace");
            measureSetCreate6.addMeasure("expectedNum");
            measureSetCreate6.addMeasure("installedNum");
            measureSetCreate6.addMeasure("willDeleteCount");
            measureSetCreate6.addMeasure("customRadio");
            measureSetCreate6.addMeasure("noCacheCount");
            measureSetCreate6.addMeasure("normalCount");
            measureSetCreate6.addMeasure("noCacheRatio");
            AbstractC23168a.m73440f("WindVane", "PackageCleanUp", measureSetCreate6, dimensionSetCreate6);
            DimensionSet dimensionSetCreate7 = DimensionSet.create();
            dimensionSetCreate7.addDimension("url");
            MeasureSet measureSetCreate7 = MeasureSet.create();
            measureSetCreate7.addMeasure(m65013a("time", 0.0d, 1800000.0d));
            AbstractC23168a.m73440f("WindVane", "WebViewStart", measureSetCreate7, dimensionSetCreate7);
            DimensionSet dimensionSetCreate8 = DimensionSet.create();
            dimensionSetCreate8.addDimension("name");
            dimensionSetCreate8.addDimension("from");
            dimensionSetCreate8.addDimension("isSuccess");
            MeasureSet measureSetCreate8 = MeasureSet.create();
            measureSetCreate8.addMeasure(m65013a("updateTime", 0.0d, 600000.0d));
            measureSetCreate8.addMeasure(m65013a("updateCount", 0.0d, 1000.0d));
            AbstractC23168a.m73440f("WindVane", Config.TAG, measureSetCreate8, dimensionSetCreate8);
            DimensionSet dimensionSetCreate9 = DimensionSet.create();
            dimensionSetCreate9.addDimension("url");
            dimensionSetCreate9.addDimension("isHTML");
            dimensionSetCreate9.addDimension("statusCode");
            dimensionSetCreate9.addDimension(Constants.REFERRER);
            dimensionSetCreate9.addDimension("bizCode");
            AbstractC23168a.m73440f("WindVane", "StatusCode", MeasureSet.create(), dimensionSetCreate9);
            DimensionSet dimensionSetCreate10 = DimensionSet.create();
            dimensionSetCreate10.addDimension("appName");
            dimensionSetCreate10.addDimension("version");
            dimensionSetCreate10.addDimension("seq");
            dimensionSetCreate10.addDimension("online");
            dimensionSetCreate10.addDimension("networkSupport");
            MeasureSet measureSetCreate9 = MeasureSet.create();
            measureSetCreate9.addMeasure(m65013a("updateTime", 0.0d, 600000.0d));
            measureSetCreate9.addMeasure(m65013a("downloadTime", 0.0d, 600000.0d));
            measureSetCreate9.addMeasure(m65013a("publishTime", 0.0d, 6.048E8d));
            measureSetCreate9.addMeasure(m65013a("notificationTime", 0.0d, 6.048E8d));
            AbstractC23168a.m73440f("WindVane", "PackageApp", measureSetCreate9, dimensionSetCreate10);
            DimensionSet dimensionSetCreate11 = DimensionSet.create();
            dimensionSetCreate11.addDimension("name");
            dimensionSetCreate11.addDimension(ANetBridge.RESULT_KEY);
            dimensionSetCreate11.addDimension("msg");
            dimensionSetCreate11.addDimension("url");
            AbstractC23168a.m73440f("WindVane", "JSBridgeReturn", MeasureSet.create(), dimensionSetCreate11);
            MeasureSet measureSetCreate10 = MeasureSet.create();
            measureSetCreate10.addMeasure("tbInitTime");
            measureSetCreate10.addMeasure("wvInitTime");
            AbstractC23168a.m73439e("WindVane", MONITOR_POINT_WV_INIT_TIME, measureSetCreate10);
            DimensionSet dimensionSetCreate12 = DimensionSet.create();
            dimensionSetCreate12.addDimension("installedApps");
            AbstractC23168a.m73440f("ZCache", MONITOR_POINT_DIURNAL_OVERVIEW, MeasureSet.create(), dimensionSetCreate12);
            MeasureSet measureSetCreate11 = MeasureSet.create();
            measureSetCreate11.addMeasure("zcacheDownLoadTime");
            measureSetCreate11.addMeasure("zcacheTaskTime");
            measureSetCreate11.addMeasure("waitTime");
            DimensionSet dimensionSetCreate13 = DimensionSet.create();
            dimensionSetCreate13.addDimension("appName");
            dimensionSetCreate13.addDimension("msg");
            dimensionSetCreate13.addDimension("isSuccess");
            AbstractC23168a.m73440f("ZCache", MONITOR_POINT_ZCACHE_DOWNLOAD_TIME, measureSetCreate11, dimensionSetCreate13);
            DimensionSet dimensionSetCreate14 = DimensionSet.create();
            dimensionSetCreate14.addDimension("type");
            AbstractC23168a.m73440f("WindVane", MONITOR_POINT_WEBVIEW_WRAP_TYPE, MeasureSet.create(), dimensionSetCreate14);
            DimensionSet dimensionSetCreate15 = DimensionSet.create();
            dimensionSetCreate15.addDimension("fromType");
            MeasureSet measureSetCreate12 = MeasureSet.create();
            measureSetCreate12.addMeasure("initTime");
            AbstractC23168a.m73440f("WindVane", MONITOR_POINT_CORE_INIT_TIME, measureSetCreate12, dimensionSetCreate15);
            DimensionSet dimensionSetCreate16 = DimensionSet.create();
            dimensionSetCreate16.addDimension("fromType");
            dimensionSetCreate16.addDimension("coreType");
            AbstractC23168a.m73440f("WindVane", MONITOR_POINT_CORE_TYPE_BY_PV, MeasureSet.create(), dimensionSetCreate16);
            DimensionSet dimensionSetCreate17 = DimensionSet.create();
            dimensionSetCreate17.addDimension("url");
            dimensionSetCreate17.addDimension("r_type");
            dimensionSetCreate17.addDimension("process_mode");
            dimensionSetCreate17.addDimension(C15856P2.f46649g);
            AbstractC23168a.m73440f("WindVane", MONITOR_POINT_MULTI_PROCESS, MeasureSet.create(), dimensionSetCreate17);
            DimensionSet dimensionSetCreate18 = DimensionSet.create();
            dimensionSetCreate18.addDimension(MtopJSBridge.MtopJSParam.PAGE_URL);
            dimensionSetCreate18.addDimension("crashInfo");
            dimensionSetCreate18.addDimension("params");
            dimensionSetCreate18.addDimension("invokeMethod");
            AbstractC23168a.m73440f("WindVane", MONITOR_POINT_PARAM_PARSE_ERROR, MeasureSet.create(), dimensionSetCreate18);
            DimensionSet dimensionSetCreate19 = DimensionSet.create();
            dimensionSetCreate19.addDimension("url");
            dimensionSetCreate19.addDimension("via");
            dimensionSetCreate19.addDimension("pkgName");
            dimensionSetCreate19.addDimension("pkgVersion");
            dimensionSetCreate19.addDimension("pkgSeq");
            dimensionSetCreate19.addDimension("fromType");
            dimensionSetCreate19.addDimension("protocolType");
            dimensionSetCreate19.addDimension("hasInit");
            dimensionSetCreate19.addDimension("isFinished");
            dimensionSetCreate19.addDimension("statusCode");
            dimensionSetCreate19.addDimension("verifyError");
            dimensionSetCreate19.addDimension("inMainProcess");
            MeasureSet measureSetCreate13 = MeasureSet.create();
            measureSetCreate13.addMeasure(m65013a("verifyResTime", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("verifyTime", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("verifyCacheSize", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("allVerifyTime", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("initTime", 0.0d, 60000.0d));
            measureSetCreate13.addMeasure(m65013a("tcp", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("ssl", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("firstByte", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("domLoad", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("pageLoad", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("c", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("dc", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("dcl", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("dl", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a(BaseMonitor.COUNT_POINT_DNS, 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("lee", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("les", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("req", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("rpe", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("rps", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(m65013a("scs", 0.0d, 600000.0d));
            AbstractC23168a.m73440f("WindVane", "H5", measureSetCreate13, dimensionSetCreate19);
            AbstractC23168a.m73440f("WindVane", "H5_2", measureSetCreate13, dimensionSetCreate19);
            AbstractC23168a.m73440f("WindVane", "H5_3", measureSetCreate13, dimensionSetCreate19);
            AbstractC23168a.m73440f("WindVane", "H5_4", measureSetCreate13, dimensionSetCreate19);
            AbstractC23168a.m73440f("WindVane", "H5_5", measureSetCreate13, dimensionSetCreate19);
            f59780a = true;
        } catch (Throwable unused) {
            AbstractC14671l.m51727i("AppMonitorUtil", "AppMonitor not found");
        }
    }
}
