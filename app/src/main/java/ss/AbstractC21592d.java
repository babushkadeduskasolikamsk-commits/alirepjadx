package ss;

import android.text.TextUtils;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.orange.OConstant;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p172e.AbstractC14101b;

/* renamed from: ss.d */
/* loaded from: classes4.dex */
public abstract class AbstractC21592d {

    /* renamed from: a */
    public static List f63953a;

    static {
        ArrayList arrayList = new ArrayList();
        f63953a = arrayList;
        arrayList.add("aliexpress.com");
        f63953a.add("aliexpress.ru");
        f63953a.add("itao.com");
        f63953a.add("alipay.com");
        f63953a.add("alibaba.com");
        f63953a.add("alibaba-inc.com");
        f63953a.add("aliimg.com");
        f63953a.add("alicdn.com");
        f63953a.add("taobao.com");
        f63953a.add("tmall.com");
        f63953a.add("tmall.hk");
        f63953a.add("alitrip.com");
        f63953a.add("1688.com");
        f63953a.add("alimama.com");
        f63953a.add("aliyun.com");
        f63953a.add("yunos.com");
        f63953a.add("uc.cn");
        f63953a.add("umeng.com");
        f63953a.add("dingtalk.com");
        f63953a.add("alibabagroup.com");
        f63953a.add("youku.com");
        f63953a.add("alibabacloud.com");
        f63953a.add("cainiao.com");
    }

    /* renamed from: a */
    public static boolean m69257a(String str) {
        if (AbstractC8194m.m30883d(str)) {
            return false;
        }
        return OConstant.HTTP.equals(str.toLowerCase()) || "https".equals(str.toLowerCase());
    }

    /* renamed from: b */
    public static boolean m69258b(String str) {
        if (AbstractC8194m.m30883d(str)) {
            return false;
        }
        Iterator it = f63953a.iterator();
        while (it.hasNext()) {
            if (str.endsWith("." + ((String) it.next()))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m69259c(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                URI uri = new URI(str);
                if (m69257a(uri.getScheme())) {
                    if (m69258b(uri.getHost())) {
                        return true;
                    }
                }
                return false;
            } catch (URISyntaxException e11) {
                AbstractC8190i.m30866d("Traffic.TrafficGateway", e11, new Object[0]);
            }
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m69260d(String str) {
        try {
            String host = new URI(str).getHost();
            if (!TextUtils.isEmpty(host)) {
                if (m69258b(host)) {
                    return true;
                }
                if (AbstractC14101b.m49812e(str)) {
                    return true;
                }
            }
        } catch (URISyntaxException unused) {
        }
        return false;
    }
}
