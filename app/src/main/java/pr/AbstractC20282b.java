package pr;

import android.text.TextUtils;
import androidx.camera.core.AbstractC0958a0;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.orange.OConstant;
import dk.C14059a;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import p172e.AbstractC14101b;
import p625tp.AbstractC21913a;

/* renamed from: pr.b */
/* loaded from: classes.dex */
public abstract class AbstractC20282b {

    /* renamed from: a */
    public static List f59654a = new ArrayList();

    /* renamed from: b */
    public static List f59655b = new ArrayList();

    static {
        f59654a.add("abuy.me");
        f59654a.add("aliexpress.com");
        f59654a.add("aliexpress.ru");
        f59654a.add("itao.com");
        f59654a.add("alipay.com");
        f59654a.add("alibaba.com");
        f59654a.add("alibaba-inc.com");
        f59654a.add("aliimg.com");
        f59654a.add("alicdn.com");
        f59654a.add("aliclick.shop");
        f59654a.add("alijump.ru");
        f59654a.add("aliunicorn.com");
        f59654a.add("taobao.com");
        f59654a.add("tmall.com");
        f59654a.add("tmall.hk");
        f59654a.add("tmall.ru");
        f59654a.add("alitrip.com");
        f59654a.add("1688.com");
        f59654a.add("alimama.com");
        f59654a.add("aliyun.com");
        f59654a.add("yunos.com");
        f59654a.add("uc.cn");
        f59654a.add("umeng.com");
        f59654a.add("dingtalk.com");
        f59654a.add("alibabagroup.com");
        f59654a.add("facebook.com");
        f59654a.add("vk.com");
        f59654a.add("ok.ru");
        f59654a.add("api.money.mail.ru");
        f59654a.add("twitter.com");
        f59654a.add("youtube.com");
        f59654a.add("youku.com");
        f59654a.add("pinterest.com");
        f59654a.add("instagram.com");
        f59654a.add("surveymonkey.com");
        f59654a.add("google.com");
        f59654a.add("googleapis.com");
        f59654a.add("surveymonkey.com");
        f59654a.add("research.net");
        f59654a.add("alibabacloud.com");
        f59654a.add("cainiao.com");
        f59654a.add("net.cn");
        f59654a.add("duanqu.com");
        f59654a.add("sl.aliexpress.ru");
        f59654a.add("aliexprus.ru");
        f59654a.add("ali.click");
        f59654a.add("vyxy.adj.st");
        f59654a.addAll(m64898g());
        f59655b.add("abuy.me");
        f59655b.add("aliexpress.com");
        f59655b.add("aliexpress.ru");
        f59655b.add("itao.com");
        f59655b.add("alipay.com");
        f59655b.add("alibaba.com");
        f59655b.add("alibaba-inc.com");
        f59655b.add("aliclick.shop");
        f59655b.add("alijump.ru");
        f59655b.add("aliimg.com");
        f59655b.add("alicdn.com");
        f59655b.add("aliunicorn.com");
        f59655b.add("taobao.com");
        f59655b.add("tmall.com");
        f59655b.add("tmall.hk");
        f59655b.add("tmall.ru");
        f59655b.add("alitrip.com");
        f59655b.add("1688.com");
        f59655b.add("alimama.com");
        f59655b.add("aliyun.com");
        f59655b.add("yunos.com");
        f59655b.add("uc.cn");
        f59655b.add("umeng.com");
        f59655b.add("dingtalk.com");
        f59655b.add("alibabagroup.com");
        f59655b.add("youku.com");
        f59655b.add("alibabacloud.com");
        f59655b.add("cainiao.com");
        f59655b.add("tb.cn");
        f59655b.add("jsplayground.taobao.org");
        f59655b.add("duanqu.com");
        f59655b.add("sl.aliexpress.ru");
        f59655b.add("api.ipt-merch.com");
        f59655b.add("aliexprus.ru");
        f59655b.add("ali.click");
    }

    /* renamed from: a */
    public static void m64892a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArrSplit = str.split(",");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            if (!f59654a.contains(strArrSplit[i11])) {
                f59654a.add(strArrSplit[i11]);
            }
        }
    }

    /* renamed from: b */
    public static boolean m64893b(String str) {
        if (m64894c() && !C14059a.m49704b().m49708e()) {
            return true;
        }
        URI uri = new URI(str);
        if (!str.startsWith("http://api.m.aliexpress.com") && !str.startsWith(AbstractC21913a.f65243c) && !str.startsWith(AbstractC21913a.f65244d)) {
            String scheme = uri.getScheme();
            String host = uri.getHost();
            if (TextUtils.isEmpty(host)) {
                host = uri.getAuthority();
            }
            boolean z11 = !AbstractC8194m.m30883d(scheme) && (OConstant.HTTP.equals(scheme.toLowerCase()) || "https".equals(scheme.toLowerCase()));
            if ((m64895d(host) || AbstractC14101b.m49812e(str)) && z11) {
                return true;
            }
            if (!TextUtils.isEmpty(host) && z11) {
                if (!host.startsWith("100.") && !host.startsWith("30.")) {
                    if (host.startsWith("11.")) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m64894c() {
        try {
            return (AbstractC8160a.m30717b().getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m64895d(String str) {
        if (AbstractC8194m.m30883d(str)) {
            return false;
        }
        for (String str2 : f59655b) {
            if (str.equalsIgnoreCase(str2)) {
                return true;
            }
            if (str.endsWith("." + str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m64896e(String str) {
        if (AbstractC8194m.m30883d(str)) {
            return false;
        }
        for (String str2 : f59654a) {
            if (str.equalsIgnoreCase(str2)) {
                return true;
            }
            if (str.endsWith("." + str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static boolean m64897f(String str) {
        if (m64894c() && !C14059a.m49704b().m49708e()) {
            return true;
        }
        URI uri = new URI(str);
        if (!str.startsWith("http://api.m.aliexpress.com") && !str.startsWith(AbstractC21913a.f65243c) && !str.startsWith(AbstractC21913a.f65244d)) {
            String scheme = uri.getScheme();
            String host = uri.getHost();
            if (TextUtils.isEmpty(host)) {
                host = uri.getAuthority();
            }
            boolean z11 = !AbstractC8194m.m30883d(scheme) && (OConstant.HTTP.equals(scheme.toLowerCase()) || "https".equals(scheme.toLowerCase()));
            if ((m64896e(host) || AbstractC14101b.m49812e(str)) && z11) {
                return true;
            }
            if (!TextUtils.isEmpty(host) && z11) {
                if (!host.startsWith("100.") && !host.startsWith("30.")) {
                    if (host.startsWith("11.")) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public static List m64898g() {
        return AbstractC0958a0.m3789a(new String[]{"fivepost.ru", "pochta.ru", "cainiao.ru", "kazanexpress.ru", "cdek.ru", "17track.net", "dpd.ru", "cse.ru", "pickpoint.ru", "sberlogistics.ru", "dostavka.yandex.ru", "pecom.ru"});
    }
}
