package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.cyclone.UCElapseTime;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.p127uc.CoreClassPreLoader;
import com.p125uc.webview.export.internal.p127uc.p128wa.C13234a;
import com.p125uc.webview.export.internal.p127uc.startup.C13232a;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.utility.C13257i;
import com.p125uc.webview.export.internal.utility.C13260l;
import com.p125uc.webview.export.internal.utility.C13261m;
import com.p125uc.webview.export.internal.utility.C13262n;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;

/* renamed from: com.uc.webview.export.internal.setup.am */
/* loaded from: classes5.dex */
public final class C13160am {

    /* renamed from: a */
    private static final AtomicBoolean f39181a = new AtomicBoolean(false);

    /* renamed from: b */
    private static final AtomicBoolean f39182b = new AtomicBoolean(false);

    /* renamed from: c */
    private static final AtomicBoolean f39183c = new AtomicBoolean(false);

    /* renamed from: d */
    private static final AtomicBoolean f39184d = new AtomicBoolean(false);

    /* renamed from: e */
    private static final AtomicBoolean f39185e = new AtomicBoolean(false);

    /* renamed from: f */
    private static final AtomicBoolean f39186f = new AtomicBoolean(false);

    /* renamed from: g */
    private static final AtomicBoolean f39187g = new AtomicBoolean(false);

    /* renamed from: h */
    private static final AtomicBoolean f39188h = new AtomicBoolean(false);

    /* renamed from: i */
    private static final AtomicBoolean f39189i = new AtomicBoolean(false);

    /* renamed from: j */
    private static final AtomicBoolean f39190j = new AtomicBoolean(false);

    /* renamed from: k */
    private static final AtomicBoolean f39191k = new AtomicBoolean(false);

    /* renamed from: l */
    private static final AtomicBoolean f39192l = new AtomicBoolean(false);

    /* renamed from: m */
    private static String f39193m = null;

    private C13160am() {
    }

    /* renamed from: a */
    private static void m47045a() {
        C13262n.m47368a(new RunnableC13161an());
        C13152ae.m47002a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m47053c(Context context) {
        Log.e("SetupPreprocess", "commonInitPreprocess " + context);
        C13233b.m47169a(516);
        m47054d(context);
        m47051b();
        m47048a(context, (String) null);
        m47045a();
        C13216o.m47120a().m47141b();
        C13233b.m47169a(517);
    }

    /* renamed from: d */
    private static void m47054d(Context context) {
        if (f39181a.compareAndSet(false, true)) {
            Log.e("SetupPreprocess", "preloadStart " + context);
            if (com.p125uc.webview.export.internal.utility.Log.enableUCLogger() || context == null || !f39191k.compareAndSet(false, true)) {
                return;
            }
            try {
                File file = new File(Environment.getExternalStorageDirectory().getAbsoluteFile(), "uclogconfig.apk");
                UCElapseTime uCElapseTime = new UCElapseTime();
                boolean zExists = file.exists();
                C13233b.m47170a(227, uCElapseTime.getMilis());
                if (zExists && file.isFile() && file.length() <= DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS && C13260l.m47332a(file.getAbsolutePath(), context, context, null, null)) {
                    UCCore.setPrintLog(true);
                }
            } catch (Throwable th2) {
                Log.e("SetupPreprocess", "setupPrintLogByConfigFile ", th2);
            }
        }
    }

    /* renamed from: b */
    private static void m47051b() {
        Log.e("SetupPreprocess", "preloadSdkClass ");
        if (f39183c.compareAndSet(false, true)) {
            C13233b.m47169a(520);
            try {
                ClassLoader classLoader = C13160am.class.getClassLoader();
                m47049a(C13216o.class, classLoader);
                m47049a(SDKFactory.class, classLoader);
                m47049a(UCCyclone.class, classLoader);
                m47049a(C13194bt.class, classLoader);
                m47049a(C13234a.class, classLoader);
                m47049a(IWaStat.class, classLoader);
                m47049a(C13264p.class, classLoader);
                C13257i.m47307a().m47309a("gk_preload_cl", Boolean.TRUE);
            } catch (Throwable th2) {
                try {
                    th2.printStackTrace();
                } finally {
                    C13233b.m47169a(521);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m47047a(Context context) {
        Log.e("SetupPreprocess", "asyncInitPreprocess " + context);
        if (f39182b.compareAndSet(false, true)) {
            C13262n.m47368a(new RunnableC13162ao(context));
        }
    }

    /* renamed from: a */
    private static void m47049a(Class cls, ClassLoader classLoader) {
        try {
            Class.forName(cls.getName(), true, classLoader);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: a */
    private static void m47048a(Context context, String str) {
        Log.e("SetupPreprocess", "preloadIo " + context + AVFSCacheConstants.COMMA_SEP + str);
        if (context == null) {
            return;
        }
        int i11 = 0;
        if (f39185e.compareAndSet(false, true)) {
            C13233b.m47169a(522);
            try {
                C13257i.m47307a().m47309a("gk_preload_io", Boolean.TRUE);
                C13261m.m47362c(context);
                SDKFactory.m46935c(context);
                IWaStat.WaStat.stat("pre_head");
                if (C13264p.m47420f()) {
                    String[] strArr = new String[2];
                    if (!C13264p.m47395a(str)) {
                        strArr[0] = C13157aj.m47030a(UCCore.getExtractDirPath(context, new File(str, "libkernelu4_7z_uc.so").getAbsolutePath()));
                        i11 = 1;
                    }
                    if (C13261m.m47340a() != null) {
                        strArr[i11] = C13157aj.m47030a(C13261m.m47340a().soDirPath);
                        i11++;
                    }
                    if (i11 > 0) {
                        C13157aj.m47031a(context, strArr);
                    }
                }
            } catch (Throwable th2) {
                try {
                    th2.printStackTrace();
                } finally {
                    C13233b.m47169a(523);
                }
            }
        }
    }

    /* renamed from: a */
    private static boolean m47050a(ClassLoader classLoader) throws ClassNotFoundException {
        AtomicBoolean atomicBoolean = f39192l;
        if (atomicBoolean.get()) {
            return true;
        }
        try {
            if (classLoader != null) {
                Class.forName("com.uc.webkit.sdk.CoreFactoryImpl", true, classLoader);
            } else {
                Class.forName("com.uc.webkit.sdk.CoreFactoryImpl");
            }
            atomicBoolean.set(true);
            return true;
        } catch (ClassNotFoundException unused) {
            com.p125uc.webview.export.internal.utility.Log.m47245i("SetupPreprocess", "shouldPreLaunchCoreSetupTask failed.");
            return false;
        }
    }

    /* renamed from: a */
    private static void m47046a(int i11, Object[] objArr) {
        String.valueOf(i11);
        C13232a.m47163a(i11, objArr);
        String.valueOf(i11);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public static Object m47044a(int i11, Context context, Object[] objArr) {
        try {
            m47054d(context);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        switch (i11) {
            case 0:
                String str = (String) objArr[0];
                String str2 = (String) objArr[1];
                String str3 = (String) objArr[2];
                Log.e("SetupPreprocess", "preDecompress " + context + AVFSCacheConstants.COMMA_SEP + str + AVFSCacheConstants.COMMA_SEP + str2 + AVFSCacheConstants.COMMA_SEP + str3 + AVFSCacheConstants.COMMA_SEP + ((Boolean) objArr[3]).booleanValue());
                if (context != null && !C13264p.m47395a(str) && !C13264p.m47395a(str3) && f39187g.compareAndSet(false, true)) {
                    C13233b.m47169a(528);
                    try {
                        new File(str3).mkdirs();
                        com.p125uc.webview.export.internal.utility.Log.m47241d("SetupPreprocess", "preDecompress extract: " + UCCore.extractWebCoreLibraryIfNeeded(context, str, str2, str3, false));
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
                return null;
            case 1:
                m47048a(context, (String) objArr[0]);
                return null;
            case 2:
                m47051b();
                m47045a();
                C13216o.m47120a().m47141b();
                return null;
            case 3:
                Log.e("SetupPreprocess", "preloadCoreClass");
                if (f39184d.compareAndSet(false, true)) {
                    try {
                        if (C13264p.m47420f()) {
                            CoreClassPreLoader.m47142a(C13160am.class.getClassLoader());
                        } else if (C13232a.m47167b()) {
                            C13232a.m47163a(9001, null);
                        }
                    } finally {
                    }
                }
                return null;
            case 4:
                String str4 = (String) objArr[0];
                Log.e("SetupPreprocess", "preloadJar " + context + ", decompressRootDir:" + str4);
                C13233b.m47169a(530);
                String absolutePath = new File(str4, "core.jar").getAbsolutePath();
                if (new File(absolutePath).exists()) {
                    File fileM47397b = C13264p.m47397b(C13264p.m47376a(context, "odexs"), C13264p.m47418e(C13264p.m47399b(context, absolutePath)));
                    if (fileM47397b.exists()) {
                        C13153af.m47013a(absolutePath, fileM47397b.getAbsolutePath(), null);
                        C13232a.m47164a();
                    }
                }
                C13233b.m47169a(530);
                return null;
            case 5:
                String str5 = (String) objArr[0];
                Log.e("SetupPreprocess", "preloadSo " + context + ", decompressRootDir");
                C13232a.m47164a();
                ClassLoader classLoaderM47026e = C13153af.m47026e();
                if (context != null && !C13264p.m47395a(str5) && !f39186f.getAndSet(true) && m47050a(classLoaderM47026e)) {
                    try {
                        C13233b.m47169a(524);
                        String canonicalPath = C13264p.m47377a(new File(str5, "lib")).getCanonicalPath();
                        if (new File(canonicalPath, "libwebviewuc.so").exists()) {
                            boolean zBooleanValue = ((Boolean) C13232a.m47163a(9004, new Object[]{context, canonicalPath})).booleanValue();
                            if (zBooleanValue) {
                                f39193m = str5;
                                C13257i.m47307a().m47309a("gk_preload_so", Boolean.TRUE);
                            }
                            com.p125uc.webview.export.internal.utility.Log.m47245i("SetupPreprocess", "preloadSoInternal  libwebviewuc res:" + zBooleanValue);
                        } else {
                            com.p125uc.webview.export.internal.utility.Log.m47243e("SetupPreprocess", "preloadSoInternal failed libwebviewuc not exist. libDir:" + canonicalPath);
                        }
                    } catch (Throwable th3) {
                        try {
                            com.p125uc.webview.export.internal.utility.Log.m47244e("SetupPreprocess", "preloadSoInternal failed. ", th3);
                        } finally {
                            C13233b.m47169a(525);
                        }
                    }
                }
                return null;
            case 6:
                Log.e("SetupPreprocess", "prePartialInitWebView " + context);
                if (!f39188h.compareAndSet(false, true) || !m47050a(C13153af.m47026e())) {
                    com.p125uc.webview.export.internal.utility.Log.m47243e("SetupPreprocess", "prePartialInitWebView failed");
                } else {
                    C13233b.m47169a(535);
                    C13232a.m47164a();
                    Log.e("SetupPreprocess", "preInitWebviewProvider " + context);
                    m47046a(9005, new Object[]{context});
                    C13211j.m47108a(context);
                    m47046a(9006, (Object[]) null);
                    C13233b.m47169a(536);
                }
                return null;
            case 7:
                Log.e("SetupPreprocess", "preStartCoreEngine " + context);
                m47046a(9009, new Object[]{context});
                return null;
            case 8:
                Log.e("SetupPreprocess", "preInitPak " + context);
                com.p125uc.webview.export.internal.utility.Log.m47245i("SetupPreprocess", "preInitPak sDecompressRootDir:" + f39193m);
                if (f39189i.compareAndSet(false, true) && m47050a((ClassLoader) null) && f39193m != null) {
                    C13232a.m47164a();
                    m47046a(9008, new Object[]{new File(f39193m, C13194bt.ASSETS_DIR).getAbsolutePath()});
                } else {
                    com.p125uc.webview.export.internal.utility.Log.m47243e("SetupPreprocess", "preInitPak failed, sDecompressRootDir:" + f39193m);
                }
                return null;
            case 9:
                Log.e("SetupPreprocess", "preInitIcu " + context);
                com.p125uc.webview.export.internal.utility.Log.m47245i("SetupPreprocess", "preInitIcu sDecompressRootDir:" + f39193m);
                if (f39190j.compareAndSet(false, true) && m47050a((ClassLoader) null) && f39193m != null) {
                    C13232a.m47164a();
                    m47046a(9007, (Object[]) null);
                } else {
                    com.p125uc.webview.export.internal.utility.Log.m47243e("SetupPreprocess", "preInitIcu failed, sDecompressRootDir:" + f39193m);
                }
                return null;
            case 10:
                Log.e("SetupPreprocess", "initPreprocess " + context);
                if (f39182b.compareAndSet(false, true)) {
                    C13233b.m47169a(518);
                    m47053c(context);
                    C13257i.m47307a().m47309a("gk_init_pre", Boolean.TRUE);
                    C13233b.m47169a(519);
                }
                return null;
            default:
                return null;
        }
    }
}
