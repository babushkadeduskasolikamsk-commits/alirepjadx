package com.p125uc.webview.export.internal.utility;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.system.Os;
import android.text.TextUtils;
import com.p118ta.utdid2.device.UTDevice;
import com.p125uc.webview.export.Build;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.cyclone.UCElapseTime;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.setup.C13194bt;
import com.p125uc.webview.export.internal.setup.UCMRunningInfo;
import com.p125uc.webview.export.internal.setup.UCSetupException;
import com.taobao.accs.common.Constants;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.uc.webview.export.internal.utility.p */
/* loaded from: classes5.dex */
public class C13264p {

    /* renamed from: a */
    public static final String[] f39562a = {"armeabi-v7a", "arm64-v8a", "armeabi", "x86"};

    /* renamed from: b */
    public static String f39563b;

    /* renamed from: c */
    private static a f39564c;

    /* renamed from: d */
    private static a f39565d;

    /* renamed from: e */
    private static final Map<String, String> f39566e;

    /* renamed from: f */
    private static volatile Method f39567f;

    /* renamed from: g */
    private static final String[] f39568g;

    /* renamed from: h */
    private static boolean f39569h;

    /* renamed from: i */
    private static boolean f39570i;

    /* renamed from: j */
    private static String f39571j;

    /* renamed from: com.uc.webview.export.internal.utility.p$a */
    public enum a {
        NOT_INITED,
        ENABLE,
        DISABLE
    }

    /* renamed from: com.uc.webview.export.internal.utility.p$b */
    public static class b {

        /* renamed from: a */
        private static String f39576a;

        /* renamed from: a */
        public static String m47427a(Context context) {
            String str;
            if (!C13264p.m47395a(f39576a)) {
                return f39576a;
            }
            if (SDKFactory.f38979c != null && context != null) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        str = (String) ReflectionUtil.invoke((Class<?>) UTDevice.class, "getUtdid", new Class[]{Context.class}, new Object[]{context});
                    } catch (Throwable unused) {
                        str = (String) ReflectionUtil.invoke(Class.forName(OConstant.REFLECT_UTDID, true, SDKFactory.f38979c), "getUtdid", new Class[]{Context.class}, new Object[]{context});
                    }
                    Log.m47241d("Utils", "getUtdidBySdk time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " milliseconds");
                    StringBuilder sb2 = new StringBuilder("getUtdidBySdk utdid: ");
                    sb2.append(str);
                    Log.m47241d("Utils", sb2.toString());
                    if (!C13264p.m47395a(str)) {
                        f39576a = str;
                    }
                    return str;
                } catch (Throwable th2) {
                    Log.m47241d("Utils", "getUtdidBySdk cd exception : " + th2.getMessage());
                }
            }
            return null;
        }
    }

    static {
        a aVar = a.NOT_INITED;
        f39564c = aVar;
        f39565d = aVar;
        f39566e = new C13265q();
        f39567f = null;
        f39563b = "3032";
        f39568g = new String[]{"3032"};
        f39569h = false;
        f39570i = false;
    }

    /* renamed from: a */
    public static boolean m47394a(Object obj) {
        return obj == null;
    }

    /* renamed from: b */
    public static boolean m47407b(String str) {
        return !m47395a(str) && MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(str);
    }

    /* renamed from: c */
    public static int m47408c() {
        Integer num = (Integer) C13257i.m47307a().m47308a(UCCore.OPTION_CONNECTION_CONNECT_TIMEOUT);
        if (num != null) {
            return num.intValue();
        }
        return 5000;
    }

    /* renamed from: d */
    public static int m47413d() {
        Integer num = (Integer) C13257i.m47307a().m47308a(UCCore.OPTION_CONNECTION_READ_TIMEOUT);
        if (num != null) {
            return num.intValue();
        }
        return 5000;
    }

    /* renamed from: e */
    public static String m47417e() {
        for (Map.Entry<String, String> entry : f39566e.entrySet()) {
            String strM47425i = m47425i(entry.getKey());
            if (strM47425i != null && strM47425i.length() > 0) {
                return entry.getValue();
            }
        }
        return "UNKNOWN";
    }

    /* renamed from: f */
    public static boolean m47420f() {
        a aVar = f39564c;
        a aVar2 = a.NOT_INITED;
        if (aVar == aVar2) {
            synchronized (f39564c) {
                if (f39564c == aVar2) {
                    try {
                        Class.forName("com.uc.webkit.sdk.CoreFactoryImpl");
                        f39564c = a.ENABLE;
                    } catch (ClassNotFoundException unused) {
                        f39564c = a.DISABLE;
                    }
                }
            }
        }
        return f39564c == a.ENABLE;
    }

    /* renamed from: g */
    public static String m47422g() {
        return "/unexists/" + System.currentTimeMillis();
    }

    /* renamed from: h */
    private static String m47423h(String str) throws IOException {
        FileReader fileReader;
        Throwable th2;
        BufferedReader bufferedReader;
        try {
            fileReader = new FileReader(str);
            try {
                bufferedReader = new BufferedReader(fileReader);
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            String string = sb2.toString();
                            UCCyclone.close(fileReader);
                            UCCyclone.close(bufferedReader);
                            return string;
                        }
                        sb2.append(line);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        th2.printStackTrace();
                    } finally {
                        if (fileReader != null) {
                            UCCyclone.close(fileReader);
                        }
                        if (bufferedReader != null) {
                            UCCyclone.close(bufferedReader);
                        }
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
                bufferedReader = null;
            }
        } catch (Throwable th5) {
            fileReader = null;
            th2 = th5;
            bufferedReader = null;
        }
    }

    /* renamed from: i */
    private static String m47425i(String str) {
        try {
            if (f39567f == null) {
                Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class);
                f39567f = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            Object objInvoke = f39567f.invoke(null, str);
            if (objInvoke == null) {
                return null;
            }
            return objInvoke.toString();
        } catch (Throwable th2) {
            Log.m47245i("Utils", "getSystemProperty " + th2.getMessage());
            return null;
        }
    }

    /* renamed from: j */
    private static File m47426j(String str) throws UCSetupException {
        File file = new File(str);
        if (file.exists()) {
            return file;
        }
        throw new UCSetupException(1002, String.format("Directory [%s] not exists.", file.getAbsolutePath()));
    }

    /* renamed from: a */
    public static boolean m47395a(String str) {
        return str == null || str.length() == 0;
    }

    /* renamed from: b */
    public static boolean m47405b(Boolean bool) {
        return bool == null || !bool.booleanValue();
    }

    /* renamed from: g */
    public static File m47421g(String str) throws UCSetupException {
        File[] fileArrListFiles;
        int i11 = Build.PACK_TYPE;
        if ((i11 == 34 || i11 == 43) && (fileArrListFiles = m47426j(str).listFiles(new C13267s())) != null && fileArrListFiles.length > 0) {
            return fileArrListFiles[0];
        }
        return null;
    }

    /* renamed from: a */
    public static boolean m47393a(Boolean bool) {
        return bool != null && bool.booleanValue();
    }

    /* renamed from: b */
    public static boolean m47406b(Object obj) {
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            return 1 == ((Integer) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return false;
        }
        String lowerCase = ((String) obj).trim().toLowerCase(Locale.getDefault());
        return "1".equals(lowerCase) || "yes".equals(lowerCase) || MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(lowerCase);
    }

    /* renamed from: c */
    public static int m47410c(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: d */
    public static long m47414d(String str) {
        try {
            return Long.parseLong(str);
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* renamed from: a */
    public static String m47380a() {
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new C13266r());
            Log.m47241d("Utils", "CPU Count: " + fileArrListFiles.length);
            return String.valueOf(fileArrListFiles.length);
        } catch (Throwable th2) {
            Log.m47241d("Utils", "CPU Count: Failed.");
            th2.printStackTrace();
            return "1";
        }
    }

    /* renamed from: c */
    public static boolean m47412c(Context context, String str, String str2) throws UCSetupException {
        File fileM47376a = m47376a(context, "decompresses2");
        if (!str.startsWith(fileM47376a.getAbsolutePath())) {
            return false;
        }
        File file = new File(str2);
        return !str.startsWith(new File(new File(fileM47376a, UCCyclone.getSourceHash(file.getAbsolutePath())), UCCyclone.getSourceHash(file.length(), file.lastModified())).getAbsolutePath());
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
    
        r14 = r7.getAbsolutePath();
        r13 = r2;
        r15 = r10;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.p125uc.webview.export.internal.setup.C13194bt m47415d(android.content.Context r13, java.lang.String r14, java.lang.String r15) throws com.p125uc.webview.export.internal.setup.UCSetupException {
        /*
        L0:
            java.io.File r14 = m47426j(r14)
            java.lang.String r0 = "libcore_jar_kj_uc.so"
            java.io.File r0 = com.p125uc.webview.export.cyclone.UCCyclone.expectFile(r14, r0)     // Catch: com.p125uc.webview.export.cyclone.UCKnownException -> L3f
            java.lang.String r9 = r0.getAbsolutePath()     // Catch: com.p125uc.webview.export.cyclone.UCKnownException -> L3f
            r0 = 0
            java.lang.String r1 = "libsdk_shell_jar_kj_uc.so"
            java.io.File r1 = com.p125uc.webview.export.cyclone.UCCyclone.expectFile(r14, r1)     // Catch: java.lang.Throwable -> L1b
            java.lang.String r1 = r1.getAbsolutePath()     // Catch: java.lang.Throwable -> L1b
            r7 = r1
            goto L1c
        L1b:
            r7 = r0
        L1c:
            java.lang.String r1 = "libbrowser_if_jar_kj_uc.so"
            java.io.File r1 = com.p125uc.webview.export.cyclone.UCCyclone.expectFile(r14, r1)     // Catch: java.lang.Throwable -> L26
            java.lang.String r0 = r1.getAbsolutePath()     // Catch: java.lang.Throwable -> L26
        L26:
            r8 = r0
            com.uc.webview.export.internal.utility.UCMPackageInfo r1 = new com.uc.webview.export.internal.utility.UCMPackageInfo
            java.lang.String r4 = r14.getAbsolutePath()
            java.lang.String r5 = r14.getAbsolutePath()
            java.lang.String r6 = r14.getAbsolutePath()
            r11 = 1
            r12 = 0
            java.lang.String r3 = "specified"
            r2 = r13
            r10 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r1
        L3f:
            r0 = move-exception
            r2 = r13
            r10 = r15
            r13 = r0
            java.io.File[] r14 = r14.listFiles()
            if (r14 == 0) goto L75
            java.lang.String[] r15 = com.p125uc.webview.export.internal.utility.C13264p.f39562a
            int r0 = r15.length
            r1 = 0
            r3 = 0
        L4e:
            if (r3 >= r0) goto L75
            r4 = r15[r3]
            int r5 = r14.length
            r6 = 0
        L54:
            if (r6 >= r5) goto L72
            r7 = r14[r6]
            java.lang.String r8 = r7.getName()
            boolean r8 = r4.equals(r8)
            if (r8 == 0) goto L6f
            boolean r8 = r7.isDirectory()
            if (r8 == 0) goto L6f
            java.lang.String r14 = r7.getAbsolutePath()
            r13 = r2
            r15 = r10
            goto L0
        L6f:
            int r6 = r6 + 1
            goto L54
        L72:
            int r3 = r3 + 1
            goto L4e
        L75:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.utility.C13264p.m47415d(android.content.Context, java.lang.String, java.lang.String):com.uc.webview.export.internal.setup.bt");
    }

    /* renamed from: e */
    public static String m47418e(String str) {
        return String.valueOf(str.hashCode()).replace('-', '_');
    }

    /* renamed from: f */
    public static String m47419f(String str) {
        if (m47395a(str)) {
            return str;
        }
        File file = new File(str);
        return file.exists() ? file.getAbsolutePath() : str;
    }

    /* renamed from: b */
    public static boolean m47404b(File file, File file2) {
        try {
            if (!file.getCanonicalPath().startsWith(file2.getCanonicalPath())) {
                return false;
            }
            while (file.getCanonicalPath().contains(file2.getCanonicalPath()) && !file.getCanonicalPath().equals(file2.getCanonicalPath())) {
                if (!C13254f.m47294b(file)) {
                    return false;
                }
                file = file.getParentFile();
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static void m47389a(File file, File file2) throws Throwable {
        Throwable th2;
        FileChannel channel;
        FileChannel channel2;
        FileChannel fileChannel = null;
        try {
            channel2 = new FileInputStream(file).getChannel();
            try {
                channel = new FileOutputStream(file2).getChannel();
            } catch (Throwable th3) {
                th2 = th3;
                channel = null;
            }
        } catch (Throwable th4) {
            th2 = th4;
            channel = null;
        }
        try {
            if (channel.transferFrom(channel2, 0L, channel2.size()) == file.length()) {
                try {
                    channel2.close();
                } catch (Throwable unused) {
                }
                try {
                    channel.close();
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            }
            file2.delete();
            throw new RuntimeException("Size mismatch.");
        } catch (Throwable th5) {
            th2 = th5;
            fileChannel = channel2;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Throwable unused3) {
                }
            }
            if (channel != null) {
                try {
                    channel.close();
                    throw th2;
                } catch (Throwable unused4) {
                    throw th2;
                }
            }
            throw th2;
        }
    }

    /* renamed from: c */
    public static String m47411c(Context context) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        String str = f39571j;
        if (str != null) {
            return str;
        }
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            f39571j = (String) cls.getMethod("getProcessName", null).invoke(cls.getMethod("currentActivityThread", null).invoke(null, null), null);
        } catch (Exception unused) {
            int iMyPid = Process.myPid();
            Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.pid == iMyPid) {
                    f39571j = next.processName;
                    break;
                }
            }
        }
        if (TextUtils.isEmpty(f39571j)) {
            return "";
        }
        return f39571j;
    }

    /* renamed from: b */
    public static synchronized List<C13194bt> m47402b(Context context, ConcurrentHashMap<String, Object> concurrentHashMap) {
        try {
            List<C13194bt> arrayList = new ArrayList<>();
            C13233b.m47169a(285);
            String str = (String) concurrentHashMap.get(UCCore.OPTION_DEX_FILE_PATH);
            Log.m47245i("Utils", " listFromOptions dexPath:" + str);
            if (!m47395a(str)) {
                arrayList = m47386a(context, new File(str), arrayList);
            }
            String absolutePath = (String) concurrentHashMap.get(UCCore.OPTION_SET_ODEX_ROOT_PATH);
            if (absolutePath == null) {
                absolutePath = m47376a(context, "odexs").getAbsolutePath();
            }
            if (arrayList.size() == 0) {
                C13194bt c13194btM47375a = m47375a(context, (String) concurrentHashMap.get(UCCore.OPTION_DEX_FILE_PATH), (String) concurrentHashMap.get(UCCore.OPTION_SO_FILE_PATH), (String) concurrentHashMap.get(UCCore.OPTION_RES_FILE_PATH), absolutePath);
                if (c13194btM47375a != null) {
                    arrayList.add(c13194btM47375a);
                }
                if (m47420f()) {
                    C13233b.m47169a(286);
                    return arrayList;
                }
            }
            String str2 = (String) concurrentHashMap.get(UCCore.OPTION_UCM_KRL_DIR);
            if (!m47395a(str2)) {
                arrayList = m47386a(context, new File(str2), arrayList);
            }
            String str3 = (String) concurrentHashMap.get(UCCore.OPTION_UCM_LIB_DIR);
            if (!m47395a(str3)) {
                arrayList.add(m47415d(context, str3, absolutePath));
            }
            if (arrayList != null && arrayList.size() > 1) {
                Collections.sort(arrayList, new C13269u());
            }
            C13233b.m47169a(286);
            return arrayList;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: h */
    public static boolean m47424h() {
        Object globalOption = UCCore.getGlobalOption(UCCore.GLOBAL_OPTION_IS_BROWSER_RUNTIME);
        if (globalOption != null) {
            return ((Boolean) globalOption).booleanValue();
        }
        a aVar = f39565d;
        a aVar2 = a.NOT_INITED;
        if (aVar == aVar2) {
            synchronized (f39565d) {
                if (f39565d == aVar2) {
                    try {
                        Class.forName("com.uc.webview.browser.BrowserCore");
                        f39565d = a.ENABLE;
                    } catch (ClassNotFoundException unused) {
                        f39565d = a.DISABLE;
                    }
                }
            }
        }
        return f39565d == a.ENABLE;
    }

    /* renamed from: d */
    public static boolean m47416d(Context context) {
        return !m47411c(context).contains(StringUtils.PROCESS_POSTFIX_DELIMITER);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        if (r0.lastModified() != r8.lastModified()) goto L40;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.File m47378a(java.io.File r8, java.io.File r9, java.io.File r10) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.utility.C13264p.m47378a(java.io.File, java.io.File, java.io.File):java.io.File");
    }

    /* renamed from: c */
    public static int m47409c(Context context, String str) throws UCSetupException {
        File fileM47376a = m47376a(context, Constants.KEY_FLAGS);
        String strM47428a = C13271w.m47428a(str);
        Log.m47241d("Utils", "checkQuickVerifiedResult filePath:" + str + ", prefix:" + strM47428a);
        if (new File(fileM47376a, strM47428a + "_n").exists()) {
            return 2;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strM47428a);
        sb2.append("_y");
        return new File(fileM47376a, sb2.toString()).exists() ? 1 : 0;
    }

    /* renamed from: b */
    public static String m47399b(Context context, String str) {
        return (context == null || m47395a(str) || str.indexOf(context.getPackageName()) <= 0) ? str : str.substring(str.indexOf(context.getPackageName()), str.length());
    }

    /* renamed from: b */
    public static File m47397b(File file, String str) throws UCSetupException {
        return UCCyclone.expectCreateDirFile(new File(file, str));
    }

    /* renamed from: b */
    public static void m47403b(Context context) {
        File[] fileArrListFiles = context.getCacheDir().listFiles(new C13270v());
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file : fileArrListFiles) {
            UCCyclone.recursiveDelete(file, false, null);
        }
    }

    /* renamed from: a */
    private static File[] m47396a(File[] fileArr, File[] fileArr2, File[] fileArr3) {
        int length;
        File[] fileArr4 = new File[fileArr.length];
        for (int i11 = 0; i11 < fileArr.length; i11++) {
            try {
                if (fileArr2[i11].exists()) {
                    fileArr4[i11] = fileArr2[i11];
                } else {
                    Os.symlink(fileArr[i11].getAbsolutePath(), fileArr2[i11].getAbsolutePath());
                    fileArr4[i11] = fileArr2[i11];
                }
            } finally {
                int i12 = 0;
                while (true) {
                    try {
                        if (i12 >= length) {
                            break;
                        }
                    } catch (Throwable th2) {
                    }
                }
            }
        }
        return fileArr4;
    }

    /* renamed from: b */
    public static String m47400b(Context context, String str, String str2) throws UCSetupException {
        if (m47395a(str2)) {
            return null;
        }
        File file = new File(str2);
        String name = file.getName();
        if (!name.startsWith("lib") || !name.endsWith("_jar_kj_uc.so")) {
            return str2;
        }
        String str3 = name.substring(3, name.length() - 13) + ".jar";
        String strM47418e = m47418e(str);
        return m47378a(file, new File(m47397b(m47376a(context, "kjlinks"), strM47418e), str3), new File(m47397b(m47376a(context, "kjcopies"), strM47418e), str3)).getAbsolutePath();
    }

    /* renamed from: b */
    private static String m47401b(File file) {
        if (file.exists()) {
            return file.getAbsolutePath();
        }
        return "";
    }

    /* renamed from: b */
    public static String m47398b() {
        return String.valueOf(m47410c(m47423h("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq").trim()));
    }

    /* renamed from: a */
    public static Boolean m47379a(ConcurrentHashMap<String, Object> concurrentHashMap, String str) {
        Object obj = concurrentHashMap.get(str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            return Boolean.valueOf(Boolean.parseBoolean((String) obj));
        }
        throw new UCSetupException(3012, String.format("\"true\" or \"false\" or boolean expected with key:[%s], now is [%s]", str, obj));
    }

    /* renamed from: a */
    public static void m47390a(Map<String, String> map) {
        try {
            Log.m47241d("Utils", "addHeaderInfoToCrashSdk headerInfos: " + map);
            Object objInvoke = ReflectionUtil.invoke("com.uc.crashsdk.export.CrashApi", "getInstance");
            if (objInvoke == null || map.size() <= 0) {
                return;
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                ReflectionUtil.invoke(objInvoke, "addHeaderInfo", new Class[]{String.class, String.class}, new Object[]{entry.getKey(), entry.getValue()});
            }
        } catch (Throwable th2) {
            Log.m47245i("Utils", "addHeaderInfoToCrashSdk " + th2.getMessage());
        }
    }

    /* renamed from: a */
    public static int m47374a(boolean z11) {
        if (m47420f()) {
            return 1;
        }
        return z11 ? 4 : 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m47387a(Context context) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        try {
            File file = new File(m47376a(context, Constants.KEY_FLAGS), "fpathhash");
            String sourceHash = UCCyclone.getSourceHash(file.getAbsolutePath());
            if (file.exists() && file.length() > 0) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[32];
                        while (true) {
                            int i11 = fileInputStream.read(bArr);
                            if (i11 <= 0) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, i11);
                            }
                        }
                        String str = new String(byteArrayOutputStream.toByteArray());
                        Log.m47241d("Utils", "curHash:" + sourceHash + ", preHash:" + str);
                        if (!sourceHash.equals(str)) {
                            IWaStat.WaStat.stat(IWaStat.KEY_MULTI_PROCESS_FILE_PATH_COMPATIBILITY);
                        }
                        byteArrayOutputStream2 = null;
                        byteArrayOutputStream3 = fileInputStream;
                    } catch (Throwable th2) {
                        th = th2;
                        byteArrayOutputStream2 = null;
                        byteArrayOutputStream3 = fileInputStream;
                        th.printStackTrace();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = null;
                    byteArrayOutputStream3 = fileInputStream;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    th.printStackTrace();
                }
            } else {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write(sourceHash.getBytes());
                    byteArrayOutputStream = null;
                    byteArrayOutputStream2 = fileOutputStream;
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayOutputStream = null;
                    byteArrayOutputStream2 = fileOutputStream;
                    try {
                        th.printStackTrace();
                    } finally {
                        UCCyclone.close(byteArrayOutputStream3);
                        UCCyclone.close(byteArrayOutputStream2);
                        UCCyclone.close(byteArrayOutputStream);
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            byteArrayOutputStream = byteArrayOutputStream3;
        }
    }

    /* renamed from: a */
    public static boolean m47391a(UCMRunningInfo uCMRunningInfo) {
        if (uCMRunningInfo != null) {
            return uCMRunningInfo.coreType == 2 && C13257i.m47307a().m47310b(UCCore.OPTION_MULTI_CORE_TYPE);
        }
        return true;
    }

    /* renamed from: a */
    public static String m47382a(File file, String str) {
        return m47383a(file, str, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m47383a(java.io.File r6, java.lang.String r7, boolean r8) {
        /*
            java.io.File[] r6 = r6.listFiles()
            r0 = 0
            if (r6 == 0) goto L37
            int r1 = r6.length
            if (r1 != 0) goto Lb
            goto L37
        Lb:
            int r1 = r6.length
            r2 = 0
        Ld:
            if (r2 >= r1) goto L37
            r3 = r6[r2]
            boolean r4 = r3.isDirectory()
            if (r4 == 0) goto L25
            if (r8 == 0) goto L34
            r4 = 1
            java.lang.String r4 = m47383a(r3, r7, r4)
            boolean r5 = m47395a(r4)
            if (r5 != 0) goto L25
            return r4
        L25:
            java.lang.String r4 = r3.getName()
            boolean r4 = r4.contains(r7)
            if (r4 == 0) goto L34
            java.lang.String r6 = r3.getAbsolutePath()
            return r6
        L34:
            int r2 = r2 + 1
            goto Ld
        L37:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.utility.C13264p.m47383a(java.io.File, java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: a */
    public static synchronized List<C13194bt> m47385a(Context context, ConcurrentHashMap<String, Object> concurrentHashMap) {
        List<C13194bt> arrayList;
        C13194bt c13194btM47375a;
        try {
            arrayList = new ArrayList<>();
            C13233b.m47169a(283);
            if (!m47395a((String) concurrentHashMap.get(UCCore.OPTION_SO_FILE_PATH)) && (c13194btM47375a = m47375a(context, null, (String) concurrentHashMap.get(UCCore.OPTION_SO_FILE_PATH), (String) concurrentHashMap.get(UCCore.OPTION_RES_FILE_PATH), null)) != null) {
                arrayList.add(c13194btM47375a);
            }
            String str = (String) concurrentHashMap.get(UCCore.OPTION_UCM_KRL_DIR);
            if (!m47395a(str)) {
                arrayList = m47386a(context, new File(str), arrayList);
            }
            C13233b.m47169a(284);
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    /* renamed from: a */
    public static File m47376a(Context context, String str) throws UCSetupException {
        File dir = context.getDir("ucmsdk", 0);
        return str == null ? dir : UCCyclone.expectCreateDirFile(new File(dir, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040 A[PHI: r3
  0x0040: PHI (r3v2 java.io.File) = (r3v0 java.io.File), (r3v3 java.io.File) binds: [B:6:0x000e, B:11:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m47388a(android.content.Context r5, java.io.File r6, java.io.File r7) throws com.p125uc.webview.export.internal.setup.UCSetupException {
        /*
            boolean r0 = r6.isFile()
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 == 0) goto La
            goto L41
        La:
            boolean r0 = r6.isDirectory()
            if (r0 == 0) goto L40
            java.lang.String r0 = "flags"
            java.io.File r5 = m47376a(r5, r0)
            java.io.File r0 = new java.io.File
            java.lang.String r4 = "setup_delete"
            r0.<init>(r5, r4)
            java.io.File r5 = com.p125uc.webview.export.cyclone.UCCyclone.expectCreateDirFile(r0)
            java.lang.String r0 = r6.getAbsolutePath()
            java.lang.String r0 = com.p125uc.webview.export.cyclone.UCCyclone.getSourceHash(r0)
            java.io.File r4 = new java.io.File
            r4.<init>(r5, r0)
            java.io.File r5 = com.p125uc.webview.export.cyclone.UCCyclone.expectCreateDirFile(r4)
            java.lang.String[] r0 = r5.list()
            int r0 = r0.length
            r4 = 12
            if (r0 < r4) goto L3c
            goto L3d
        L3c:
            r3 = r5
        L3d:
            if (r3 == 0) goto L40
            goto L41
        L40:
            r1 = 0
        L41:
            if (r1 == 0) goto L73
            com.p125uc.webview.export.cyclone.UCCyclone.recursiveDelete(r6, r2, r7)
            boolean r5 = r6.exists()
            if (r5 != 0) goto L73
            if (r3 == 0) goto L73
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> L6a
            r6.<init>(r3, r5)     // Catch: java.lang.Throwable -> L6a
            boolean r5 = r6.createNewFile()     // Catch: java.lang.Throwable -> L6a
            if (r5 == 0) goto L62
            goto L73
        L62:
            java.lang.Exception r5 = new java.lang.Exception     // Catch: java.lang.Throwable -> L6a
            java.lang.String r6 = "createNewFile return false"
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L6a
            throw r5     // Catch: java.lang.Throwable -> L6a
        L6a:
            r5 = move-exception
            com.uc.webview.export.cyclone.UCKnownException r6 = new com.uc.webview.export.cyclone.UCKnownException
            r7 = 1006(0x3ee, float:1.41E-42)
            r6.<init>(r7, r5)
            throw r6
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.utility.C13264p.m47388a(android.content.Context, java.io.File, java.io.File):void");
    }

    /* renamed from: a */
    public static boolean m47392a(ConcurrentHashMap<String, Object> concurrentHashMap) {
        Boolean bool;
        a aVar;
        if (f39564c == a.NOT_INITED && concurrentHashMap != null && (bool = (Boolean) concurrentHashMap.get(UCCore.OPTION_THICK_INTEGRATION)) != null) {
            boolean zM47393a = m47393a(bool);
            synchronized (f39564c) {
                try {
                    aVar = zM47393a ? a.ENABLE : a.DISABLE;
                    f39564c = aVar;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return aVar == a.ENABLE;
        }
        return m47420f();
    }

    /* renamed from: a */
    public static String m47381a(Context context, String str, String str2) throws UCSetupException {
        File fileM47426j;
        String[] list;
        if (m47395a(str2) || (list = (fileM47426j = m47426j(str2)).list(new C13268t())) == null || list.length == 0) {
            return null;
        }
        String strM47418e = m47418e(str);
        File fileM47397b = m47397b(m47376a(context, "krlinks"), strM47418e);
        File fileM47397b2 = m47397b(m47376a(context, "krcopies"), strM47418e);
        File fileM47397b3 = m47397b(fileM47397b, C13194bt.RES_PAKS_DIR_NAME);
        File fileM47397b4 = m47397b(fileM47397b2, C13194bt.RES_PAKS_DIR_NAME);
        File[] fileArr = new File[list.length];
        File[] fileArr2 = new File[list.length];
        File[] fileArr3 = new File[list.length];
        UCElapseTime uCElapseTime = new UCElapseTime();
        int i11 = 0;
        while (i11 < list.length) {
            String str3 = list[i11];
            boolean zEndsWith = str3.endsWith("_pak_kr_uc.so");
            String strSubstring = str3.substring(3, str3.length() - 9);
            int iLastIndexOf = strSubstring.lastIndexOf(95);
            File file = fileM47397b2;
            StringBuilder sb2 = new StringBuilder();
            File file2 = fileM47397b4;
            sb2.append(strSubstring.substring(0, iLastIndexOf));
            sb2.append('.');
            sb2.append(strSubstring.substring(iLastIndexOf + 1));
            String string = sb2.toString();
            File file3 = new File(fileM47426j, str3);
            File file4 = new File(zEndsWith ? fileM47397b3 : fileM47397b, string);
            File file5 = new File(zEndsWith ? file2 : file, string);
            fileArr[i11] = file3;
            fileArr2[i11] = file4;
            fileArr3[i11] = file5;
            i11++;
            fileM47397b2 = file;
            fileM47397b4 = file2;
        }
        File file6 = fileM47397b2;
        File[] fileArrM47396a = m47396a(fileArr, fileArr2, fileArr3);
        uCElapseTime.getMilis();
        if (fileArrM47396a[0] == fileArr2[0]) {
            return fileM47397b.getAbsolutePath();
        }
        return file6.getAbsolutePath();
    }

    /* renamed from: a */
    private static C13194bt m47375a(Context context, String str, String str2, String str3, String str4) throws UCSetupException {
        String str5;
        String str6;
        String str7;
        String absolutePath;
        boolean zM47395a = m47395a(str);
        boolean zM47395a2 = m47395a(str2);
        boolean zM47395a3 = m47395a(str3);
        String absolutePath2 = null;
        if (zM47395a && !m47420f()) {
            if (zM47395a2 && zM47395a3) {
                return null;
            }
            throw new UCSetupException(3002, "No ucm dex file specified.");
        }
        if (zM47395a) {
            str5 = null;
            str6 = null;
            str7 = null;
        } else {
            File fileM47426j = m47426j(str);
            String absolutePath3 = UCCyclone.expectFile(fileM47426j, "core.jar").getAbsolutePath();
            try {
                absolutePath = UCCyclone.expectFile(fileM47426j, "sdk_shell.jar").getAbsolutePath();
            } catch (Throwable unused) {
                absolutePath = null;
            }
            try {
                absolutePath2 = UCCyclone.expectFile(fileM47426j, "browser_if.jar").getAbsolutePath();
            } catch (Throwable unused2) {
            }
            str7 = absolutePath3;
            str5 = absolutePath;
            str6 = absolutePath2;
        }
        return new UCMPackageInfo(context, "specified", str2, str3, str, str5, str6, str7, str4, false, false);
    }

    /* renamed from: a */
    private static List<C13194bt> m47386a(Context context, File file, List<C13194bt> list) throws UCSetupException {
        boolean zIsDirectory;
        List<C13194bt> arrayList = list != null ? list : new ArrayList<>();
        Log.m47245i("Utils", " listUninstalls ucmDirFile :" + file.getAbsolutePath());
        if (file.exists() && file.isDirectory()) {
            File file2 = new File(file, "sdk_shell.jar");
            File file3 = new File(file, "browser_if.jar");
            File file4 = new File(file, "core.jar");
            File file5 = new File(file, "lib");
            C13257i.m47307a().m47310b(UCCore.OPTION_USE_SDK_SETUP);
            if (m47420f()) {
                zIsDirectory = file5.isDirectory();
            } else {
                zIsDirectory = file4.exists() && (!C13257i.m47307a().m47310b(UCCore.OPTION_USE_SDK_SETUP) || file2.exists()) && file5.isDirectory();
            }
            if (zIsDirectory) {
                String[] strArr = f39562a;
                int length = strArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        break;
                    }
                    File file6 = new File(file5, strArr[i11]);
                    if (file6.isDirectory()) {
                        file5 = file6;
                        break;
                    }
                    i11++;
                }
                File file7 = new File(file, C13194bt.ASSETS_DIR);
                Log.m47245i("Utils", " listUninstalls resDirFile :" + file7.getAbsolutePath());
                if (zIsDirectory) {
                    arrayList.add(new UCMPackageInfo(context, "specified", m47401b(file5), m47401b(file7), m47401b(file), m47401b(file2), m47401b(file3), m47401b(file4), null, false, false));
                }
            }
            Log.m47245i("Utils", " listUninstalls retUCMpis size :" + arrayList.size());
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file8 : fileArrListFiles) {
                    if (file8.isDirectory()) {
                        m47386a(context, file8, arrayList);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final String m47384a(Throwable th2) {
        String className;
        if (th2 == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(th2.getMessage());
        StackTraceElement[] stackTrace = th2.getStackTrace();
        if (stackTrace != null && stackTrace.length > 0) {
            int iMin = Math.min(8, stackTrace.length);
            for (int i11 = 0; i11 < iMin; i11++) {
                StackTraceElement stackTraceElement = stackTrace[i11];
                if (i11 >= 2) {
                    className = "";
                } else {
                    className = stackTraceElement.getClassName();
                }
                int lineNumber = stackTraceElement.getLineNumber();
                sb2.append(" ");
                sb2.append(className);
                sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
                sb2.append(lineNumber);
            }
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public static File m47377a(File file) {
        for (String str : f39562a) {
            File file2 = new File(file, str);
            if (file2.isDirectory()) {
                return file2;
            }
        }
        return file;
    }
}
