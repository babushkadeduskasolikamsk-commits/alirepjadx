package p502q;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Map;
import java.util.regex.Pattern;
import p202f.C14319a;
import p235g0.AbstractC14671l;
import p315j$.util.concurrent.ConcurrentHashMap;
import p502q.C20322i;
import p502q.C20324k;
import p502q.InterfaceC20330q;

/* renamed from: q.l */
/* loaded from: classes.dex */
public class C20325l implements InterfaceC20330q, InterfaceC20317d, InterfaceC20316c, InterfaceC20326m {

    /* renamed from: b */
    public long f59806b;

    /* renamed from: h */
    public boolean f59812h;

    /* renamed from: a */
    public boolean f59805a = true;

    /* renamed from: c */
    public long f59807c = 0;

    /* renamed from: d */
    public boolean f59808d = false;

    /* renamed from: e */
    public String f59809e = "";

    /* renamed from: f */
    public HashSet f59810f = new HashSet();

    /* renamed from: g */
    public ConcurrentHashMap f59811g = new ConcurrentHashMap();

    public C20325l() {
        this.f59806b = 0L;
        this.f59812h = false;
        this.f59806b = System.currentTimeMillis();
        this.f59812h = true;
    }

    /* renamed from: b */
    public static boolean m65018b(String str, String str2, Integer num) {
        boolean z11 = m65020d().isErrorBlacklist;
        for (C20322i.a aVar : m65020d().errorRule) {
            String str3 = aVar.url;
            if (str3 != null && str != null) {
                if (aVar.urlPattern == null) {
                    aVar.urlPattern = Pattern.compile(str3);
                }
                if (!aVar.urlPattern.matcher(str).matches()) {
                    continue;
                }
            }
            String str4 = aVar.msg;
            if (str4 != null && str2 != null) {
                if (aVar.msgPattern == null) {
                    aVar.msgPattern = Pattern.compile(str4);
                }
                if (!aVar.msgPattern.matcher(str2).matches()) {
                    continue;
                }
            }
            if (TextUtils.isEmpty(aVar.code) || num == null || aVar.code.equals(num.toString())) {
                return !z11;
            }
        }
        return z11;
    }

    /* renamed from: c */
    public static String m65019c(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(63);
        if (iIndexOf <= 0) {
            iIndexOf = str.length();
        }
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 <= 0) {
            iIndexOf2 = str.length();
        }
        if (iIndexOf >= iIndexOf2) {
            iIndexOf = iIndexOf2;
        }
        return str.substring(0, iIndexOf);
    }

    /* renamed from: d */
    public static C20322i m65020d() {
        return C20323j.getInstance().config;
    }

    @Override // p502q.InterfaceC20326m
    public void WebViewWrapType(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "UnKnow";
        }
        C20314a.commitWVWrapType(str);
    }

    /* renamed from: a */
    public final boolean m65021a(String str) {
        return (!m65024g() || str == null || m65025h(str)) ? false : true;
    }

    @Override // p502q.InterfaceC20326m
    public void commitCoreInitTime(long j11, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "UnKnow";
        }
        C20314a.commitCoreInitTime(j11, str);
    }

    @Override // p502q.InterfaceC20326m
    public void commitCoreTypeByPV(String str, String str2) {
        if (TextUtils.isEmpty("UnKnow")) {
            str = "UnKnow";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "UnKnow";
        }
        C20314a.commitCoreTypeByPV(str, str2);
    }

    @Override // p502q.InterfaceC20326m
    public void commitRenderType(String str, String str2, int i11) {
        C20314a.commitRenderType(str, str2, String.valueOf(i11), String.valueOf(C14319a.f42265w));
    }

    @Override // p502q.InterfaceC20330q
    public void didExitAtTime(String str, long j11) {
        m65026i(str, j11, false);
    }

    @Override // p502q.InterfaceC20330q
    public void didGetPageStatusCode(String str, int i11, int i12, String str2, String str3, String str4, Map<String, String> map, InterfaceC20330q.a aVar) {
        C20324k c20324kM65023f;
        if (!m65024g() || str == null || (c20324kM65023f = m65023f(str)) == null) {
            return;
        }
        C20324k.a aVar2 = c20324kM65023f.args;
        aVar2.netStat = aVar;
        if (i11 > 0) {
            aVar2.statusCode = i11;
        }
        if (i12 > 1) {
            C20324k.c cVar = c20324kM65023f.stat;
            if (cVar.fromType <= 1) {
                cVar.fromType = i12;
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            c20324kM65023f.stat.packageAppVersion = str2;
        }
        if (map != null) {
            c20324kM65023f.args.via = map.get("via");
        }
        if (!TextUtils.isEmpty(str3)) {
            c20324kM65023f.stat.packageAppName = str3;
        }
        if (TextUtils.isEmpty(str4)) {
            return;
        }
        c20324kM65023f.stat.appSeq = str4;
    }

    @Override // p502q.InterfaceC20330q
    public void didGetResourceStatusCode(String str, int i11, int i12, Map<String, String> map, InterfaceC20330q.a aVar) {
        C20324k.b bVarM65022e;
        if (m65025h(str)) {
            didGetPageStatusCode(str, i11, i12, null, null, null, map, aVar);
            return;
        }
        if (!m65021a(str) || (bVarM65022e = m65022e(str)) == null) {
            return;
        }
        bVarM65022e.fromType = i12;
        bVarM65022e.statusCode = i11;
        bVarM65022e.via = map != null ? map.get("Via") : "";
        if (aVar == null || !m65020d().stat.netstat) {
            return;
        }
        bVarM65022e.netStat = aVar;
    }

    @Override // p502q.InterfaceC20330q
    public void didGetResourceVerifyCode(String str, long j11, long j12, int i11, int i12) {
        C20324k c20324k;
        ConcurrentHashMap concurrentHashMap = this.f59811g;
        if (concurrentHashMap == null || (c20324k = (C20324k) concurrentHashMap.get(this.f59809e)) == null) {
            return;
        }
        if (m65025h(str)) {
            if (!m65024g() || str == null) {
                return;
            }
            C20324k.c cVar = c20324k.stat;
            cVar.verifyResTime = j11;
            cVar.verifyTime = j12;
            cVar.verifyError = i11;
        } else if (m65021a(str)) {
            C20324k.b bVarM65022e = m65022e(str);
            bVarM65022e.verifyResTime = j11;
            bVarM65022e.verifyTime = j12;
            bVarM65022e.verifyError = i11;
        }
        C20324k.c cVar2 = c20324k.stat;
        cVar2.allVerifyTime += j12;
        cVar2.verifyCacheSize = i12;
    }

    @Override // p502q.InterfaceC20317d
    public void didOccurJSError(String str, String str2, String str3, String str4) {
        if (!m65024g() || str == null || str2 == null || str4 == null || str3 == null) {
            return;
        }
        AbstractC14671l.m51719a("WVMonitor", String.format("reportJsError: %s ///// %s ///// %s ///// %s", str, str3, str2, str4));
        if (m65018b(str, str2, null)) {
            C20314a.commitFail(C20314a.JS_ERROR_POINT, 1, String.format("message=%s\nline=%s\nfile=%s", str2, str4, str3), str);
        }
    }

    @Override // p502q.InterfaceC20317d
    @SuppressLint({"DefaultLocale"})
    public void didOccurNativeError(String str, int i11, String str2) {
        if (!m65024g() || str == null || str2 == null) {
            return;
        }
        AbstractC14671l.m51719a("WVMonitor", String.format("reportNativeError: %s ///// %s ///// %d", str, str2, Integer.valueOf(i11)));
        if (m65024g() && m65018b(str, str2, Integer.valueOf(i11))) {
            C20314a.commitFail(C20314a.NATIVE_ERROR_POINT, i11, String.format("message=%s\ncode=%d", str2, Integer.valueOf(i11)), str);
        }
    }

    @Override // p502q.InterfaceC20316c
    public void didOccurUpdateConfigError(String str, int i11, String str2) {
        if (!m65024g() || str2 == null) {
            return;
        }
        C20314a.commitConifgUpdateError(str, i11, str2);
    }

    @Override // p502q.InterfaceC20316c
    public void didOccurUpdateConfigSuccess(String str) {
        if (!m65024g() || str == null) {
            return;
        }
        C20314a.commitConifgUpdateSuccess(str);
    }

    @Override // p502q.InterfaceC20330q
    public void didPageDomLoadAtTime(String str, long j11) {
        ConcurrentHashMap concurrentHashMap;
        C20324k c20324k;
        if (!m65024g() || str == null || (concurrentHashMap = this.f59811g) == null || (c20324k = (C20324k) concurrentHashMap.get(str)) == null) {
            return;
        }
        long j12 = c20324k.startTime;
        if (j12 > 0) {
            long j13 = j11 - j12;
            if (j13 >= m65020d().stat.onDomLoad) {
                c20324k.stat.onDomLoad = j13;
            }
        }
    }

    @Override // p502q.InterfaceC20330q
    public void didPageFinishLoadAtTime(String str, long j11) {
        if (str == null || Uri.parse(str) == null || !Uri.parse(str).isHierarchical()) {
            return;
        }
        m65026i(str, j11, true);
    }

    @Override // p502q.InterfaceC20330q
    public void didPageOccurSelfDefinedEvent(String str, String str2, long j11) {
        ConcurrentHashMap concurrentHashMap;
        C20324k c20324k;
        if (!m65024g() || str == null || (concurrentHashMap = this.f59811g) == null || (c20324k = (C20324k) concurrentHashMap.get(str)) == null) {
            return;
        }
        AbstractC14671l.m51719a("WVMonitor", String.format("domLoad: %s", str));
        if (c20324k.startTime > 0) {
            Map<String, Long> map = c20324k.args.selfDefine;
            for (Map.Entry<String, Long> entry : map.entrySet()) {
                map.put(entry.getKey(), Long.valueOf(entry.getValue().longValue() - c20324k.startTime));
            }
        }
    }

    @Override // p502q.InterfaceC20330q
    public void didPagePerformanceInfo(String str, String str2) {
        C20324k c20324k;
        ConcurrentHashMap concurrentHashMap = this.f59811g;
        if (concurrentHashMap == null || (c20324k = (C20324k) concurrentHashMap.get(str)) == null) {
            return;
        }
        c20324k.performanceInfo = str2;
    }

    @Override // p502q.InterfaceC20330q
    public void didPageReceiveFirstByteAtTime(String str, long j11) {
        ConcurrentHashMap concurrentHashMap;
        C20324k c20324k;
        if (!m65024g() || str == null || (concurrentHashMap = this.f59811g) == null || (c20324k = (C20324k) concurrentHashMap.get(str)) == null) {
            return;
        }
        AbstractC14671l.m51719a("WVMonitor", String.format("domLoad: %s", str));
        long j12 = c20324k.startTime;
        if (j12 > 0) {
            c20324k.stat.firstByteTime = j11 - j12;
        }
    }

    @Override // p502q.InterfaceC20330q
    public void didPageStartLoadAtTime(String str, long j11) {
        if (!m65024g() || str == null || Uri.parse(str) == null || !Uri.parse(str).isHierarchical()) {
            return;
        }
        AbstractC14671l.m51719a("WVMonitor", String.format("pageStart: %s", str));
        C20324k c20324kM65023f = m65023f(str);
        if (c20324kM65023f == null) {
            return;
        }
        c20324kM65023f.startTime = j11;
        c20324kM65023f.url = str;
    }

    @Override // p502q.InterfaceC20330q
    public void didPerformanceCheckResult(String str, long j11, String str2, String str3, String str4) {
        C20314a.commitWebPerfCheckInfo(str, j11, str2, str3, str4);
    }

    @Override // p502q.InterfaceC20330q
    public void didResourceFinishLoadAtTime(String str, long j11, String str2, long j12) {
        C20324k c20324k;
        ConcurrentHashMap concurrentHashMap = this.f59811g;
        if (concurrentHashMap == null || (c20324k = (C20324k) concurrentHashMap.get(this.f59809e)) == null) {
            return;
        }
        try {
            if (!m65021a(str)) {
                if (m65025h(str)) {
                    c20324k.protocolType = str2;
                }
            } else {
                C20324k.b bVarM65022e = m65022e(str);
                bVarM65022e.end = j11 - c20324k.startTime;
                bVarM65022e.protocolType = str2;
                bVarM65022e.tcpTime = j12;
            }
        } catch (Exception e11) {
            AbstractC14671l.m51739u("WVMonitor", "didResourceFinishLoadAtTime Exception : " + e11.getMessage());
        }
    }

    @Override // p502q.InterfaceC20330q
    public void didResourceStartLoadAtTime(String str, long j11) {
        C20324k c20324k;
        ConcurrentHashMap concurrentHashMap = this.f59811g;
        if (concurrentHashMap == null || (c20324k = (C20324k) concurrentHashMap.get(this.f59809e)) == null) {
            return;
        }
        try {
            if (m65021a(str)) {
                m65022e(str).start = j11 - c20324k.startTime;
            }
        } catch (Exception e11) {
            AbstractC14671l.m51739u("WVMonitor", "didResourceStartLoadAtTime Exception : " + e11.getMessage());
        }
    }

    @Override // p502q.InterfaceC20316c
    public void didUpdateConfig(String str, int i11, long j11, int i12, int i13) {
        if (!m65024g() || str == null) {
            return;
        }
        C20314a.commitConifgUpdateInfo(str, i11, j11, i12, i13);
        AbstractC14671l.m51727i("WVMonitor", "updateConfig " + str + " isSuccess : " + i12 + " count : " + i13);
    }

    @Override // p502q.InterfaceC20330q
    public void didWebViewInitAtTime(long j11) {
        if (m65024g()) {
            this.f59808d = true;
            this.f59807c = j11;
        }
    }

    /* renamed from: e */
    public final C20324k.b m65022e(String str) {
        C20324k c20324k;
        ConcurrentHashMap concurrentHashMap = this.f59811g;
        if (concurrentHashMap == null || (c20324k = (C20324k) concurrentHashMap.get(this.f59809e)) == null) {
            return null;
        }
        C20324k.b bVar = c20324k.args.resStat.get(str);
        if (bVar != null) {
            return bVar;
        }
        C20324k.b bVarCreateNewResStatInstance = C20324k.createNewResStatInstance();
        c20324k.args.resStat.put(str, bVarCreateNewResStatInstance);
        return bVarCreateNewResStatInstance;
    }

    /* renamed from: f */
    public final C20324k m65023f(String str) {
        ConcurrentHashMap concurrentHashMap = this.f59811g;
        if (concurrentHashMap == null) {
            return null;
        }
        C20324k c20324k = (C20324k) concurrentHashMap.get(str);
        if (c20324k != null) {
            return c20324k;
        }
        synchronized (C20325l.class) {
            if (c20324k == null) {
                try {
                    AbstractC14671l.m51727i("WVMonitor", "monitor data init");
                    c20324k = new C20324k();
                    this.f59809e = str;
                    this.f59811g.put(str, c20324k);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return c20324k;
    }

    /* renamed from: g */
    public final boolean m65024g() {
        if (C14319a.f42267y == null) {
            return false;
        }
        return this.f59812h;
    }

    /* renamed from: h */
    public final boolean m65025h(String str) {
        if (this.f59811g == null) {
            return false;
        }
        return m65019c(this.f59809e).equals(m65019c(str));
    }

    /* renamed from: i */
    public final void m65026i(String str, long j11, boolean z11) {
        ConcurrentHashMap concurrentHashMap;
        C20324k c20324k;
        if (!m65024g() || str == null || (concurrentHashMap = this.f59811g) == null || (c20324k = (C20324k) concurrentHashMap.get(str)) == null) {
            return;
        }
        AbstractC14671l.m51719a("WVMonitor", String.format("pageFinish: %s", str));
        long j12 = c20324k.startTime;
        if (j12 > 0) {
            long j13 = j11 - j12;
            try {
                AbstractC14671l.m51719a("WVMonitor", String.format("url: %s", str) + " onLoad time :" + j13);
                C20322i c20322iM65020d = m65020d();
                if (c20322iM65020d != null && m65024g() && j13 >= c20322iM65020d.stat.onLoad) {
                    C20324k.c cVar = c20324k.stat;
                    cVar.onLoad = j13;
                    cVar.finish = z11 ? 1 : 0;
                    try {
                        Uri uri = Uri.parse(str);
                        if (uri != null && uri.isHierarchical()) {
                            String queryParameter = uri.getQueryParameter("wvAppMonitor");
                            if (!TextUtils.isEmpty(queryParameter)) {
                                c20324k.wvAppMonitor = Integer.valueOf(queryParameter).intValue();
                            }
                        }
                    } catch (Exception unused) {
                    }
                    m65027j(str);
                }
            } catch (Exception unused2) {
            }
        }
        this.f59811g.remove(str);
    }

    /* renamed from: j */
    public final void m65027j(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ConcurrentHashMap concurrentHashMap;
        C20324k c20324k;
        String str2;
        if (!m65024g() || (concurrentHashMap = this.f59811g) == null || (c20324k = (C20324k) concurrentHashMap.get(str)) == null) {
            return;
        }
        if (c20324k.stat.onLoad == 0) {
            str2 = "";
        } else {
            str2 = "" + c20324k.stat.onLoad;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        C20324k.c cVar = c20324k.stat;
        sb2.append((cVar.onDomLoad == 0 && cVar.onLoad == 0) ? "" : Integer.valueOf(cVar.finish));
        C20315b.commitEvent(C20315b.EVENTID_MONITOR, str, str2, sb2.toString(), c20324k.toJsonStringDict());
        if (this.f59808d) {
            long j11 = c20324k.startTime;
            long j12 = this.f59807c;
            if (j11 > j12) {
                this.f59808d = false;
                c20324k.isInit = true;
                c20324k.init = j11 - j12;
            }
        }
        C20314a.commitPerformanceInfo(c20324k);
        String str3 = c20324k.stat.packageAppName;
        if (this.f59810f != null && !TextUtils.isEmpty(str3) && !this.f59810f.contains(str3)) {
            C20314a.commitPackageVisitStartInfo(str3, System.currentTimeMillis() - this.f59806b);
            this.f59810f.add(str3);
        }
        if (this.f59805a) {
            long j13 = this.f59806b;
            if (j13 != 0) {
                long j14 = c20324k.startTime;
                if (j13 < j14) {
                    C20314a.commitStartTimeInfo(c20324k.url, j14 - j13);
                    this.f59805a = false;
                }
            }
        }
        AbstractC14671l.m51727i("WVMonitor", "upload performance info  URL: " + str + " fromType : " + c20324k.stat.fromType + " packageAppName : " + c20324k.stat.packageAppName);
    }
}
