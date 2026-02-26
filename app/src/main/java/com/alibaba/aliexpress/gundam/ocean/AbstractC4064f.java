package com.alibaba.aliexpress.gundam.ocean;

import android.content.Context;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.p120dp.DeviceSecuritySDK;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import com.taobao.wireless.security.sdk.securitybody.ISecurityBodyComponent;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;
import p374ku.C18780e;
import p764y.C23082f;

/* renamed from: com.alibaba.aliexpress.gundam.ocean.f */
/* loaded from: classes.dex */
public abstract class AbstractC4064f {

    /* renamed from: c */
    public static final String f13857c = "f";

    /* renamed from: a */
    public static final Object f13855a = new Object();

    /* renamed from: b */
    public static final Object f13856b = new Object();

    /* renamed from: d */
    public static Queue f13858d = new ConcurrentLinkedQueue();

    /* renamed from: e */
    public static volatile boolean f13859e = false;

    /* renamed from: f */
    public static volatile String f13860f = "NULL";

    /* renamed from: g */
    public static volatile Timer f13861g = new Timer();

    /* renamed from: h */
    public static ScheduledThreadPoolExecutor f13862h = new ScheduledThreadPoolExecutor(2);

    /* renamed from: com.alibaba.aliexpress.gundam.ocean.f$a */
    public class a extends TimerTask {

        /* renamed from: a */
        public final /* synthetic */ Context f13863a;

        public a(Context context) {
            this.f13863a = context;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                AbstractC8190i.m30867e(AbstractC4064f.f13857c, "fillQueue Start", new Object[0]);
                long jCurrentTimeMillis = System.currentTimeMillis();
                AbstractC4064f.m17064g(this.f13863a);
                AbstractC8190i.m30867e(AbstractC4064f.f13857c, "fillQueue end " + (System.currentTimeMillis() - jCurrentTimeMillis) + " queue.size " + AbstractC4064f.f13858d.size(), new Object[0]);
            } catch (Exception e11) {
                AbstractC8190i.m30866d("fillQueue error", e11, new Object[0]);
            }
        }
    }

    /* renamed from: com.alibaba.aliexpress.gundam.ocean.f$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f13864a;

        public b(Context context) {
            this.f13864a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (AbstractC4063e.m17056c(this.f13864a) != null && !AbstractC4064f.f13859e) {
                DeviceSecuritySDK deviceSecuritySDK = DeviceSecuritySDK.getInstance(this.f13864a);
                int iInitSync = deviceSecuritySDK.initSync(C18780e.m60429b().m60431c().mo60414a(), 0, null);
                deviceSecuritySDK.getSecurityToken();
                AbstractC4064f.m17072o(this.f13864a);
                if (200 == iInitSync) {
                    synchronized (AbstractC4064f.f13855a) {
                        AbstractC4064f.m17073p(this.f13864a);
                        AbstractC4064f.f13859e = true;
                    }
                }
            }
            AbstractC8190i.m30867e(AbstractC4064f.f13857c, "init end " + (System.currentTimeMillis() - jCurrentTimeMillis) + " result IS_INIT " + AbstractC4064f.f13859e, new Object[0]);
        }
    }

    /* renamed from: com.alibaba.aliexpress.gundam.ocean.f$c */
    public class c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f13865a;

        public c(Context context) {
            this.f13865a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC8190i.m30867e(AbstractC4064f.f13857c, "fillDelayedQueue Start", new Object[0]);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (AbstractC4063e.m17056c(this.f13865a) != null) {
                    ISecurityBodyComponent securityBodyComp = AbstractC4063e.m17056c(this.f13865a).getSecurityBodyComp();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    AbstractC4064f.f13858d.offer(new d(jCurrentTimeMillis2, securityBodyComp.getSecurityBodyData(String.valueOf(jCurrentTimeMillis2), C18780e.m60429b().m60431c().mo60414a())));
                    AbstractC8190i.m30867e(AbstractC4064f.f13857c, "fillDelayedQueue end " + (System.currentTimeMillis() - jCurrentTimeMillis) + " queue.size " + AbstractC4064f.f13858d.size(), new Object[0]);
                }
            } catch (Exception e11) {
                AbstractC8190i.m30866d("add Wua queue error", e11, new Object[0]);
            }
        }
    }

    /* renamed from: com.alibaba.aliexpress.gundam.ocean.f$d */
    public static class d {

        /* renamed from: a */
        public long f13866a;

        /* renamed from: b */
        public String f13867b;

        public d(long j11, String str) {
            this.f13866a = j11;
            this.f13867b = str;
        }
    }

    /* renamed from: g */
    public static void m17064g(Context context) {
        if (AbstractC4063e.m17056c(context) != null) {
            ISecurityBodyComponent securityBodyComp = AbstractC4063e.m17056c(context).getSecurityBodyComp();
            long jCurrentTimeMillis = System.currentTimeMillis();
            f13858d = new ConcurrentLinkedQueue();
            for (int i11 = 0; i11 < 5; i11++) {
                long j11 = i11 + jCurrentTimeMillis;
                f13858d.add(new d(j11, securityBodyComp.getSecurityBodyData(String.valueOf(j11), C18780e.m60429b().m60431c().mo60414a())));
            }
        }
    }

    /* renamed from: h */
    public static String m17065h() {
        return f13860f;
    }

    /* renamed from: i */
    public static String m17066i(Context context) {
        try {
            return ((com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent) SecurityGuardManager.getInstance(context).getInterface(com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent.class)).getSecurityBodyDataEx(null, null, null, null, 8, 0);
        } catch (Exception e11) {
            AbstractC8190i.m30865c("MiniWua", e11.toString(), new Object[0]);
            return null;
        }
    }

    /* renamed from: j */
    public static long m17067j() {
        return System.currentTimeMillis();
    }

    /* renamed from: k */
    public static String m17068k(Context context) {
        try {
            if (AbstractC4063e.m17056c(context) == null) {
                return "";
            }
            DeviceSecuritySDK deviceSecuritySDK = DeviceSecuritySDK.getInstance(context);
            if (!f13859e && 200 == deviceSecuritySDK.initSync(C18780e.m60429b().m60431c().mo60414a(), 0, null)) {
                f13859e = true;
            }
            return deviceSecuritySDK.getSecurityToken();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("getUmidToken error", e11, new Object[0]);
            return "";
        }
    }

    /* renamed from: l */
    public static String m17069l(Context context) {
        try {
            m17071n(context);
            return m17070m(context);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("getWua header error", e11, new Object[0]);
            return "";
        }
    }

    /* renamed from: m */
    public static String m17070m(Context context) {
        AbstractC8190i.m30867e(f13857c, "getWua Start", new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        f13862h.schedule(new c(context), 1L, TimeUnit.SECONDS);
        while (!f13858d.isEmpty()) {
            synchronized (f13856b) {
                try {
                    d dVar = (d) f13858d.poll();
                    if (dVar != null && dVar.f13866a > System.currentTimeMillis() - 360000) {
                        AbstractC8190i.m30867e(f13857c, "getWua end from queue" + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                        return dVar.f13867b;
                    }
                } finally {
                }
            }
        }
        String securityBodyData = AbstractC4063e.m17056c(context).getSecurityBodyComp().getSecurityBodyData(String.valueOf(System.currentTimeMillis()), C18780e.m60429b().m60431c().mo60414a());
        AbstractC8190i.m30867e(f13857c, "getWua end out of queue" + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        return securityBodyData;
    }

    /* renamed from: n */
    public static void m17071n(Context context) {
        AbstractC8190i.m30867e(f13857c, "init Start", new Object[0]);
        new Thread(new b(context)).start();
    }

    /* renamed from: o */
    public static void m17072o(Context context) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if ("NULL".equals(f13860f)) {
                f13860f = SecurityGuardManager.getInstance(context).getSimulatorDetectComp().isSimulator() ? "Y" : "N";
            }
            AbstractC8190i.m30867e(f13857c, "initSimulator " + (System.currentTimeMillis() - jCurrentTimeMillis) + " Result " + f13860f, new Object[0]);
        } catch (Exception e11) {
            AbstractC8190i.m30864b(f13857c, "initSimulator error", e11, new Object[0]);
        }
    }

    /* renamed from: p */
    public static void m17073p(Context context) {
        if (f13859e) {
            return;
        }
        f13861g.schedule(new a(context), DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS, C23082f.UPDATE_MAX_AGE);
    }
}
