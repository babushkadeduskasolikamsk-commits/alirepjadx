package p538r;

import android.taobao.windvane.WindvaneException;
import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.connect.AbstractC0304b;
import android.taobao.windvane.connect.C0305c;
import android.taobao.windvane.connect.C0306d;
import android.taobao.windvane.connect.HttpConnector;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import java.io.UnsupportedEncodingException;
import p202f.AbstractC14326h;
import p202f.C14319a;
import p235g0.AbstractC14661b;
import p235g0.AbstractC14671l;
import p595s.C21327d;
import p692w.C22605d;
import p692w.C22606e;
import p764y.C23079c;
import p764y.C23082f;
import p764y.C23084h;

/* renamed from: r.b */
/* loaded from: classes.dex */
public class C20565b implements InterfaceC20566c {

    /* renamed from: c */
    public static final String f60573c = "b";

    /* renamed from: d */
    public static volatile C22606e f60574d;

    /* renamed from: a */
    public long f60575a = 0;

    /* renamed from: b */
    public boolean f60576b = false;
    public String packageCfg = "{}";

    /* renamed from: r.b$a */
    /* loaded from: classes3.dex */
    public class a extends AbstractC0304b {

        /* renamed from: a */
        public final /* synthetic */ ValueCallback f60577a;

        /* renamed from: b */
        public final /* synthetic */ ValueCallback f60578b;

        public a(ValueCallback valueCallback, ValueCallback valueCallback2) {
            this.f60577a = valueCallback;
            this.f60578b = valueCallback2;
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onError(int i11, String str) {
            this.f60578b.onReceiveValue(new WindvaneException());
            AbstractC14671l.m51719a(C20565b.f60573c, "update package failed! : " + str);
            super.onError(i11, str);
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onFinish(C0306d c0306d, int i11) {
            C22606e globalConfig = null;
            if (c0306d != null) {
                try {
                    if (c0306d.m988b() != null) {
                        if (AbstractC14671l.m51726h()) {
                            AbstractC14671l.m51719a(C20565b.f60573c, "PackageAppforDebug 下载总控配置文件成功 data:【" + new String(c0306d.m988b()) + "】");
                        }
                        String str = new String(c0306d.m988b(), C23082f.DEFAULT_ENCODING);
                        if ("3".equals(C21327d.getInstance().getzType())) {
                            ((C20565b) C20570g.getWvPackageAppConfig()).packageCfg = str;
                            this.f60577a.onReceiveValue(null);
                            return;
                        } else {
                            globalConfig = C23079c.parseGlobalConfig(str);
                            if (globalConfig != null && !globalConfig.isAvailableData()) {
                                this.f60578b.onReceiveValue(new WindvaneException());
                                return;
                            }
                        }
                    }
                } catch (UnsupportedEncodingException e11) {
                    AbstractC14671l.m51722d(C20565b.f60573c, "PackageAppforDebug 总控文件编码异常 encoding error:【" + e11.getMessage() + "】");
                } catch (Exception e12) {
                    AbstractC14671l.m51722d(C20565b.f60573c, "PackageAppforDebug 总控文件解析异常 fail: " + e12.getMessage());
                    if (e12 instanceof WindvaneException) {
                        this.f60578b.onReceiveValue((WindvaneException) e12);
                        return;
                    } else {
                        this.f60578b.onReceiveValue(new WindvaneException(e12, C22605d.ERR_APPS_CONFIG_PARSE));
                        return;
                    }
                }
            }
            if (globalConfig == null) {
                AbstractC14671l.m51719a(C20565b.f60573c, "PackageAppforDebug startUpdateApps: GlobalConfig file parse error or invalid!");
                this.f60578b.onReceiveValue(new WindvaneException("GlobalConfig file parse error or invalid", C22605d.ERR_APPS_CONFIG_PARSE));
            } else {
                C20565b.this.f60576b = false;
                this.f60577a.onReceiveValue(globalConfig);
            }
        }
    }

    @Override // p538r.InterfaceC20566c
    public C22606e getGlobalConfig() {
        C22606e c22606e;
        String str = f60573c;
        synchronized (str) {
            if (f60574d == null) {
                String globalConfig = C20572i.getInstance().readGlobalConfig(false);
                try {
                    f60574d = C23079c.parseGlobalConfig(globalConfig);
                    if (AbstractC14671l.m51726h()) {
                        AbstractC14671l.m51719a(str, "PackageAppforDebug 首次总控解析成功 data:【" + globalConfig + "】");
                    }
                } catch (Exception e11) {
                    AbstractC14671l.m51722d(f60573c, "PackageAppforDebug 总控解析本地总控文件失败 :【 " + e11.getMessage() + "】");
                }
                if (f60574d == null) {
                    f60574d = new C22606e();
                }
                c22606e = f60574d;
            } else {
                c22606e = f60574d;
            }
        }
        return c22606e;
    }

    @Override // p538r.InterfaceC20566c
    public void requestFullConfigNextTime() {
        this.f60576b = true;
    }

    @Override // p538r.InterfaceC20566c
    public boolean saveLocalConfig(C22606e c22606e) {
        f60574d = c22606e;
        if (c22606e != null && c22606e.getAppsTable() != null && c22606e.getAppsTable().size() > 0) {
            try {
                String globalConfig2String = C23084h.parseGlobalConfig2String(c22606e);
                if (globalConfig2String == null) {
                    return false;
                }
                if ("3".equals(C14319a.f42266x)) {
                    this.packageCfg = globalConfig2String;
                    AbstractC14671l.m51727i("ZCache", "package 3.0");
                }
                return C20572i.getInstance().saveGlobalConfig(globalConfig2String.getBytes(C23082f.DEFAULT_ENCODING), false);
            } catch (UnsupportedEncodingException unused) {
                AbstractC14671l.m51722d(f60573c, "PackageAppforDebug fail to save global config to disk");
            }
        }
        return false;
    }

    @Override // p538r.InterfaceC20566c
    public void updateGlobalConfig(boolean z11, ValueCallback<C22606e> valueCallback, ValueCallback<WindvaneException> valueCallback2, String str, String str2) throws Throwable {
        String strM943k;
        String str3;
        String str4;
        Long lValueOf;
        Long lValueOf2;
        if (C0301a.f761b.f42371d < 2) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z11) {
            long j11 = this.f60575a;
            if (j11 != 0 && jCurrentTimeMillis - j11 < C23082f.UPDATE_MAX_AGE) {
                AbstractC14671l.m51719a(f60573c, "PackageAppforDebug 总控更新时机未到(非强制更新或间隔不超过5分钟)");
                return;
            }
        }
        this.f60575a = jCurrentTimeMillis;
        long jM51677g = AbstractC14661b.m51677g("wv_main_config", "package_updateTime", 0L);
        if (TextUtils.isEmpty(str2)) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jM51677g;
            if (jCurrentTimeMillis2 > r3.f42393z || jCurrentTimeMillis2 < 0) {
                AbstractC14661b.m51682l("wv_main_config", "package_updateTime", System.currentTimeMillis());
                str3 = "0";
                str4 = str3;
            } else if (getGlobalConfig() != null) {
                str4 = getGlobalConfig().f67225v;
                try {
                    if (str.contains(".")) {
                        String[] strArrSplit = str.split("\\.");
                        if (strArrSplit != null && strArrSplit.length >= 2) {
                            lValueOf = Long.valueOf(Long.parseLong(strArrSplit[0]));
                        }
                        AbstractC14671l.m51739u(f60573c, "PackageApp snapshortN is error :  version = " + str);
                        return;
                    }
                    lValueOf = Long.valueOf(str);
                    if (str4.contains(".")) {
                        String[] strArrSplit2 = str4.split("\\.");
                        if (strArrSplit2 != null && strArrSplit2.length >= 2) {
                            long j12 = Long.parseLong(strArrSplit2[0]);
                            lValueOf2 = Long.valueOf(j12);
                            if (Math.abs(lValueOf.longValue() - j12) > 846720000) {
                                str4 = "0";
                            }
                        }
                        AbstractC14671l.m51739u(f60573c, "PackageApp version is error :  version = " + str4);
                        return;
                    }
                    lValueOf2 = Long.valueOf(Long.parseLong(str4));
                    if (Math.abs(lValueOf.longValue() - lValueOf2.longValue()) > 846720000) {
                        str4 = "0";
                    }
                    str3 = str;
                } catch (Exception unused) {
                    AbstractC14671l.m51722d(f60573c, "PackageApp version check error");
                    return;
                }
            } else {
                str3 = str;
                str4 = "0";
            }
            if (this.f60576b) {
                AbstractC14671l.m51739u(f60573c, "force get full package config");
                str3 = "0";
                str4 = str3;
            }
            strM943k = WVConfigManager.m939m().m943k("5", str4, AbstractC14326h.m50537c(), str3);
        } else {
            strM943k = str2;
        }
        if ("3".equals(C21327d.getInstance().getzType())) {
            strM943k = WVConfigManager.m939m().m943k("5", "0", AbstractC14326h.m50537c(), str);
        }
        new HttpConnector().m970d(new C0305c(strM943k), new a(valueCallback, valueCallback2));
    }
}
