package com.aliexpress.common.util;

import android.text.TextUtils;
import androidx.core.util.C1612g;
import com.alibaba.aliexpress.gundam.ocean.mtop.C4066a;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.accs.common.Constants;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.HashMap;
import java.util.Map;
import p562rp.AbstractC20854a;

/* renamed from: com.aliexpress.common.util.c */
/* loaded from: classes.dex */
public abstract class AbstractC7861c {

    /* renamed from: a */
    public static C1612g f23990a = new C1612g(10);

    /* renamed from: com.aliexpress.common.util.c$a */
    public static class a {

        /* renamed from: a */
        public String f23991a;

        /* renamed from: b */
        public String f23992b;

        /* renamed from: c */
        public String f23993c;

        /* renamed from: d */
        public String f23994d;

        /* renamed from: e */
        public String f23995e;

        /* renamed from: f */
        public String f23996f;

        /* renamed from: g */
        public String f23997g;

        /* renamed from: h */
        public String f23998h;

        /* renamed from: i */
        public String f23999i;

        /* renamed from: a */
        public void m29437a() {
            this.f23991a = null;
            this.f23992b = null;
            this.f23993c = null;
            this.f23994d = null;
            this.f23995e = null;
            this.f23996f = null;
            this.f23997g = null;
            this.f23998h = null;
        }

        /* renamed from: b */
        public void m29438b() {
            m29437a();
        }

        public a() {
        }
    }

    /* renamed from: a */
    public static a m29431a() {
        a aVar = (a) f23990a.mo7160b();
        if (aVar == null) {
            aVar = new a();
        }
        aVar.m29437a();
        return aVar;
    }

    /* renamed from: b */
    public static String m29432b(AbstractC20854a abstractC20854a) {
        Map mapM17133c = abstractC20854a.f13900rr.f13893a.m17133c();
        if (mapM17133c == null || mapM17133c.size() <= 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(mapM17133c.size() * 20);
        for (Map.Entry entry : mapM17133c.entrySet()) {
            if (entry != null && entry.getKey() != null) {
                sb2.append(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
                sb2.append("&");
            }
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public static void m29433c(a aVar) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(aVar.f23991a)) {
            map.put("code", aVar.f23991a);
        }
        if (!TextUtils.isEmpty(aVar.f23993c)) {
            map.put("trackUrl", aVar.f23993c);
        }
        if (!TextUtils.isEmpty(aVar.f23994d)) {
            map.put("traceId", aVar.f23994d);
        }
        if (!TextUtils.isEmpty(aVar.f23995e)) {
            map.put(Constants.KEY_HOST, aVar.f23995e);
        }
        if (!TextUtils.isEmpty(aVar.f23996f)) {
            map.put(MonitorContants.MonitorConstantsCallName, aVar.f23996f);
        }
        if (!TextUtils.isEmpty(aVar.f23998h)) {
            map.put("ip", aVar.f23998h);
        }
        if (!TextUtils.isEmpty(aVar.f23997g)) {
            map.put("message", aVar.f23997g);
        }
        if (!TextUtils.isEmpty(aVar.f23999i)) {
            map.put("stack", aVar.f23999i);
        }
        if (!TextUtils.isEmpty(aVar.f23992b)) {
            map.put("serverErrorCode", aVar.f23992b);
        }
        if (!aVar.f23996f.contains("listAkamaiEdgeIp") && !aVar.f23996f.contains("dns.get")) {
            TrackUtil.onCommitEvent("BUSINESS_ERROR", map);
            AbstractC8190i.m30865c("BusinessErrorTrack", map.toString(), new Object[0]);
        }
        f23990a.mo7159a(aVar);
        aVar.m29438b();
    }

    /* renamed from: d */
    public static void m29434d(Throwable th2, AbstractC20854a abstractC20854a) {
        boolean zM17095e;
        try {
            zM17095e = C4066a.m17090c().m17095e(abstractC20854a.getApiName(), abstractC20854a.getApiVersion());
        } catch (Exception e11) {
            e11.printStackTrace();
            zM17095e = false;
        }
        try {
            if (zM17095e) {
                m29436f(th2, abstractC20854a);
            } else {
                m29435e(th2);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00db  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m29435e(java.lang.Throwable r6) {
        /*
            boolean r0 = r6 instanceof com.aliexpress.common.p085io.net.akita.exception.AkInvokeException
            if (r0 == 0) goto Lf
            r1 = r6
            com.aliexpress.common.io.net.akita.exception.AkInvokeException r1 = (com.aliexpress.common.p085io.net.akita.exception.AkInvokeException) r1
            r2 = 65530(0xfffa, float:9.1827E-41)
            int r1 = r1.code
            if (r2 != r1) goto Lf
            return
        Lf:
            com.aliexpress.common.util.c$a r1 = m29431a()
            r2 = 0
            if (r0 == 0) goto L27
            r0 = r6
            com.aliexpress.common.io.net.akita.exception.AkInvokeException r0 = (com.aliexpress.common.p085io.net.akita.exception.AkInvokeException) r0
            int r3 = r0.code
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r0 = r0.getTrackURL()
        L23:
            r4 = r2
            r2 = r0
            r0 = r4
            goto L5f
        L27:
            boolean r0 = r6 instanceof com.aliexpress.common.apibase.exception.AeResultException
            if (r0 == 0) goto L3d
            r0 = r6
            com.aliexpress.common.apibase.exception.AeResultException r0 = (com.aliexpress.common.apibase.exception.AeResultException) r0
            java.lang.String r2 = r0.code
            java.lang.String r3 = java.lang.String.valueOf(r2)
            java.lang.String r2 = r0.getTrackURL()
            java.lang.String r4 = r0.traceId
            java.lang.String r0 = r0.serverErrorCode
            goto L5f
        L3d:
            boolean r0 = r6 instanceof com.aliexpress.common.p085io.net.akita.exception.AkServerStatusException
            if (r0 == 0) goto L4f
            r0 = r6
            com.aliexpress.common.io.net.akita.exception.AkServerStatusException r0 = (com.aliexpress.common.p085io.net.akita.exception.AkServerStatusException) r0
            int r3 = r0.code
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r0 = r0.getTrackURL()
            goto L23
        L4f:
            boolean r0 = r6 instanceof com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException
            java.lang.String r3 = "-1"
            if (r0 == 0) goto L5d
            r0 = r6
            com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException r0 = (com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException) r0
            java.lang.String r0 = r0.getTrackURL()
            goto L23
        L5d:
            r0 = r2
            r4 = r0
        L5f:
            r1.f23991a = r3
            r1.f23993c = r2
            boolean r3 = android.text.TextUtils.isEmpty(r4)
            if (r3 != 0) goto L6b
            r1.f23994d = r4
        L6b:
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto Lbb
            java.lang.String r3 = ":"
            int r3 = r2.indexOf(r3)
            if (r3 <= 0) goto L9d
            int r3 = r3 + 1
            java.lang.String r3 = r2.substring(r3)
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L9d
            java.lang.String r4 = com.aliexpress.common.util.AbstractC7863e.m29439a(r3)
            java.lang.String r3 = com.aliexpress.common.util.AbstractC7863e.m29440b(r3)
            boolean r5 = android.text.TextUtils.isEmpty(r3)
            if (r5 != 0) goto L95
            r1.f23995e = r3
        L95:
            boolean r3 = android.text.TextUtils.isEmpty(r4)
            if (r3 != 0) goto L9d
            r1.f23996f = r4
        L9d:
            java.lang.String r3 = "ip:"
            int r3 = r2.indexOf(r3)
            if (r3 <= 0) goto Lbb
            int r3 = r3 + 3
            java.lang.String r2 = r2.substring(r3)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto Lbb
            java.lang.String r3 = "null"
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto Lbb
            r1.f23998h = r2
        Lbb:
            if (r6 == 0) goto Ld5
            java.lang.String r2 = r6.getMessage()
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto Lc9
            r1.f23997g = r2
        Lc9:
            java.lang.String r6 = com.aliexpress.common.util.AbstractC7867i.m29453a(r6)
            boolean r2 = android.text.TextUtils.isEmpty(r6)
            if (r2 != 0) goto Ld5
            r1.f23999i = r6
        Ld5:
            boolean r6 = android.text.TextUtils.isEmpty(r0)
            if (r6 != 0) goto Ldd
            r1.f23992b = r0
        Ldd:
            m29433c(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.common.util.AbstractC7861c.m29435e(java.lang.Throwable):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b8  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m29436f(java.lang.Throwable r8, p562rp.AbstractC20854a r9) {
        /*
            boolean r0 = r8 instanceof com.aliexpress.common.p085io.net.akita.exception.AkInvokeException
            if (r0 == 0) goto Lf
            r1 = r8
            com.aliexpress.common.io.net.akita.exception.AkInvokeException r1 = (com.aliexpress.common.p085io.net.akita.exception.AkInvokeException) r1
            r2 = 65530(0xfffa, float:9.1827E-41)
            int r1 = r1.code
            if (r2 != r1) goto Lf
            return
        Lf:
            boolean r1 = r8 instanceof com.aliexpress.common.apibase.exception.AeNeedLoginException
            if (r1 == 0) goto L14
            return
        L14:
            r1 = 0
            if (r0 == 0) goto L22
            r0 = r8
            com.aliexpress.common.io.net.akita.exception.AkInvokeException r0 = (com.aliexpress.common.p085io.net.akita.exception.AkInvokeException) r0
            int r0 = r0.code
            java.lang.String r0 = java.lang.String.valueOf(r0)
        L20:
            r2 = r1
            goto L49
        L22:
            boolean r0 = r8 instanceof com.aliexpress.common.apibase.exception.AeResultException
            if (r0 == 0) goto L38
            r0 = r8
            com.aliexpress.common.apibase.exception.AeResultException r0 = (com.aliexpress.common.apibase.exception.AeResultException) r0
            java.lang.String r1 = r0.code
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = r0.traceId
            java.lang.String r0 = r0.serverErrorCode
            r7 = r2
            r2 = r0
            r0 = r1
            r1 = r7
            goto L49
        L38:
            boolean r0 = r8 instanceof com.aliexpress.common.p085io.net.akita.exception.AkServerStatusException
            if (r0 == 0) goto L46
            r0 = r8
            com.aliexpress.common.io.net.akita.exception.AkServerStatusException r0 = (com.aliexpress.common.p085io.net.akita.exception.AkServerStatusException) r0
            int r0 = r0.code
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L20
        L46:
            java.lang.String r0 = "-1"
            goto L20
        L49:
            com.aliexpress.common.util.c$a r3 = m29431a()
            r3.f23991a = r0
            com.alibaba.aliexpress.gundam.ocean.netscene.b r0 = r9.f13900rr
            com.alibaba.aliexpress.gundam.ocean.netscene.d r0 = r0.f13894b
            b7.l r0 = r0.f13898b
            java.lang.String r4 = r0.f11795d
            java.lang.String r0 = r0.f11792a
            java.lang.String r9 = m29432b(r9)
            if (r9 == 0) goto L76
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r0)
            java.lang.String r6 = "?"
            r5.append(r6)
            r5.append(r9)
            java.lang.String r9 = r5.toString()
            r3.f23993c = r9
            goto L78
        L76:
            r3.f23993c = r0
        L78:
            boolean r9 = android.text.TextUtils.isEmpty(r1)
            if (r9 != 0) goto L80
            r3.f23994d = r1
        L80:
            boolean r9 = android.text.TextUtils.isEmpty(r4)
            if (r9 != 0) goto L88
            r3.f23995e = r4
        L88:
            boolean r9 = android.text.TextUtils.isEmpty(r0)
            if (r9 != 0) goto L90
            r3.f23996f = r0
        L90:
            boolean r9 = android.text.TextUtils.isEmpty(r4)
            if (r9 != 0) goto L98
            r3.f23998h = r4
        L98:
            if (r8 == 0) goto Lb2
            java.lang.String r9 = r8.getMessage()
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 != 0) goto La6
            r3.f23997g = r9
        La6:
            java.lang.String r8 = com.aliexpress.common.util.AbstractC7867i.m29453a(r8)
            boolean r9 = android.text.TextUtils.isEmpty(r8)
            if (r9 != 0) goto Lb2
            r3.f23999i = r8
        Lb2:
            boolean r8 = android.text.TextUtils.isEmpty(r2)
            if (r8 != 0) goto Lba
            r3.f23992b = r2
        Lba:
            m29433c(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.common.util.AbstractC7861c.m29436f(java.lang.Throwable, rp.a):void");
    }
}
