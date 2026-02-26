package com.alibaba.aliexpress.gundam.init;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.AccsException;
import com.taobao.accs.IAppReceiver;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.utl.ALog;
import com.taobao.agoo.TaobaoRegister;
import com.taobao.orange.OConstant;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import p011a7.InterfaceC0137a;

/* renamed from: com.alibaba.aliexpress.gundam.init.a */
/* loaded from: classes.dex */
public abstract class AbstractC4057a {

    /* renamed from: a */
    public static Map f13829a;

    /* renamed from: com.alibaba.aliexpress.gundam.init.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f13830a;

        /* renamed from: b */
        public final /* synthetic */ String f13831b;

        /* renamed from: c */
        public final /* synthetic */ boolean f13832c;

        public a(Context context, String str, boolean z11, InterfaceC0137a interfaceC0137a) {
            this.f13830a = context;
            this.f13831b = str;
            this.f13832c = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4057a.m17035c(this.f13830a, this.f13831b, this.f13832c);
        }
    }

    /* renamed from: com.alibaba.aliexpress.gundam.init.a$b */
    public class b implements IAppReceiver {
        @Override // com.taobao.accs.IAppReceiver
        public Map getAllServices() {
            AbstractC8190i.m30863a("Network.AccsInitializer", "getAllServices", new Object[0]);
            return AbstractC4057a.f13829a;
        }

        @Override // com.taobao.accs.IAppReceiver
        public String getService(String str) {
            AbstractC8190i.m30863a("Network.AccsInitializer", "serviceId:" + str, new Object[0]);
            String str2 = (String) AbstractC4057a.f13829a.get(str);
            return !TextUtils.isEmpty(str2) ? str2 : "";
        }

        @Override // com.taobao.accs.IAppReceiver
        public void onBindApp(int i11) {
            AbstractC8190i.m30863a("Network.AccsInitializer", "onBindApp:" + i11, new Object[0]);
        }

        @Override // com.taobao.accs.IAppReceiver
        public void onBindUser(String str, int i11) {
            AbstractC8190i.m30863a("Network.AccsInitializer", "onBindUser" + str + " errorCode:" + i11, new Object[0]);
        }

        @Override // com.taobao.accs.IAppReceiver
        public void onData(String str, String str2, byte[] bArr) {
            AbstractC8190i.m30863a("Network.AccsInitializer", "onData", new Object[0]);
        }

        @Override // com.taobao.accs.IAppReceiver
        public void onSendData(String str, int i11) {
            AbstractC8190i.m30863a("Network.AccsInitializer", "onSendData", new Object[0]);
        }

        @Override // com.taobao.accs.IAppReceiver
        public void onUnbindApp(int i11) {
            AbstractC8190i.m30863a("Network.AccsInitializer", "onUnbindApp", new Object[0]);
        }

        @Override // com.taobao.accs.IAppReceiver
        public void onUnbindUser(int i11) {
            AbstractC8190i.m30863a("Network.AccsInitializer", "onUnbindUser", new Object[0]);
        }
    }

    static {
        HashMap map = new HashMap();
        f13829a = map;
        map.put(GlobalClientInfo.AGOO_SERVICE_ID, "org.android.agoo.accs.AgooService");
        f13829a.put(AgooConstants.AGOO_SERVICE_AGOOACK, "org.android.agoo.accs.AgooService");
        f13829a.put("agooTokenReport", "org.android.agoo.accs.AgooService");
        f13829a.put(OConstant.ORANGE, "com.taobao.orange.accssupport.OrangeAccsService");
    }

    /* renamed from: a */
    public static void m17033a(boolean z11) {
        if (!z11) {
            ALog.setUseTlog(true);
            anet.channel.util.ALog.setUseTlog(true);
            ALog.setPrintLog(false);
            anet.channel.util.ALog.m14363i(false);
            return;
        }
        ALog.setUseTlog(false);
        anet.channel.util.ALog.setUseTlog(false);
        ALog.initALog("accs", 0);
        ALog.setPrintLog(true);
        anet.channel.util.ALog.m14363i(true);
    }

    /* renamed from: b */
    public static Thread m17034b(Context context, String str, boolean z11, InterfaceC0137a interfaceC0137a) {
        if (context == null) {
            throw new IllegalArgumentException();
        }
        Thread thread = new Thread(new a(context, str, z11, interfaceC0137a));
        thread.start();
        return thread;
    }

    /* renamed from: c */
    public static void m17035c(Context context, String str, boolean z11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (GdmNetConfig.m16987v().m17011r() != null) {
            f13829a.putAll(GdmNetConfig.m16987v().m17011r());
        }
        m17033a(z11);
        try {
            AbstractC8190i.m30867e("Network.AccsInitializer", "current host " + GdmNetConfig.m16987v().m17010q(), new Object[0]);
            AccsClientConfig.Builder inappHost = new AccsClientConfig.Builder().setAppKey(GdmNetConfig.m16987v().m17013t()).setTag(AccsClientConfig.DEFAULT_CONFIGTAG).setInappHost(GdmNetConfig.m16987v().m17010q());
            if (TextUtils.equals(GdmNetConfig.m16987v().m17010q(), "msg-global.m.taobao.com")) {
                inappHost.setInappPubKey(5);
            }
            ACCSClient.init(context, inappHost.build());
            ACCSClient.getAccsClient(AccsClientConfig.DEFAULT_CONFIGTAG).bindApp(str, new b());
            TaobaoRegister.register(context.getApplicationContext(), AccsClientConfig.DEFAULT_CONFIGTAG, GdmNetConfig.m16987v().m17013t(), null, str, null);
        } catch (AccsException e11) {
            AbstractC8190i.m30866d("Network.AccsInitializer", e11, new Object[0]);
        }
        AbstractC8190i.m30863a("Network.AccsInitializer", "ACCS init time:" + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
    }

    /* renamed from: d */
    public static void m17036d(GdmNetConfig.GdmEnvModeEnum gdmEnvModeEnum) {
        if (gdmEnvModeEnum == GdmNetConfig.GdmEnvModeEnum.PREPARE) {
            ACCSClient.setEnvironment(GdmNetConfig.m16987v().m17014u(), 1);
        } else if (gdmEnvModeEnum == GdmNetConfig.GdmEnvModeEnum.TEST) {
            ACCSClient.setEnvironment(GdmNetConfig.m16987v().m17014u(), 2);
        } else {
            ACCSClient.setEnvironment(GdmNetConfig.m16987v().m17014u(), 0);
        }
    }
}
