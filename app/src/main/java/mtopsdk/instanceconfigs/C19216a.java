package mtopsdk.instanceconfigs;

import android.content.Context;
import android.support.v4.media.AbstractC0272a;
import com.alibaba.fastjson.JSON;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import mb0.InterfaceC19086a;
import mtopsdk.common.util.C19212b;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.instanceconfigs.MtopExternalInstanceConfigsData;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.AbstractC19230d;
import mtopsdk.mtop.util.C19231e;
import nb0.C19418a;
import ya0.AbstractC23171c;

/* renamed from: mtopsdk.instanceconfigs.a */
/* loaded from: classes6.dex */
public class C19216a {

    /* renamed from: a */
    public static final Map f56107a = new HashMap();

    /* renamed from: b */
    public static final Map f56108b = new HashMap();

    /* renamed from: c */
    public static C19216a f56109c;

    /* renamed from: mtopsdk.instanceconfigs.a$a */
    public class a implements Callable {

        /* renamed from: a */
        public final /* synthetic */ Context f56110a;

        /* renamed from: b */
        public final /* synthetic */ String f56111b;

        /* renamed from: c */
        public final /* synthetic */ String f56112c;

        public a(Context context, String str, String str2) {
            this.f56110a = context;
            this.f56111b = str;
            this.f56112c = str2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String call() {
            return C19216a.this.m61590f(this.f56110a, this.f56111b, this.f56112c);
        }
    }

    /* renamed from: mtopsdk.instanceconfigs.a$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ FutureTask f56114a;

        public b(FutureTask futureTask) {
            this.f56114a = futureTask;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f56114a.run();
        }
    }

    /* renamed from: c */
    public static C19216a m61586c() {
        if (f56109c == null) {
            synchronized (C19216a.class) {
                try {
                    if (f56109c == null) {
                        f56109c = new C19216a();
                    }
                } finally {
                }
            }
        }
        return f56109c;
    }

    /* renamed from: b */
    public final void m61587b(C19418a c19418a, String str, int i11, MtopResponse mtopResponse, String str2) {
        C19231e mtopStat = mtopResponse.getMtopStat();
        if (mtopStat == null) {
            return;
        }
        mtopStat.f56220W0 = c19418a.f56975L.m62235a(c19418a.f56978c);
        mtopStat.f56213S = "INNER";
        mtopStat.f56218V0 = str;
        boolean zM73456c = AbstractC23171c.m73456c(str);
        int i12 = 1;
        mtopStat.f56222X0 = !zM73456c ? 1 : 0;
        mtopStat.f56226Z0 = i11;
        mtopStat.f56228a1 = System.currentTimeMillis();
        if (!mtopResponse.isApiSuccess()) {
            i12 = -1;
        } else if (AbstractC23171c.m73456c(str2)) {
            i12 = 0;
        }
        mtopStat.f56224Y0 = i12;
        mtopStat.m61690c(0, mtopStat);
    }

    /* renamed from: d */
    public final MtopExternalInstanceConfigsData.C19215a m61588d(String str, String str2) {
        BaseOutDo baseOutDo;
        MtopExternalInstanceConfigsData mtopExternalInstanceConfigsData;
        List<MtopExternalInstanceConfigsData.C19215a> list;
        if (!AbstractC23171c.m73458e(str) || (baseOutDo = (BaseOutDo) JSON.parseObject(str, MtopExternalInstanceConfigsGetResponse.class)) == null || (mtopExternalInstanceConfigsData = (MtopExternalInstanceConfigsData) baseOutDo.getData()) == null || (list = mtopExternalInstanceConfigsData.externalInstanceConfigs) == null || list.size() <= 0) {
            return null;
        }
        Iterator<MtopExternalInstanceConfigsData.C19215a> it = mtopExternalInstanceConfigsData.externalInstanceConfigs.iterator();
        while (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
        }
        return null;
    }

    /* renamed from: e */
    public MtopExternalInstanceConfigsData.C19215a m61589e(Context context, String str, String str2) {
        AbstractC0272a.m854a(f56107a.get(str2));
        if (context == null) {
            return null;
        }
        m61588d(C19212b.m61565b().m61566a(context, "MtopConfigStore", "MTOPSDK_INSTANCE_CONFIG_STORE" + str, "instance_config"), str2);
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h("mtopsdk.InstanceConfigsManager", "[getLocalInstanceConfig]get instanceId from store accountSite=" + str2 + "; instanceId=" + ((String) null));
        }
        return null;
    }

    /* renamed from: f */
    public final String m61590f(Context context, String str, String str2) {
        String str3;
        String str4;
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[getRemoteInstanceConfig] called!accountSite=");
            str3 = str2;
            sb2.append(str3);
            TBSdkLog.m61550h("mtopsdk.InstanceConfigsManager", sb2.toString());
        } else {
            str3 = str2;
        }
        int iCurrentTimeMillis = (int) System.currentTimeMillis();
        MtopExternalInstanceConfigsGetRequest mtopExternalInstanceConfigsGetRequest = new MtopExternalInstanceConfigsGetRequest();
        Mtop mtopInstance = Mtop.instance("INNER", (Context) null);
        MtopResponse mtopResponseSyncRequest = mtopInstance.build((InterfaceC19086a) mtopExternalInstanceConfigsGetRequest, (String) null).setBizId(4099).syncRequest();
        String str5 = "";
        if (mtopResponseSyncRequest.isApiSuccess()) {
            try {
                byte[] bytedata = mtopResponseSyncRequest.getBytedata();
                if (bytedata != null && bytedata.length != 0) {
                    String str6 = new String(bytedata, StandardCharsets.UTF_8);
                    if (context == null) {
                        return null;
                    }
                    try {
                        C19212b.m61565b().m61567c(context, "MtopConfigStore", "MTOPSDK_INSTANCE_CONFIG_STORE" + str, "instance_config", str6);
                        str4 = str6;
                    } catch (Throwable th2) {
                        th = th2;
                        str5 = str6;
                        TBSdkLog.m61546d("mtopsdk.InstanceConfigsManager", "[getRemoteInstanceConfig] error ---" + th.toString());
                        str4 = str5;
                        m61587b(mtopInstance.m61607h(), str3, iCurrentTimeMillis, mtopResponseSyncRequest, str4);
                        return str4;
                    }
                }
                TBSdkLog.m61546d("mtopsdk.InstanceConfigsManager", "jsonData is blank");
                return null;
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            str4 = str5;
        }
        m61587b(mtopInstance.m61607h(), str3, iCurrentTimeMillis, mtopResponseSyncRequest, str4);
        return str4;
    }

    /* renamed from: g */
    public MtopExternalInstanceConfigsData.C19215a m61591g(Context context, String str) {
        m61592h(context, str, "", 5000L);
        return null;
    }

    /* renamed from: h */
    public MtopExternalInstanceConfigsData.C19215a m61592h(Context context, String str, String str2, long j11) {
        if (AbstractC23171c.m73456c(str)) {
            return null;
        }
        Map map = f56108b;
        Future future = (Future) map.get(str);
        if (future != null && !future.isDone()) {
            try {
                m61588d(j11 > 0 ? (String) future.get(j11, TimeUnit.MILLISECONDS) : (String) future.get(), str2);
                return null;
            } catch (Throwable th2) {
                TBSdkLog.m61546d("mtopsdk.InstanceConfigsManager", "[getInstanceFromAccountSite] error ---" + th2.toString());
                return null;
            }
        }
        FutureTask futureTask = new FutureTask(new a(context, str, str2));
        AbstractC19230d.m61686e(new b(futureTask));
        map.put(str, futureTask);
        try {
            if (j11 > 0) {
                m61588d((String) futureTask.get(j11, TimeUnit.MILLISECONDS), str2);
                return null;
            }
            m61588d((String) futureTask.get(), str2);
            return null;
        } catch (Throwable th3) {
            TBSdkLog.m61546d("mtopsdk.InstanceConfigsManager", "[getInstanceFromAccountSite] error ---" + th3.toString());
            return null;
        }
    }
}
