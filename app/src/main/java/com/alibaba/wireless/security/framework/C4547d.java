package com.alibaba.wireless.security.framework;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.framework.utils.C4548a;
import com.alibaba.wireless.security.framework.utils.C4549b;
import com.alibaba.wireless.security.framework.utils.C4552e;
import com.alibaba.wireless.security.framework.utils.FLOG;
import com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.initialize.C4556c;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import dalvik.system.DexClassLoader;
import dalvik.system.PathClassLoader;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.alibaba.wireless.security.framework.d */
/* loaded from: classes.dex */
public class C4547d implements ISGPluginManager {

    /* renamed from: u */
    private static Boolean f16413u = null;

    /* renamed from: v */
    private static Boolean f16414v = null;

    /* renamed from: w */
    private static String[] f16415w = {"armeabi", "armeabi-v7a", "x86", "arm64-v8a", "x86_64"};

    /* renamed from: x */
    private static String f16416x = null;

    /* renamed from: y */
    private static volatile boolean f16417y = true;

    /* renamed from: b */
    private List<Runnable> f16419b;

    /* renamed from: c */
    private Context f16420c;

    /* renamed from: a */
    private HandlerThread f16418a = null;

    /* renamed from: d */
    private final ConcurrentHashMap<String, C4546c> f16421d = new ConcurrentHashMap<>();

    /* renamed from: e */
    private final ConcurrentHashMap<Class, Object> f16422e = new ConcurrentHashMap<>();

    /* renamed from: f */
    private IRouterComponent f16423f = null;

    /* renamed from: g */
    C4549b f16424g = null;

    /* renamed from: h */
    private boolean f16425h = true;

    /* renamed from: i */
    private String f16426i = null;

    /* renamed from: j */
    private String f16427j = null;

    /* renamed from: k */
    private C4545b f16428k = null;

    /* renamed from: l */
    private boolean f16429l = false;

    /* renamed from: m */
    private boolean f16430m = false;

    /* renamed from: n */
    private boolean f16431n = false;

    /* renamed from: o */
    private boolean f16432o = false;

    /* renamed from: p */
    private boolean f16433p = false;

    /* renamed from: q */
    private boolean f16434q = false;

    /* renamed from: r */
    private File f16435r = null;

    /* renamed from: s */
    private File f16436s = null;

    /* renamed from: t */
    private File f16437t = null;

    /* renamed from: com.alibaba.wireless.security.framework.d$a */
    /* loaded from: classes4.dex */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f16438a;

        /* renamed from: b */
        final /* synthetic */ int f16439b;

        public a(String str, int i11) {
            this.f16438a = str;
            this.f16439b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4547d.this.m19033a(100048, SecExceptionCode.SEC_ERROR_INIT_DELAY_REPORT_ERROR, "Dynamic update rejected", "Arch=" + this.f16438a, "DeployVersion=" + this.f16439b, "", "");
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.d$b */
    /* loaded from: classes4.dex */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f16441a;

        /* renamed from: b */
        final /* synthetic */ File f16442b;

        /* renamed from: c */
        final /* synthetic */ File f16443c;

        public b(String str, File file, File file2) {
            this.f16441a = str;
            this.f16442b = file;
            this.f16443c = file2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4547d.this.m19033a(100179, 4, "updInfo=" + this.f16441a, this.f16442b.getAbsolutePath(), this.f16443c.getAbsolutePath(), "", "");
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.d$c */
    /* loaded from: classes4.dex */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ File f16445a;

        public c(File file) {
            this.f16445a = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4547d.this.m19033a(100179, 4, this.f16445a.getAbsolutePath(), "", "", "", "");
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.d$d */
    /* loaded from: classes4.dex */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ File f16447a;

        public d(File file) {
            this.f16447a = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4547d.this.m19033a(100179, 2, this.f16447a.getAbsolutePath(), "", "", "", "");
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.d$e */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ File f16449a;

        /* renamed from: b */
        final /* synthetic */ String f16450b;

        public e(File file, String str) {
            this.f16449a = file;
            this.f16450b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            File filesDir;
            File[] fileArrListFiles;
            File[] fileArrListFiles2;
            try {
                File file = this.f16449a;
                if (file != null && file.isDirectory() && (fileArrListFiles2 = this.f16449a.listFiles()) != null && fileArrListFiles2.length > 0) {
                    for (File file2 : fileArrListFiles2) {
                        if (file2.isDirectory() && file2.getName().startsWith("app_") && !file2.getName().equals(this.f16450b)) {
                            C4547d.this.m19037a(file2);
                        } else if (file2.getName().startsWith("libsg")) {
                            file2.delete();
                        }
                    }
                }
                if (C4547d.this.f16420c == null || (filesDir = C4547d.this.f16420c.getFilesDir()) == null || !filesDir.isDirectory() || (fileArrListFiles = filesDir.listFiles()) == null || fileArrListFiles.length <= 0) {
                    return;
                }
                for (File file3 : fileArrListFiles) {
                    if (file3.getName().startsWith("libsecuritysdk")) {
                        file3.delete();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.d$f */
    /* loaded from: classes4.dex */
    public class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f16452a;

        /* renamed from: b */
        final /* synthetic */ String f16453b;

        public f(String str, String str2) {
            this.f16452a = str;
            this.f16453b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C4547d.this.m19065e(this.f16452a, this.f16453b, true);
            } catch (SecException e11) {
                FLOG.m19082w("load weak dependency notDelay", e11);
            }
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.d$g */
    public class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f16455a;

        /* renamed from: b */
        final /* synthetic */ String f16456b;

        public g(String str, String str2) {
            this.f16455a = str;
            this.f16456b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C4547d.this.m19065e(this.f16455a, this.f16456b, true);
            } catch (SecException e11) {
                FLOG.m19082w("load weak dependency", e11);
            }
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.d$h */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4547d.this.m19069i();
            C4547d.this.m19054c();
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.d$i */
    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C4547d.this.f16418a != null) {
                C4547d.this.f16418a.quitSafely();
            }
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.d$j */
    /* loaded from: classes4.dex */
    public class j implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f16460a;

        /* renamed from: b */
        final /* synthetic */ String f16461b;

        public j(String str, String str2) {
            this.f16460a = str;
            this.f16461b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C4547d.this.m19065e(this.f16460a, this.f16461b, true);
            } catch (SecException e11) {
                FLOG.m19082w("load weak dependency notDelay", e11);
            }
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.d$k */
    /* loaded from: classes4.dex */
    public class k implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f16463a;

        /* renamed from: b */
        final /* synthetic */ String f16464b;

        public k(String str, String str2) {
            this.f16463a = str;
            this.f16464b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C4547d.this.m19065e(this.f16463a, this.f16464b, true);
            } catch (SecException e11) {
                FLOG.m19082w("load weak dependency", e11);
            }
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.d$l */
    /* loaded from: classes4.dex */
    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4547d.this.m19069i();
            C4547d.this.m19054c();
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.d$m */
    /* loaded from: classes4.dex */
    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C4547d.this.f16418a != null) {
                FLOG.m19081w("quitSafely");
                C4547d.this.f16418a.quitSafely();
            }
        }
    }

    /* renamed from: com.alibaba.wireless.security.framework.d$n */
    public static class n {

        /* renamed from: a */
        File f16468a;

        /* renamed from: b */
        File f16469b;

        /* renamed from: c */
        File f16470c;

        /* renamed from: d */
        boolean f16471d;

        public n(File file, File file2, File file3, boolean z11) {
            this.f16468a = file;
            this.f16469b = file2;
            this.f16470c = file3;
            this.f16471d = z11;
        }
    }

    /* renamed from: b */
    private int m19044b(String str, String str2) throws NumberFormatException {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int length = strArrSplit.length < strArrSplit2.length ? strArrSplit.length : strArrSplit2.length;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = Integer.parseInt(strArrSplit[i11]);
            int i13 = Integer.parseInt(strArrSplit2[i11]);
            if (i12 > i13) {
                return 1;
            }
            if (i12 < i13) {
                return -1;
            }
        }
        return 0;
    }

    /* renamed from: c */
    private synchronized ISGPluginInfo m19051c(String str, String str2, boolean z11) throws SecException {
        File file;
        StringBuilder sb2;
        try {
            if (SecurityGuardManager.getSilentMode()) {
                m19075a(true);
            }
            if (this.f16432o && this.f16430m && this.f16421d.get(getMainPluginName()) != null) {
                return this.f16421d.get(str);
            }
            String str3 = FLOG.get_currentFuncName();
            long j11 = FLOG.get_currentTime();
            C4546c c4546c = this.f16421d.get(str);
            if (c4546c != null) {
                return c4546c;
            }
            SGApmMonitorManager.getInstance().monitorStart(str);
            ApmMonitorAdapter.jstageStart(str, "2");
            File file2 = this.f16435r;
            if (file2 == null || !file2.exists()) {
                m19067g();
            }
            ApmMonitorAdapter.jstageEnd(str, "2");
            ApmMonitorAdapter.jstageStart(str, "0");
            n nVarM19045b = m19045b(str, str2, z11);
            ApmMonitorAdapter.jstageEnd(str, "0");
            if (nVarM19045b != null && (file = nVarM19045b.f16468a) != null && file.exists()) {
                FLOG.printTimeCost(str, str3, "getPluginFile", j11);
                long j12 = FLOG.get_currentTime();
                ApmMonitorAdapter.jstageStart(str, "1");
                C4546c c4546cM19025a = m19025a(str, nVarM19045b, this.f16420c, str2);
                ApmMonitorAdapter.jstageEnd(str, "1");
                if (this.f16432o && this.f16430m && !getMainPluginName().equals(str)) {
                    return this.f16421d.get(str);
                }
                if (c4546cM19025a == null) {
                    if (nVarM19045b.f16470c != null) {
                        sb2 = new StringBuilder();
                        sb2.append("src:");
                        sb2.append(m19060d(nVarM19045b.f16470c.getAbsolutePath()));
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append("zipfile:");
                        sb2.append(m19060d(nVarM19045b.f16468a.getAbsolutePath()));
                    }
                    m19033a(100044, 110, "", str, str2, sb2.toString(), "");
                    throw new SecException(str, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_LOAD_FAILED);
                }
                FLOG.printTimeCost(str, str3, "loadApk", j12);
                this.f16421d.put(str, c4546cM19025a);
                String str4 = str + "(" + c4546cM19025a.getVersion() + ")";
                String strM19022a = c4546cM19025a.m19022a("weakdependencies");
                String strM19022a2 = c4546cM19025a.m19022a("weakdependenciesNotDelay");
                if (str2.length() != 0) {
                    str4 = str2 + "->" + str4;
                }
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null || looperMyLooper == Looper.getMainLooper()) {
                    FLOG.m19081w("looper of current thread is null, try to create a new thread with a looper");
                    if (this.f16418a == null) {
                        HandlerThread handlerThread = new HandlerThread("SGBackgroud");
                        this.f16418a = handlerThread;
                        handlerThread.start();
                    }
                    looperMyLooper = this.f16418a.getLooper();
                }
                if (looperMyLooper == null) {
                    FLOG.m19081w("looper is still null");
                    return c4546cM19025a;
                }
                Handler handler = new Handler(looperMyLooper);
                if (strM19022a2 != null && strM19022a2.trim().length() != 0) {
                    handler.post(new f(strM19022a2, str4));
                }
                if (strM19022a != null && strM19022a.trim().length() != 0) {
                    handler.postDelayed(new g(strM19022a, str4), 60000L);
                }
                handler.postDelayed(new h(), 10000L);
                handler.postDelayed(new i(), 60000L);
                SGApmMonitorManager.getInstance().monitorEnd(str);
                if (SGApmMonitorManager.getInstance().isAllPluginLoaded()) {
                    SGApmMonitorManager.getInstance().monitorEnd("plugin");
                }
                return c4546cM19025a;
            }
            if (!z11) {
                return null;
            }
            String str5 = "plugin " + str + " not existed";
            if (str2.length() != 0) {
                str5 = str5 + ", depended by " + str2;
            }
            m19033a(100044, 110, "", str, str2, "", "");
            throw new SecException(str5, 110);
        } finally {
        }
    }

    /* renamed from: e */
    private C4545b m19063e() throws Throwable {
        C4545b c4545bM19015a;
        C4545b c4545bM19015a2;
        String strM19087a;
        File file = new File(this.f16435r, "update.config");
        File file2 = new File(this.f16435r, "init.config");
        if (this.f16429l) {
            if (!file2.isFile() && m19068h()) {
                m19061d();
            }
            c4545bM19015a = C4545b.m19015a(file);
            if (c4545bM19015a == null) {
                c4545bM19015a2 = C4545b.m19015a(file2);
                if (c4545bM19015a2 != null || (strM19087a = C4548a.m19087a(new File(this.f16435r, "dyInit.config"))) == null || !strM19087a.equals(Integer.toString(c4545bM19015a2.m19018b()))) {
                    return c4545bM19015a2;
                }
                this.f16419b.add(new a(c4545bM19015a2.m19019c(), c4545bM19015a2.m19018b()));
                return null;
            }
            try {
                this.f16424g.m19091a();
                file2.delete();
                file.renameTo(file2);
            } finally {
            }
        } else {
            try {
                this.f16424g.m19091a();
                c4545bM19015a = C4545b.m19015a(file2);
            } finally {
            }
        }
        this.f16424g.m19092b();
        c4545bM19015a2 = c4545bM19015a;
        return c4545bM19015a2 != null ? c4545bM19015a2 : c4545bM19015a2;
    }

    /* renamed from: f */
    private HashMap<String, String> m19066f() {
        String str;
        if (this.f16420c.getApplicationInfo() == null || (str = this.f16420c.getApplicationInfo().nativeLibraryDir) == null) {
            return null;
        }
        String[] strArr = {"libsgmain", "libsgsecuritybody", "libsgmiddletier"};
        HashMap<String, String> map = new HashMap<>();
        for (int i11 = 0; i11 < 3; i11++) {
            String str2 = strArr[i11];
            File file = new File(str, str2 + "so.version.so");
            if (file.isFile()) {
                map.put(str2, C4548a.m19087a(file));
            }
        }
        return map;
    }

    /* renamed from: g */
    private void m19067g() throws Throwable {
        File fileM19026a = m19026a(this.f16420c);
        this.f16435r = fileM19026a;
        if (fileM19026a != null) {
            this.f16424g = new C4549b(this.f16420c, this.f16435r + File.separator + "lock.lock");
            C4545b c4545bM19063e = m19063e();
            this.f16428k = c4545bM19063e;
            this.f16437t = m19027a(this.f16420c, c4545bM19063e);
        }
    }

    /* renamed from: h */
    private boolean m19068h() {
        if (f16413u == null) {
            f16413u = Boolean.valueOf(new File(m19076b(), ".sgdynkp").isFile());
            f16414v = Boolean.valueOf(new File(m19076b(), ".sgcpuv").isFile());
        }
        return f16413u.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m19069i() {
        List<Runnable> list = this.f16419b;
        if (list != null) {
            try {
                Iterator<Runnable> it = list.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
            } catch (Exception unused) {
            }
            this.f16419b.clear();
        }
    }

    /* renamed from: j */
    private String m19070j() {
        StringBuilder sb2 = new StringBuilder();
        File file = this.f16435r;
        if (file != null && file.exists() && file.isDirectory()) {
            try {
                sb2.append("[");
                File[] fileArrListFiles = file.listFiles();
                for (int i11 = 0; fileArrListFiles != null && i11 < fileArrListFiles.length; i11++) {
                    File file2 = fileArrListFiles[i11];
                    if (file2.getName().startsWith("libsg") && (file2.getName().endsWith(AddressConverterKt.EXTRA_ZIP_CODE) || file2.getName().endsWith(".so"))) {
                        sb2.append(file2.getName());
                        sb2.append("(");
                        sb2.append(m19064e(file2) + " , ");
                        sb2.append(file2.length());
                        sb2.append(") , ");
                    }
                }
                sb2.append("]");
            } catch (Throwable unused) {
            }
        } else {
            sb2.append("not exists!");
        }
        return sb2.toString();
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginManager
    public <T> T getInterface(Class<T> cls) throws SecException {
        return this.f16434q ? (T) m19072a(cls) : (T) m19077b(cls);
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginManager
    public String getMainPluginName() {
        return "main";
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginManager
    public ISGPluginInfo getPluginInfo(String str) throws SecException {
        FLOG.m19080i("MockTaobaoChannel - getPluginInfo: " + str);
        return this.f16434q ? m19059d(str, "", true) : m19051c(str, "", true);
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginManager
    public IRouterComponent getRouter() {
        return this.f16423f;
    }

    /* renamed from: a */
    private PackageInfo m19024a(String str, n nVar, String str2) throws SecException {
        PackageInfo packageArchiveInfo;
        try {
            packageArchiveInfo = this.f16420c.getPackageManager().getPackageArchiveInfo(nVar.f16468a.getAbsolutePath(), SecExceptionCode.SEC_ERROR_INIT_PACKAGE_EXCEPTION_ERROR);
        } catch (Throwable th2) {
            String str3 = "" + th2;
            String strM19060d = m19060d(nVar.f16468a.getAbsolutePath() + "");
            File file = nVar.f16470c;
            m19033a(100043, SecExceptionCode.SEC_ERROR_INIT_PACKAGE_EXCEPTION_ERROR, "getPackageArchiveInfo failed", str3, strM19060d, file != null ? m19060d(file.getAbsolutePath()) : "", str2);
            if (nVar.f16468a.exists() && !m19064e(nVar.f16468a)) {
                nVar.f16468a.delete();
            }
            packageArchiveInfo = null;
        }
        if (packageArchiveInfo != null) {
            return packageArchiveInfo;
        }
        String str4 = str + "[" + str2 + "]";
        String strM19060d2 = m19060d(nVar.f16468a.getAbsolutePath());
        File file2 = nVar.f16470c;
        m19033a(100043, SecExceptionCode.SEC_ERROR_INIT_PACKAGE_NULL_ERROR, "packageInfo == null", str4, strM19060d2, file2 != null ? m19060d(file2.getAbsolutePath()) : "", m19070j());
        throw new SecException(SecExceptionCode.SEC_ERROR_INIT_PACKAGE_NULL_ERROR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.File] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.alibaba.wireless.security.framework.C4547d.n m19045b(java.lang.String r17, java.lang.String r18, boolean r19) throws java.io.IOException, com.alibaba.wireless.security.open.SecException {
        /*
            Method dump skipped, instructions count: 417
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.C4547d.m19045b(java.lang.String, java.lang.String, boolean):com.alibaba.wireless.security.framework.d$n");
    }

    /* renamed from: c */
    private File m19052c(String str) {
        String str2 = this.f16426i;
        if (str2 == null) {
            try {
                str2 = this.f16420c.getApplicationInfo().nativeLibraryDir;
            } catch (Throwable unused) {
            }
        }
        if (str2 != null && str2.length() > 0) {
            File file = new File(str2 + File.separator + "libsg" + str + ".so");
            if (file.exists()) {
                return file;
            }
        }
        return null;
    }

    /* renamed from: d */
    private ISGPluginInfo m19059d(String str, String str2, boolean z11) throws SecException {
        File file;
        StringBuilder sb2;
        String absolutePath;
        if (this.f16432o && this.f16430m && this.f16421d.get(getMainPluginName()) != null) {
            return this.f16421d.get(str);
        }
        String str3 = FLOG.get_currentFuncName();
        long j11 = FLOG.get_currentTime();
        C4546c c4546c = this.f16421d.get(str);
        if (c4546c != null) {
            return c4546c;
        }
        SGApmMonitorManager.getInstance().monitorStart(str);
        ApmMonitorAdapter.jstageStart(str, "2");
        synchronized (C4547d.class) {
            try {
                C4546c c4546c2 = this.f16421d.get(str);
                if (c4546c2 != null) {
                    return c4546c2;
                }
                File file2 = this.f16435r;
                if (file2 == null || !file2.exists()) {
                    m19067g();
                }
                ApmMonitorAdapter.jstageEnd(str, "2");
                ApmMonitorAdapter.jstageStart(str, "0");
                n nVarM19045b = m19045b(str, str2, z11);
                ApmMonitorAdapter.jstageEnd(str, "0");
                if (nVarM19045b != null && (file = nVarM19045b.f16468a) != null && file.exists()) {
                    FLOG.printTimeCost(str, str3, "getPluginFile", j11);
                    long j12 = FLOG.get_currentTime();
                    ApmMonitorAdapter.jstageStart(str, "1");
                    C4546c c4546cM19025a = m19025a(str, nVarM19045b, this.f16420c, str2);
                    ApmMonitorAdapter.jstageEnd(str, "1");
                    if (this.f16432o && this.f16430m && !getMainPluginName().equals(str)) {
                        return this.f16421d.get(str);
                    }
                    if (c4546cM19025a == null) {
                        if (nVarM19045b.f16470c != null) {
                            sb2 = new StringBuilder();
                            sb2.append("src:");
                            absolutePath = nVarM19045b.f16470c.getAbsolutePath();
                        } else {
                            sb2 = new StringBuilder();
                            sb2.append("zipfile:");
                            absolutePath = nVarM19045b.f16468a.getAbsolutePath();
                        }
                        sb2.append(m19060d(absolutePath));
                        m19033a(100044, 110, "", str, str2, sb2.toString(), "");
                        throw new SecException(str, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_LOAD_FAILED);
                    }
                    FLOG.printTimeCost(str, str3, "loadApk", j12);
                    this.f16421d.put(str, c4546cM19025a);
                    String str4 = str + "(" + c4546cM19025a.getVersion() + ")";
                    String strM19022a = c4546cM19025a.m19022a("weakdependencies");
                    String strM19022a2 = c4546cM19025a.m19022a("weakdependenciesNotDelay");
                    if (str2.length() != 0) {
                        str4 = str2 + "->" + str4;
                    }
                    Looper looperMyLooper = Looper.myLooper();
                    if (looperMyLooper == null || looperMyLooper == Looper.getMainLooper()) {
                        FLOG.m19081w("looper of current thread is null, try to create a new thread with a looper");
                        if (this.f16418a == null) {
                            HandlerThread handlerThread = new HandlerThread("SGBackgroud");
                            this.f16418a = handlerThread;
                            handlerThread.start();
                        }
                        looperMyLooper = this.f16418a.getLooper();
                    }
                    if (looperMyLooper == null) {
                        FLOG.m19081w("looper is still null");
                        return c4546cM19025a;
                    }
                    Handler handler = new Handler(looperMyLooper);
                    if (strM19022a2 != null && strM19022a2.trim().length() != 0) {
                        handler.post(new j(strM19022a2, str4));
                    }
                    if (strM19022a != null && strM19022a.trim().length() != 0) {
                        handler.postDelayed(new k(strM19022a, str4), 60000L);
                    }
                    handler.postDelayed(new l(), 10000L);
                    handler.postDelayed(new m(), 60000L);
                    SGApmMonitorManager.getInstance().monitorEnd(str);
                    if (SGApmMonitorManager.getInstance().isAllPluginLoaded()) {
                        SGApmMonitorManager.getInstance().monitorEnd("plugin");
                    }
                    return c4546cM19025a;
                }
                if (!z11) {
                    return null;
                }
                String str5 = "plugin " + str + " not existed";
                if (str2.length() != 0) {
                    str5 = str5 + ", depended by " + str2;
                }
                m19033a(100044, 110, "", str, str2, "", "");
                throw new SecException(str5, 110);
            } finally {
            }
        }
    }

    /* renamed from: e */
    private boolean m19064e(File file) {
        try {
            File canonicalFile = file.getCanonicalFile();
            if (canonicalFile == null) {
                return false;
            }
            File parentFile = file.getParentFile();
            File parentFile2 = canonicalFile.getParentFile();
            if (parentFile == null || parentFile2 == null || parentFile.getCanonicalPath().equals(parentFile2.getCanonicalPath())) {
                return !file.getName().equals(canonicalFile.getName());
            }
            return true;
        } catch (Throwable th2) {
            FLOG.m19082w("", th2);
            m19033a(100047, 0, th2.toString(), file.getAbsolutePath(), "", "", "");
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x012f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0188 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ae A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0259 A[Catch: all -> 0x0721, TRY_ENTER, TryCatch #2 {all -> 0x0721, blocks: (B:61:0x0183, B:69:0x019c, B:90:0x01f0, B:94:0x0217, B:100:0x026c, B:116:0x02d6, B:118:0x02db, B:99:0x0259), top: B:310:0x0183 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.alibaba.wireless.security.framework.C4546c m19025a(java.lang.String r43, com.alibaba.wireless.security.framework.C4547d.n r44, android.content.Context r45, java.lang.String r46) throws com.alibaba.wireless.security.open.SecException {
        /*
            Method dump skipped, instructions count: 1941
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.C4547d.m19025a(java.lang.String, com.alibaba.wireless.security.framework.d$n, android.content.Context, java.lang.String):com.alibaba.wireless.security.framework.c");
    }

    /* renamed from: c */
    private String m19053c(Class<?> cls) {
        InterfacePluginInfo interfacePluginInfo = (InterfacePluginInfo) cls.getAnnotation(InterfacePluginInfo.class);
        if (interfacePluginInfo == null) {
            return null;
        }
        return interfacePluginInfo.pluginName();
    }

    /* renamed from: d */
    private String m19060d(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        File file = new File(str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        if (m19064e(file)) {
            sb2.append("->");
            try {
                sb2.append(file.getCanonicalPath());
            } catch (Throwable unused) {
            }
        }
        sb2.append('[');
        sb2.append("exists:" + file.exists() + ",");
        sb2.append("size:" + file.length() + ",");
        sb2.append("canRead:" + file.canRead() + ",");
        sb2.append("canWrite:" + file.canWrite() + ",");
        sb2.append("totalSpace:" + file.getTotalSpace() + ",");
        sb2.append("freeSpace:" + file.getFreeSpace() + ",");
        sb2.append(']');
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:52:0x017c A[PHI: r3
  0x017c: PHI (r3v7 com.alibaba.wireless.security.framework.ISGPluginInfo) = (r3v3 com.alibaba.wireless.security.framework.c), (r3v4 com.alibaba.wireless.security.framework.ISGPluginInfo) binds: [B:33:0x0123, B:43:0x013f] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m19065e(java.lang.String r19, java.lang.String r20, boolean r21) throws com.alibaba.wireless.security.open.SecException {
        /*
            Method dump skipped, instructions count: 557
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.C4547d.m19065e(java.lang.String, java.lang.String, boolean):boolean");
    }

    /* renamed from: b */
    public File m19076b() {
        return this.f16436s;
    }

    /* renamed from: b */
    private File m19046b(File file) {
        if (file.exists() && file.isDirectory() && this.f16429l) {
            File file2 = new File(file, "main");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (file2.exists()) {
                return file2;
            }
        }
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m19054c() {
        try {
            Class<?> cls = Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.OrangeListener");
            Method method = cls.getMethod("getOrangeConfig", String.class, String.class, String.class);
            if (method != null) {
                String str = (String) method.invoke(cls, "securityguard_orange_namespace", "130", "0");
                try {
                    File file = new File(m19026a(this.f16420c), ".giw");
                    boolean zExists = file.exists();
                    if (str == null) {
                        if (zExists) {
                            file.delete();
                        }
                    } else {
                        if (TextUtils.equals(C4548a.m19087a(file), str)) {
                            return;
                        }
                        C4548a.m19088a(file, str);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            FLOG.m19079e("checkGetInterfaceLockSwitch : " + th2.getMessage());
        }
    }

    /* renamed from: d */
    private boolean m19061d() throws JSONException, IOException {
        C4545b c4545bM19015a;
        File file = new File(m19076b(), "upds");
        File file2 = new File(file, "update.config");
        File file3 = new File(m19071a(), "update.config");
        if (!file2.isFile() || (c4545bM19015a = C4545b.m19015a(file2)) == null) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(file);
        String str = File.separator;
        sb2.append(str);
        sb2.append("libs");
        sb2.append(str);
        sb2.append(c4545bM19015a.m19018b());
        File file4 = new File(sb2.toString(), "FBD");
        HashMap<String, String> mapM19020d = c4545bM19015a.m19020d();
        HashMap<String, String> mapM19066f = m19066f();
        if (!file4.exists() && mapM19020d != null && mapM19020d.equals(mapM19066f)) {
            try {
                this.f16424g.m19091a();
                file3.delete();
                String strM19087a = C4548a.m19087a(file2);
                if (strM19087a != null && C4548a.m19088a(file3, strM19087a)) {
                    this.f16424g.m19092b();
                    return true;
                }
                this.f16419b.add(new b(strM19087a, file3, file2));
            } finally {
                this.f16424g.m19092b();
            }
        }
        return false;
    }

    /* renamed from: a */
    public File m19071a() {
        return this.f16435r;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.io.File m19026a(android.content.Context r11) throws com.alibaba.wireless.security.open.SecException {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.C4547d.m19026a(android.content.Context):java.io.File");
    }

    /* renamed from: b */
    private File m19047b(String str) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.f16426i != null) {
            return null;
        }
        String strM19106a = C4552e.m19106a(C4547d.class.getClassLoader(), "sg" + str);
        if (strM19106a == null || strM19106a.length() <= 0) {
            return null;
        }
        return new File(strM19106a);
    }

    /* renamed from: d */
    private boolean m19062d(File file) {
        if (file == null) {
            return false;
        }
        try {
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null && absolutePath.length() > 0) {
                if (C4552e.m19112c(this.f16420c)) {
                    return true;
                }
                return !absolutePath.startsWith("/system/");
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.io.File m19027a(android.content.Context r6, com.alibaba.wireless.security.framework.C4545b r7) {
        /*
            r5 = this;
            boolean r6 = com.alibaba.wireless.security.framework.utils.C4552e.m19112c(r6)
            r0 = 0
            if (r6 != 0) goto Lbd
            if (r7 == 0) goto Lbd
            int r6 = r7.m19018b()
            if (r6 == 0) goto Lbd
            java.lang.String r6 = r7.m19019c()
            if (r6 == 0) goto Lbd
            java.lang.String r6 = r7.m19019c()
            int r6 = r6.length()
            if (r6 <= 0) goto Lbd
            boolean r6 = r5.m19068h()
            java.lang.String r1 = "libs"
            if (r6 == 0) goto L6c
            java.io.File r6 = new java.io.File
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.io.File r3 = r5.f16436s
            java.lang.String r3 = r3.getAbsolutePath()
            r2.append(r3)
            java.lang.String r3 = java.io.File.separator
            r2.append(r3)
            java.lang.String r4 = "upds"
            r2.append(r4)
            r2.append(r3)
            r2.append(r1)
            r2.append(r3)
            int r4 = r7.m19018b()
            r2.append(r4)
            r2.append(r3)
            java.lang.String r3 = r7.m19019c()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r6.<init>(r2)
            int r2 = r7.m19018b()
            boolean r2 = r5.m19040a(r6, r2)
            if (r2 != 0) goto L6d
        L6c:
            r6 = r0
        L6d:
            if (r6 == 0) goto L75
            boolean r2 = r6.isDirectory()
            if (r2 != 0) goto Lb3
        L75:
            java.io.File r6 = new java.io.File
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.io.File r3 = r5.f16435r
            java.lang.String r3 = r3.getAbsolutePath()
            r2.append(r3)
            java.lang.String r3 = java.io.File.separator
            r2.append(r3)
            r2.append(r1)
            r2.append(r3)
            int r1 = r7.m19018b()
            r2.append(r1)
            r2.append(r3)
            java.lang.String r1 = r7.m19019c()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r6.<init>(r1)
            int r7 = r7.m19018b()
            boolean r7 = r5.m19040a(r6, r7)
            if (r7 != 0) goto Lb3
            r6 = r0
        Lb3:
            if (r6 == 0) goto Lbc
            boolean r7 = r6.exists()
            if (r7 != 0) goto Lbc
            return r0
        Lbc:
            return r6
        Lbd:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.C4547d.m19027a(android.content.Context, com.alibaba.wireless.security.framework.b):java.io.File");
    }

    /* renamed from: c */
    private boolean m19056c(File file) throws IOException {
        String canonicalPath;
        if (file == null || file.getParentFile() == null || this.f16437t == null) {
            return false;
        }
        String canonicalPath2 = null;
        try {
            canonicalPath = file.getParentFile().getCanonicalPath();
            try {
                canonicalPath2 = this.f16437t.getCanonicalPath();
            } catch (IOException e11) {
                e = e11;
                FLOG.m19082w("", e);
                return canonicalPath == null ? false : false;
            }
        } catch (IOException e12) {
            e = e12;
            canonicalPath = null;
        }
        if (canonicalPath == null && TextUtils.equals(canonicalPath, canonicalPath2)) {
            return true;
        }
    }

    /* renamed from: b */
    public synchronized <T> T m19077b(Class<T> cls) throws SecException {
        return (T) m19072a(cls);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
    
        com.alibaba.wireless.security.framework.C4547d.f16416x = r7;
        r1 = m19030a(r13, r14, r3, r8);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.io.File m19028a(java.lang.String r13, java.io.File r14) throws java.lang.Throwable {
        /*
            r12 = this;
            r1 = 0
            android.content.Context r0 = r12.f16420c     // Catch: java.lang.Throwable -> Lb
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo()     // Catch: java.lang.Throwable -> Lb
            java.lang.String r0 = r0.sourceDir     // Catch: java.lang.Throwable -> Lb
            r2 = r0
            goto Ld
        Lb:
            r2 = r1
        Ld:
            if (r2 != 0) goto L10
            return r1
        L10:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "libsg"
            r0.append(r3)
            r0.append(r13)
            java.lang.String r3 = ".so"
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "Plugin not existed in the application library path, maybe installed in x86 phone, or the armeabi-v7a existed"
            com.alibaba.wireless.security.framework.utils.FLOG.m19080i(r3)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L72
            java.util.zip.ZipFile r3 = new java.util.zip.ZipFile     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L72
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L72
            java.lang.String[] r4 = com.alibaba.wireless.security.framework.C4547d.f16415w     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L65
            int r5 = r4.length     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L65
            r6 = 0
        L34:
            if (r6 >= r5) goto L6b
            r7 = r4[r6]     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L65
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L65
            r8.<init>()     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L65
            java.lang.String r9 = "lib"
            r8.append(r9)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L65
            java.lang.String r9 = java.io.File.separator     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L65
            r8.append(r9)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L65
            r8.append(r7)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L65
            r8.append(r9)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L65
            r8.append(r0)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L65
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L65
            java.util.zip.ZipEntry r9 = r3.getEntry(r8)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L65
            if (r9 == 0) goto L68
            com.alibaba.wireless.security.framework.C4547d.f16416x = r7     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L65
            java.io.File r1 = r12.m19030a(r13, r14, r3, r8)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L65
            goto L6b
        L61:
            r0 = move-exception
            r13 = r0
            r1 = r3
            goto L95
        L65:
            r0 = move-exception
            r14 = r0
            goto L75
        L68:
            int r6 = r6 + 1
            goto L34
        L6b:
            r3.close()     // Catch: java.lang.Throwable -> L6e
        L6e:
            return r1
        L6f:
            r0 = move-exception
            r13 = r0
            goto L95
        L72:
            r0 = move-exception
            r14 = r0
            r3 = r1
        L75:
            java.lang.String r0 = "getPluginFile throws exception"
            com.alibaba.wireless.security.framework.utils.FLOG.m19082w(r0, r14)     // Catch: java.lang.Throwable -> L61
            java.lang.String r7 = r14.toString()     // Catch: java.lang.Throwable -> L61
            java.lang.String r9 = r12.m19060d(r2)     // Catch: java.lang.Throwable -> L61
            java.lang.String r10 = ""
            java.lang.String r11 = ""
            r5 = 100047(0x186cf, float:1.40196E-40)
            r6 = 3
            r4 = r12
            r8 = r13
            r4.m19033a(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L61
            if (r3 == 0) goto L94
            r3.close()     // Catch: java.lang.Throwable -> L94
        L94:
            return r1
        L95:
            if (r1 == 0) goto L9a
            r1.close()     // Catch: java.lang.Throwable -> L9a
        L9a:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.C4547d.m19028a(java.lang.String, java.io.File):java.io.File");
    }

    /* renamed from: c */
    private boolean m19057c(File file, File file2) {
        try {
            return file.getCanonicalPath().equals(file2.getCanonicalPath());
        } catch (Throwable th2) {
            FLOG.m19082w("", th2);
            m19033a(100046, 0, th2.toString(), file.getAbsolutePath(), file2.getAbsolutePath(), "", "");
            return false;
        }
    }

    /* renamed from: a */
    private File m19029a(String str, File file, String str2, String str3) throws Throwable {
        Throwable th2;
        IOException iOException;
        ZipFile zipFile;
        ZipFile zipFile2 = null;
        if (str2 != null) {
            try {
                try {
                    if (str3 != null) {
                        try {
                            FLOG.m19080i("Plugin not existed in the application library path, maybe installed in x86 phone, or the armeabi-v7a existed");
                            zipFile = new ZipFile(str2);
                        } catch (IOException e11) {
                            iOException = e11;
                            zipFile = null;
                        } catch (Throwable th3) {
                            th2 = th3;
                            if (zipFile2 == null) {
                                throw th2;
                            }
                            try {
                                zipFile2.close();
                                throw th2;
                            } catch (Throwable unused) {
                                throw th2;
                            }
                        }
                        try {
                            File fileM19030a = m19030a(str, file, zipFile, str3);
                            zipFile.close();
                            return fileM19030a;
                        } catch (IOException e12) {
                            iOException = e12;
                            FLOG.m19082w("getPluginFile throws exception", iOException);
                            m19033a(100047, 3, iOException.toString(), str, m19060d(str2), "", "");
                            if (zipFile != null) {
                                zipFile.close();
                            }
                            return null;
                        }
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    zipFile2 = zipFile;
                }
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    /* renamed from: b */
    private boolean m19049b(File file, File file2) {
        try {
            Class.forName("android.system.Os").getDeclaredMethod("symlink", String.class, String.class).invoke(null, file.getAbsolutePath(), file2.getAbsolutePath());
            return true;
        } catch (Throwable th2) {
            FLOG.m19082w("create symbolic link( " + file2.getAbsolutePath() + " -> " + file.getAbsolutePath() + " ) failed", th2);
            m19033a(100047, 1, th2.toString(), file.getAbsolutePath(), file2.getAbsolutePath(), "" + Build.VERSION.SDK_INT, "");
            return false;
        }
    }

    /* renamed from: a */
    private File m19030a(String str, File file, ZipFile zipFile, String str2) throws IOException {
        ZipEntry entry;
        if (zipFile != null && str2 != null && (entry = zipFile.getEntry(str2)) != null && C4548a.m19089a(entry.getName())) {
            File file2 = new File(file, "libsg" + str + "_inner" + entry.getTime() + ".zip");
            if ((file2.exists() && file2.length() == entry.getSize()) || C4552e.m19110a(zipFile, entry, file2)) {
                FLOG.m19080i("Extract success");
                return file2;
            }
            FLOG.m19080i("Extract failed!!");
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r3 >= 3) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        if (r11.equals(r1[r3]) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
    
        if (new java.io.File(java.lang.String.format("%s/libsg%s.so", r12.getParent(), r1[r3])).exists() != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r3 = 0;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m19050b(java.lang.String r11, java.io.File r12) {
        /*
            r10 = this;
            r0 = 1
            java.lang.String r1 = "main"
            java.lang.String r2 = "middletier"
            java.lang.String r3 = "securitybody"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2, r3}     // Catch: java.lang.Throwable -> L49
            r2 = 0
            r3 = 0
        Ld:
            r4 = 3
            if (r3 >= r4) goto L49
            r5 = r1[r3]     // Catch: java.lang.Throwable -> L49
            boolean r5 = r11.equals(r5)     // Catch: java.lang.Throwable -> L49
            if (r5 != 0) goto L1b
            int r3 = r3 + 1
            goto Ld
        L1b:
            r3 = 0
        L1c:
            if (r3 >= r4) goto L49
            r5 = r1[r3]     // Catch: java.lang.Throwable -> L49
            boolean r5 = r11.equals(r5)     // Catch: java.lang.Throwable -> L49
            if (r5 == 0) goto L27
            goto L46
        L27:
            java.io.File r5 = new java.io.File     // Catch: java.lang.Throwable -> L49
            java.lang.String r6 = "%s/libsg%s.so"
            java.lang.String r7 = r12.getParent()     // Catch: java.lang.Throwable -> L49
            r8 = r1[r3]     // Catch: java.lang.Throwable -> L49
            r9 = 2
            java.lang.Object[] r9 = new java.lang.Object[r9]     // Catch: java.lang.Throwable -> L49
            r9[r2] = r7     // Catch: java.lang.Throwable -> L49
            r9[r0] = r8     // Catch: java.lang.Throwable -> L49
            java.lang.String r6 = java.lang.String.format(r6, r9)     // Catch: java.lang.Throwable -> L49
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L49
            boolean r5 = r5.exists()     // Catch: java.lang.Throwable -> L49
            if (r5 != 0) goto L46
            return r2
        L46:
            int r3 = r3 + 1
            goto L1c
        L49:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.C4547d.m19050b(java.lang.String, java.io.File):boolean");
    }

    /* renamed from: a */
    private Class<?> m19031a(ClassLoader classLoader, String str) {
        String str2;
        Class<?> cls;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            cls = Class.forName(str, true, classLoader);
            str2 = str;
        } catch (Throwable th2) {
            str2 = str;
            m19033a(100042, SecExceptionCode.SEC_ERROR_INIT_LOAD_CLASS_ERROR, "Class.forName failed", "" + th2, str2, classLoader.toString(), "");
            cls = null;
        }
        FLOG.m19080i("    loadClassFromClassLoader( " + str2 + " ) used time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        return cls;
    }

    /* renamed from: a */
    private ClassLoader m19032a(String str, String str2, boolean z11) throws IOException {
        if (!z11) {
            try {
                this.f16424g.m19091a();
            } catch (Throwable th2) {
                if (!z11) {
                    this.f16424g.m19092b();
                }
                throw th2;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f16420c.getApplicationInfo().nativeLibraryDir);
        String str3 = File.pathSeparator;
        sb2.append(str3);
        sb2.append(str2);
        String string = sb2.toString();
        if (this.f16426i != null) {
            string = string + str3 + this.f16426i;
            FLOG.m19080i("add path to native classloader " + string);
        }
        if (f16416x != null) {
            string = string + str3 + this.f16420c.getApplicationInfo().sourceDir + "!/lib/" + f16416x;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                new File(str).setReadOnly();
            } catch (Exception unused) {
            }
        }
        ClassLoader pathClassLoader = !"6.0.1".equalsIgnoreCase(Build.VERSION.RELEASE) ? new PathClassLoader(str, string, C4547d.class.getClassLoader()) : new DexClassLoader(str, str2, string, C4547d.class.getClassLoader());
        if (!z11) {
            this.f16424g.m19092b();
        }
        return pathClassLoader;
    }

    /* renamed from: a */
    public <T> T m19072a(Class<T> cls) throws JSONException, SecException {
        String strM19053c;
        Object obj = this.f16422e.get(cls);
        if (obj != null) {
            return cls.cast(obj);
        }
        C4545b c4545b = this.f16428k;
        if (c4545b != null) {
            strM19053c = c4545b.m19021e();
            if (strM19053c == null || strM19053c.length() == 0) {
                strM19053c = this.f16428k.m19016a(cls.getName());
            }
        } else {
            strM19053c = null;
        }
        if (strM19053c == null || strM19053c.length() == 0) {
            strM19053c = m19053c((Class<?>) cls);
        }
        if (strM19053c == null || strM19053c.length() == 0) {
            throw new SecException(150);
        }
        ISGPluginInfo pluginInfo = getPluginInfo(strM19053c);
        if (pluginInfo == null) {
            if (this.f16430m && getMainPluginName().equals(strM19053c)) {
                throw new SecException(110);
            }
            return null;
        }
        Object obj2 = pluginInfo.getSGPluginEntry().getInterface(cls);
        if (obj2 != null) {
            this.f16422e.put(cls, obj2);
            return cls.cast(obj2);
        }
        m19033a(100045, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, "", cls.getName(), strM19053c + "(" + pluginInfo.getVersion() + ")", m19060d(pluginInfo.getPluginPath()), "");
        throw new SecException(SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m19033a(int i11, int i12, String str, String str2, String str3, String str4, String str5) {
        UserTrackMethodJniBridge.addUtRecord("" + i11, i12, 0, C4556c.m19126a(), 0L, str, str2, str3, str4, str5);
    }

    /* renamed from: a */
    public void m19073a(Context context, String str, String str2, boolean z11, Object... objArr) {
        String str3 = "0";
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        this.f16420c = context;
        this.f16427j = str;
        this.f16429l = C4552e.m19111b(context);
        this.f16425h = z11;
        this.f16419b = new ArrayList();
        UserTrackMethodJniBridge.init(this.f16420c);
        if (str2 != null && !str2.isEmpty()) {
            this.f16426i = str2;
        }
        boolean zBooleanValue = false;
        try {
            m19067g();
            String strM19087a = C4548a.m19087a(new File(m19026a(this.f16420c), ".giw"));
            if (strM19087a != null) {
                this.f16434q = new Random().nextDouble() < Double.parseDouble(strM19087a);
            }
        } catch (SecException | Exception unused) {
        }
        try {
            Class<?> cls = Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.OrangeListener");
            Method method = cls.getMethod("getOrangeConfig", String.class, String.class, String.class);
            if (method != null) {
                str3 = (String) method.invoke(cls, "securityguard_orange_namespace", "113", "0");
            }
        } catch (Throwable th2) {
            FLOG.m19079e("getKeepAliveOrangeSwitch : " + th2.getMessage());
        }
        this.f16432o |= "1".equals(str3);
        try {
            Class<?> cls2 = Class.forName("com.taobao.adaemon.ADaemon");
            Method method2 = cls2.getMethod("isChannelMemOptimizeEnable", Context.class);
            if (method2 != null) {
                zBooleanValue = ((Boolean) method2.invoke(cls2, this.f16420c)).booleanValue();
            }
        } catch (Throwable th3) {
            FLOG.m19079e("ADaemon.isChannelMemOptimizeEnable: " + th3.getMessage());
        }
        boolean z12 = this.f16432o | zBooleanValue;
        this.f16432o = z12;
        this.f16433p = z12;
    }

    /* renamed from: a */
    private void m19034a(n nVar, String str, String str2) throws Throwable {
        if (m19056c(nVar.f16470c)) {
            int iM19018b = this.f16428k.m19018b();
            String str3 = "PluginName=" + str;
            String str4 = "PluginVersion=" + str2;
            String str5 = "LibDeployVersion=" + iM19018b;
            m19033a(100048, SecExceptionCode.SEC_ERROR_INIT_DYNAMIC_UPDATE_ERROR, "Write dyInit.config", str3, str4, str5, "write success=" + C4548a.m19088a(new File(this.f16435r, "dyInit.config"), Integer.toString(iM19018b)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m19037a(File file) {
        String[] list;
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                m19037a(new File(file, str));
            }
        }
        file.delete();
    }

    /* renamed from: a */
    private void m19038a(File file, String str) {
        new Thread(new e(file, str), "SGCleanFile").start();
    }

    /* renamed from: a */
    public void m19074a(String str) {
        if (!m19068h() || str == null) {
            return;
        }
        File file = new File(m19076b(), "upds/libs/" + str);
        if (!file.isDirectory()) {
            this.f16419b.add(new d(file));
            return;
        }
        File file2 = new File(file, "FBD");
        if (C4548a.m19088a(file2, "1")) {
            return;
        }
        this.f16419b.add(new c(file2));
    }

    /* renamed from: a */
    public void m19075a(boolean z11) {
        boolean z12;
        if (z11) {
            z12 = true;
            this.f16432o = true;
        } else {
            this.f16432o = this.f16433p;
            z12 = this.f16431n;
        }
        this.f16430m = z12;
    }

    /* renamed from: a */
    private boolean m19040a(File file, int i11) {
        return new File(file, ".finish").isFile();
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m19041a(java.io.File r19, java.io.File r20) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.C4547d.m19041a(java.io.File, java.io.File):boolean");
    }

    /* renamed from: a */
    private boolean m19042a(String str, String str2) throws SecException {
        for (Map.Entry<String, C4546c> entry : this.f16421d.entrySet()) {
            String key = entry.getKey();
            C4546c value = entry.getValue();
            String strM19022a = value.m19022a("reversedependencies");
            if (strM19022a != null) {
                String[] strArrSplit = strM19022a.split(FixedSizeBlockingDeque.SEPERATOR_1);
                for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                    String strTrim = strArrSplit[i11].trim();
                    if (strTrim.length() != 0) {
                        String[] strArrSplit2 = strTrim.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
                        if (strArrSplit2.length != 2) {
                            m19033a(100041, SecExceptionCode.SEC_ERROR_INIT_NAME_VERSION_REVERSE_ERROR, "nameVersionPair.length != 2", str + "(" + str2 + ")", key + "(" + value.getVersion() + ")", m19060d(value.getPluginPath()), strM19022a);
                            throw new SecException(SecExceptionCode.SEC_ERROR_INIT_NAME_VERSION_REVERSE_ERROR);
                        }
                        if (strArrSplit2[0].equalsIgnoreCase(str) && m19044b(str2, strArrSplit2[1]) < 0) {
                            String str3 = "plugin " + str + "(" + str2 + ") is not meet the reverse dependency of " + key + "(" + value.getVersion() + "): " + strArrSplit2[0] + "(" + strArrSplit2[1] + ")";
                            m19033a(100041, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET, str3, C4547d.class.getClassLoader().toString(), m19060d(value.getPluginPath()), strM19022a, "" + i11);
                            throw new SecException(str3, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
                        }
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x015d A[Catch: all -> 0x006d, TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0005, B:9:0x0010, B:14:0x0018, B:16:0x0027, B:18:0x002d, B:20:0x0031, B:24:0x003e, B:30:0x0072, B:33:0x007b, B:39:0x008e, B:54:0x00bf, B:60:0x00d6, B:69:0x0111, B:93:0x015d, B:97:0x0166, B:98:0x016b, B:77:0x0120, B:79:0x012e, B:86:0x013f, B:91:0x0153), top: B:104:0x0005, inners: #0 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized boolean m19043a(java.lang.String r14, java.lang.String r15, java.io.File r16, java.lang.String r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.C4547d.m19043a(java.lang.String, java.lang.String, java.io.File, java.lang.String, boolean):boolean");
    }
}
