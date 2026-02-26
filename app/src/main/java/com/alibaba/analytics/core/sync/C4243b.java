package com.alibaba.analytics.core.sync;

import android.os.SystemClock;
import android.text.TextUtils;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.analytics.core.sync.UploadLog;
import com.alibaba.fastjson.JSON;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p151d9.C13991f;
import p182e9.AbstractC14188c;
import p212f9.AbstractC14458c;
import p244g9.C14788f;
import p244g9.C14789g;
import p262h9.C15069d;
import p293i9.AbstractC15331a;
import p293i9.AbstractC15337g;
import p293i9.AbstractC15340j;
import p293i9.C15332b;
import p293i9.InterfaceC15334d;
import p293i9.RunnableC15338h;
import p326j9.AbstractC17449a;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17464n;
import p773y8.C23156d;
import p808z8.C23353d;

/* renamed from: com.alibaba.analytics.core.sync.b */
/* loaded from: classes4.dex */
public class C4243b extends UploadLog {

    /* renamed from: p */
    public static C4243b f14385p = new C4243b();

    /* renamed from: d */
    public volatile boolean f14386d = false;

    /* renamed from: e */
    public int f14387e = -1;

    /* renamed from: f */
    public int f14388f = 0;

    /* renamed from: g */
    public float f14389g = 200.0f;

    /* renamed from: h */
    public int f14390h = 0;

    /* renamed from: i */
    public long f14391i = 0;

    /* renamed from: j */
    public boolean f14392j = false;

    /* renamed from: k */
    public int f14393k = 0;

    /* renamed from: l */
    public int f14394l = this.f14374a;

    /* renamed from: m */
    public int f14395m = 10;

    /* renamed from: n */
    public boolean f14396n = false;

    /* renamed from: o */
    public final C14789g f14397o = new C14789g();

    /* renamed from: h */
    public static C4243b m17873h() {
        return f14385p;
    }

    /* renamed from: p */
    private void m17874p() {
        AbstractC17461k.m57047d();
        if (!AbstractC14458c.m50913m(C23156d.m73331o().m73373k())) {
            AbstractC17461k.m57049f("UploadLogFromDB", "Network is Disconnected");
            return;
        }
        UploadLog.NetworkStatus networkStatus = UploadLog.NetworkStatus.ALL;
        UploadLog.NetworkStatus networkStatus2 = this.f14376c;
        if (networkStatus != networkStatus2 && networkStatus2 != m17862a()) {
            AbstractC17461k.m57063t("UploadLogFromDB", "current networkstatus", m17862a(), "mAllowedNetworkStatus", this.f14376c);
            return;
        }
        if (this.f14386d) {
            return;
        }
        this.f14386d = true;
        try {
            this.f14391i = 0L;
            if (!AbstractC17464n.m57070a(C23156d.m73331o().m73373k())) {
                AbstractC17461k.m57049f("UploadLogFromDB", "Other Process is Uploading, break");
                return;
            }
            List listM52644n = C15069d.m52635o().m52644n(m17878i());
            if (listM52644n != null && listM52644n.size() != 0) {
                if (m17885q(listM52644n)) {
                    this.f14394l = this.f14374a;
                } else {
                    int i11 = this.f14394l - 1;
                    this.f14394l = i11;
                    if (i11 > 0) {
                        RunnableC15338h.m53376b().m53377a("i");
                    } else {
                        this.f14394l = this.f14374a;
                    }
                }
                return;
            }
            AbstractC17461k.m57049f("UploadLogFromDB", "logs is null");
            this.f14386d = false;
        } catch (Throwable th2) {
            try {
                AbstractC17461k.m57052i("UploadLogFromDB", th2.toString());
            } finally {
                this.f14386d = false;
                AbstractC17464n.m57071b();
            }
        }
    }

    /* renamed from: e */
    public final List m17875e(List list, Log log) {
        if (list == null) {
            list = new ArrayList();
        }
        list.add(log);
        return list;
    }

    /* renamed from: f */
    public Map m17876f(List list) {
        HashMap map = null;
        List listM17875e = null;
        map = null;
        if (list != null && list.size() != 0) {
            HashMap map2 = new HashMap();
            ArrayList arrayList = null;
            int length = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                Log log = (Log) list.get(i11);
                if (length > 5242880) {
                    listM17875e = m17875e(listM17875e, log);
                    AbstractC17461k.m57049f("UploadLogFromDB", "log delay to upload because totalUploadSize Exceed. log", log, "totalUploadSize", Integer.valueOf(length));
                } else if (C23353d.m73898h().m73900e(AbstractC14188c.m50175f(log.getContent()))) {
                    listM17875e = m17875e(listM17875e, log);
                    if (((Log) list.get(i11)).priority.compareToIgnoreCase("3") >= 0) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(list.get(i11));
                    }
                    AbstractC17461k.m57049f("UploadLogFromDB", "log delay to upload because delay config. log", log);
                } else {
                    StringBuilder sb2 = (StringBuilder) map2.get(log.eventId);
                    if (sb2 == null) {
                        sb2 = new StringBuilder();
                        map2.put(log.eventId, sb2);
                    } else {
                        sb2.append((char) 1);
                        length++;
                    }
                    String content = ((Log) list.get(i11)).getContent();
                    sb2.append(content);
                    length += content.length();
                }
            }
            if (listM17875e != null) {
                list.removeAll(listM17875e);
            }
            if (arrayList != null) {
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    ((Log) arrayList.get(i12)).priority = "2";
                }
                C15069d.m52635o().m52648s(arrayList);
            }
            map = new HashMap();
            this.f14390h = length;
            for (String str : map2.keySet()) {
                map.put(str, ((StringBuilder) map2.get(str)).toString());
            }
            if (list.size() > 0) {
                this.f14389g = this.f14390h / list.size();
            }
            AbstractC17461k.m57049f("UploadLogFromDB", "averagePackageSize", Float.valueOf(this.f14389g), "mUploadByteSize", Integer.valueOf(this.f14390h), "count", Integer.valueOf(list.size()));
        }
        return map;
    }

    /* renamed from: g */
    public final int m17877g(Boolean bool, long j11) {
        if (j11 < 0) {
            return this.f14387e;
        }
        float f11 = this.f14390h / j11;
        if (!bool.booleanValue()) {
            this.f14387e /= 2;
            this.f14388f++;
        } else {
            if (j11 > 45000) {
                return this.f14387e;
            }
            this.f14387e = (int) (((f11 * 45000.0f) / this.f14389g) - this.f14388f);
        }
        int i11 = this.f14387e;
        if (i11 < 1) {
            this.f14387e = 1;
            this.f14388f = 0;
        } else if (i11 > 350) {
            this.f14387e = 350;
        }
        AbstractC17461k.m57049f("UploadLogFromDB", "winsize", Integer.valueOf(this.f14387e));
        return this.f14387e;
    }

    /* renamed from: i */
    public final int m17878i() {
        if (this.f14387e == -1) {
            String strM50908h = AbstractC14458c.m50908h();
            if ("Wi-Fi".equalsIgnoreCase(strM50908h)) {
                this.f14387e = 20;
            } else if ("4G".equalsIgnoreCase(strM50908h)) {
                this.f14387e = 16;
            } else if ("3G".equalsIgnoreCase(strM50908h)) {
                this.f14387e = 12;
            } else {
                this.f14387e = 8;
            }
        }
        return this.f14387e;
    }

    /* renamed from: j */
    public final void m17879j() {
        m17882m();
        m17880k();
    }

    /* renamed from: k */
    public final void m17880k() {
        int iM73903i = C23353d.m73898h().m73903i("tnet_downgrade");
        if (iM73903i < 1 || iM73903i > 10) {
            return;
        }
        this.f14395m = iM73903i;
    }

    /* renamed from: l */
    public boolean m17881l() {
        return this.f14392j;
    }

    /* renamed from: m */
    public final void m17882m() {
        if (this.f14396n) {
            return;
        }
        String strM56994f = AbstractC17449a.m56994f(C23156d.m73331o().m73373k(), "utanalytics_tnet_downgrade");
        if (!TextUtils.isEmpty(strM56994f)) {
            try {
                int iIntValue = Integer.valueOf(strM56994f).intValue();
                if (iIntValue >= 1 && iIntValue <= 10) {
                    this.f14395m = iIntValue;
                }
            } catch (Throwable unused) {
            }
        }
        this.f14396n = true;
    }

    /* renamed from: n */
    public final void m17883n() {
        int i11 = this.f14387e / 2;
        this.f14387e = i11;
        if (i11 < 1) {
            this.f14387e = 1;
            this.f14388f = 0;
        } else if (i11 > 350) {
            this.f14387e = 350;
        }
        AbstractC17461k.m57049f("UploadLogFromDB", "winsize", Integer.valueOf(this.f14387e));
    }

    /* renamed from: o */
    public void m17884o() {
        try {
            if (C23156d.m73331o().m73336E()) {
                AbstractC17461k.m57063t("UploadLogFromDB", "isAllServiceClosed");
            } else {
                m17874p();
            }
        } catch (Throwable th2) {
            AbstractC17461k.m57051h("UploadLogFromDB", th2, new Object[0]);
        }
        try {
            InterfaceC15334d interfaceC15334d = this.f14375b;
            if (interfaceC15334d != null) {
                interfaceC15334d.mo17914a(this.f14391i);
            }
        } catch (Throwable th3) {
            AbstractC17461k.m57051h("UploadLogFromDB", th3, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* renamed from: q */
    public final boolean m17885q(List list) {
        ?? r15;
        int i11;
        byte[] bArrM53328d;
        List list2;
        int i12;
        AbstractC17461k.m57047d();
        Map mapM17876f = m17876f(list);
        if (mapM17876f == null) {
            r15 = 0;
            i11 = 1;
        } else {
            if (mapM17876f.size() != 0) {
                if (C23156d.m73331o().m73340I() || !C13991f.m49541b().m49543c()) {
                    C13991f.m49541b().m49547g(false);
                } else {
                    C13991f.m49541b().m49547g(true);
                }
                try {
                    bArrM53328d = AbstractC15331a.m53328d(mapM17876f);
                } catch (Exception e11) {
                    AbstractC17461k.m57052i(null, e11.toString());
                    bArrM53328d = null;
                }
                if (bArrM53328d == null) {
                    m17883n();
                    return false;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C15332b c15332bM53379a = C23156d.m73331o().m73340I() ? AbstractC15340j.m53379a(bArrM53328d) : AbstractC15337g.m53374v(bArrM53328d);
                boolean zM53337a = c15332bM53379a.m53337a();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                long j11 = jElapsedRealtime2 - jElapsedRealtime;
                m17877g(Boolean.valueOf(zM53337a), j11);
                m17879j();
                if (C13991f.m49541b().m49544d() && !C23156d.m73331o().m73340I()) {
                    C13991f.m49541b().m49546f(zM53337a, c15332bM53379a.f45360a, c15332bM53379a.f45361b);
                }
                if (zM53337a) {
                    C23156d.m73331o().m73385q0();
                    this.f14392j = true;
                    this.f14393k = 0;
                    list2 = list;
                    i12 = 0;
                    i12 = 0;
                    this.f14391i += C15069d.m52635o().m52642l(list2);
                    this.f14397o.onEvent(C14788f.m51964a(C14788f.f43721k, null, Double.valueOf(this.f14390h)));
                    try {
                        m17863b(c15332bM53379a.f45362c);
                    } catch (Exception unused) {
                    }
                } else {
                    list2 = list;
                    i12 = 0;
                    i12 = 0;
                    i12 = 0;
                    int i13 = this.f14393k + 1;
                    this.f14393k = i13;
                    if (i13 > this.f14395m) {
                        C23156d.m73331o().m73353W(true);
                        AbstractC17461k.m57049f("UploadLogFromDB", "setHttpService");
                        return true;
                    }
                    if (C23156d.m73331o().m73344N()) {
                        if (!this.f14392j || this.f14393k > this.f14395m) {
                            C23156d.m73331o().m73380n0();
                        } else {
                            HashMap map = new HashMap();
                            map.put("rt", String.valueOf(c15332bM53379a.f45361b));
                            map.put("pSize", String.valueOf(this.f14390h));
                            map.put("errCode", String.valueOf(c15332bM53379a.f45360a));
                            map.put("type", "1");
                            this.f14397o.onEvent(C14788f.m51964a(C14788f.f43720j, JSON.toJSONString(map), Double.valueOf(1.0d)));
                        }
                    }
                }
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                Boolean boolValueOf = Boolean.valueOf(zM53337a);
                Integer numValueOf = Integer.valueOf(list2.size());
                Long lValueOf = Long.valueOf(j11);
                Long lValueOf2 = Long.valueOf(jElapsedRealtime3 - jElapsedRealtime2);
                Object[] objArr = new Object[8];
                objArr[i12] = "isSendSuccess";
                objArr[1] = boolValueOf;
                objArr[2] = "upload log count";
                objArr[3] = numValueOf;
                objArr[4] = "upload consume";
                objArr[5] = lValueOf;
                objArr[6] = "delete consume";
                objArr[7] = lValueOf2;
                AbstractC17461k.m57056m("UploadLogFromDB", objArr);
                try {
                    Thread.sleep(100L);
                } catch (Throwable th2) {
                    AbstractC17461k.m57062s("UploadLogFromDB", th2, new Object[i12]);
                }
                return i12;
            }
            i11 = 1;
            r15 = 0;
        }
        Object[] objArr2 = new Object[i11];
        objArr2[r15] = "postDataMap is null";
        AbstractC17461k.m57049f("UploadLogFromDB", objArr2);
        this.f14386d = r15;
        return i11;
    }
}
