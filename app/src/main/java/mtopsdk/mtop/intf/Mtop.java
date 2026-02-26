package mtopsdk.mtop.intf;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.accs.common.Constants;
import com.taobao.android.launcher.common.api.runtime.ILaunchRuntime;
import com.taobao.tao.remotebusiness.login.IRemoteLogin;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import dc0.AbstractC14009a;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import mb0.InterfaceC19086a;
import mtopsdk.common.util.AbstractC19213c;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.util.AbstractC19230d;
import nb0.C19418a;
import nb0.C19421d;
import ob0.AbstractC19625b;
import ob0.InterfaceC19624a;
import p315j$.util.concurrent.ConcurrentHashMap;
import pb0.InterfaceC20128b;
import ya0.AbstractC23171c;

/* loaded from: classes3.dex */
public class Mtop {

    /* renamed from: j */
    public static boolean f56126j = false;

    /* renamed from: k */
    public static final Map f56127k = new ConcurrentHashMap();

    /* renamed from: a */
    public Map f56128a;

    /* renamed from: b */
    public volatile long f56129b;

    /* renamed from: c */
    public final String f56130c;

    /* renamed from: d */
    public final C19418a f56131d;

    /* renamed from: e */
    public final InterfaceC19624a f56132e;

    /* renamed from: f */
    public volatile boolean f56133f;

    /* renamed from: g */
    public volatile boolean f56134g;

    /* renamed from: h */
    public final byte[] f56135h;

    /* renamed from: i */
    public int f56136i;

    /* renamed from: mtopsdk.mtop.intf.Mtop$a */
    public class RunnableC19220a implements Runnable {

        /* renamed from: mtopsdk.mtop.intf.Mtop$a$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Mtop mtop = Mtop.this;
                    mtop.f56132e.executeExtraTask(mtop.f56131d);
                } catch (Throwable th2) {
                    TBSdkLog.m61549g("mtopsdk.Mtop", Mtop.this.f56130c + " [init] executeExtraTask error.", th2);
                }
            }
        }

        public RunnableC19220a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                synchronized (Mtop.this.f56135h) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            Mtop.this.m61602B();
                            Mtop mtop = Mtop.this;
                            mtop.f56132e.executeCoreTask(mtop.f56131d);
                            AbstractC19230d.m61686e(new a());
                        } finally {
                            TBSdkLog.m61550h("mtopsdk.Mtop", Mtop.this.f56130c + " [init]do executeCoreTask cost[ms]: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                            Mtop.this.f56134g = true;
                            Mtop.this.f56135h.notifyAll();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Exception e11) {
                TBSdkLog.m61549g("mtopsdk.Mtop", Mtop.this.f56130c + " [init] executeCoreTask error.", e11);
            }
        }
    }

    /* renamed from: mtopsdk.mtop.intf.Mtop$b */
    /* loaded from: classes6.dex */
    public class RunnableC19221b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ EnvModeEnum f56139a;

        public RunnableC19221b(EnvModeEnum envModeEnum) {
            this.f56139a = envModeEnum;
        }

        @Override // java.lang.Runnable
        public void run() {
            Mtop.this.m61604d();
            if (Mtop.this.f56131d.f56978c == this.f56139a) {
                TBSdkLog.m61550h("mtopsdk.Mtop", Mtop.this.f56130c + " [switchEnvMode] Current EnvMode matches target EnvMode,envMode=" + this.f56139a);
                return;
            }
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h("mtopsdk.Mtop", Mtop.this.f56130c + " [switchEnvMode]MtopSDK switchEnvMode start");
            }
            Mtop mtop = Mtop.this;
            mtop.f56131d.f56978c = this.f56139a;
            try {
                mtop.m61602B();
                if (EnvModeEnum.ONLINE == this.f56139a) {
                    TBSdkLog.m61557o(false);
                }
                Mtop mtop2 = Mtop.this;
                mtop2.f56132e.executeCoreTask(mtop2.f56131d);
                Mtop mtop3 = Mtop.this;
                mtop3.f56132e.executeExtraTask(mtop3.f56131d);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h("mtopsdk.Mtop", Mtop.this.f56130c + " [switchEnvMode]MtopSDK switchEnvMode end. envMode =" + this.f56139a);
            }
        }
    }

    /* renamed from: mtopsdk.mtop.intf.Mtop$c */
    public static /* synthetic */ class C19222c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f56141a;

        static {
            int[] iArr = new int[EnvModeEnum.values().length];
            f56141a = iArr;
            try {
                iArr[EnvModeEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56141a[EnvModeEnum.PREPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56141a[EnvModeEnum.TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f56141a[EnvModeEnum.TEST_SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public Mtop(String str, C19418a c19418a) {
        this.f56128a = new ConcurrentHashMap();
        this.f56129b = System.currentTimeMillis();
        this.f56133f = false;
        this.f56134g = false;
        this.f56135h = new byte[0];
        this.f56136i = 0;
        this.f56130c = str;
        this.f56131d = c19418a;
        InterfaceC19624a interfaceC19624aM62648a = AbstractC19625b.m62648a(str, 0);
        this.f56132e = interfaceC19624aM62648a;
        if (interfaceC19624aM62648a == null) {
            throw new RuntimeException("IMtopInitTask is null,instanceId=" + str);
        }
        try {
            Class.forName("com.taobao.analysis.fulltrace.FullTraceAnalysis");
            Class.forName("com.taobao.analysis.scene.SceneIdentifier");
            Class.forName("com.taobao.analysis.abtest.ABTestCenter");
            Class.forName("com.taobao.analysis.v3.FalcoGlobalTracer");
            f56126j = true;
        } catch (Throwable unused) {
            f56126j = false;
        }
    }

    /* renamed from: c */
    public static void m61598c(Context context, Mtop mtop) {
        String str;
        if (C19421d.m62241o().m62254e() && ILaunchRuntime.PROCESS_CHANNEL.equals(AbstractC19213c.m61573f(context))) {
            String strM61606g = mtop.m61606g();
            if ("INNER".equals(strM61606g)) {
                AbstractC19224a.m61627a("INNER", "taobao");
                return;
            }
            String str2 = "MTOP_ID_ELEME";
            if ("MTOP_ID_ELEME".equals(strM61606g)) {
                str = "eleme";
            } else {
                str2 = "MTOP_ID_XIANYU";
                if ("MTOP_ID_XIANYU".equals(strM61606g)) {
                    str = "xianyu";
                } else {
                    str2 = "MTOP_ID_KOUBEI";
                    if ("MTOP_ID_KOUBEI".equals(strM61606g)) {
                        str = "koubei";
                    } else {
                        str2 = "";
                        str = "";
                    }
                }
            }
            if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
                return;
            }
            AbstractC19224a.m61627a(str2, str);
            try {
                RemoteLogin.setLoginImpl(mtop, (IRemoteLogin) Class.forName("com.ali.user.open.mtop.UccRemoteLogin").getMethod("getUccLoginImplWithSite", String.class).invoke(null, str));
            } catch (ClassNotFoundException e11) {
                TBSdkLog.m61546d("mtopsdk.Mtop", e11.toString());
            } catch (IllegalAccessException e12) {
                TBSdkLog.m61546d("mtopsdk.Mtop", e12.toString());
            } catch (NoSuchMethodException e13) {
                TBSdkLog.m61546d("mtopsdk.Mtop", e13.toString());
            } catch (InvocationTargetException e14) {
                TBSdkLog.m61546d("mtopsdk.Mtop", e14.toString());
            }
        }
    }

    /* renamed from: f */
    public static Mtop m61599f(String str) {
        return m61600i(str);
    }

    /* renamed from: i */
    public static Mtop m61600i(String str) {
        if (!AbstractC23171c.m73458e(str)) {
            str = "INNER";
        }
        return (Mtop) f56127k.get(str);
    }

    @Deprecated
    public static Mtop instance(Context context) {
        return instance(null, context, null);
    }

    /* renamed from: A */
    public Mtop m61601A(EnvModeEnum envModeEnum) {
        if (envModeEnum != null) {
            C19418a c19418a = this.f56131d;
            if (c19418a.f56978c != envModeEnum) {
                if (!AbstractC19213c.m61574g(c19418a.f56980e) && !this.f56131d.f57001z.compareAndSet(true, false)) {
                    TBSdkLog.m61546d("mtopsdk.Mtop", this.f56130c + " [switchEnvMode]release package can switch environment only once!");
                    return this;
                }
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m61550h("mtopsdk.Mtop", this.f56130c + " [switchEnvMode]MtopSDK switchEnvMode called.envMode=" + envModeEnum);
                }
                AbstractC19230d.m61686e(new RunnableC19221b(envModeEnum));
            }
        }
        return this;
    }

    /* renamed from: B */
    public void m61602B() {
        EnvModeEnum envModeEnum = this.f56131d.f56978c;
        if (envModeEnum == null) {
            return;
        }
        int i11 = C19222c.f56141a[envModeEnum.ordinal()];
        if (i11 == 1 || i11 == 2) {
            C19418a c19418a = this.f56131d;
            c19418a.f56985j = c19418a.f56981f;
        } else if (i11 == 3 || i11 == 4) {
            C19418a c19418a2 = this.f56131d;
            c19418a2.f56985j = c19418a2.f56982g;
        }
    }

    /* renamed from: b */
    public void m61603b(MtopBuilder mtopBuilder, String str) {
        if (this.f56128a.size() >= 50) {
            C19225b.m61630b(mtopBuilder.mtopInstance);
        }
        if (this.f56128a.size() >= 50) {
            C19225b.m61631f("TYPE_FULL", mtopBuilder.getMtopPrefetch(), mtopBuilder.getMtopContext(), null);
        }
        this.f56128a.put(str, mtopBuilder);
    }

    public MtopBuilder build(InterfaceC19086a interfaceC19086a, String str) {
        return new MtopBuilder(this, interfaceC19086a, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0055 A[Catch: all -> 0x0033, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {, blocks: (B:8:0x000a, B:10:0x000e, B:12:0x001a, B:18:0x0055, B:17:0x0036), top: B:23:0x000a, inners: #1 }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m61604d() {
        /*
            r5 = this;
            boolean r0 = r5.f56134g
            if (r0 == 0) goto L7
            boolean r0 = r5.f56134g
            return r0
        L7:
            byte[] r0 = r5.f56135h
            monitor-enter(r0)
            boolean r1 = r5.f56134g     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            if (r1 != 0) goto L55
            byte[] r1 = r5.f56135h     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            r2 = 60000(0xea60, double:2.9644E-319)
            r1.wait(r2)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            boolean r1 = r5.f56134g     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            if (r1 != 0) goto L55
            java.lang.String r1 = "mtopsdk.Mtop"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            r2.<init>()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            java.lang.String r3 = r5.f56130c     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            r2.append(r3)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            java.lang.String r3 = " [checkMtopSDKInit]Didn't call Mtop.instance(...),please execute global init."
            r2.append(r3)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            mtopsdk.common.util.TBSdkLog.m61546d(r1, r2)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            goto L55
        L33:
            r1 = move-exception
            goto L59
        L35:
            r1 = move-exception
            java.lang.String r2 = "mtopsdk.Mtop"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L33
            r3.<init>()     // Catch: java.lang.Throwable -> L33
            java.lang.String r4 = r5.f56130c     // Catch: java.lang.Throwable -> L33
            r3.append(r4)     // Catch: java.lang.Throwable -> L33
            java.lang.String r4 = " [checkMtopSDKInit] wait Mtop initLock failed---"
            r3.append(r4)     // Catch: java.lang.Throwable -> L33
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L33
            r3.append(r1)     // Catch: java.lang.Throwable -> L33
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Throwable -> L33
            mtopsdk.common.util.TBSdkLog.m61546d(r2, r1)     // Catch: java.lang.Throwable -> L33
        L55:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L33
            boolean r0 = r5.f56134g
            return r0
        L59:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L33
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: mtopsdk.mtop.intf.Mtop.m61604d():boolean");
    }

    /* renamed from: e */
    public String m61605e() {
        return AbstractC14009a.m49578d(this.f56130c, "deviceId");
    }

    /* renamed from: g */
    public String m61606g() {
        return this.f56130c;
    }

    /* renamed from: h */
    public C19418a m61607h() {
        return this.f56131d;
    }

    /* renamed from: j */
    public String m61608j(String str) {
        String str2 = this.f56130c;
        if (AbstractC23171c.m73456c(str)) {
            str = "DEFAULT";
        }
        return AbstractC14009a.m49578d(AbstractC23171c.m73454a(str2, str), Constants.KEY_SID);
    }

    /* renamed from: k */
    public String m61609k(String str) {
        String str2 = this.f56130c;
        if (AbstractC23171c.m73456c(str)) {
            str = "DEFAULT";
        }
        return AbstractC14009a.m49578d(AbstractC23171c.m73454a(str2, str), "uid");
    }

    /* renamed from: l */
    public Map m61610l() {
        return this.f56128a;
    }

    /* renamed from: m */
    public String m61611m() {
        return m61608j(null);
    }

    /* renamed from: n */
    public String m61612n() {
        return AbstractC14009a.m49578d(this.f56130c, "ttid");
    }

    /* renamed from: o */
    public String m61613o() {
        return m61609k(null);
    }

    /* renamed from: p */
    public String m61614p() {
        return AbstractC14009a.m49577c("utdid");
    }

    /* renamed from: q */
    public final synchronized void m61615q(Context context, String str) {
        if (this.f56133f) {
            return;
        }
        if (context == null) {
            TBSdkLog.m61546d("mtopsdk.Mtop", this.f56130c + " [init] The Parameter context can not be null.");
            return;
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h("mtopsdk.Mtop", this.f56130c + " [init] context=" + context + ", ttid=" + str);
        }
        this.f56131d.f56980e = context.getApplicationContext();
        if (AbstractC23171c.m73458e(str)) {
            this.f56131d.f56987l = str;
        }
        AbstractC19230d.m61686e(new RunnableC19220a());
        this.f56133f = true;
    }

    /* renamed from: r */
    public boolean m61616r() {
        return this.f56134g;
    }

    /* renamed from: s */
    public Mtop m61617s(boolean z11) {
        TBSdkLog.m61557o(z11);
        return this;
    }

    /* renamed from: t */
    public Mtop m61618t() {
        return m61619u(null);
    }

    /* renamed from: u */
    public Mtop m61619u(String str) {
        String str2 = this.f56130c;
        if (AbstractC23171c.m73456c(str)) {
            str = "DEFAULT";
        }
        String strM73454a = AbstractC23171c.m73454a(str2, str);
        AbstractC14009a.m49582h(strM73454a, Constants.KEY_SID);
        AbstractC14009a.m49582h(strM73454a, "uid");
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(strM73454a);
            sb2.append(" [logout] remove sessionInfo succeed.");
            TBSdkLog.m61550h("mtopsdk.Mtop", sb2.toString());
        }
        InterfaceC20128b interfaceC20128b = this.f56131d.f57000y;
        if (interfaceC20128b != null) {
            interfaceC20128b.setUserId(null);
        }
        return this;
    }

    /* renamed from: v */
    public Mtop m61620v(String str) {
        if (str != null) {
            this.f56131d.f56990o = str;
            AbstractC14009a.m49584j(this.f56130c, "deviceId", str);
        }
        return this;
    }

    /* renamed from: w */
    public Mtop m61621w(String str, String str2, String str3) {
        String str4 = this.f56130c;
        if (AbstractC23171c.m73456c(str)) {
            str = "DEFAULT";
        }
        String strM73454a = AbstractC23171c.m73454a(str4, str);
        AbstractC14009a.m49584j(strM73454a, Constants.KEY_SID, str2);
        AbstractC14009a.m49584j(strM73454a, "uid", str3);
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(strM73454a);
            sb2.append(" [registerSessionInfo]register sessionInfo succeed: sid=");
            sb2.append(str2);
            sb2.append(",uid=");
            sb2.append(str3);
            TBSdkLog.m61550h("mtopsdk.Mtop", sb2.toString());
        }
        InterfaceC20128b interfaceC20128b = this.f56131d.f57000y;
        if (interfaceC20128b != null) {
            interfaceC20128b.setUserId(str3);
        }
        return this;
    }

    /* renamed from: x */
    public Mtop m61622x(String str, String str2) {
        return m61621w(null, str, str2);
    }

    /* renamed from: y */
    public Mtop m61623y(String str) {
        if (str != null) {
            this.f56131d.f56987l = str;
            AbstractC14009a.m49584j(this.f56130c, "ttid", str);
            InterfaceC20128b interfaceC20128b = this.f56131d.f57000y;
            if (interfaceC20128b != null) {
                interfaceC20128b.mo64521a(str);
            }
        }
        return this;
    }

    /* renamed from: z */
    public Mtop m61624z(String str) {
        if (str != null) {
            this.f56131d.f56988m = str;
            AbstractC14009a.m49583i("utdid", str);
        }
        return this;
    }

    @Deprecated
    public static Mtop instance(Context context, String str) {
        return instance(null, context, str);
    }

    public MtopBuilder build(MtopRequest mtopRequest, String str) {
        return new MtopBuilder(this, mtopRequest, str);
    }

    public static Mtop instance(String str, @NonNull Context context) {
        return instance(str, context, null);
    }

    @Deprecated
    public MtopBuilder build(Object obj, String str) {
        return new MtopBuilder(this, obj, str);
    }

    public static Mtop instance(String str, @NonNull Context context, String str2) {
        if (!AbstractC23171c.m73458e(str)) {
            str = "INNER";
        }
        Map map = f56127k;
        Mtop mtop = (Mtop) map.get(str);
        if (mtop == null) {
            synchronized (Mtop.class) {
                try {
                    mtop = (Mtop) map.get(str);
                    if (mtop == null) {
                        C19418a c19418a = (C19418a) AbstractC19226c.f56160a.get(str);
                        if (c19418a == null) {
                            c19418a = new C19418a(str);
                        }
                        Mtop mtop2 = new Mtop(str, c19418a);
                        c19418a.f56977b = mtop2;
                        map.put(str, mtop2);
                        m61598c(context, mtop2);
                        mtop = mtop2;
                    }
                } finally {
                }
            }
        }
        if (!mtop.f56133f) {
            mtop.m61615q(context, str2);
        }
        return mtop;
    }

    public static Mtop instance(String str, @NonNull Context context, String str2, int i11) {
        if (!AbstractC23171c.m73458e(str)) {
            str = "INNER";
        }
        Map map = f56127k;
        Mtop mtop = (Mtop) map.get(str);
        if (mtop == null) {
            synchronized (Mtop.class) {
                try {
                    mtop = (Mtop) map.get(str);
                    if (mtop == null) {
                        C19418a c19418a = (C19418a) AbstractC19226c.f56160a.get(str);
                        if (c19418a == null) {
                            c19418a = new C19418a(str);
                        }
                        Mtop mtop2 = new Mtop(str, i11, c19418a);
                        c19418a.f56977b = mtop2;
                        map.put(str, mtop2);
                        m61598c(context, mtop2);
                        mtop = mtop2;
                    }
                } finally {
                }
            }
        }
        if (!mtop.f56133f) {
            mtop.m61615q(context, str2);
        }
        return mtop;
    }

    public Mtop(String str, int i11, C19418a c19418a) {
        this.f56128a = new ConcurrentHashMap();
        this.f56129b = System.currentTimeMillis();
        this.f56133f = false;
        this.f56134g = false;
        this.f56135h = new byte[0];
        this.f56130c = str;
        this.f56131d = c19418a;
        this.f56136i = i11;
        InterfaceC19624a interfaceC19624aM62648a = AbstractC19625b.m62648a(str, i11);
        this.f56132e = interfaceC19624aM62648a;
        if (interfaceC19624aM62648a != null) {
            try {
                Class.forName("com.taobao.analysis.fulltrace.FullTraceAnalysis");
                Class.forName("com.taobao.analysis.scene.SceneIdentifier");
                Class.forName("com.taobao.analysis.abtest.ABTestCenter");
                Class.forName("com.taobao.analysis.v3.FalcoGlobalTracer");
                f56126j = true;
                return;
            } catch (Throwable unused) {
                f56126j = false;
                return;
            }
        }
        throw new RuntimeException("IMtopInitTask is null,instanceId=" + str);
    }

    public static Mtop instance(String str, @NonNull Context context, String str2, int i11, C19418a c19418a) {
        if (!AbstractC23171c.m73458e(str)) {
            str = "INNER";
        }
        Map map = f56127k;
        Mtop mtop = (Mtop) map.get(str);
        if (mtop == null) {
            synchronized (Mtop.class) {
                try {
                    mtop = (Mtop) map.get(str);
                    if (mtop == null) {
                        C19418a c19418a2 = (C19418a) AbstractC19226c.f56160a.get(str);
                        if (c19418a2 != null) {
                            c19418a = c19418a2;
                        } else if (c19418a == null) {
                            c19418a = new C19418a(str);
                        }
                        mtop = new Mtop(str, i11, c19418a);
                        c19418a.f56977b = mtop;
                        map.put(str, mtop);
                        m61598c(context, mtop);
                    }
                } finally {
                }
            }
        }
        if (!mtop.f56133f) {
            mtop.m61615q(context, str2);
        }
        return mtop;
    }
}
