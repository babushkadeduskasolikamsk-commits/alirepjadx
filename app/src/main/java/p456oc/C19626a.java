package p456oc;

import android.text.TextUtils;
import com.alibaba.p065ut.abtest.internal.util.hash.AbstractC4526e;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import mc.InterfaceC19088a;
import p551rc.AbstractC20728d;
import p551rc.AbstractC20739o;
import p551rc.C20735k;

/* renamed from: oc.a */
/* loaded from: classes4.dex */
public class C19626a implements OConfigListener {

    /* renamed from: m */
    public static C19626a f57545m;

    /* renamed from: a */
    public Set f57546a = new HashSet();

    /* renamed from: b */
    public final Object f57547b = new Object();

    /* renamed from: c */
    public Set f57548c = new HashSet();

    /* renamed from: d */
    public final Object f57549d = new Object();

    /* renamed from: e */
    public long f57550e = 60000;

    /* renamed from: f */
    public long f57551f = 60000;

    /* renamed from: g */
    public boolean f57552g = true;

    /* renamed from: h */
    public boolean f57553h = true;

    /* renamed from: i */
    public Set f57554i = new HashSet();

    /* renamed from: j */
    public final Object f57555j = new Object();

    /* renamed from: k */
    public boolean f57556k = true;

    /* renamed from: l */
    public boolean f57557l = true;

    /* renamed from: e */
    public static C19626a m62650e() {
        if (f57545m == null) {
            synchronized (C19626a.class) {
                try {
                    if (f57545m == null) {
                        f57545m = new C19626a();
                    }
                } finally {
                }
            }
        }
        return f57545m;
    }

    /* renamed from: a */
    public final void m62651a() {
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs("yixiu_sdk_config");
        if (configs == null || configs.isEmpty()) {
            return;
        }
        try {
            String strM66402d = C20735k.m66399c().m66402d();
            int iM66423k = AbstractC20739o.m66423k(configs.get("enabled"), -1);
            if (iM66423k >= 0) {
                this.f57552g = m62659j(iM66423k, strM66402d + Calendar.getInstance().get(3) + "SDK");
            } else {
                this.f57552g = true;
            }
            int iM66423k2 = AbstractC20739o.m66423k(configs.get("nav_enabled"), -1);
            if (iM66423k2 >= 0) {
                this.f57553h = m62659j(iM66423k2, strM66402d + Calendar.getInstance().get(3) + "SDK");
            } else {
                this.f57553h = true;
            }
            int iM66423k3 = AbstractC20739o.m66423k(configs.get("data_trigger_enabled"), -1);
            if (iM66423k3 >= 0) {
                this.f57556k = m62659j(iM66423k3, strM66402d + Calendar.getInstance().get(3) + "DATA_TRIGGER");
            } else {
                this.f57556k = true;
            }
            int iM66423k4 = AbstractC20739o.m66423k(configs.get("track_auto_enabled"), -1);
            if (iM66423k4 >= 0) {
                this.f57557l = m62659j(iM66423k4, strM66402d + Calendar.getInstance().get(3) + "TRACK_AUTO");
            } else {
                this.f57557l = true;
            }
        } catch (Throwable th2) {
            AbstractC20728d.m66351i("OrangeConfigService", th2.getMessage(), th2);
        }
        try {
            if (this.f57553h) {
                String str = configs.get("nav_ignores");
                if (TextUtils.isEmpty(str)) {
                    synchronized (this.f57555j) {
                        this.f57554i.clear();
                    }
                } else {
                    String[] strArrM66421i = AbstractC20739o.m66421i(str, ",", true);
                    synchronized (this.f57555j) {
                        try {
                            this.f57554i.clear();
                            if (strArrM66421i != null) {
                                for (String str2 : strArrM66421i) {
                                    this.f57554i.add(str2);
                                }
                            }
                        } finally {
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            AbstractC20728d.m66351i("OrangeConfigService", th3.getMessage(), th3);
        }
        try {
            long jM66425m = AbstractC20739o.m66425m(configs.get("request_experiment_data_interval_time"), 60000L);
            this.f57550e = jM66425m;
            if (jM66425m < 0) {
                this.f57550e = 60000L;
            }
        } catch (Throwable th4) {
            AbstractC20728d.m66351i("OrangeConfigService", th4.getMessage(), th4);
        }
        try {
            long jM66425m2 = AbstractC20739o.m66425m(configs.get("download_experiment_data_delay_time"), 60000L);
            this.f57551f = jM66425m2;
            if (jM66425m2 < 0) {
                this.f57551f = 60000L;
            }
        } catch (Throwable th5) {
            AbstractC20728d.m66351i("OrangeConfigService", th5.getMessage(), th5);
        }
    }

    /* renamed from: b */
    public final void m62652b() {
        long[] jArrM66422j;
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs("yixiu_sdk_config");
        if (configs != null) {
            try {
                if (!configs.isEmpty()) {
                    String str = configs.get("track_1022_disabled_experiments");
                    AbstractC20728d.m66348f("OrangeConfigService", "checkTrack1022DisabledExperimentsUpdate. value=" + str);
                    synchronized (this.f57547b) {
                        try {
                            this.f57546a.clear();
                            if (!TextUtils.isEmpty(str) && (jArrM66422j = AbstractC20739o.m66422j(str)) != null && jArrM66422j.length > 0) {
                                for (long j11 : jArrM66422j) {
                                    this.f57546a.add(Long.valueOf(j11));
                                }
                            }
                        } finally {
                        }
                    }
                    return;
                }
            } catch (Throwable th2) {
                AbstractC20728d.m66351i("OrangeConfigService", th2.getMessage(), th2);
                return;
            }
        }
        synchronized (this.f57547b) {
            this.f57546a.clear();
        }
    }

    /* renamed from: c */
    public final void m62653c() {
        long[] jArrM66422j;
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs("yixiu_sdk_config");
        if (configs != null) {
            try {
                if (!configs.isEmpty()) {
                    String str = configs.get("track_1022_disabled_groups");
                    AbstractC20728d.m66348f("OrangeConfigService", "checkTrack1022DisabledGroupsUpdate. value=" + str);
                    synchronized (this.f57549d) {
                        try {
                            this.f57548c.clear();
                            if (!TextUtils.isEmpty(str) && (jArrM66422j = AbstractC20739o.m66422j(str)) != null && jArrM66422j.length > 0) {
                                for (long j11 : jArrM66422j) {
                                    this.f57548c.add(Long.valueOf(j11));
                                }
                            }
                        } finally {
                        }
                    }
                    return;
                }
            } catch (Throwable th2) {
                AbstractC20728d.m66351i("OrangeConfigService", th2.getMessage(), th2);
                return;
            }
        }
        synchronized (this.f57549d) {
            this.f57548c.clear();
        }
    }

    /* renamed from: d */
    public long m62654d() {
        return this.f57551f;
    }

    /* renamed from: f */
    public long m62655f() {
        return this.f57550e;
    }

    /* renamed from: g */
    public synchronized void m62656g() {
        OrangeConfig.getInstance().registerListener(new String[]{"yixiu_sdk_config"}, this, true);
        m62665p();
    }

    /* renamed from: h */
    public boolean m62657h() {
        return this.f57556k;
    }

    /* renamed from: i */
    public boolean m62658i() {
        return this.f57552g;
    }

    /* renamed from: j */
    public final boolean m62659j(int i11, String str) {
        if (i11 == 0) {
            return false;
        }
        int iAbs = Math.abs(AbstractC4526e.m18948a().hashString(str, InterfaceC19088a.f55571a).asInt()) % 10000;
        AbstractC20728d.m66348f("OrangeConfigService", "isInSample, seed=" + str + ", configValue=" + i11 + ", sample=" + iAbs);
        return iAbs < i11;
    }

    /* renamed from: k */
    public boolean m62660k() {
        return this.f57553h;
    }

    /* renamed from: l */
    public boolean m62661l(String str) {
        boolean zContains;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            synchronized (this.f57555j) {
                zContains = this.f57554i.contains(str);
            }
            return zContains;
        } catch (Throwable th2) {
            AbstractC20728d.m66351i("OrangeConfigService", th2.getMessage(), th2);
            return false;
        }
    }

    /* renamed from: m */
    public boolean m62662m(Long l11) {
        boolean zContains;
        if (l11 != null && l11.longValue() > 0) {
            try {
                synchronized (this.f57547b) {
                    zContains = this.f57546a.contains(l11);
                }
                return zContains;
            } catch (Throwable th2) {
                AbstractC20728d.m66351i("OrangeConfigService", th2.getMessage(), th2);
            }
        }
        return false;
    }

    /* renamed from: n */
    public boolean m62663n(Long l11) {
        boolean zContains;
        if (l11 != null && l11.longValue() > 0) {
            try {
                synchronized (this.f57549d) {
                    zContains = this.f57548c.contains(l11);
                }
                return zContains;
            } catch (Throwable th2) {
                AbstractC20728d.m66351i("OrangeConfigService", th2.getMessage(), th2);
            }
        }
        return false;
    }

    /* renamed from: o */
    public boolean m62664o() {
        return this.f57557l;
    }

    @Override // com.taobao.orange.OConfigListener
    public void onConfigUpdate(String str, Map map) {
        AbstractC20728d.m66348f("OrangeConfigService", "onConfigUpdate. namespace=" + str + ", map=" + map);
        if (TextUtils.equals(str, "yixiu_sdk_config")) {
            m62665p();
        }
    }

    /* renamed from: p */
    public void m62665p() {
        int size;
        m62651a();
        m62652b();
        m62653c();
        synchronized (this.f57555j) {
            Set set = this.f57554i;
            size = set == null ? 0 : set.size();
        }
        AbstractC20728d.m66349g("OrangeConfigService", "当前设备一休配置：\n全局开启=" + this.f57552g + ",\n触发更新开启=" + this.f57556k + ",\n自动埋点开启=" + this.f57557l + ", \n同步数据间隔时间=" + this.f57550e + ", \n获取数据随机范围=" + this.f57551f + "\n导航拦截开启=" + this.f57553h + ",\n导航拦截忽略数量=" + size);
    }
}
