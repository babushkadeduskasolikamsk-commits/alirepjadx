package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import android.webkit.ValueCallback;
import com.alibaba.wireless.security.SecExceptionCode;
import com.p125uc.sandboxExport.PreStartup;
import com.p125uc.webview.export.Build;
import com.p125uc.webview.export.cyclone.Log;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.cyclone.UCKnownException;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.p127uc.startup.C13232a;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.utility.C13250b;
import com.p125uc.webview.export.internal.utility.C13252d;
import com.p125uc.webview.export.internal.utility.C13257i;
import com.p125uc.webview.export.internal.utility.C13261m;
import com.p125uc.webview.export.internal.utility.C13262n;
import com.p125uc.webview.export.internal.utility.C13264p;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.uc.webview.export.internal.setup.af */
/* loaded from: classes5.dex */
public class C13153af {

    /* renamed from: a */
    public static Context f39139a = null;

    /* renamed from: b */
    public static boolean f39140b = true;

    /* renamed from: c */
    public static C13194bt f39141c;

    /* renamed from: d */
    public static ConcurrentHashMap<String, Object> f39142d = new ConcurrentHashMap<>();

    /* renamed from: e */
    public static boolean f39143e = true;

    /* renamed from: f */
    private static ClassLoader f39144f = C13153af.class.getClassLoader();

    /* renamed from: g */
    private static int f39145g = 0;

    /* renamed from: h */
    private static a f39146h = a.NONE;

    /* renamed from: i */
    private static final AtomicBoolean f39147i = new AtomicBoolean(false);

    /* renamed from: j */
    private static final AtomicBoolean f39148j = new AtomicBoolean(false);

    /* renamed from: k */
    private static volatile String f39149k = null;

    /* renamed from: l */
    private static volatile String f39150l = null;

    /* renamed from: m */
    private static HashSet<Integer> f39151m = new HashSet<>();

    /* renamed from: n */
    private static final AtomicBoolean f39152n = new AtomicBoolean(false);

    /* renamed from: o */
    private static final LinkedList<ValueCallback<String>> f39153o = new LinkedList<>();

    /* renamed from: com.uc.webview.export.internal.setup.af$a */
    public enum a {
        NONE,
        INIT_START,
        INIT_FINISHED,
        INIT_STOPPED,
        INIT_EXCEPTION,
        INIT_MULTI_CRASHED,
        CORE_DEX_LOADED,
        CORE_DEX_VERIFIED,
        CORE_LIBRARY_LOADED,
        CORE_LIBRARY_VERIFIED,
        CORE_ENGINE_INITED,
        BUSINESS_INIT_START
    }

    /* renamed from: b */
    public static boolean m47022b() {
        int i11 = f39145g;
        return i11 != 0 && (i11 & 128) == 0;
    }

    /* renamed from: c */
    public static a m47023c() {
        return f39146h;
    }

    /* renamed from: d */
    public static void m47025d() {
        f39146h = a.NONE;
    }

    /* renamed from: e */
    public static ClassLoader m47026e() {
        ClassLoader classLoader;
        synchronized (f39148j) {
            classLoader = f39144f;
        }
        return classLoader;
    }

    /* renamed from: f */
    public static void m47027f() {
        AtomicBoolean atomicBoolean = f39152n;
        synchronized (atomicBoolean) {
            try {
                if (f39147i.get()) {
                    C13232a.m47163a(9010, null);
                } else {
                    atomicBoolean.set(true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    private static void m47028g() {
        String str;
        LinkedList<ValueCallback<String>> linkedList = f39153o;
        synchronized (linkedList) {
            try {
                if (linkedList.isEmpty()) {
                    return;
                }
                if (f39141c == null || SDKFactory.m46940e() == 2) {
                    str = null;
                } else {
                    str = f39141c.soDirPath;
                    if (str == null) {
                        str = f39139a.getApplicationInfo().nativeLibraryDir;
                    }
                }
                Iterator<ValueCallback<String>> it = linkedList.iterator();
                while (it.hasNext()) {
                    it.next().onReceiveValue(str);
                }
                f39153o.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m47018a(ConcurrentHashMap<String, Object> concurrentHashMap) {
        long jM47174d = C13233b.m47174d();
        f39142d.putAll(concurrentHashMap);
        f39139a = (Context) f39142d.get(UCCore.OPTION_CONTEXT);
        f39140b = !C13264p.m47405b((Boolean) f39142d.get(UCCore.OPTION_USE_SDK_SETUP));
        f39143e = C13211j.m47110a(C13264p.m47379a(concurrentHashMap, UCCore.OPTION_HARDWARE_ACCELERATED));
        Integer num = (Integer) f39142d.get(UCCore.OPTION_STARTUP_POLICY);
        if (num != null) {
            f39145g = num.intValue();
        }
        C13233b.m47171a(15, String.valueOf(f39145g));
        C13233b.m47170a(SecExceptionCode.SEC_ERROR_STA_INVALID_ENCRYPTED_DATA, C13233b.m47174d() - jM47174d);
        Log.m46913i("SetupController", "initSdkSetup sSetupPolicy:" + f39145g + ", sUseSdkSetup:" + f39140b + ", sIsHardwareAccleration:" + f39143e);
    }

    /* renamed from: b */
    private static void m47021b(Throwable th2) {
        Log.m46909d("SetupController", "tryGenerateCrashLog");
        if (th2 == null) {
            th2 = new Throwable();
        }
        new Thread(new RunnableC13155ah(th2)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static C13252d.a m47024c(Throwable th2) {
        String string;
        C13252d.a aVarM47281a = new C13252d.a("ucbsinit", th2).m47281a("ucbsVersion", Build.Version.NAME).m47281a("coreVersion", C13250b.m47271a()).m47281a("coreTimestamp", C13250b.m47272b()).m47281a("supportMin", Build.Version.SUPPORT_U4_MIN).m47281a("apiLevel", String.valueOf(Build.Version.API_LEVEL)).m47281a("initStatus", f39146h.toString()).m47281a("errorCode", th2 instanceof UCKnownException ? String.valueOf(((UCKnownException) th2).errCode()) : "0");
        C13194bt c13194bt = f39141c;
        C13252d.a aVarM47282b = aVarM47281a.m47282b("ucm info", c13194bt != null ? c13194bt.toString() : "No UCMPackageInfo!");
        if (f39149k == null && f39150l == null) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            if (f39149k != null) {
                sb2.append("zipLib=");
                sb2.append(f39149k);
                sb2.append("\n");
                sb2.append(UCCyclone.getFileInfo(new File(f39149k)));
                sb2.append("\n\n");
            }
            if (f39150l != null) {
                sb2.append("outDir=");
                sb2.append(f39150l);
                if (!f39150l.contains("ucmsdk")) {
                    UCCyclone.listAllFiles(sb2, new File(f39150l));
                }
            }
            string = sb2.toString();
        }
        C13252d.a aVarM47282b2 = aVarM47282b.m47282b("zip info", string).m47282b("quick path", C13261m.m47343a(f39139a)).m47282b("file info", UCCyclone.listAllDerivedFiles(f39139a, "ucmsdk") + "\n\n" + UCCyclone.listAllDerivedFiles(f39139a, UCCyclone.dataFolder));
        StringBuffer stringBuffer = new StringBuffer();
        try {
            Log.flushCachedLogs(stringBuffer);
        } catch (Throwable th3) {
            stringBuffer.append("flushCachedLogs failed:" + Log.getStackTraceString(th3));
        }
        aVarM47282b2.m47282b("init logs", stringBuffer.toString());
        return aVarM47282b2;
    }

    /* renamed from: a */
    public static final Object m47014a(String str) {
        return f39142d.get(str);
    }

    /* renamed from: a */
    public static int m47011a() {
        return f39145g;
    }

    /* renamed from: a */
    public static void m47017a(a aVar, Object... objArr) {
        Log.m46913i("SetupController", "initStatus: [" + aVar + "]");
        aVar.toString();
        f39146h = aVar;
        int i11 = C13156ai.f39169a[aVar.ordinal()];
        if (i11 == 1) {
            C13233b.m47168a();
            Context context = (Context) objArr[0];
            try {
                PreStartup.class.getDeclaredMethod("startup", Context.class).invoke(null, context);
            } catch (Throwable unused) {
            }
            C13160am.m47047a(context);
        } else if (i11 == 2) {
            C13233b.m47172b();
        } else if (i11 == 3) {
            ClassLoader classLoader = (ClassLoader) objArr[0];
            if (classLoader != null) {
                m47020a(classLoader);
            }
            C13211j.m47109a();
        } else if (i11 == 6) {
            if (SDKFactory.m46940e() != 2) {
                f39147i.set(true);
                C13232a.m47163a(9003, null);
                AtomicBoolean atomicBoolean = f39152n;
                synchronized (atomicBoolean) {
                    try {
                        if (atomicBoolean.get()) {
                            C13232a.m47163a(9010, null);
                        }
                    } finally {
                    }
                }
            }
            C13233b.m47169a(42);
            m47015a(2);
            m47028g();
        } else if (i11 == 7) {
            Throwable th2 = (Throwable) objArr[0];
            C13233b.m47171a(196, th2 != null ? th2.toString() : "");
            m47015a(3);
            if ((C13257i.m47307a().m47311c(UCCore.OPTION_INIT_FAILED_LOG_POLICY) & 1) != 0) {
                m47021b(th2);
            }
        } else if (i11 == 8) {
            Throwable th3 = (Throwable) objArr[0];
            C13233b.m47171a(197, th3 != null ? th3.toString() : "");
            m47015a(4);
            if ((C13257i.m47307a().m47311c(UCCore.OPTION_INIT_FAILED_LOG_POLICY) & 1) != 0) {
                m47021b(th3);
            }
        }
        aVar.toString();
    }

    /* renamed from: a */
    public static void m47015a(int i11) {
        synchronized (f39151m) {
            try {
                if (f39151m.contains(Integer.valueOf(i11))) {
                    return;
                }
                f39151m.add(Integer.valueOf(i11));
                Log.m46909d("SetupController", "doCoreStatusStat status:" + i11);
                C13262n.m47368a(new RunnableC13154ag(i11));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    private static void m47020a(ClassLoader classLoader) {
        if (classLoader == null) {
            Log.rInfo("SetupController", "setClassLoader failed, maybe load jar failed.");
            return;
        }
        synchronized (f39148j) {
            f39144f = classLoader;
            SDKFactory.f38979c = classLoader;
        }
    }

    /* renamed from: a */
    public static ClassLoader m47013a(String str, String str2, String str3) {
        C13233b.m47169a(532);
        AtomicBoolean atomicBoolean = f39148j;
        synchronized (atomicBoolean) {
            try {
                if (atomicBoolean.compareAndSet(false, true)) {
                    C13214m c13214m = new C13214m(str, str2, str3);
                    c13214m.run();
                    m47020a(c13214m.f39325c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C13233b.m47169a(533);
        return m47026e();
    }

    /* renamed from: a */
    public static void m47016a(ValueCallback<String> valueCallback) {
        LinkedList<ValueCallback<String>> linkedList = f39153o;
        synchronized (linkedList) {
            linkedList.add(valueCallback);
        }
        if (SDKFactory.m46931b()) {
            m47028g();
        }
    }

    /* renamed from: a */
    public static void m47019a(File file, File file2) {
        f39149k = file.getAbsolutePath();
        f39150l = file2.getAbsolutePath();
    }
}
