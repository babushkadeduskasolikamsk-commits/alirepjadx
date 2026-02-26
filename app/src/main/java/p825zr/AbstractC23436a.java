package p825zr;

import android.content.Context;
import com.aliexpress.module.aekernel.adapter.network.EnvConfig;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.orange.OConfig;
import com.taobao.orange.OConstant;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.util.OLog;
import p607sp.AbstractC21585b;

/* renamed from: zr.a */
/* loaded from: classes.dex */
public abstract class AbstractC23436a {
    /* renamed from: a */
    public static String[] m74177a(EnvConfig envConfig) {
        return envConfig == EnvConfig.PREPARE_RU ? new String[]{"pre-aer.acs.aliexpress.ru"} : envConfig == EnvConfig.PREPARE_HZ ? new String[]{"pre-aer.acs.aliexpress.ru", "hz-pre-acs.aliexpress.com"} : envConfig == EnvConfig.PREPARE_EU ? new String[]{"pre-aer.acs.aliexpress.ru", "eu-pre-acs.aliexpress.com"} : envConfig == EnvConfig.PREPARE_US ? new String[]{"pre-aer.acs.aliexpress.ru", "us-pre-acs.aliexpress.com"} : new String[]{"pre-aer.acs.aliexpress.ru", "api.aliexpress.com"};
    }

    /* renamed from: b */
    public static void m74178b(Context context, EnvConfig envConfig, boolean z11) {
        m74179c(context, z11, envConfig);
    }

    /* renamed from: c */
    public static void m74179c(Context context, boolean z11, EnvConfig envConfig) {
        String str;
        String str2;
        OConstant.ENV env;
        String[] strArrM74177a;
        AbstractC8190i.m30867e("OrangeInitHelper", "initOrange", new Object[0]);
        if (envConfig == null) {
            return;
        }
        if (z11) {
            OLog.setUseTlog(false);
            OLog.isPrintLog(2);
        }
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            str = "1.0.0";
        }
        if (envConfig == EnvConfig.TEST) {
            str2 = AbstractC21585b.a.f63932b;
            env = OConstant.ENV.TEST;
            strArrM74177a = new String[]{"acs-m.waptest.taobao.net"};
        } else if (envConfig == EnvConfig.ONLINE) {
            strArrM74177a = new String[]{"aer.acs.aliexpress.ru", "api.aliexpress.com"};
            str2 = AbstractC21585b.a.f63931a;
            env = OConstant.ENV.ONLINE;
        } else if (envConfig.name().startsWith(EnvConfig.PREPARE.name())) {
            str2 = AbstractC21585b.a.f63931a;
            env = OConstant.ENV.PREPARE;
            strArrM74177a = m74177a(envConfig);
        } else {
            str2 = AbstractC21585b.a.f63931a;
            env = OConstant.ENV.ONLINE;
            strArrM74177a = new String[]{"aer.acs.aliexpress.ru"};
        }
        AbstractC8190i.m30867e("OrangeInitHelper", "initOrange  " + envConfig, new Object[0]);
        OrangeConfig.getInstance().init(context, new OConfig.Builder().setAppKey(str2).setAppVersion(str).setEnv(env.getEnvMode()).setProbeHosts(strArrM74177a).build());
        OrangeConfig.getInstance().setUserId(AbstractC8160a.m30716a());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("orange env ");
        sb2.append(env.name());
        sb2.append(" hosts ");
        sb2.append(strArrM74177a);
        AbstractC8190i.m30867e("OrangeInitHelper", sb2.toString() != null ? strArrM74177a.toString() : "null", new Object[0]);
    }
}
