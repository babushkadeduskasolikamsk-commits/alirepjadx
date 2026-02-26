package com.alibaba.analytics;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import com.alibaba.analytics.InterfaceC4241b;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.android.agoo.message.MessageService;
import p315j$.util.concurrent.ConcurrentHashMap;
import p326j9.AbstractC17449a;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17472v;
import p359k9.C17707a;

/* loaded from: classes.dex */
public abstract class AnalyticsMgr {

    /* renamed from: a */
    public static Application f14318a = null;

    /* renamed from: b */
    public static InterfaceC4241b f14319b = null;

    /* renamed from: c */
    public static HandlerThread f14320c = null;

    /* renamed from: d */
    public static HandlerC4239t f14321d = null;

    /* renamed from: g */
    public static volatile boolean f14324g = false;

    /* renamed from: e */
    public static final Object f14322e = new Object();

    /* renamed from: f */
    public static final Object f14323f = new Object();

    /* renamed from: h */
    public static RunMode f14325h = RunMode.Service;

    /* renamed from: i */
    public static boolean f14326i = false;

    /* renamed from: j */
    public static String f14327j = null;

    /* renamed from: k */
    public static String f14328k = null;

    /* renamed from: l */
    public static String f14329l = null;

    /* renamed from: m */
    public static boolean f14330m = false;

    /* renamed from: n */
    public static String f14331n = null;

    /* renamed from: o */
    public static String f14332o = null;

    /* renamed from: p */
    public static String f14333p = null;

    /* renamed from: q */
    public static boolean f14334q = false;

    /* renamed from: r */
    public static boolean f14335r = false;

    /* renamed from: s */
    public static Map f14336s = null;

    /* renamed from: t */
    public static Map f14337t = null;

    /* renamed from: u */
    public static final List f14338u = Collections.synchronizedList(new ArrayList());

    /* renamed from: v */
    public static Map f14339v = new ConcurrentHashMap();

    /* renamed from: w */
    public static boolean f14340w = false;

    /* renamed from: x */
    public static boolean f14341x = false;

    /* renamed from: y */
    public static String f14342y = null;

    /* renamed from: z */
    public static ServiceConnection f14343z = new ServiceConnectionC4227h();

    public enum RunMode {
        Local,
        Service
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$a */
    /* loaded from: classes4.dex */
    public static class RunnableC4220a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f14344a;

        /* renamed from: b */
        public final /* synthetic */ String f14345b;

        /* renamed from: c */
        public final /* synthetic */ String f14346c;

        public RunnableC4220a(String str, String str2, String str3) {
            this.f14344a = str;
            this.f14345b = str2;
            this.f14346c = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AnalyticsMgr.f14319b.mo17849r1(this.f14344a, this.f14345b, this.f14346c);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$b */
    /* loaded from: classes4.dex */
    public static class RunnableC4221b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Map f14347a;

        public RunnableC4221b(Map map) {
            this.f14347a = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AnalyticsMgr.f14319b.mo17855v1(this.f14347a);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$c */
    public static class RunnableC4222c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                AnalyticsMgr.f14319b.mo17811E();
            } catch (RemoteException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$d */
    public static class RunnableC4223d implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                AnalyticsMgr.f14319b.mo17843m1();
            } catch (RemoteException e11) {
                AbstractC17461k.m57062s("AnalyticsMgr", e11, new Object[0]);
            }
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$e */
    /* loaded from: classes4.dex */
    public static class RunnableC4224e implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Map f14348a;

        public RunnableC4224e(Map map) {
            this.f14348a = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AnalyticsMgr.f14319b.mo17826V1(this.f14348a);
            } catch (RemoteException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$f */
    /* loaded from: classes4.dex */
    public static class RunnableC4225f implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                AnalyticsMgr.f14319b.mo17847p0();
            } catch (RemoteException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$g */
    /* loaded from: classes4.dex */
    public static class RunnableC4226g implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f14349a;

        /* renamed from: b */
        public final /* synthetic */ String f14350b;

        public RunnableC4226g(String str, String str2) {
            this.f14349a = str;
            this.f14350b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AnalyticsMgr.f14319b.mo17806A(this.f14349a, this.f14350b);
            } catch (RemoteException e11) {
                AnalyticsMgr.m17762F(e11);
            }
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$h */
    public static class ServiceConnectionC4227h implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            AbstractC17461k.m57049f("onServiceConnected", "this", AnalyticsMgr.f14343z);
            if (RunMode.Service == AnalyticsMgr.f14325h) {
                InterfaceC4241b interfaceC4241bM17860u = InterfaceC4241b.a.m17860u(iBinder);
                AnalyticsMgr.f14319b = interfaceC4241bM17860u;
                AbstractC17461k.m57056m("onServiceConnected", "iAnalytics", interfaceC4241bM17860u);
            }
            synchronized (AnalyticsMgr.f14322e) {
                AnalyticsMgr.f14322e.notifyAll();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            AbstractC17461k.m57049f("AnalyticsMgr", "[onServiceDisconnected]");
            synchronized (AnalyticsMgr.f14322e) {
                AnalyticsMgr.f14322e.notifyAll();
            }
            boolean unused = AnalyticsMgr.f14326i = true;
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$i */
    public static class RunnableC4228i implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            AbstractC17461k.m57056m("call Remote init start...", new Object[0]);
            try {
                AnalyticsMgr.f14319b.mo17846o0();
            } catch (Throwable th2) {
                AbstractC17461k.m57051h("initut error", th2, new Object[0]);
                AnalyticsMgr.m17764H();
                try {
                    AnalyticsMgr.f14319b.mo17846o0();
                } catch (Throwable th3) {
                    AbstractC17461k.m57051h("initut error", th3, new Object[0]);
                }
            }
            AbstractC17461k.m57056m("call Remote init end", new Object[0]);
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$j */
    /* loaded from: classes4.dex */
    public static class RunnableC4229j implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Map f14351a;

        public RunnableC4229j(Map map) {
            this.f14351a = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AnalyticsMgr.f14319b.mo17810D0(this.f14351a);
            } catch (RemoteException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$k */
    /* loaded from: classes4.dex */
    public static class RunnableC4230k implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                AnalyticsMgr.f14319b.mo17817N0();
            } catch (RemoteException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$l */
    public static class RunnableC4231l implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ boolean f14352a;

        /* renamed from: b */
        public final /* synthetic */ boolean f14353b;

        /* renamed from: c */
        public final /* synthetic */ String f14354c;

        /* renamed from: d */
        public final /* synthetic */ String f14355d;

        public RunnableC4231l(boolean z11, boolean z12, String str, String str2) {
            this.f14352a = z11;
            this.f14353b = z12;
            this.f14354c = str;
            this.f14355d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AnalyticsMgr.f14319b.mo17823T1(this.f14352a, this.f14353b, this.f14354c, this.f14355d);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$m */
    public static class RunnableC4232m implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f14356a;

        public RunnableC4232m(String str) {
            this.f14356a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AnalyticsMgr.f14319b.mo17840j1(this.f14356a);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$n */
    /* loaded from: classes4.dex */
    public static class RunnableC4233n implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f14357a;

        /* renamed from: b */
        public final /* synthetic */ String f14358b;

        /* renamed from: c */
        public final /* synthetic */ MeasureSet f14359c;

        /* renamed from: d */
        public final /* synthetic */ DimensionSet f14360d;

        /* renamed from: e */
        public final /* synthetic */ boolean f14361e;

        public RunnableC4233n(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z11) {
            this.f14357a = str;
            this.f14358b = str2;
            this.f14359c = measureSet;
            this.f14360d = dimensionSet;
            this.f14361e = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC17461k.m57049f("register stat event", "module", this.f14357a, " monitorPoint: ", this.f14358b);
                AnalyticsMgr.f14319b.mo17830b2(this.f14357a, this.f14358b, this.f14359c, this.f14360d, this.f14361e);
            } catch (RemoteException e11) {
                AnalyticsMgr.m17762F(e11);
            }
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$o */
    public static class RunnableC4234o implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f14362a;

        public RunnableC4234o(String str) {
            this.f14362a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AnalyticsMgr.f14319b.mo17825V0(this.f14362a);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$p */
    /* loaded from: classes4.dex */
    public static class RunnableC4235p implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                AnalyticsMgr.f14319b.mo17813I0();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$q */
    public static class C4236q {

        /* renamed from: a */
        public String f14363a;

        /* renamed from: b */
        public String f14364b;

        /* renamed from: c */
        public MeasureSet f14365c;

        /* renamed from: d */
        public DimensionSet f14366d;

        /* renamed from: e */
        public boolean f14367e;
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$r */
    public static class RunnableC4237r implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (AnalyticsMgr.f14340w) {
                    AbstractC17461k.m57056m("delay 30 sec to wait the Remote service connected,waiting...", new Object[0]);
                    synchronized (AnalyticsMgr.f14322e) {
                        try {
                            AnalyticsMgr.f14322e.wait(30000L);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                }
                if (AnalyticsMgr.f14319b == null) {
                    AbstractC17461k.m57056m("cannot get remote analytics object,new local object", new Object[0]);
                    AnalyticsMgr.m17764H();
                }
                AnalyticsMgr.m17791n().run();
            } catch (Throwable th2) {
                AbstractC17461k.m57052i("AnalyticsMgr", "7", th2);
            }
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$s */
    public static class RunnableC4238s implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC17461k.m57056m("延时启动任务", new Object[0]);
                synchronized (AnalyticsMgr.f14323f) {
                    int iM17760D = AnalyticsMgr.m17760D();
                    if (iM17760D > 0) {
                        AbstractC17461k.m57056m("delay " + iM17760D + " second to start service,waiting...", new Object[0]);
                        try {
                            AnalyticsMgr.f14323f.wait(iM17760D * 1000);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                }
                boolean unused = AnalyticsMgr.f14340w = AnalyticsMgr.m17788k();
                AnalyticsMgr.f14321d.postAtFrontOfQueue(new RunnableC4237r());
            } catch (Throwable th2) {
                AbstractC17461k.m57052i("AnalyticsMgr", "6", th2);
            }
        }
    }

    /* renamed from: com.alibaba.analytics.AnalyticsMgr$t */
    public static class HandlerC4239t extends Handler {
        public HandlerC4239t(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        public void m17804a(Runnable runnable) {
            if (runnable == null) {
                return;
            }
            try {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = runnable;
                sendMessage(messageObtain);
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                Object obj = message.obj;
                if (obj != null && (obj instanceof Runnable)) {
                    try {
                        ((Runnable) obj).run();
                    } catch (Throwable th2) {
                        AbstractC17461k.m57051h("AnalyticsMgr", th2, new Object[0]);
                    }
                }
            } catch (Throwable th3) {
                AbstractC17461k.m57051h("AnalyticsMgr", th3, new Object[0]);
            }
            super.handleMessage(message);
        }
    }

    /* renamed from: A */
    public static Runnable m17757A(String str, String str2, String str3) {
        return new RunnableC4220a(str, str2, str3);
    }

    /* renamed from: B */
    public static void m17758B() {
        if (m17789l()) {
            f14321d.m17804a(m17790m());
        }
    }

    /* renamed from: C */
    public static void m17759C() {
        if (m17789l()) {
            f14321d.m17804a(m17793p());
        }
    }

    /* renamed from: D */
    public static int m17760D() {
        String strM56994f = AbstractC17449a.m56994f(f14318a.getApplicationContext(), "UTANALYTICS_REMOTE_SERVICE_DELAY_SECOND");
        if (TextUtils.isEmpty(strM56994f)) {
            return 10;
        }
        try {
            int iIntValue = Integer.valueOf(strM56994f).intValue();
            if (iIntValue < 0 || iIntValue > 30) {
                return 10;
            }
            return iIntValue;
        } catch (Throwable unused) {
            return 10;
        }
    }

    /* renamed from: E */
    public static String m17761E(String str) {
        InterfaceC4241b interfaceC4241b = f14319b;
        if (interfaceC4241b == null) {
            return null;
        }
        try {
            return interfaceC4241b.getValue(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: F */
    public static void m17762F(Exception exc) {
        AbstractC17461k.m57062s("", exc, new Object[0]);
        if (exc instanceof DeadObjectException) {
            m17765I();
        }
    }

    /* renamed from: G */
    public static synchronized void m17763G(Application application) {
        try {
        } finally {
            AbstractC17461k.m57063t("AnalyticsMgr", "isInit", Boolean.valueOf(f14324g), "sdk_version", C17707a.m57663b().m57664a());
        }
        if (f14324g) {
            AbstractC17461k.m57063t("AnalyticsMgr", "isInit", Boolean.valueOf(f14324g), "sdk_version", C17707a.m57663b().m57664a());
        } else {
            AbstractC17461k.m57056m("AnalyticsMgr[init] start", "sdk_version", C17707a.m57663b().m57664a());
            f14318a = application;
            HandlerThread handlerThread = new HandlerThread("Analytics_Client");
            f14320c = handlerThread;
            try {
                handlerThread.start();
            } catch (Throwable th2) {
                AbstractC17461k.m57052i("AnalyticsMgr", "1", th2);
            }
            Looper looper = null;
            for (int i11 = 0; i11 < 3; i11++) {
                try {
                    looper = f14320c.getLooper();
                    if (looper != null) {
                        break;
                    }
                    try {
                        Thread.sleep(10L);
                    } catch (Throwable th3) {
                        AbstractC17461k.m57052i("AnalyticsMgr", "2", th3);
                    }
                } catch (Throwable th4) {
                    AbstractC17461k.m57052i("AnalyticsMgr", "3", th4);
                }
            }
            HandlerC4239t handlerC4239t = new HandlerC4239t(looper);
            f14321d = handlerC4239t;
            try {
                handlerC4239t.postAtFrontOfQueue(new RunnableC4238s());
            } catch (Throwable th5) {
                AbstractC17461k.m57052i("AnalyticsMgr", MessageService.MSG_ACCS_READY_REPORT, th5);
            }
            f14324g = true;
            AbstractC17461k.m57049f("外面init完成", new Object[0]);
            AbstractC17461k.m57063t("AnalyticsMgr", "isInit", Boolean.valueOf(f14324g), "sdk_version", C17707a.m57663b().m57664a());
        }
    }

    /* renamed from: H */
    public static void m17764H() {
        f14325h = RunMode.Local;
        f14319b = new BinderC4240a(f14318a);
        AbstractC17461k.m57063t("Start AppMonitor Service failed,AppMonitor run in local Mode...", new Object[0]);
    }

    /* renamed from: I */
    public static void m17765I() {
        List list;
        Map map;
        AbstractC17461k.m57049f("[restart]", new Object[0]);
        try {
            if (f14326i) {
                f14326i = false;
                m17764H();
                m17791n().run();
                m17798u(f14330m, f14341x, f14327j, f14329l).run();
                m17796s(f14328k).run();
                m17795r(f14331n).run();
                m17757A(f14332o, f14333p, f14342y).run();
                m17803z(f14336s).run();
                if (f14334q) {
                    m17801x().run();
                }
                boolean z11 = f14335r;
                if (z11 && (map = f14337t) != null) {
                    m17799v(map).run();
                } else if (z11) {
                    m17800w().run();
                }
                synchronized (f14338u) {
                    int i11 = 0;
                    while (true) {
                        try {
                            list = f14338u;
                        } catch (Throwable th2) {
                            AbstractC17461k.m57052i("AnalyticsMgr", "[RegisterTask.run]", th2);
                        } finally {
                        }
                        if (i11 >= list.size()) {
                            break;
                        }
                        C4236q c4236q = (C4236q) list.get(i11);
                        if (c4236q != null) {
                            m17792o(c4236q.f14363a, c4236q.f14364b, c4236q.f14365c, c4236q.f14366d, c4236q.f14367e).run();
                        }
                        i11++;
                    }
                }
                for (Map.Entry entry : f14339v.entrySet()) {
                    m17769M((String) entry.getKey(), (String) entry.getValue());
                }
            }
        } catch (Throwable th3) {
            AbstractC17461k.m57052i("AnalyticsMgr", "[restart]", th3);
        }
    }

    /* renamed from: J */
    public static void m17766J() {
        if (m17789l()) {
            f14321d.m17804a(m17794q());
        }
    }

    /* renamed from: K */
    public static void m17767K(String str) {
        AbstractC17461k.m57056m(null, "aAppVersion", str);
        if (m17789l()) {
            f14321d.m17804a(m17795r(str));
            f14331n = str;
        }
    }

    /* renamed from: L */
    public static void m17768L(String str) {
        if (m17789l()) {
            f14321d.m17804a(m17796s(str));
            f14328k = str;
        }
    }

    /* renamed from: M */
    public static void m17769M(String str, String str2) {
        if (m17789l()) {
            if (AbstractC17472v.m57098f(str) || str2 == null) {
                AbstractC17461k.m57052i("setGlobalProperty", "key is null or key is empty or value is null,please check it!");
            } else {
                f14339v.put(str, str2);
                f14321d.m17804a(m17797t(str, str2));
            }
        }
    }

    /* renamed from: N */
    public static void m17770N(boolean z11, boolean z12, String str, String str2) {
        if (m17789l()) {
            f14321d.m17804a(m17798u(z11, z12, str, str2));
            f14330m = z11;
            f14327j = str;
            f14329l = str2;
            f14341x = z12;
        }
    }

    /* renamed from: O */
    public static void m17771O(Map map) {
        if (m17789l()) {
            f14321d.m17804a(m17799v(map));
        }
    }

    /* renamed from: P */
    public static void m17772P() {
        if (m17789l()) {
            f14321d.m17804a(m17800w());
            f14335r = false;
        }
    }

    /* renamed from: Q */
    public static void m17773Q() {
        AbstractC17461k.m57056m("turnOnDebug", new Object[0]);
        if (m17789l()) {
            f14321d.m17804a(m17801x());
            f14334q = true;
            AbstractC17461k.m57060q(true);
        }
    }

    /* renamed from: R */
    public static void m17774R(Map map) {
        if (m17789l()) {
            f14321d.m17804a(m17802y(map));
            f14337t = map;
            f14335r = true;
        }
    }

    /* renamed from: S */
    public static void m17775S(Map map) {
        if (m17789l()) {
            f14321d.m17804a(m17803z(map));
            f14336s = map;
        }
    }

    /* renamed from: T */
    public static void m17776T(String str, String str2, String str3) {
        AbstractC17461k.m57056m("AnalyticsMgr", "Usernick", str, "Userid", str2, "openid", str3);
        if (m17789l()) {
            f14321d.m17804a(m17757A(str, str2, str3));
            m17777U(str, str2, str3);
        }
    }

    /* renamed from: U */
    public static void m17777U(String str, String str2, String str3) {
        f14332o = str;
        if (TextUtils.isEmpty(str2)) {
            f14333p = null;
            f14342y = null;
        } else {
            if (TextUtils.isEmpty(str3) && str2.equals(f14333p)) {
                return;
            }
            f14333p = str2;
            f14342y = str3;
        }
    }

    /* renamed from: k */
    public static boolean m17788k() {
        Application application = f14318a;
        if (application == null) {
            return false;
        }
        boolean zBindService = application.getApplicationContext().bindService(new Intent(f14318a.getApplicationContext(), (Class<?>) AnalyticsService.class), f14343z, 1);
        if (!zBindService) {
            m17764H();
        }
        AbstractC17461k.m57056m("AnalyticsMgr", "bindsuccess", Boolean.valueOf(zBindService));
        return zBindService;
    }

    /* renamed from: l */
    public static boolean m17789l() {
        if (!f14324g) {
            AbstractC17461k.m57049f("Please call init() before call other method", new Object[0]);
        }
        return f14324g;
    }

    /* renamed from: m */
    public static Runnable m17790m() {
        return new RunnableC4222c();
    }

    /* renamed from: n */
    public static Runnable m17791n() {
        return new RunnableC4228i();
    }

    /* renamed from: o */
    public static Runnable m17792o(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z11) {
        AbstractC17461k.m57049f("", new Object[0]);
        return new RunnableC4233n(str, str2, measureSet, dimensionSet, z11);
    }

    /* renamed from: p */
    public static Runnable m17793p() {
        return new RunnableC4223d();
    }

    /* renamed from: q */
    public static Runnable m17794q() {
        return new RunnableC4225f();
    }

    /* renamed from: r */
    public static Runnable m17795r(String str) {
        return new RunnableC4234o(str);
    }

    /* renamed from: s */
    public static Runnable m17796s(String str) {
        return new RunnableC4232m(str);
    }

    /* renamed from: t */
    public static Runnable m17797t(String str, String str2) {
        return new RunnableC4226g(str, str2);
    }

    /* renamed from: u */
    public static Runnable m17798u(boolean z11, boolean z12, String str, String str2) {
        return new RunnableC4231l(z11, z12, str, str2);
    }

    /* renamed from: v */
    public static Runnable m17799v(Map map) {
        return new RunnableC4224e(map);
    }

    /* renamed from: w */
    public static Runnable m17800w() {
        return new RunnableC4230k();
    }

    /* renamed from: x */
    public static Runnable m17801x() {
        return new RunnableC4235p();
    }

    /* renamed from: y */
    public static Runnable m17802y(Map map) {
        return new RunnableC4229j(map);
    }

    /* renamed from: z */
    public static Runnable m17803z(Map map) {
        return new RunnableC4221b(map);
    }
}
