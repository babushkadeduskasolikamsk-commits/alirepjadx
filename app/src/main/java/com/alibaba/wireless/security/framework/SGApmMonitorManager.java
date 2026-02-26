package com.alibaba.wireless.security.framework;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.wireless.security.framework.utils.C4552e;
import com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.p129ut.device.UTDevice;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import io.appmetrica.analytics.impl.C16127aa;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class SGApmMonitorManager {

    /* renamed from: q */
    private static volatile SGApmMonitorManager f16352q = null;

    /* renamed from: r */
    private static boolean f16353r = false;

    /* renamed from: s */
    private static int f16354s = 5000;

    /* renamed from: t */
    private static ScheduledExecutorService f16355t;

    /* renamed from: u */
    private static ScheduledExecutorService f16356u;

    /* renamed from: v */
    private static JSONObject f16357v = new JSONObject();

    /* renamed from: w */
    private static long f16358w;

    /* renamed from: e */
    private C4547d f16363e;

    /* renamed from: a */
    private ConcurrentHashMap<String, Number> f16359a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private ConcurrentHashMap<String, Number> f16360b = new ConcurrentHashMap<>();

    /* renamed from: c */
    private volatile int f16361c = 0;

    /* renamed from: d */
    private Context f16362d = null;

    /* renamed from: f */
    private String f16364f = null;

    /* renamed from: g */
    private volatile boolean f16365g = false;

    /* renamed from: h */
    private boolean f16366h = false;

    /* renamed from: i */
    private int f16367i = 0;

    /* renamed from: j */
    private boolean f16368j = true;

    /* renamed from: k */
    private long f16369k = 0;

    /* renamed from: l */
    private long f16370l = 0;

    /* renamed from: m */
    private long f16371m = 0;

    /* renamed from: n */
    private long f16372n = 0;

    /* renamed from: o */
    private boolean f16373o = false;

    /* renamed from: p */
    private String f16374p = null;

    /* renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$a */
    /* loaded from: classes4.dex */
    public class C4535a implements Application.ActivityLifecycleCallbacks {
        public C4535a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            SGApmMonitorManager.m18973b(SGApmMonitorManager.this);
            if (SGApmMonitorManager.this.f16367i == 1) {
                SGApmMonitorManager.this.f16368j = true;
                if (SGApmMonitorManager.this.f16372n > 0) {
                    SGApmMonitorManager.this.f16371m += System.currentTimeMillis() - SGApmMonitorManager.this.f16372n;
                }
                SGApmMonitorManager.this.f16370l = System.currentTimeMillis();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            SGApmMonitorManager.m18978c(SGApmMonitorManager.this);
            if (SGApmMonitorManager.this.f16367i == 0) {
                SGApmMonitorManager.this.f16368j = false;
                if (SGApmMonitorManager.this.f16370l == 0) {
                    SGApmMonitorManager.this.f16370l = SGApmMonitorManager.f16358w;
                }
                SGApmMonitorManager.this.f16369k += System.currentTimeMillis() - SGApmMonitorManager.this.f16370l;
                SGApmMonitorManager.this.f16372n = System.currentTimeMillis();
            }
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$b */
    public class ThreadFactoryC4536b implements ThreadFactory {
        public ThreadFactoryC4536b(SGApmMonitorManager sGApmMonitorManager) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "SGApmMonitor-1");
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$c */
    public class ThreadFactoryC4537c implements ThreadFactory {
        public ThreadFactoryC4537c(SGApmMonitorManager sGApmMonitorManager) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "SGApmMonitor-2");
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$d */
    public class RunnableC4538d implements Runnable {
        public RunnableC4538d() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            SGApmMonitorManager.this.m18988f();
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$e */
    /* loaded from: classes4.dex */
    public class RunnableC4539e implements Runnable {
        public RunnableC4539e() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            SGApmMonitorManager.this.m19007p();
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$f */
    /* loaded from: classes4.dex */
    public class RunnableC4540f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f16378a;

        /* renamed from: b */
        final /* synthetic */ String f16379b;

        /* renamed from: c */
        final /* synthetic */ String f16380c;

        public RunnableC4540f(boolean z11, String str, String str2) {
            this.f16378a = z11;
            this.f16379b = str;
            this.f16380c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            UserTrackMethodJniBridge.addUtRecord("100171", 0, 1, SGApmMonitorManager.this.f16364f, 0L, null, SGApmMonitorManager.this.f16374p, "" + this.f16378a, this.f16379b, this.f16380c);
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$g */
    /* loaded from: classes4.dex */
    public class RunnableC4541g implements Runnable {

        /* renamed from: a */
        private String f16382a;

        public RunnableC4541g(String str, int i11) {
            this.f16382a = Base64.encodeToString(SGApmMonitorManager.this.m18965a(str, i11).getBytes(), 2);
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            String str = this.f16382a;
            if (str == null) {
                return;
            }
            SGApmMonitorManager.this.m18969a(str);
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$h */
    /* loaded from: classes4.dex */
    public class RunnableC4542h implements Runnable {

        /* renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$h$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SGApmMonitorManager.this.f16365g = false;
                JSONObject unused = SGApmMonitorManager.f16357v = null;
                SGApmMonitorManager.f16355t.shutdown();
                SGApmMonitorManager.f16356u.shutdown();
            }
        }

        public RunnableC4542h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SGApmMonitorManager.this.f16366h) {
                SGApmMonitorManager.f16356u.submit(SGApmMonitorManager.this.new RunnableC4541g("always", 1));
            }
            if (SGApmMonitorManager.this.f16361c == 0 && SGApmMonitorManager.this.isAllPluginLoaded()) {
                SGApmMonitorManager.this.m18989g();
            }
            SGApmMonitorManager.f16356u.schedule(new a(), 20L, TimeUnit.SECONDS);
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$i */
    /* loaded from: classes4.dex */
    public class RunnableC4543i implements Runnable {

        /* renamed from: a */
        private String f16386a;

        /* renamed from: b */
        private int f16387b;

        /* renamed from: c */
        private int f16388c;

        /* renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$i$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() throws IOException {
                SGApmMonitorManager.this.m18992h();
            }
        }

        public RunnableC4543i(String str, int i11, int i12) {
            this.f16386a = str;
            this.f16387b = i11;
            this.f16388c = i12;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f16386a == null || !SGApmMonitorManager.this.f16365g || SGApmMonitorManager.f16357v == null || this.f16387b > 5 || TextUtils.equals("1004", this.f16386a)) {
                return;
            }
            try {
                if (((Number) SGApmMonitorManager.this.f16360b.get(this.f16386a)) != null) {
                    if (this.f16387b > 1) {
                        SGApmMonitorManager.f16356u.submit(SGApmMonitorManager.this.new RunnableC4541g(this.f16386a + "_s", this.f16387b));
                        return;
                    }
                    return;
                }
                SGApmMonitorManager.f16356u.submit(new a());
                SGApmMonitorManager.f16356u.submit(SGApmMonitorManager.this.new RunnableC4541g(this.f16386a + "_f", this.f16387b));
                synchronized (SGApmMonitorManager.class) {
                    SGApmMonitorManager.m18993i(SGApmMonitorManager.this);
                }
                SGApmMonitorManager.f16355t.schedule(SGApmMonitorManager.this.new RunnableC4543i(this.f16386a, this.f16387b + 1, this.f16388c), this.f16388c, TimeUnit.MILLISECONDS);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ int m18973b(SGApmMonitorManager sGApmMonitorManager) {
        int i11 = sGApmMonitorManager.f16367i;
        sGApmMonitorManager.f16367i = i11 + 1;
        return i11;
    }

    /* renamed from: c */
    public static /* synthetic */ int m18978c(SGApmMonitorManager sGApmMonitorManager) {
        int i11 = sGApmMonitorManager.f16367i;
        sGApmMonitorManager.f16367i = i11 - 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m18989g() {
        Context context = this.f16362d;
        if (context == null) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("sgloadfailed", 0);
            int i11 = sharedPreferences.getInt("times", 0);
            if (i11 <= 5) {
                sharedPreferences.edit().putInt("times", i11 + 1).commit();
                return;
            }
            File file = new File(this.f16362d.getDir("SGLib", 0), ".nt");
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    public static SGApmMonitorManager getInstance() {
        if (f16352q == null) {
            synchronized (SGApmMonitorManager.class) {
                try {
                    if (f16352q == null) {
                        f16352q = new SGApmMonitorManager();
                    }
                } finally {
                }
            }
        }
        return f16352q;
    }

    /* renamed from: i */
    public static /* synthetic */ int m18993i(SGApmMonitorManager sGApmMonitorManager) {
        int i11 = sGApmMonitorManager.f16361c;
        sGApmMonitorManager.f16361c = i11 + 1;
        return i11;
    }

    /* renamed from: k */
    private String m18997k() throws Throwable {
        if (this.f16374p == null) {
            try {
                C4545b c4545bM19015a = C4545b.m19015a(new File(m18975b(this.f16362d), "init.config"));
                if (c4545bM19015a != null) {
                    this.f16374p = "" + c4545bM19015a.m19018b();
                }
            } catch (Exception unused) {
            }
        }
        return this.f16374p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m19007p() throws Throwable {
        String str;
        HttpURLConnection httpURLConnection;
        Context context = this.f16362d;
        if (context == null) {
            return;
        }
        String packageName = context.getPackageName();
        try {
            str = this.f16362d.getPackageManager().getPackageInfo(packageName, 0).versionName;
        } catch (Exception unused) {
            str = "";
        }
        String strM18997k = m18997k();
        if (strM18997k == null) {
            return;
        }
        String str2 = "http://cdn-mum.alibabachengdun.com/sg7sX1/rYxU/pDDw/" + strM18997k + "?pn=" + packageName + "&pv=" + str;
        BufferedReader bufferedReader = null;
        try {
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str2).openConnection()));
            try {
                httpURLConnection.setConnectTimeout(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL);
                httpURLConnection.setReadTimeout(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setDoInput(true);
                httpURLConnection.setRequestProperty("Content-Type", "text/plain;charset=UTF-8");
                httpURLConnection.setRequestProperty("Accept-Charset", Constants.ENCODING);
                if (httpURLConnection.getResponseCode() == 200) {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                    try {
                        char[] cArr = new char[1100];
                        StringBuffer stringBuffer = new StringBuffer();
                        int i11 = bufferedReader2.read(cArr);
                        if (i11 < 1024) {
                            stringBuffer.append(cArr, 0, i11);
                        }
                        m18970a(str2, stringBuffer.toString());
                        bufferedReader = bufferedReader2;
                    } catch (Exception unused2) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        if (httpURLConnection == null) {
                            return;
                        }
                        httpURLConnection.disconnect();
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                        }
                        if (httpURLConnection == null) {
                            throw th;
                        }
                        httpURLConnection.disconnect();
                        throw th;
                    }
                }
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
            } catch (Exception unused3) {
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception unused4) {
            httpURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
        }
        httpURLConnection.disconnect();
    }

    public synchronized void addTrackInfo(String str) {
        JSONArray jSONArray;
        if (str != null) {
            try {
                if (this.f16365g) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append("@");
                    sb2.append(this.f16368j ? "1" : "0");
                    String string = sb2.toString();
                    String str2 = "" + Process.myPid() + "_" + Process.myTid();
                    try {
                        jSONArray = (JSONArray) f16357v.get(str2);
                    } catch (Exception unused) {
                        jSONArray = new JSONArray();
                        try {
                            f16357v.put(str2, jSONArray);
                        } catch (Exception unused2) {
                        }
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(ExperimentGroupDO.COLUMN_KEY, string);
                        jSONObject.put("ts", System.currentTimeMillis());
                        jSONArray.put(jSONObject);
                    } catch (Exception unused3) {
                    }
                }
            } finally {
            }
        }
    }

    public void init(Context context) {
        synchronized (SGApmMonitorManager.class) {
            try {
                if (f16353r) {
                    return;
                }
                f16353r = true;
                this.f16362d = context;
                f16358w = System.currentTimeMillis();
                Context context2 = this.f16362d;
                if (context2 == null || !C4552e.m19111b(context2)) {
                    return;
                }
                f16355t = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC4536b(this));
                ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC4537c(this));
                f16356u = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                if (f16355t == null || scheduledExecutorServiceNewSingleThreadScheduledExecutor == null) {
                    return;
                }
                scheduledExecutorServiceNewSingleThreadScheduledExecutor.schedule(new RunnableC4538d(), 5L, TimeUnit.SECONDS);
                boolean zM19000l = m19000l();
                this.f16366h = m18971a();
                if (zM19000l) {
                    this.f16365g = true;
                    this.f16373o = isEnableFullTrackRecord();
                    m18981c(this.f16362d);
                    f16355t.schedule(new RunnableC4542h(), f16354s * 5, TimeUnit.MILLISECONDS);
                    f16356u.submit(new RunnableC4539e());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean isAllPluginLoaded() {
        return this.f16360b.containsKey("getInstance") && this.f16360b.containsKey("securitybody") && this.f16360b.containsKey("middletier");
    }

    public boolean isEnableFullTrackRecord() {
        if (this.f16362d == null) {
            return false;
        }
        if (m19004n()) {
            return true;
        }
        return new File(this.f16362d.getDir("SGLib", 0), ".nt").exists();
    }

    public boolean isForeground() {
        return this.f16368j;
    }

    public void monitorEnd(String str) {
        if (str == null || !this.f16365g) {
            return;
        }
        addTrackInfo("j_" + str + "_e");
        Number number = this.f16359a.get(str);
        if (number != null && this.f16360b.get(str) == null) {
            this.f16360b.put(str, Long.valueOf(System.currentTimeMillis() - number.longValue()));
        }
    }

    public void monitorStart(String str) {
        monitorStartWithTimeout(str, f16354s);
    }

    public void monitorStartWithTimeout(String str, int i11) {
        if (str == null || !this.f16365g) {
            return;
        }
        addTrackInfo("j_" + str + "_s");
        if (this.f16359a.get(str) != null) {
            return;
        }
        this.f16359a.put(str, Long.valueOf(System.currentTimeMillis()));
        f16355t.schedule(new RunnableC4543i(str, 1, i11), i11, TimeUnit.MILLISECONDS);
    }

    public void setMainPluginVersion(String str) {
        this.f16364f = str;
    }

    public void setSGPluginManager(C4547d c4547d) {
        this.f16363e = c4547d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b7  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m18988f() throws java.io.IOException {
        /*
            r12 = this;
            java.lang.String r0 = "securityguard_orange_namespace"
            boolean r1 = r12.m19002m()
            java.lang.String r2 = "1"
            if (r1 == 0) goto Lc
            r1 = r2
            goto Le
        Lc:
            java.lang.String r1 = "0"
        Le:
            java.lang.String r3 = "com.alibaba.wireless.security.open.securityguardaccsadapter.OrangeListener"
            r4 = 0
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r5 = "getOrangeConfig"
            r6 = 3
            java.lang.Class[] r7 = new java.lang.Class[r6]     // Catch: java.lang.Throwable -> L4f
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            r9 = 0
            r7[r9] = r8     // Catch: java.lang.Throwable -> L4f
            r10 = 1
            r7[r10] = r8     // Catch: java.lang.Throwable -> L4f
            r11 = 2
            r7[r11] = r8     // Catch: java.lang.Throwable -> L4f
            java.lang.reflect.Method r5 = r3.getMethod(r5, r7)     // Catch: java.lang.Throwable -> L4f
            if (r5 == 0) goto L4d
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L4f
            r7[r9] = r0     // Catch: java.lang.Throwable -> L4f
            java.lang.String r8 = "128"
            r7[r10] = r8     // Catch: java.lang.Throwable -> L4f
            r7[r11] = r1     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r1 = r5.invoke(r3, r7)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L4f
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L50
            r6[r9] = r0     // Catch: java.lang.Throwable -> L50
            java.lang.String r0 = "129"
            r6[r10] = r0     // Catch: java.lang.Throwable -> L50
            r6[r11] = r2     // Catch: java.lang.Throwable -> L50
            java.lang.Object r0 = r5.invoke(r3, r6)     // Catch: java.lang.Throwable -> L50
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L50
        L4b:
            r4 = r1
            goto L52
        L4d:
            r0 = r4
            goto L52
        L4f:
            r1 = r4
        L50:
            r0 = r4
            goto L4b
        L52:
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> Lbc
            android.content.Context r3 = r12.f16362d     // Catch: java.lang.Exception -> Lbc
            java.io.File r3 = r12.m18975b(r3)     // Catch: java.lang.Exception -> Lbc
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lbc
            r5.<init>()     // Catch: java.lang.Exception -> Lbc
            java.lang.String r6 = ".pma_"
            r5.append(r6)     // Catch: java.lang.Exception -> Lbc
            java.lang.String r6 = r12.m18994i()     // Catch: java.lang.Exception -> Lbc
            r5.append(r6)     // Catch: java.lang.Exception -> Lbc
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> Lbc
            r1.<init>(r3, r5)     // Catch: java.lang.Exception -> Lbc
            boolean r3 = r1.exists()     // Catch: java.lang.Exception -> Lbc
            boolean r4 = r2.equals(r4)     // Catch: java.lang.Exception -> Lbc
            if (r4 == 0) goto L82
            if (r3 != 0) goto L87
            r1.createNewFile()     // Catch: java.lang.Exception -> Lbc
            goto L87
        L82:
            if (r3 == 0) goto L87
            r1.delete()     // Catch: java.lang.Exception -> Lbc
        L87:
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> Lbc
            android.content.Context r3 = r12.f16362d     // Catch: java.lang.Exception -> Lbc
            java.io.File r3 = r12.m18975b(r3)     // Catch: java.lang.Exception -> Lbc
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lbc
            r4.<init>()     // Catch: java.lang.Exception -> Lbc
            java.lang.String r5 = ".istbg_"
            r4.append(r5)     // Catch: java.lang.Exception -> Lbc
            java.lang.String r5 = r12.m18994i()     // Catch: java.lang.Exception -> Lbc
            r4.append(r5)     // Catch: java.lang.Exception -> Lbc
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Exception -> Lbc
            r1.<init>(r3, r4)     // Catch: java.lang.Exception -> Lbc
            boolean r3 = r1.exists()     // Catch: java.lang.Exception -> Lbc
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Exception -> Lbc
            if (r0 == 0) goto Lb7
            if (r3 != 0) goto Lbc
            r1.createNewFile()     // Catch: java.lang.Exception -> Lbc
            goto Lbc
        Lb7:
            if (r3 == 0) goto Lbc
            r1.delete()     // Catch: java.lang.Exception -> Lbc
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.SGApmMonitorManager.m18988f():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m18992h() throws IOException {
        Context context = this.f16362d;
        if (context == null) {
            return;
        }
        File file = new File(context.getDir("SGLib", 0), ".nt");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        try {
            SharedPreferences sharedPreferences = this.f16362d.getSharedPreferences("sgloadfailed", 0);
            if (sharedPreferences.getInt("times", 0) != 0) {
                sharedPreferences.edit().putInt("times", 0).commit();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: i */
    private String m18994i() {
        try {
            return this.f16362d.getPackageManager().getPackageInfo(this.f16362d.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: j */
    private String m18996j() {
        Context context = this.f16362d;
        try {
            String str = (String) UTDevice.class.getMethod("getUtdid", Context.class).invoke(null, context);
            if (str != null) {
                try {
                    if (!str.isEmpty() && !str.contains(WVUtils.URL_DATA_CHAR)) {
                        return str;
                    }
                } catch (Exception unused) {
                    return str;
                }
            }
            String str2 = (String) com.p118ta.utdid2.device.UTDevice.class.getMethod("getUtdid", Context.class).invoke(null, context);
            try {
                return str2.contains(WVUtils.URL_DATA_CHAR) ? "" : str2;
            } catch (Exception unused2) {
                return str2;
            }
        } catch (Exception unused3) {
            return "";
        }
    }

    /* renamed from: l */
    private boolean m19000l() {
        File fileM18975b = m18975b(this.f16362d);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(".pma_");
        sb2.append(m18994i());
        return new File(fileM18975b, sb2.toString()).exists();
    }

    /* renamed from: m */
    private boolean m19002m() {
        Context context = this.f16362d;
        if (context == null) {
            return false;
        }
        String packageName = context.getPackageName();
        return "com.taobao.taobao".equals(packageName) || "com.alibaba.wireless.securityguard".equals(packageName);
    }

    /* renamed from: n */
    private boolean m19004n() {
        try {
            if (m19002m() && m19006o()) {
                return m18994i().split("\\.").length == 4;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: o */
    private boolean m19006o() {
        File fileM18975b = m18975b(this.f16362d);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(".istbg_");
        sb2.append(m18994i());
        return new File(fileM18975b, sb2.toString()).exists();
    }

    /* renamed from: a */
    private String m18963a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.io.File m18975b(android.content.Context r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 != 0) goto L4
            return r0
        L4:
            android.content.pm.ApplicationInfo r1 = r7.getApplicationInfo()     // Catch: java.lang.Throwable -> L30
            java.lang.String r1 = r1.sourceDir     // Catch: java.lang.Throwable -> L30
            if (r1 == 0) goto L31
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L30
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L30
            boolean r1 = r2.exists()     // Catch: java.lang.Throwable -> L30
            if (r1 == 0) goto L31
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L30
            r1.<init>()     // Catch: java.lang.Throwable -> L30
            long r2 = r2.lastModified()     // Catch: java.lang.Throwable -> L30
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 / r4
            r1.append(r2)     // Catch: java.lang.Throwable -> L30
            java.lang.String r2 = ""
            r1.append(r2)     // Catch: java.lang.Throwable -> L30
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L30
            goto L32
        L30:
        L31:
            r1 = r0
        L32:
            if (r1 != 0) goto L35
            return r0
        L35:
            java.lang.String r2 = "SGLib"
            r3 = 0
            java.io.File r7 = r7.getDir(r2, r3)
            if (r7 != 0) goto L3f
            return r0
        L3f:
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "app_"
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r7, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.SGApmMonitorManager.m18975b(android.content.Context):java.io.File");
    }

    /* renamed from: c */
    private void m18981c(Context context) {
        (context instanceof Application ? (Application) context : (Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new C4535a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m18965a(String str, int i11) throws JSONException {
        String str2;
        String packageName = this.f16362d.getPackageName();
        try {
            str2 = this.f16362d.getPackageManager().getPackageInfo(packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException e11) {
            Log.e("SGApmMonitor", "", e11);
            str2 = "";
        }
        long jCurrentTimeMillis = this.f16369k;
        long jCurrentTimeMillis2 = this.f16371m;
        if (this.f16370l == 0) {
            this.f16370l = f16358w;
        }
        if (this.f16368j) {
            jCurrentTimeMillis += System.currentTimeMillis() - this.f16370l;
        } else if (this.f16372n > 0) {
            jCurrentTimeMillis2 += System.currentTimeMillis() - this.f16372n;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("utdid", m18996j());
            jSONObject.put("sysver", Build.VERSION.RELEASE);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put(com.taobao.accs.common.Constants.KEY_BRAND, Build.BRAND);
            jSONObject.put("reason", str);
            jSONObject.put("wsv", this.f16364f);
            jSONObject.put("wsd", m18997k());
            jSONObject.put(C16127aa.f47294g, this.f16368j);
            jSONObject.put("foregroundtime", jCurrentTimeMillis);
            jSONObject.put("backgroundtime", jCurrentTimeMillis2);
            jSONObject.put("fulltrack", this.f16373o);
            jSONObject.put("sample", this.f16366h);
            jSONObject.put("tryround", i11);
            jSONObject.put("initts", f16358w);
            jSONObject.put(IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP, System.currentTimeMillis());
            jSONObject.put(DictionaryKeys.V2_APPVER, str2);
            jSONObject.put("pkgname", packageName);
            jSONObject.put(IpcMessageConstants.EXTRA_PID, Process.myPid());
            jSONObject.put("process", m18963a(this.f16362d));
            jSONObject.put("tracklog", f16357v);
            jSONObject.put("costlog", m18966a(this.f16360b));
            jSONObject.put("nt", this.f16363e.getRouter().doCommand(11154, new Object[0]));
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    private JSONObject m18966a(ConcurrentHashMap<String, Number> concurrentHashMap) throws JSONException {
        try {
            ArrayList<String> arrayList = new ArrayList(concurrentHashMap.keySet());
            Collections.sort(arrayList);
            JSONObject jSONObject = new JSONObject();
            for (String str : arrayList) {
                jSONObject.put(str, concurrentHashMap.get(str));
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18969a(String str) throws Throwable {
        Context context;
        String str2;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        if (str == null || (context = this.f16362d) == null) {
            return;
        }
        String packageName = context.getPackageName();
        try {
            str2 = this.f16362d.getPackageManager().getPackageInfo(packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "";
        }
        BufferedReader bufferedReader = null;
        try {
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL("https://umdc.alibabachengdun.com/repTd.json?e=2040&pn=" + packageName + "&os=0&pv=" + str2 + "&pt=1").openConnection()));
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.setConnectTimeout(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL);
                    httpURLConnection.setReadTimeout(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "text/plain;charset=UTF-8");
                    httpURLConnection.setRequestProperty("Accept-Charset", Constants.ENCODING);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.connect();
                    outputStream = httpURLConnection.getOutputStream();
                    try {
                        try {
                            outputStream.write(str.getBytes());
                            outputStream.flush();
                            if (httpURLConnection.getResponseCode() != 200) {
                                try {
                                    outputStream.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                                httpURLConnection.disconnect();
                                return;
                            }
                            InputStream inputStream = httpURLConnection.getInputStream();
                            if (inputStream == null) {
                                try {
                                    outputStream.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                }
                                httpURLConnection.disconnect();
                                return;
                            }
                            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, Constants.ENCODING));
                            do {
                                try {
                                } catch (Exception e13) {
                                    e = e13;
                                    bufferedReader = bufferedReader2;
                                    e.printStackTrace();
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException e14) {
                                            e14.printStackTrace();
                                        }
                                    }
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (IOException e15) {
                                            e15.printStackTrace();
                                        }
                                    }
                                    if (httpURLConnection == null) {
                                        return;
                                    }
                                    httpURLConnection.disconnect();
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedReader = bufferedReader2;
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException e16) {
                                            e16.printStackTrace();
                                        }
                                    }
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (IOException e17) {
                                            e17.printStackTrace();
                                        }
                                    }
                                    if (httpURLConnection == null) {
                                        throw th;
                                    }
                                    httpURLConnection.disconnect();
                                    throw th;
                                }
                            } while (bufferedReader2.readLine() != null);
                            bufferedReader = bufferedReader2;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception e18) {
                        e = e18;
                    }
                } catch (Exception e19) {
                    e = e19;
                    outputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    outputStream = null;
                }
            } else {
                outputStream = null;
            }
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e21) {
                    e21.printStackTrace();
                }
            }
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException e22) {
                    e22.printStackTrace();
                }
            }
            if (httpURLConnection == null) {
                return;
            }
        } catch (Exception e23) {
            e = e23;
            outputStream = null;
            httpURLConnection = null;
        } catch (Throwable th5) {
            th = th5;
            outputStream = null;
            httpURLConnection = null;
        }
        httpURLConnection.disconnect();
    }

    /* renamed from: a */
    private void m18970a(String str, String str2) {
        try {
            if (TextUtils.equals(str2, "7L2OvtRdxzOJAe7ImU+4I2bAxvq1oDLyTCzRgSPGufNIb7ZY5FsHDFaEzD98Mn7K")) {
                boolean zDelete = new File(m18975b(this.f16362d), "init.config").delete();
                this.f16363e.m19074a(m18997k());
                f16356u.schedule(new RunnableC4540f(zDelete, str, str2), 5L, TimeUnit.SECONDS);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m18971a() throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r6.m19004n()
            r1 = 1
            if (r0 == 0) goto L8
            return r1
        L8:
            java.io.File r0 = new java.io.File
            android.content.Context r2 = r6.f16362d
            java.io.File r2 = r6.m18975b(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "."
            r3.append(r4)
            java.lang.String r4 = r6.m18994i()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0.<init>(r2, r3)
            boolean r2 = r0.exists()
            if (r2 == 0) goto L3d
            java.lang.String r0 = com.alibaba.wireless.security.framework.utils.C4548a.m19087a(r0)
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L3d
            if (r2 != 0) goto L3d
            double r2 = java.lang.Double.parseDouble(r0)     // Catch: java.lang.Exception -> L3d
            goto L42
        L3d:
            r2 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
        L42:
            java.util.Random r0 = new java.util.Random
            r0.<init>()
            double r4 = r0.nextDouble()
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 >= 0) goto L50
            goto L51
        L50:
            r1 = 0
        L51:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.SGApmMonitorManager.m18971a():boolean");
    }
}
