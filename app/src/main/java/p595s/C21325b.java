package p595s;

import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.packageapp.zipapp.ZipAppDownloaderQueue;
import android.webkit.WebResourceResponse;
import com.taobao.orange.OConstant;
import com.taobao.zcache.ZCacheManager;
import com.taobao.zcache.model.ZCacheResourceResponse;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import p142d0.C13868a;
import p142d0.C13870c;
import p142d0.InterfaceC13869b;
import p202f.C14319a;
import p235g0.AbstractC14671l;
import p235g0.AbstractC14673n;
import p317j0.C17378k;
import p502q.C20327n;
import p538r.C20569f;
import p662v.C22309a;
import p662v.C22311c;
import p692w.C22604c;
import p692w.C22606e;

/* renamed from: s.b */
/* loaded from: classes.dex */
public class C21325b implements InterfaceC13869b {

    /* renamed from: a */
    public String f63275a = C21325b.class.getSimpleName();

    /* renamed from: s.b$a */
    /* loaded from: classes3.dex */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (ZipAppDownloaderQueue.getInstance().hasPrefetch) {
                return;
            }
            ZipAppDownloaderQueue.getInstance().startUpdateAppsTask();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v32, types: [java.util.Map] */
    @Override // p142d0.InterfaceC13869b
    public C13870c onEvent(int i11, C13868a c13868a, Object... objArr) throws Throwable {
        Map map;
        if (c13868a == null) {
            return new C13870c(false);
        }
        C21327d.getInstance().triggerZCacheConfig();
        if ("3".equals(C14319a.f42266x)) {
            if ((i11 != 1004 && i11 != 1008) || C0301a.f761b.f42371d == 0) {
                return new C13870c(false);
            }
            String str = c13868a.f41216b;
            if (str != null && str.contains("https")) {
                c13868a.f41216b = c13868a.f41216b.replace("https", OConstant.HTTP);
            }
            c13868a.f41216b = AbstractC14673n.m51754j(c13868a.f41216b);
            HashMap map2 = new HashMap();
            if (i11 == 1008) {
                try {
                    map2 = (Map) objArr[0];
                } catch (Throwable unused) {
                }
            }
            ZCacheResourceResponse zCacheResource = ZCacheManager.instance().getZCacheResource(c13868a.f41216b, map2);
            if (zCacheResource == null) {
                AbstractC14671l.m51727i("ZCache", "H5 use ZCache 3.0, url=[" + c13868a.f41216b + "], with response:[false]");
                return new C13870c(false);
            }
            AbstractC14671l.m51727i("ZCache", "H5 use ZCache 3.0, url=[" + c13868a.f41216b + "] with response:[" + zCacheResource.isSuccess + "]");
            return new C13870c(zCacheResource.isSuccess, new C17378k(zCacheResource.mimeType, zCacheResource.encoding, zCacheResource.inputStream, zCacheResource.headers));
        }
        if (i11 == 6002) {
            AbstractC14671l.m51727i("WVConfigManager", "speed=[" + C14319a.m50505e().m50519o() + "],launch=[" + WVConfigManager.f737i + "]");
            if (WVConfigManager.f737i) {
                AbstractC14671l.m51727i("WVConfigManager", "skip first download");
                new Timer().schedule(new a(), 30000L);
                WVConfigManager.f737i = false;
            } else if (!ZipAppDownloaderQueue.getInstance().hasPrefetch) {
                ZipAppDownloaderQueue.getInstance().startUpdateAppsTask();
            }
        } else if ((i11 == 1004 || i11 == 1008) && C0301a.f761b.f42371d != 0) {
            String str2 = c13868a.f41216b;
            if (str2 != null && str2.contains("https")) {
                c13868a.f41216b = c13868a.f41216b.replace("https", OConstant.HTTP);
            }
            c13868a.f41216b = AbstractC14673n.m51754j(c13868a.f41216b);
            System.currentTimeMillis();
            C22604c appInfoByUrl = C20569f.getAppInfoByUrl(c13868a.f41216b);
            C17378k wrapResourceResponse = appInfoByUrl != null ? C20569f.getWrapResourceResponse(c13868a.f41216b, appInfoByUrl) : null;
            System.currentTimeMillis();
            String strValueOf = "0";
            if (wrapResourceResponse != null) {
                try {
                    strValueOf = String.valueOf(appInfoByUrl.f67216s);
                } catch (Exception unused2) {
                }
                String str3 = strValueOf;
                if (C20327n.getPerformanceMonitor() != null) {
                    if (!AbstractC14673n.m51751g(c13868a.f41216b) || appInfoByUrl == null) {
                        C20327n.getPerformanceMonitor().didGetResourceStatusCode(str2, 200, 3, null, null);
                    } else {
                        C20327n.getPerformanceMonitor().didGetPageStatusCode(str2, 200, 3, appInfoByUrl.f67218v, appInfoByUrl.name, str3, null, null);
                    }
                }
                return new C13870c(true, wrapResourceResponse);
            }
            System.currentTimeMillis();
            C22606e.a aVarIsZcacheUrl = C22309a.getLocGlobalConfig().isZcacheUrl(c13868a.f41216b);
            if (aVarIsZcacheUrl != null) {
                wrapResourceResponse = C20569f.getWrapResourceResponse(c13868a.f41216b, aVarIsZcacheUrl);
            }
            System.currentTimeMillis();
            if (wrapResourceResponse != null) {
                try {
                    strValueOf = String.valueOf(aVarIsZcacheUrl.seq);
                } catch (Exception unused3) {
                }
                String str4 = strValueOf;
                if (C20327n.getPerformanceMonitor() != null) {
                    if (AbstractC14673n.m51751g(c13868a.f41216b)) {
                        C20327n.getPerformanceMonitor().didGetPageStatusCode(str2, 200, 4, aVarIsZcacheUrl.f67226v, aVarIsZcacheUrl.appName, str4, null, null);
                    } else {
                        C20327n.getPerformanceMonitor().didGetResourceStatusCode(str2, 200, 4, null, null);
                    }
                }
                return new C13870c(true, wrapResourceResponse);
            }
            if (i11 == 1008) {
                try {
                    map = (Map) objArr[0];
                } catch (Exception unused4) {
                }
            } else {
                map = null;
            }
            if (map == null) {
                map = new HashMap();
            }
            WebResourceResponse webResourceResponseMakeComboRes = C20569f.makeComboRes(c13868a.f41216b, null, map);
            if (webResourceResponseMakeComboRes != null) {
                return new C13870c(true, new C17378k(webResourceResponseMakeComboRes.getMimeType(), webResourceResponseMakeComboRes.getEncoding(), webResourceResponseMakeComboRes.getData(), webResourceResponseMakeComboRes.getResponseHeaders()));
            }
            AbstractC14671l.m51727i(this.f63275a, str2 + " request online");
        } else if (i11 == 6011) {
            return new C13870c(true, C22311c.getUrlsByAppName((String) objArr[0]));
        }
        return new C13870c(false);
    }
}
