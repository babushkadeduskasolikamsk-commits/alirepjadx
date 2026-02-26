package p791yr;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import anet.channel.AbstractC3009b;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.GdmDnsDispatcher;
import com.alibaba.aliexpress.gundam.ocean.mtop.C4066a;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.common.util.AbstractC7865g;
import com.aliexpress.module.aekernel.adapter.network.EnvConfig;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.accs.utl.ALog;
import com.taobao.orange.OConstant;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import dk.C14059a;
import java.util.HashMap;
import java.util.Map;
import nb0.C19421d;
import nr.C19505a;
import nr.InterfaceC19506b;
import nr.InterfaceC19507c;
import p011a7.InterfaceC0138b;
import p242g7.AbstractC14771c;
import p385l7.AbstractC18883b;
import p563rq.AbstractC20861f;
import p607sp.AbstractC21584a;
import sh.C21545a;

/* renamed from: yr.c */
/* loaded from: classes.dex */
public abstract class AbstractC23258c {

    /* renamed from: a */
    public static String f69259a = "Network.init";

    /* renamed from: c */
    public static final String[] f69261c = {"msg-global.m.taobao.com", "msgacs.wapa.taobao.com", "msgacs.wapa.taobao.com", "msgacs.wapa.taobao.com", "msgacs.wapa.taobao.com", "msgacs.wapa.taobao.com", "msgacs.wapa.taobao.com", "msgacs.wapa.taobao.com", "msgacs.wapa.taobao.com", "msgacs.wapa.taobao.com"};

    /* renamed from: d */
    public static InterfaceC0138b f69262d = new a();

    /* renamed from: e */
    public static boolean f69263e = false;

    /* renamed from: f */
    public static boolean f69264f = false;

    /* renamed from: b */
    public static final String[] f69260b = {C21545a.m69153a("mtop"), "pre-aer.acs.aliexpress.ru", "acs-m.waptest.taobao.net", "hz-pre-acs.aliexpress.com", "pre-aer.acs.aliexpress.ru", "eu-pre-acs.aliexpress.com", "sa-pre-acs.aliexpress.com", "us-pre-acs.aliexpress.com"};

    /* renamed from: yr.c$a */
    public class a implements InterfaceC0138b {
        @Override // p011a7.InterfaceC0138b
        /* renamed from: a */
        public void mo479a(HashMap map) {
            String strSubstring = TrackUtil.curPage;
            if (TextUtils.isEmpty(strSubstring)) {
                return;
            }
            if (strSubstring.length() > 100) {
                strSubstring = strSubstring.substring(0, 100);
            }
            map.put("p", strSubstring);
        }
    }

    /* renamed from: yr.c$b */
    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            C4066a.m17090c().m17094d(AbstractC8160a.m30717b());
        }
    }

    /* renamed from: yr.c$c */
    public class c implements InterfaceC19507c {
        @Override // nr.InterfaceC19507c
        public void onConfigUpdate(String str) {
            if (TextUtils.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, str)) {
                C14059a.m49704b().m49712i("keep_host_alive", true);
            } else {
                C14059a.m49704b().m49712i("keep_host_alive", false);
            }
        }
    }

    /* renamed from: yr.c$d */
    public class d implements InterfaceC19506b {
        @Override // nr.InterfaceC19506b
        public void onConfigUpdate(String str, Map map) {
            AbstractC23258c.m73628g(map);
        }
    }

    /* renamed from: yr.c$e */
    public class e implements InterfaceC19506b {
        @Override // nr.InterfaceC19506b
        public void onConfigUpdate(String str, Map map) {
            AbstractC8190i.m30867e(AbstractC23258c.f69259a, "ping rule " + map, new Object[0]);
            if (map != null) {
                String str2 = (String) map.get("data");
                AbstractC8190i.m30867e(AbstractC23258c.f69259a, "ping rule " + str2, new Object[0]);
                AbstractC7865g.m29450d(str2);
                OrangeConfig.getInstance().unregisterListener(new String[]{"network_ping"});
            }
        }
    }

    /* renamed from: yr.c$f */
    public class f implements InterfaceC19506b {
        @Override // nr.InterfaceC19506b
        public void onConfigUpdate(String str, Map map) {
            AbstractC23258c.m73627f(map);
        }
    }

    /* renamed from: yr.c$g */
    public class g implements InterfaceC19506b {
        @Override // nr.InterfaceC19506b
        public void onConfigUpdate(String str, Map map) {
            AbstractC23258c.m73626e(map);
        }
    }

    /* renamed from: d */
    public static void m73625d(Context context) throws Resources.NotFoundException {
        if (context == null) {
            context = AbstractC8160a.m30717b();
        }
        if (context != null) {
            String string = context.getResources().getString(AbstractC20861f.f61776n);
            String string2 = context.getResources().getString(AbstractC20861f.f61786x);
            Map map = C19421d.f57009q;
            map.put("NETWORK_ERROR_MAPPING", string);
            map.put("SERVICE_ERROR_MAPPING", string2);
            map.put("FLOW_LIMIT_ERROR_MAPPING", string2);
        }
    }

    /* renamed from: e */
    public static void m73626e(Map map) {
        if (f69263e || map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (AbstractC8194m.m30886g(str)) {
                try {
                    AbstractC14771c.m51936f(str.split("/")[0], (String) entry.getValue());
                } catch (Exception unused) {
                    AbstractC8190i.m30867e(f69259a, "api asac update fail" + str, new Object[0]);
                }
            }
        }
    }

    /* renamed from: f */
    public static void m73627f(Map map) {
        if (f69263e || map == null) {
            return;
        }
        C4066a.m17090c().m17096g((HashMap) map);
    }

    /* renamed from: g */
    public static void m73628g(Map map) {
        if (map == null) {
            return;
        }
        String str = (String) map.get("maxConnectTime");
        String str2 = (String) map.get("maxSocketTime");
        String str3 = (String) map.get("errCount2DisableSpdy");
        String str4 = (String) map.get("downLevelCosmos");
        String str5 = (String) map.get("enableCombineRequests");
        String str6 = (String) map.get("downlevelWhenIllegalArgument");
        String str7 = (String) map.get("enableDnsLookupNew");
        if (str != null) {
            GdmNetConfig.m16987v().m17006T(Integer.parseInt(str));
        }
        if (str2 != null) {
            GdmNetConfig.m16987v().m17007U(Integer.parseInt(str2));
        }
        if (str3 != null) {
            GdmNetConfig.m16987v().m17003Q(Integer.parseInt(str3));
        }
        if (str4 != null) {
            try {
                GdmNetConfig.m16987v().m16999M(Boolean.parseBoolean(str4));
            } catch (Exception unused) {
            }
        }
        if (str6 != null) {
            try {
                GdmNetConfig.m16987v().m17000N(Boolean.parseBoolean(str6));
            } catch (Exception unused2) {
            }
        }
        if (str7 != null) {
            try {
                GdmNetConfig.m16987v().m17002P(Boolean.parseBoolean(str7));
            } catch (Exception unused3) {
            }
        }
        if (AbstractC8194m.m30886g(str5)) {
            GdmNetConfig.m16987v().m17001O(Boolean.parseBoolean(str5));
        }
    }

    /* renamed from: h */
    public static void m73629h(Context context, EnvConfig envConfig, boolean z11, boolean z12) throws Resources.NotFoundException {
        GdmNetConfig.GdmEnvModeEnum gdmEnvModeEnumValueOf;
        if (z11) {
            AbstractC18883b.f55088a = C14059a.m49704b().m49706a("Network.SHOW_COSMOS_API_DEBUG", false);
            if (envConfig.name().startsWith(EnvConfig.PREPARE.name())) {
                GdmDnsDispatcher.m17037d().m17044h("140.205.172.12");
            }
        }
        new Thread(new b()).start();
        HashMap map = new HashMap();
        map.put("AliExpress", "com.alibaba.aliexpresshd.accs.AccsService");
        map.put("motu-remote", "com.aliexpress.module.tlog.AccsTlogService");
        map.put(OConstant.ORANGE, "com.taobao.orange.accssupport.OrangeAccsService");
        if (z12) {
            map.put("powermsg", "com.aliexpress.module.ugc.adapter.powermsg.PowermsgAccsReceiveService");
            map.put("pmmonitor", "com.aliexpress.module.ugc.adapter.powermsg.PowermsgAccsReceiveService");
            map.put("ae-lz-sync", "com.aliexpress.module.imsdk.agoo.ImAccsService");
            map.put("ae-traffic", "com.aliexpress.module.traffic.DDLAccsService");
        }
        if (envConfig == EnvConfig.TEST) {
            gdmEnvModeEnumValueOf = GdmNetConfig.GdmEnvModeEnum.TEST;
        } else if (envConfig == EnvConfig.ONLINE) {
            gdmEnvModeEnumValueOf = GdmNetConfig.GdmEnvModeEnum.ONLINE;
        } else if (envConfig == EnvConfig.PREPARE) {
            gdmEnvModeEnumValueOf = GdmNetConfig.GdmEnvModeEnum.PREPARE;
        } else {
            try {
                gdmEnvModeEnumValueOf = GdmNetConfig.GdmEnvModeEnum.valueOf(envConfig.name());
            } catch (IllegalArgumentException unused) {
                gdmEnvModeEnumValueOf = GdmNetConfig.GdmEnvModeEnum.PREPARE;
            }
        }
        if (z12) {
            C19505a.m62523a("launcher_config", "keep_host_alive", new c());
            f69264f = C14059a.m49704b().m49706a("keep_host_alive", false);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("network config mtop gateway = ");
        String[] strArr = f69260b;
        sb2.append(strArr[0]);
        AbstractC8190i.m30863a("gateway_switch", sb2.toString(), new Object[0]);
        new GdmNetConfig.C4056a().m17021b(z11).m17024e("30172683").m17025f(AbstractC8182a.m30839r(context)).m17026g(context).m17031l(strArr).m17023d(f69261c).m17022c(z12).m17027h(map).m17029j(gdmEnvModeEnumValueOf).m17032m(AbstractC21584a.m69233b()).m17030k(f69262d).m17028i(f69264f).m17020a().m16989B();
        C23257b.m73621a(context);
        m73628g(C19505a.m62524b("network_config", new d()));
        m73625d(context);
        m73630i();
        if (!z11) {
            ALog.setPrintLog(false);
            ALog.setUseTlog(true);
        }
        AbstractC3009b.m14116q(false);
        if (z12) {
            C19505a.m62524b("network_ping", new e());
        }
    }

    /* renamed from: i */
    public static void m73630i() {
        AbstractC8190i.m30867e(f69259a, "initConfig", new Object[0]);
        m73627f(C19505a.m62524b("network_api_router", new f()));
        m73626e(C19505a.m62524b("network_api_asac", new g()));
    }
}
