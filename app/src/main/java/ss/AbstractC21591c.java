package ss;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import java.util.HashMap;
import java.util.Map;
import p242g7.AbstractC14770b;

/* renamed from: ss.c */
/* loaded from: classes.dex */
public abstract class AbstractC21591c {
    /* renamed from: a */
    public static void m69251a() {
        if (AbstractC14770b.f43670a > 0 && System.currentTimeMillis() - AbstractC14770b.f43670a > 1800000) {
            AbstractC14770b.f43670a = 0L;
        }
        if (AbstractC14770b.f43671b <= 0 || System.currentTimeMillis() - AbstractC14770b.f43671b <= 1800000) {
            return;
        }
        AbstractC14770b.f43671b = 0L;
        AbstractC14770b.f43672c = "";
    }

    /* renamed from: b */
    public static String m69252b(String str) {
        try {
            return str.split(WVUtils.URL_SEPARATOR)[1].split("/")[2];
        } catch (Exception e11) {
            AbstractC8190i.m30866d("getHost error", e11, new Object[0]);
            return "";
        }
    }

    /* renamed from: c */
    public static String m69253c(String str) {
        try {
            return str.split(WVUtils.URL_SEPARATOR)[1].split("/")[0];
        } catch (Exception e11) {
            AbstractC8190i.m30866d("getPackageId error", e11, new Object[0]);
            return "";
        }
    }

    /* renamed from: d */
    public static void m69254d(String str, String str2, Map map) {
        if (str2 != null) {
            map.put(str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m69255e(com.aliexpress.module.navigation.GoogleDeepLinkDispatcher.C8015d r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "N"
            java.lang.String r1 = "GoogleDeepLink"
            java.lang.String r2 = ""
            if (r9 == 0) goto L47
            java.lang.String r3 = "http://"
            boolean r3 = r9.startsWith(r3)
            if (r3 != 0) goto L39
            java.lang.String r3 = "https://"
            boolean r3 = r9.startsWith(r3)
            if (r3 == 0) goto L19
            goto L39
        L19:
            java.lang.String r3 = "android-app://"
            boolean r3 = r9.startsWith(r3)
            if (r3 == 0) goto L47
            java.lang.String r2 = m69252b(r9)
            java.lang.String r9 = m69253c(r9)
            java.lang.String r3 = "com.google.appcrawler"
            boolean r3 = r3.equals(r9)
            java.lang.String r4 = "app"
            if (r3 == 0) goto L35
            java.lang.String r1 = "DeepLinkCrawler"
        L35:
            r3 = r9
            r9 = r2
            r2 = r4
            goto L49
        L39:
            android.net.Uri r9 = android.net.Uri.parse(r9)
            java.lang.String r9 = r9.getHost()
            java.lang.String r3 = "chrome"
            r7 = r3
            r3 = r2
            r2 = r7
            goto L49
        L47:
            r9 = r2
            r3 = r9
        L49:
            com.aliexpress.aer.login.user.data.f r4 = com.aliexpress.aer.login.user.data.C7039f.f22165a     // Catch: java.lang.Exception -> L54
            boolean r4 = r4.mo26839a()     // Catch: java.lang.Exception -> L54
            if (r4 == 0) goto L5d
            java.lang.String r0 = "Y"
            goto L5d
        L54:
            r4 = move-exception
            r5 = 0
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "Login Info error"
            com.aliexpress.service.utils.AbstractC8190i.m30866d(r6, r4, r5)
        L5d:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r5 = "refer"
            r4.put(r5, r2)
            java.lang.String r2 = "host"
            r4.put(r2, r9)
            java.lang.String r9 = "packageId"
            r4.put(r9, r3)
            java.lang.String r9 = "platform"
            java.lang.String r2 = r8.f24732c
            r4.put(r9, r2)
            java.lang.String r9 = "isLogin"
            r4.put(r9, r0)
            java.lang.String r9 = "page"
            java.lang.String r0 = r8.f24730a
            r4.put(r9, r0)
            java.lang.String r9 = "params"
            java.lang.String r8 = r8.mo30160a()
            r4.put(r9, r8)
            com.alibaba.aliexpress.masonry.track.TrackUtil.onCommitEvent(r1, r4)
            long r8 = java.lang.System.currentTimeMillis()
            p242g7.AbstractC14770b.f43670a = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.AbstractC21591c.m69255e(com.aliexpress.module.navigation.GoogleDeepLinkDispatcher$d, java.lang.String):void");
    }

    /* renamed from: f */
    public static void m69256f(String str, String str2, String str3) {
        HashMap map = new HashMap();
        m69254d("page", str, map);
        m69254d("msgId", str3, map);
        m69254d("source", str2, map);
        TrackUtil.onCommitEvent("EdmTrack", map);
        AbstractC14770b.f43671b = System.currentTimeMillis();
        AbstractC14770b.f43672c = str2;
        if (AbstractC8194m.m30885f(str3) || "null".equals(str3)) {
            return;
        }
        AbstractC14770b.f43672c += str3;
    }
}
