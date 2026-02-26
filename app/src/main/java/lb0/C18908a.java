package lb0;

import android.content.Context;
import android.os.Build;
import com.p129ut.device.UTDevice;
import dc0.AbstractC14009a;
import gc0.AbstractC14811a;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import mb0.InterfaceC19086a;
import mtopsdk.common.util.C19212b;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.deviceid.domain.MtopSysNewDeviceIdRequest;
import mtopsdk.mtop.deviceid.domain.MtopSysNewDeviceIdResponse;
import mtopsdk.mtop.deviceid.domain.MtopSysNewDeviceIdResponseData;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.AbstractC19229c;
import mtopsdk.mtop.util.AbstractC19230d;
import nb0.C19421d;
import ya0.AbstractC23171c;

/* renamed from: lb0.a */
/* loaded from: classes6.dex */
public class C18908a {

    /* renamed from: a */
    public static Map f55209a = new HashMap();

    /* renamed from: b */
    public static C18908a f55210b;

    /* renamed from: lb0.a$a */
    public class a implements Callable {

        /* renamed from: a */
        public final /* synthetic */ Context f55211a;

        /* renamed from: b */
        public final /* synthetic */ String f55212b;

        public a(Context context, String str) {
            this.f55211a = context;
            this.f55212b = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String call() {
            String strM60781c = C18908a.this.m60781c(this.f55211a, this.f55212b);
            String strM60782d = C18908a.this.m60782d(this.f55211a);
            if (AbstractC23171c.m73456c(strM60781c) || AbstractC23171c.m73456c(strM60782d)) {
                strM60781c = C18908a.this.m60783e(this.f55211a, this.f55212b);
            }
            if (AbstractC23171c.m73458e(strM60781c)) {
                Mtop.instance("INNER", (Context) null).m61620v(strM60781c);
            }
            return strM60781c;
        }
    }

    /* renamed from: lb0.a$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ FutureTask f55214a;

        public b(FutureTask futureTask) {
            this.f55214a = futureTask;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f55214a.run();
        }
    }

    /* renamed from: lb0.a$c */
    public class c {

        /* renamed from: a */
        public boolean f55216a;

        /* renamed from: b */
        public Future f55217b;

        /* renamed from: c */
        public String f55218c;

        public c(Future future) {
            this.f55217b = future;
        }
    }

    /* renamed from: b */
    public static C18908a m60779b() {
        if (f55210b == null) {
            synchronized (C18908a.class) {
                try {
                    if (f55210b == null) {
                        f55210b = new C18908a();
                    }
                } finally {
                }
            }
        }
        return f55210b;
    }

    /* renamed from: a */
    public Future m60780a(Context context, String str) {
        Future future;
        if (AbstractC23171c.m73456c(str)) {
            TBSdkLog.m61546d("mtopsdk.DeviceIDManager", "appkey is null,get DeviceId error");
            return null;
        }
        c cVar = (c) f55209a.get(str);
        if (cVar == null || (future = cVar.f55217b) == null || future.isDone()) {
            FutureTask futureTask = new FutureTask(new a(context, str));
            AbstractC19230d.m61686e(new b(futureTask));
            f55209a.put(str, new c(futureTask));
            return futureTask;
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h("mtopsdk.DeviceIDManager", "[getDeviceID] appKey=" + str + " return mLastFuture");
        }
        return future;
    }

    /* renamed from: c */
    public String m60781c(Context context, String str) {
        c cVar = (c) f55209a.get(str);
        if (cVar != null && AbstractC23171c.m73458e(cVar.f55218c)) {
            return cVar.f55218c;
        }
        if (context == null) {
            return null;
        }
        String strM61566a = C19212b.m61565b().m61566a(context, "MtopConfigStore", "MTOPSDK_DEVICEID_STORE." + str, "deviceId");
        if ("1".equalsIgnoreCase(C19212b.m61565b().m61566a(context, "MtopConfigStore", "MTOPSDK_DEVICEID_STORE." + str, "deviceId_created"))) {
            c cVar2 = new c(null);
            cVar2.f55218c = strM61566a;
            cVar2.f55216a = true;
            f55209a.put(str, cVar2);
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h("mtopsdk.DeviceIDManager", "[getLocalDeviceID]get DeviceId from store appkey=" + str + "; deviceId=" + strM61566a);
        }
        return strM61566a;
    }

    /* renamed from: d */
    public String m60782d(Context context) {
        String strM49577c = AbstractC14009a.m49577c("utdid");
        if (AbstractC23171c.m73458e(strM49577c)) {
            Mtop.instance("INNER", (Context) null).m61624z(strM49577c);
            return strM49577c;
        }
        if (context == null) {
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.WarnEnable)) {
                TBSdkLog.m61559q("mtopsdk.DeviceIDManager", "[getLocalUtdid] Context is null,get Utdid failed");
            }
            return null;
        }
        String utdid = UTDevice.getUtdid(context);
        Mtop.instance("INNER", (Context) null).m61624z(utdid);
        return utdid;
    }

    /* renamed from: e */
    public String m60783e(Context context, String str) {
        String strM52015b;
        String strM52016c;
        String strM52018e;
        String strM52014a;
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h("mtopsdk.DeviceIDManager", "[getRemoteDeviceID] called!appkey=" + str);
        }
        boolean zM62250a = C19421d.m62241o().m62250a();
        String strM60782d = m60782d(context);
        if (zM62250a) {
            strM52015b = "";
            strM52016c = strM52015b;
            strM52018e = strM52016c;
            strM52014a = strM52018e;
        } else {
            strM52015b = AbstractC14811a.m52015b(context);
            strM52016c = AbstractC14811a.m52016c(context);
            strM52018e = AbstractC14811a.m52018e();
            strM52014a = AbstractC14811a.m52014a(context);
        }
        StringBuilder sb2 = new StringBuilder(64);
        if (AbstractC23171c.m73458e(strM60782d)) {
            sb2.append(strM60782d);
        }
        if (AbstractC23171c.m73458e(strM52015b)) {
            sb2.append(strM52015b);
        }
        if (AbstractC23171c.m73458e(strM52016c)) {
            sb2.append(strM52016c);
        }
        String str2 = null;
        if (AbstractC23171c.m73456c(sb2.toString())) {
            TBSdkLog.m61546d("mtopsdk.DeviceIDManager", "[getRemoteDeviceID]device_global_id is blank");
            return null;
        }
        MtopSysNewDeviceIdRequest mtopSysNewDeviceIdRequest = new MtopSysNewDeviceIdRequest();
        mtopSysNewDeviceIdRequest.device_global_id = sb2.toString();
        mtopSysNewDeviceIdRequest.new_device = true;
        mtopSysNewDeviceIdRequest.f56117c0 = Build.BRAND;
        mtopSysNewDeviceIdRequest.f56118c1 = Build.MODEL;
        mtopSysNewDeviceIdRequest.f56119c2 = strM52015b;
        mtopSysNewDeviceIdRequest.f56120c3 = strM52016c;
        mtopSysNewDeviceIdRequest.f56121c4 = "";
        mtopSysNewDeviceIdRequest.f56122c5 = strM52018e;
        mtopSysNewDeviceIdRequest.f56123c6 = strM52014a;
        MtopResponse mtopResponseSyncRequest = Mtop.instance("INNER", (Context) null).build((InterfaceC19086a) mtopSysNewDeviceIdRequest, (String) null).setBizId(4099).syncRequest();
        if (mtopResponseSyncRequest.isApiSuccess()) {
            try {
                BaseOutDo baseOutDo = (BaseOutDo) AbstractC19229c.m61677a(mtopResponseSyncRequest.getBytedata(), MtopSysNewDeviceIdResponse.class);
                if (baseOutDo != null) {
                    str2 = ((MtopSysNewDeviceIdResponseData) baseOutDo.getData()).device_id;
                    if (!AbstractC23171c.m73458e(str2)) {
                        return str2;
                    }
                    m60784f(context, str, str2, "1");
                    return str2;
                }
            } catch (Throwable th2) {
                TBSdkLog.m61546d("mtopsdk.DeviceIDManager", "[getRemoteDeviceID] error ---" + th2.toString());
            }
        }
        return str2;
    }

    /* renamed from: f */
    public final void m60784f(Context context, String str, String str2, String str3) {
        if (context == null) {
            return;
        }
        C19212b.m61565b().m61567c(context, "MtopConfigStore", "MTOPSDK_DEVICEID_STORE." + str, "deviceId", str2);
        C19212b.m61565b().m61567c(context, "MtopConfigStore", "MTOPSDK_DEVICEID_STORE." + str, "deviceId_created", str3);
        c cVar = (c) f55209a.get(str);
        if (cVar == null) {
            cVar = new c(null);
        }
        cVar.f55218c = str2;
        cVar.f55216a = true;
        f55209a.put(str, cVar);
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append("[saveDeviceIdToStore] appkey=");
            sb2.append(str);
            sb2.append("; deviceId=");
            sb2.append(str2);
            sb2.append("; mCreated=");
            sb2.append(str3);
            TBSdkLog.m61550h("mtopsdk.DeviceIDManager", sb2.toString());
        }
    }
}
