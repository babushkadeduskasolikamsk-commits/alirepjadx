package p485p5;

import android.os.Build;
import android.text.TextUtils;
import anet.channel.AbstractC3018e;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentCognationPO;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.taobao.accs.antibrush.CookieMgr;
import com.taobao.accs.common.Constants;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p508q5.AbstractC20367b;
import p601s5.AbstractC21435h;

/* renamed from: p5.f */
/* loaded from: classes.dex */
public abstract class AbstractC20062f {
    /* renamed from: a */
    public static Map m64375a(Map map) {
        InterfaceC20064h interfaceC20064hM64356c = AbstractC20057a.m64356c();
        if (interfaceC20064hM64356c == null || TextUtils.isEmpty(interfaceC20064hM64356c.getAppkey())) {
            ALog.m14359e("amdc.DispatchParamBuilder", "amdc sign is null or appkey is empty", null, new Object[0]);
            return null;
        }
        NetworkStatusHelper.NetworkStatus networkStatusM14283h = NetworkStatusHelper.m14283h();
        if (!NetworkStatusHelper.m14288m()) {
            ALog.m14359e("amdc.DispatchParamBuilder", "no network, don't send amdc request", null, new Object[0]);
            return null;
        }
        map.put("appkey", interfaceC20064hM64356c.getAppkey());
        map.put(MtopJSBridge.MtopJSParam.f38572V, "5.0");
        map.put("platform", ConstantDeviceInfo.APP_PLATFORM);
        map.put("platformVersion", Build.VERSION.RELEASE);
        if (!TextUtils.isEmpty(AbstractC3018e.m14183g())) {
            map.put(Constants.KEY_SID, AbstractC3018e.m14183g());
        }
        if (!TextUtils.isEmpty(AbstractC3018e.m14184h())) {
            map.put("deviceId", AbstractC3018e.m14184h());
        }
        map.put("netType", networkStatusM14283h.toString());
        if (networkStatusM14283h.isWifi()) {
            map.put("bssid", NetworkStatusHelper.m14285j());
        }
        map.put("carrier", NetworkStatusHelper.m14278c());
        map.put("mnc", NetworkStatusHelper.m14282g());
        map.put(AddressConverterKt.EXTRA_LATITUDE, String.valueOf(AbstractC20057a.f58818e));
        map.put("lng", String.valueOf(AbstractC20057a.f58819f));
        map.putAll(AbstractC20057a.m64355b());
        map.put("channel", AbstractC20057a.f58820g);
        map.put("appName", AbstractC20057a.f58821h);
        map.put("appVersion", AbstractC20057a.f58822i);
        map.put("stackType", Integer.toString(m64378d()));
        map.put(ExperimentCognationPO.TYPE_DOMAIN, m64376b(map));
        map.put("signType", interfaceC20064hM64356c.mo14085a() ? CookieMgr.KEY_SEC : "noSec");
        map.put("t", String.valueOf(System.currentTimeMillis()));
        String strM64377c = m64377c(interfaceC20064hM64356c, map);
        if (TextUtils.isEmpty(strM64377c)) {
            return null;
        }
        map.put(Constants.KEY_SECURITY_SIGN, strM64377c);
        return map;
    }

    /* renamed from: b */
    public static String m64376b(Map map) {
        Set set = (Set) map.remove(OConstant.SYSKEY_PROBE_HOSTS);
        StringBuilder sb2 = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            sb2.append(' ');
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public static String m64377c(InterfaceC20064h interfaceC20064h, Map map) {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(AbstractC20367b.m65198f((String) map.get("appkey")));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get(ExperimentCognationPO.TYPE_DOMAIN)));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get("appName")));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get("appVersion")));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get("bssid")));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get("channel")));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get("deviceId")));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get(AddressConverterKt.EXTRA_LATITUDE)));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get("lng")));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get("machine")));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get("netType")));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get("other")));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get("platform")));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get("platformVersion")));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get("preIp")));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get(Constants.KEY_SID)));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get("t")));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get(MtopJSBridge.MtopJSParam.f38572V)));
        sb2.append("&");
        sb2.append(AbstractC20367b.m65198f((String) map.get("signType")));
        try {
            return interfaceC20064h.mo14086b(sb2.toString());
        } catch (Exception e11) {
            ALog.m14358d("amdc.DispatchParamBuilder", "get sign failed", null, e11, new Object[0]);
            return null;
        }
    }

    /* renamed from: d */
    public static int m64378d() {
        int iM68842l = AbstractC21435h.m68842l();
        if (iM68842l != 2) {
            return iM68842l != 3 ? 4 : 1;
        }
        return 2;
    }
}
