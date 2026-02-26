package com.alibaba.analytics.core.sync;

import com.alibaba.analytics.core.model.Log;
import com.alibaba.fastjson.JSON;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p244g9.C14788f;
import p244g9.C14789g;
import p293i9.AbstractC15331a;
import p293i9.AbstractC15337g;
import p293i9.C15332b;
import p293i9.RunnableC15338h;
import p326j9.AbstractC17461k;
import p773y8.C23156d;
import p808z8.C23363n;

/* renamed from: com.alibaba.analytics.core.sync.a */
/* loaded from: classes4.dex */
public class C4242a extends UploadLog {

    /* renamed from: k */
    public static C4242a f14377k = new C4242a();

    /* renamed from: d */
    public final C14789g f14378d = new C14789g();

    /* renamed from: e */
    public int f14379e = 0;

    /* renamed from: f */
    public boolean f14380f = false;

    /* renamed from: g */
    public int f14381g = 0;

    /* renamed from: h */
    public volatile boolean f14382h = false;

    /* renamed from: i */
    public List f14383i = new ArrayList();

    /* renamed from: j */
    public List f14384j = new ArrayList();

    /* renamed from: g */
    public static C4242a m17866g() {
        return f14377k;
    }

    /* renamed from: e */
    public void m17867e(Log log) {
        synchronized (this) {
            try {
                if (this.f14383i.size() >= 300) {
                    for (int i11 = 99; i11 >= 0; i11--) {
                        this.f14383i.remove(i11);
                    }
                }
                this.f14383i.add(log);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        RunnableC15338h.m53376b().m53377a("r");
    }

    /* renamed from: f */
    public final Map m17868f() {
        int length;
        if (this.f14383i.size() == 0) {
            return null;
        }
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                this.f14384j.clear();
                int iM73955f = C23363n.m73954g().m73955f() * 1000;
                long jCurrentTimeMillis = System.currentTimeMillis();
                length = 0;
                for (int i11 = 0; i11 < this.f14383i.size(); i11++) {
                    Log log = (Log) this.f14383i.get(i11);
                    if (jCurrentTimeMillis - Long.parseLong(log.time) > iM73955f) {
                        arrayList.add(log);
                    } else {
                        this.f14384j.add(log);
                        StringBuilder sb2 = (StringBuilder) map.get("" + log.getTopicId());
                        if (sb2 == null) {
                            sb2 = new StringBuilder();
                            map.put("" + log.getTopicId(), sb2);
                        } else {
                            sb2.append((char) 1);
                            length++;
                        }
                        String content = ((Log) this.f14383i.get(i11)).getContent();
                        sb2.append(content);
                        length += content.length();
                    }
                }
                if (!arrayList.isEmpty()) {
                    if (C23156d.m73331o().m73344N()) {
                        this.f14378d.onEvent(C14788f.m51964a(C14788f.f43729s, null, Double.valueOf(arrayList.size())));
                    }
                    this.f14383i.removeAll(arrayList);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        HashMap map2 = new HashMap();
        this.f14379e = length;
        for (String str : map.keySet()) {
            map2.put(str, ((StringBuilder) map.get(str)).toString());
        }
        if (AbstractC17461k.m57057n()) {
            AbstractC17461k.m57049f("", "mUploadByteSize", Integer.valueOf(this.f14379e), "count", Integer.valueOf(this.f14384j.size()), "timeoutLogs count", Integer.valueOf(arrayList.size()));
        }
        return map2;
    }

    /* renamed from: h */
    public final void m17869h() {
        synchronized (this) {
            this.f14383i.removeAll(this.f14384j);
            this.f14384j.clear();
        }
    }

    /* renamed from: i */
    public void m17870i() {
        AbstractC17461k.m57047d();
        try {
            if (C23363n.m73954g().m73958j()) {
                return;
            }
            m17872k();
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    /* renamed from: j */
    public final boolean m17871j() {
        byte[] bArrM53330f;
        AbstractC17461k.m57047d();
        Map mapM17868f = m17868f();
        if (mapM17868f == null || mapM17868f.size() == 0) {
            this.f14382h = false;
            return true;
        }
        try {
            bArrM53330f = AbstractC15331a.m53330f(mapM17868f);
        } catch (Exception e11) {
            AbstractC17461k.m57051h(null, e11, new Object[0]);
            bArrM53330f = null;
        }
        if (bArrM53330f == null) {
            AbstractC17461k.m57049f("", "packRequest is null");
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C15332b c15332bM53374v = AbstractC15337g.m53374v(bArrM53330f);
        boolean zM53337a = c15332bM53374v.m53337a();
        if (zM53337a) {
            C23156d.m73331o().m73385q0();
            this.f14380f = true;
            this.f14381g = 0;
            m17869h();
            try {
                m17863b(c15332bM53374v.f45362c);
            } catch (Exception e12) {
                AbstractC17461k.m57049f(null, e12);
            }
        } else {
            this.f14381g++;
            if (C23156d.m73331o().m73340I()) {
                return true;
            }
            if (C23156d.m73331o().m73344N() && this.f14380f && this.f14381g <= 10) {
                HashMap map = new HashMap();
                map.put("rt", String.valueOf(c15332bM53374v.f45361b));
                map.put("pSize", String.valueOf(this.f14379e));
                map.put("errCode", String.valueOf(c15332bM53374v.f45360a));
                map.put("type", "2");
                this.f14378d.onEvent(C14788f.m51964a(C14788f.f43720j, JSON.toJSONString(map), Double.valueOf(1.0d)));
            }
        }
        if (AbstractC17461k.m57057n()) {
            AbstractC17461k.m57049f("", "isSendSuccess", Boolean.valueOf(zM53337a), "cost time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
        try {
            Thread.sleep(100L);
        } catch (Throwable th2) {
            AbstractC17461k.m57063t(null, "thread sleep interrupted", th2);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        r6.f14382h = false;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m17872k() {
        /*
            r6 = this;
            p326j9.AbstractC17461k.m57047d()
            y8.d r0 = p773y8.C23156d.m73331o()
            android.content.Context r0 = r0.m73373k()
            boolean r0 = p212f9.AbstractC14458c.m50913m(r0)
            if (r0 != 0) goto L12
            goto L6f
        L12:
            com.alibaba.analytics.core.sync.UploadLog$NetworkStatus r0 = com.alibaba.analytics.core.sync.UploadLog.NetworkStatus.ALL
            com.alibaba.analytics.core.sync.UploadLog$NetworkStatus r1 = r6.f14376c
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L3d
            com.alibaba.analytics.core.sync.UploadLog$NetworkStatus r0 = r6.m17862a()
            if (r1 == r0) goto L3d
            com.alibaba.analytics.core.sync.UploadLog$NetworkStatus r0 = r6.m17862a()
            com.alibaba.analytics.core.sync.UploadLog$NetworkStatus r1 = r6.f14376c
            r4 = 4
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "current networkstatus"
            r4[r3] = r5
            r4[r2] = r0
            java.lang.String r0 = "mAllowedNetworkStatus"
            r2 = 2
            r4[r2] = r0
            r0 = 3
            r4[r0] = r1
            java.lang.String r0 = "network not match,return"
            p326j9.AbstractC17461k.m57063t(r0, r4)
            return
        L3d:
            boolean r0 = r6.f14382h
            if (r0 != 0) goto L6f
            r6.f14382h = r2
            r0 = 0
        L44:
            int r1 = r6.f14374a     // Catch: java.lang.Throwable -> L53
            if (r0 >= r1) goto L5f
            java.util.List r1 = r6.f14383i     // Catch: java.lang.Throwable -> L53
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L53
            if (r1 != 0) goto L55
            r6.f14382h = r3     // Catch: java.lang.Throwable -> L53
            goto L5f
        L53:
            r0 = move-exception
            goto L62
        L55:
            boolean r1 = r6.m17871j()     // Catch: java.lang.Throwable -> L53
            if (r1 == 0) goto L5c
            goto L5f
        L5c:
            int r0 = r0 + 1
            goto L44
        L5f:
            r6.f14382h = r3
            return
        L62:
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L6b
            r2 = 0
            p326j9.AbstractC17461k.m57051h(r2, r0, r1)     // Catch: java.lang.Throwable -> L6b
            r6.f14382h = r3
            return
        L6b:
            r0 = move-exception
            r6.f14382h = r3
            throw r0
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.analytics.core.sync.C4242a.m17872k():void");
    }
}
