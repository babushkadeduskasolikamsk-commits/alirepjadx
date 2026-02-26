package p164dr;

import android.text.TextUtils;
import com.aliexpress.framework.pojo.ABTestConfig;
import com.aliexpress.framework.pojo.DnsList;
import com.aliexpress.service.utils.AbstractC8190i;
import p163dq.C14074a;
import p426n7.AbstractC19397a;

/* renamed from: dr.a */
/* loaded from: classes.dex */
public class C14075a {

    /* renamed from: e */
    public static C14075a f41604e;

    /* renamed from: a */
    public String f41605a;

    /* renamed from: b */
    public DnsList f41606b;

    /* renamed from: c */
    public String f41607c;

    /* renamed from: d */
    public ABTestConfig f41608d;

    public C14075a() {
        AbstractC8190i.m30867e("AppConfigCacheManager", "AppConfigCacheManager begin", new Object[0]);
        AbstractC8190i.m30867e("AppConfigCacheManager", "AppConfigCacheManager currentThread: " + Thread.currentThread().getName(), new Object[0]);
        String str = C14074a.m49734c().get("DnsDispatcher_server_dns");
        this.f41605a = str;
        if (!TextUtils.isEmpty(str)) {
            try {
                this.f41606b = DnsList.parse(this.f41605a);
            } catch (Exception unused) {
            }
        }
        String str2 = C14074a.m49734c().get("abtest_config");
        this.f41607c = str2;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.f41608d = ABTestConfig.parse(this.f41607c);
            } catch (Exception unused2) {
            }
        }
        AbstractC8190i.m30867e("AppConfigCacheManager", "AppConfigCacheManager end", new Object[0]);
    }

    /* renamed from: b */
    public static C14075a m49735b() {
        if (f41604e == null) {
            synchronized (C14075a.class) {
                try {
                    if (f41604e == null) {
                        f41604e = new C14075a();
                    }
                } finally {
                }
            }
        }
        return f41604e;
    }

    /* renamed from: a */
    public ABTestConfig m49736a() {
        ABTestConfig aBTestConfig = this.f41608d;
        return aBTestConfig == null ? new ABTestConfig() : aBTestConfig;
    }

    /* renamed from: c */
    public String m49737c() {
        return this.f41605a;
    }

    /* renamed from: d */
    public DnsList m49738d() {
        return this.f41606b;
    }

    /* renamed from: e */
    public void m49739e(ABTestConfig aBTestConfig) {
        if (aBTestConfig != null) {
            this.f41608d = aBTestConfig;
            try {
                this.f41607c = AbstractC19397a.m62159c(aBTestConfig);
                C14074a.m49734c().put("abtest_config", this.f41607c);
            } catch (Exception e11) {
                AbstractC8190i.m30866d("AppConfigCacheManager", e11, new Object[0]);
            }
        }
    }
}
