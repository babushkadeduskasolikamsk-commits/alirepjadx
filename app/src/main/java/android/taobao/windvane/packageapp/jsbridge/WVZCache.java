package android.taobao.windvane.packageapp.jsbridge;

import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.taobao.windvane.packageapp.zipapp.ZipAppDownloaderQueue;
import android.taobao.windvane.packageapp.zipapp.utils.C0398a;
import com.alibaba.wireless.security.SecExceptionCode;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p235g0.AbstractC14664e;
import p235g0.AbstractC14671l;
import p538r.C20569f;
import p662v.C22309a;
import p662v.C22314f;
import p692w.C22604c;

/* loaded from: classes.dex */
public class WVZCache extends WVApiPlugin {
    private static final String TAG = "WVZCache";
    private static long last;

    /* renamed from: android.taobao.windvane.packageapp.jsbridge.WVZCache$a */
    /* loaded from: classes3.dex */
    public static class C0396a extends TimerTask {

        /* renamed from: a */
        public final /* synthetic */ int f1053a;

        public C0396a(int i11) {
            this.f1053a = i11;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ZipAppDownloaderQueue.getInstance().hasPrefetch = true;
            ZipAppDownloaderQueue.getInstance().needDownloadCount = this.f1053a;
            if (WVConfigManager.m939m().m940h(WVConfigManager.WVConfigUpdateFromType.WVConfigUpdateFromTypeActive)) {
                return;
            }
            ZipAppDownloaderQueue.getInstance().startUpdateAppsTask();
        }
    }

    private void _fetch(String str, WVCallBackContext wVCallBackContext) throws JSONException {
        String zipAppName;
        try {
            Iterator<String> itKeys = new JSONObject(str).keys();
            JSONObject jSONObject = new JSONObject();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject2 = new JSONObject();
                if (next.contains("/") && next.contains(WVUtils.URL_SEPARATOR)) {
                    zipAppName = C22314f.getInstance().getZipAppName(next);
                    if (zipAppName == null) {
                        jSONObject2.put("status", "FAILED");
                        jSONObject2.put("errorCode", SecExceptionCode.SEC_ERROE_OPENSDK_INVALID_PARAM);
                        jSONObject2.put("errorMsg", "error prefix");
                        jSONObject.put(next, jSONObject2);
                    }
                } else {
                    zipAppName = next;
                }
                C22604c appInfo = C22309a.getLocGlobalConfig().getAppInfo(zipAppName);
                if (C20569f.isAvailable(next, appInfo) == null) {
                    jSONObject2.put("status", "SUCCESS");
                } else {
                    jSONObject2.put("status", "FAILED");
                    jSONObject2.put("errorCode", appInfo == null ? 3104 : appInfo.status);
                    jSONObject2.put("errorMsg", appInfo == null ? "not install" : "error install");
                }
                jSONObject.put(next, jSONObject2);
            }
            wVCallBackContext.success(jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    private void _miniPrefetch(String str, WVCallBackContext wVCallBackContext) throws JSONException {
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("apps");
            HashSet hashSet = new HashSet();
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                hashSet.add(jSONArray.getString(i11));
            }
            C0398a.getInstance().prefetchApps(hashSet);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    private void _normalTask(WVCallBackContext wVCallBackContext) {
        wVCallBackContext.success();
        if (WVConfigManager.m939m().m940h(WVConfigManager.WVConfigUpdateFromType.WVConfigUpdateFromTypeActive)) {
            return;
        }
        ZipAppDownloaderQueue.getInstance().startUpdateAppsTask();
    }

    private void _prefetch(String str, WVCallBackContext wVCallBackContext) {
        String zipAppName;
        boolean z11;
        wVCallBackContext.success();
        try {
            Iterator<String> itKeys = new JSONObject(str).keys();
            HashSet hashSet = new HashSet();
            boolean z12 = false;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next.contains("/") || next.contains(WVUtils.URL_SEPARATOR)) {
                    zipAppName = C22314f.getInstance().getZipAppName(next);
                    z11 = true;
                } else {
                    z11 = z12;
                    zipAppName = next;
                }
                if (zipAppName == null) {
                    AbstractC14671l.m51722d(TAG, "url: [" + next + "] has no corresponding appName");
                } else {
                    hashSet.add(zipAppName);
                }
                z12 = z11;
            }
            doPrefetch(hashSet, z12);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public static void doPrefetch(Set<String> set, boolean z11) {
        int i11 = 0;
        HashSet hashSet = null;
        for (String str : set) {
            C22604c appInfo = C22309a.getLocGlobalConfig().getAppInfo(str);
            if (appInfo == null) {
                AbstractC14671l.m51722d(TAG, "register app: [" + str + "]");
                C22604c c22604c = new C22604c();
                c22604c.isOptional = true;
                c22604c.name = str;
                C22309a.getLocGlobalConfig().putAppInfo2Table(str, c22604c);
            } else if (appInfo.isAppInstalled()) {
                AbstractC14671l.m51722d(TAG, "duplicate prefetch app: [" + str + "]");
            } else if (z11 && appInfo.getPriority() < 7) {
                AbstractC14671l.m51722d(TAG, "error prefetch [app=" + str + "], for priority = " + appInfo.getPriority());
            } else if (appInfo.tempPriority != 0) {
                AbstractC14671l.m51722d(TAG, "[app=" + str + "] already in prefetch task");
            } else {
                appInfo.tempPriority = appInfo.getPriority();
                appInfo.f67215f = (appInfo.f67215f | 15) & 9;
                i11++;
                if (hashSet == null) {
                    hashSet = new HashSet();
                }
                hashSet.add(appInfo.name);
            }
        }
        if (i11 == 0) {
            AbstractC14671l.m51719a(TAG, "no prefetch app");
            return;
        }
        AbstractC14671l.m51719a(TAG, "prefetch size = [" + i11 + "]");
        if (ZipAppDownloaderQueue.getInstance().isUpdateFinish()) {
            new Timer().schedule(new C0396a(i11), 10L);
            return;
        }
        if (!ZipAppDownloaderQueue.getInstance().hasPrefetch) {
            ZipAppDownloaderQueue.getInstance().appendDownloadCount += i11;
        } else {
            ZipAppDownloaderQueue.getInstance().refreshQueue = true;
            ZipAppDownloaderQueue.getInstance().needDownloadCount += i11;
            ZipAppDownloaderQueue.getInstance().prefetch.addAll(hashSet);
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) throws JSONException {
        if ("prefetch".equals(str)) {
            _prefetch(str2, wVCallBackContext);
            return true;
        }
        if ("fetch".equals(str)) {
            _fetch(str2, wVCallBackContext);
            return true;
        }
        if ("miniPrefetch".equals(str)) {
            if (!AbstractC14664e.m51691b()) {
                return false;
            }
            _miniPrefetch(str2, wVCallBackContext);
            return true;
        }
        if (!"normalTask".equals(str) || !AbstractC14664e.m51691b()) {
            return false;
        }
        _normalTask(wVCallBackContext);
        return true;
    }
}
