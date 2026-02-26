package p414mb;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.alibaba.snsauth.user.interf.ISnsUserPlugin;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: mb.e */
/* loaded from: classes4.dex */
public class C19085e {

    /* renamed from: b */
    public static C19085e f55565b;

    /* renamed from: a */
    public final HashMap f55566a;

    public C19085e() {
        HashMap map = new HashMap();
        this.f55566a = map;
        map.put(Constants.REFERRER_API_GOOGLE, "com.alibaba.snsauth.user.google.GoogleUserPlugin");
        map.put("facebook", "com.alibaba.snsauth.user.facebook.FacebookUserPlugin");
        map.put("vk", "com.alibaba.snsauth.user.vk.VkUserPlugin");
        map.put("yandex", "com.alibaba.snsauth.user.yandex.YandexUserPlugin");
        map.put("twitter", "com.alibaba.snsauth.user.twitter.TwitterUserPlugin");
        map.put("ok", "com.alibaba.snsauth.user.ok.OkUserPlugin");
        map.put("instagram", "com.alibaba.snsauth.user.ins.InsUserPlugin");
        map.put("tiktok", "com.alibaba.snsauth.user.tiktok.TiktokUserPlugin");
        map.put("mailru", "com.alibaba.snsauth.user.mailru.MailruUserPlugin");
        map.put("hms", "com.alibaba.snsauth.user.huawei.HuaweiUserPlugin");
    }

    /* renamed from: c */
    public static C19085e m61184c() {
        if (f55565b == null) {
            synchronized (C19085e.class) {
                try {
                    if (f55565b == null) {
                        f55565b = new C19085e();
                    }
                } finally {
                }
            }
        }
        return f55565b;
    }

    /* renamed from: a */
    public boolean m61185a(String str) {
        return this.f55566a.keySet().contains(str);
    }

    /* renamed from: b */
    public ISnsUserPlugin m61186b(String str) {
        String strM61187d = m61187d(str);
        if (TextUtils.isEmpty(strM61187d)) {
            return null;
        }
        try {
            return (ISnsUserPlugin) Class.forName(strM61187d).newInstance();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public String m61187d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (String) this.f55566a.get(str);
    }

    /* renamed from: e */
    public boolean m61188e(String str) {
        return m61186b(str) != null;
    }

    /* renamed from: f */
    public void m61189f() {
        Iterator it = this.f55566a.keySet().iterator();
        while (it.hasNext()) {
            m61190g((String) it.next());
        }
    }

    /* renamed from: g */
    public void m61190g(String str) {
        ISnsUserPlugin iSnsUserPluginM61186b = m61186b(str);
        if (iSnsUserPluginM61186b != null) {
            iSnsUserPluginM61186b.logout();
        }
    }
}
