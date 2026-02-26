package com.p125uc.webview.export.internal.utility;

import android.content.Context;
import android.os.Process;
import com.p125uc.webview.export.CDParamKeys;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.cyclone.UCKnownException;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IGlobalSettings;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.setup.UCSetupException;
import com.p125uc.webview.export.internal.utility.C13260l;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.util.Stack;

/* renamed from: com.uc.webview.export.internal.utility.j */
/* loaded from: classes5.dex */
public final class C13258j {

    /* renamed from: a */
    public static long f39492a = 2;

    /* renamed from: b */
    private static final String f39493b = "j";

    /* renamed from: c */
    private static long f39494c = 1;

    /* renamed from: d */
    private static long f39495d = 4;

    /* renamed from: e */
    private static long f39496e = 8;

    /* renamed from: f */
    private static long f39497f = 16;

    /* renamed from: g */
    private static String f39498g = "com.eg.android.AlipayGphone";

    /* renamed from: h */
    private static long f39499h;

    /* renamed from: i */
    private static long f39500i;

    /* renamed from: j */
    private static long f39501j;

    /* renamed from: com.uc.webview.export.internal.utility.j$a */
    public static class a {

        /* renamed from: a */
        public static long f39502a = 1;

        /* renamed from: b */
        public static long f39503b = 2;

        /* renamed from: c */
        public static long f39504c = 4;

        /* renamed from: d */
        public static long f39505d = 8;

        /* renamed from: e */
        public static long f39506e = 16;

        /* renamed from: f */
        public static long f39507f = 32;

        /* renamed from: g */
        public static long f39508g = 64;

        /* renamed from: h */
        public static long f39509h = 128;

        /* renamed from: i */
        public static long f39510i = 256;

        /* renamed from: j */
        public static long f39511j = 512;

        /* renamed from: k */
        public static long f39512k = 1024;

        /* renamed from: l */
        public static long f39513l = 2048;

        /* renamed from: m */
        public static long f39514m = 4096;

        /* renamed from: n */
        public static long f39515n = 8192;

        /* renamed from: o */
        public static long f39516o = 16384;

        /* renamed from: p */
        public static long f39517p = 32768;

        /* renamed from: q */
        public static long f39518q = 65536;

        /* renamed from: r */
        public static long f39519r = 131072;

        /* renamed from: s */
        public long f39520s = 0;

        /* renamed from: a */
        public final void m47330a(long j11) {
            this.f39520s = j11 | this.f39520s;
        }
    }

    static {
        long j11 = 1 << 1;
        f39499h = j11;
        f39500i = j11 << 1;
        f39501j = j11 << 2;
    }

    /* renamed from: a */
    public static void m47317a(String str) {
        if (C13264p.m47395a(str)) {
            return;
        }
        try {
            IGlobalSettings iGlobalSettingsM46943f = SDKFactory.m46943f();
            if (iGlobalSettingsM46943f != null) {
                iGlobalSettingsM46943f.setStringValue("LoadShareCoreHost", str);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static String m47322b(String str) {
        int iMin;
        if (C13264p.m47395a(str)) {
            return str;
        }
        try {
            String strReplaceAll = str.replaceAll("Exception", "E");
            int iIndexOf = strReplaceAll.indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER);
            int iLastIndexOf = iIndexOf >= 0 ? strReplaceAll.lastIndexOf(".", iIndexOf) : -1;
            return (iLastIndexOf < 0 || (iMin = Math.min(iLastIndexOf + 30, strReplaceAll.length())) <= iLastIndexOf) ? strReplaceAll : strReplaceAll.substring(iLastIndexOf, iMin);
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: c */
    public static File m47324c(String str) {
        return m47314a(new File(m47315a()), str);
    }

    /* renamed from: d */
    private static long m47326d(String str) {
        long j11 = 0;
        if (C13264p.m47395a(str)) {
            return 0L;
        }
        String[] strArrSplit = str.split("\\.");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            j11 += Integer.parseInt(strArrSplit[i11]);
            if (i11 < strArrSplit.length - 1) {
                j11 *= 100;
            }
        }
        return j11;
    }

    /* renamed from: e */
    public static String m47328e(Context context) {
        String[] strArr;
        int i11;
        int i12;
        int i13;
        long j11;
        String str;
        StringBuilder sb2;
        long j12 = f39499h;
        try {
            if (m47323b(context)) {
                String param = UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_SPECIAL_HOST_PKG_NAME_LIST);
                if (!C13264p.m47395a(param)) {
                    String[] strArrSplit = param.split(CDParamKeys.CD_VALUE_STRING_SPLITER);
                    Stack stack = new Stack();
                    int length = strArrSplit.length;
                    String str2 = null;
                    int i14 = 0;
                    while (i14 < length) {
                        String str3 = strArrSplit[i14];
                        if (C13264p.m47395a(str3)) {
                            strArr = strArrSplit;
                            i11 = length;
                            i12 = i14;
                        } else {
                            File fileM47324c = m47324c(str3);
                            if (fileM47324c.exists()) {
                                File[] fileArrListFiles = fileM47324c.listFiles();
                                if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                                    strArr = strArrSplit;
                                    i11 = length;
                                    i12 = i14;
                                    Log.m47241d(f39493b, ".getSdcardShareCoreDecFilePath " + fileM47324c.getAbsolutePath() + " empty.");
                                } else {
                                    int length2 = fileArrListFiles.length;
                                    int i15 = 0;
                                    while (i15 < length2) {
                                        File file = fileArrListFiles[i15];
                                        String str4 = f39493b;
                                        String[] strArr2 = strArrSplit;
                                        int i16 = length;
                                        Log.m47241d(str4, ".getSdcardShareCoreDecFilePath coreFile: " + file.getAbsolutePath());
                                        String strM47316a = m47316a(context, file, UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_UCM_VERSIONS), null);
                                        if (C13264p.m47395a(strM47316a)) {
                                            Log.m47241d(str4, ".getSdcardShareCoreDecFilePath version is empty.");
                                        } else if (C13271w.m47430a(file.getAbsolutePath(), context)) {
                                            Log.m47241d(str4, ".getSdcardShareCoreDecFilePath " + file.getAbsolutePath() + " once shared.");
                                            IWaStat.WaStat.stat(IWaStat.SHARE_CORE_SKIP_ONCE_VERIFY_CORE_FILE);
                                        } else {
                                            i13 = i14;
                                            Log.m47241d(str4, ".getSdcardShareCoreDecFilePath version : " + strM47316a);
                                            if (m47312a(str2, strM47316a) < 0) {
                                                stack.push(file);
                                                str2 = strM47316a;
                                            }
                                            i15++;
                                            strArrSplit = strArr2;
                                            length = i16;
                                            i14 = i13;
                                        }
                                        i13 = i14;
                                        i15++;
                                        strArrSplit = strArr2;
                                        length = i16;
                                        i14 = i13;
                                    }
                                }
                            } else {
                                Log.m47241d(f39493b, ".getSdcardShareCoreDecFilePath " + fileM47324c.getAbsolutePath() + " not exists.");
                            }
                            strArr = strArrSplit;
                            i11 = length;
                            i12 = i14;
                        }
                        i14 = i12 + 1;
                        strArrSplit = strArr;
                        length = i11;
                    }
                    while (!stack.empty()) {
                        File file2 = (File) stack.pop();
                        if (UCCyclone.detectZipByFileType(file2.getAbsolutePath()) && !m47319a(file2) && !C13260l.m47331a(file2.getAbsolutePath(), context, context, new C13260l.b("sc_cvsv"))) {
                            Log.m47241d(f39493b, ".getSdcardShareCoreDecFilePath verifySignature failure!");
                        }
                        C13271w.m47429a(file2.getAbsolutePath(), context, true);
                        return file2.getAbsolutePath();
                    }
                    return null;
                }
                j11 = f39501j;
                str = f39493b;
                Log.m47241d(str, ".getSdcardShareCoreDecFilePath CDKeys.CD_KEY_SHARE_CORE_HOST_PKG_NAME_LIST配置为空");
                IWaStat.WaStat.stat(IWaStat.SHARE_CORE_GET_CORE_DEC_FILE_PATH, Long.toString(j11));
                sb2 = new StringBuilder(".getSdcardShareCoreDecFilePath fStat: ");
            } else {
                str = f39493b;
                Log.m47241d(str, ".getSdcardShareCoreDecFilePath Sdcard配置及权限校验失败");
                j11 = f39500i;
                IWaStat.WaStat.stat(IWaStat.SHARE_CORE_GET_CORE_DEC_FILE_PATH, Long.toString(j11));
                sb2 = new StringBuilder(".getSdcardShareCoreDecFilePath fStat: ");
            }
            sb2.append(j11);
            Log.m47241d(str, sb2.toString());
            return null;
        } catch (Throwable th2) {
            try {
                String str5 = f39493b;
                Log.m47242d(str5, ".getSdcardShareCoreDecFilePath", th2);
                IWaStat.WaStat.stat(IWaStat.SHARE_CORE_GET_CORE_DEC_FILE_PATH, Long.toString(j12));
                Log.m47241d(str5, ".getSdcardShareCoreDecFilePath fStat: " + j12);
                return null;
            } finally {
                IWaStat.WaStat.stat(IWaStat.SHARE_CORE_GET_CORE_DEC_FILE_PATH, Long.toString(j12));
                Log.m47241d(f39493b, ".getSdcardShareCoreDecFilePath fStat: " + j12);
            }
        }
    }

    /* renamed from: f */
    public static void m47329f(Context context) throws UCSetupException {
        String strM47327d = m47327d(context);
        File fileM47376a = C13264p.m47376a(context, "decompresses2");
        File file = new File(strM47327d);
        String str = f39493b;
        Log.m47241d(str, ".deleteShareCoreDecompressDir decRootDir:" + fileM47376a);
        Log.m47241d(str, ".deleteShareCoreDecompressDir scDecDir:" + file);
        int i11 = 5;
        File file2 = file;
        while (true) {
            String str2 = f39493b;
            Log.m47241d(str2, ".deleteShareCoreDecompressDir scParentDir:" + file);
            if (file.getAbsolutePath().equals(fileM47376a.getAbsolutePath())) {
                Log.m47241d(str2, ".deleteShareCoreDecompressDir delete share core decompress dir.");
                IWaStat.WaStat.stat(IWaStat.SHARE_CORE_DELETE_DEC_DIR);
                UCCyclone.recursiveDelete(file2, false, null);
                return;
            } else {
                File parentFile = file2.getParentFile();
                i11--;
                if (i11 <= 0) {
                    return;
                }
                file2 = file;
                file = parentFile;
            }
        }
    }

    /* renamed from: c */
    public static boolean m47325c(Context context) {
        return f39498g.equals(context.getPackageName());
    }

    /* renamed from: a */
    private static boolean m47320a(String str, String str2, a aVar) {
        if (C13264p.m47395a(str) || C13264p.m47395a(str2)) {
            if (aVar != null) {
                aVar.m47330a(a.f39504c);
            }
            return false;
        }
        for (String str3 : str.split(CDParamKeys.CD_VALUE_STRING_SPLITER)) {
            if (str2.equals(str3) || str2.matches(str3)) {
                return true;
            }
        }
        if (aVar != null) {
            IWaStat.WaStat.stat(IWaStat.SHARE_CORE_SDK_VERSION_CHECK_FAILURE);
        }
        if (aVar != null) {
            aVar.m47330a(a.f39505d);
        }
        return false;
    }

    /* renamed from: d */
    public static String m47327d(Context context) {
        String strM47382a;
        try {
            File[] fileArrListFiles = C13264p.m47376a(context, "decompresses2").listFiles();
            if (fileArrListFiles.length == 0) {
                return null;
            }
            int length = fileArrListFiles.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    strM47382a = null;
                    break;
                }
                File file = fileArrListFiles[i11];
                if (file.isDirectory()) {
                    strM47382a = C13264p.m47382a(file, "sdk_shell");
                    if (C13264p.m47395a(strM47382a)) {
                        continue;
                    } else {
                        if (!C13264p.m47395a(C13264p.m47382a(file, UCCyclone.DecFileOrign.DecFileOrignFlag + UCCyclone.DecFileOrign.Sdcard_Share_Core))) {
                            break;
                        }
                    }
                }
                i11++;
            }
            if (C13264p.m47395a(strM47382a)) {
                return null;
            }
            return new File(strM47382a).getParent();
        } catch (Throwable th2) {
            Log.m47242d(f39493b, ".getLocationDecDir ", th2);
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m47323b(Context context) {
        return m47313a(context) == f39492a;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0089 A[Catch: all -> 0x008f, TryCatch #4 {all -> 0x008f, blocks: (B:18:0x006d, B:20:0x0073, B:22:0x0089, B:26:0x0094, B:27:0x0099), top: B:62:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0094 A[Catch: all -> 0x008f, TryCatch #4 {all -> 0x008f, blocks: (B:18:0x006d, B:20:0x0073, B:22:0x0089, B:26:0x0094, B:27:0x0099), top: B:62:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a1 A[LOOP:0: B:55:0x003a->B:30:0x00a1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b0 A[Catch: all -> 0x00ac, TryCatch #3 {all -> 0x00ac, blocks: (B:33:0x00a6, B:37:0x00b0, B:39:0x00b7), top: B:60:0x00a6, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b7 A[Catch: all -> 0x00ac, TRY_LEAVE, TryCatch #3 {all -> 0x00ac, blocks: (B:33:0x00a6, B:37:0x00b0, B:39:0x00b7), top: B:60:0x00a6, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cd A[Catch: all -> 0x0018, TRY_LEAVE, TryCatch #2 {all -> 0x0018, blocks: (B:3:0x0003, B:6:0x0012, B:9:0x001b, B:10:0x002d, B:28:0x009d, B:45:0x00cd, B:42:0x00c7, B:43:0x00ca, B:33:0x00a6, B:37:0x00b0, B:39:0x00b7), top: B:59:0x0003, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0073 A[EDGE_INSN: B:64:0x0073->B:20:0x0073 BREAK  A[LOOP:0: B:55:0x003a->B:30:0x00a1], SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String m47321b(android.content.Context r9, java.io.File r10, com.p125uc.webview.export.internal.utility.C13258j.a r11) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.utility.C13258j.m47321b(android.content.Context, java.io.File, com.uc.webview.export.internal.utility.j$a):java.lang.String");
    }

    /* renamed from: a */
    private static int m47312a(String str, String str2) {
        long jM47326d = m47326d(str);
        long jM47326d2 = m47326d(str2);
        if (jM47326d > jM47326d2) {
            return 1;
        }
        return jM47326d == jM47326d2 ? 0 : -1;
    }

    /* renamed from: a */
    public static long m47313a(Context context) {
        long j11 = f39492a;
        try {
            String param = UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_COMMONALITY_TARGET_FPATH);
            if (C13264p.m47395a(param)) {
                return f39495d;
            }
            if (context.getPackageManager().checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", context.getPackageName()) != 0) {
                return f39496e;
            }
            File file = new File(param, "uws");
            UCCyclone.expectCreateDirFile(file);
            return !file.exists() ? f39497f : j11;
        } catch (Throwable th2) {
            Log.m47242d(f39493b, ".sdcardAuthority", th2);
            return j11;
        }
    }

    /* renamed from: a */
    public static String m47315a() {
        return new File(UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_COMMONALITY_TARGET_FPATH), "uws").getAbsolutePath();
    }

    /* renamed from: a */
    public static File m47314a(File file, String str) {
        return C13264p.m47397b(file, C13264p.m47418e(str));
    }

    /* renamed from: a */
    public static boolean m47319a(File file) {
        return file.getAbsolutePath().contains("uws") && file.getAbsolutePath().contains(C13264p.m47418e(f39498g));
    }

    /* renamed from: a */
    public static boolean m47318a(Context context, File file, a aVar) {
        return C13260l.m47332a(file.getAbsolutePath(), context, context, new C13260l.b("sc_cvsv"), aVar);
    }

    /* renamed from: a */
    public static String m47316a(Context context, File file, String str, a aVar) {
        Throwable th2;
        File file2;
        Log.m47241d(f39493b, ".getLegalVersionsFromCoreCompressFile " + file.getAbsolutePath() + AVFSCacheConstants.COMMA_SEP + str);
        File file3 = null;
        while (true) {
            try {
                file2 = new File(context.getCacheDir(), "temp_dec_core_" + Process.myPid() + "_" + Process.myTid() + "_" + String.valueOf(System.currentTimeMillis()));
                try {
                    if (!file2.exists()) {
                        break;
                    }
                    file3 = file2;
                } catch (Throwable th3) {
                    th2 = th3;
                    file3 = file2;
                    try {
                        Log.m47242d(f39493b, ".getLegalVersionsFromCoreCompressFile", th2);
                        if (aVar != null) {
                            aVar.m47330a(a.f39502a);
                        }
                        if (aVar != null) {
                            IWaStat.WaStat.stat(IWaStat.SHARE_CORE_SDK_VERSION_DEC_CORE_FILE_EXCEPTION);
                        }
                        if (aVar != null) {
                            IWaStat.WaStat.stat(IWaStat.SHARE_CORE_SDK_VERSION_DEC_CORE_FILE_EXCEPTION_VALUE, m47322b(th2.toString()));
                        }
                        if (file3 != null) {
                            UCCyclone.recursiveDelete(file3, false, null);
                        }
                        return null;
                    } finally {
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
        }
        UCCyclone.expectCreateDirFile(file2);
        UCCyclone.decompress(!UCCyclone.detectZipByFileType(file.getAbsolutePath()), context, file.getAbsolutePath(), file2.getAbsolutePath(), "sdk_shell", new C13259k());
        if (aVar != null) {
            IWaStat.WaStat.stat(IWaStat.SHARE_CORE_SDK_VERSION_DEC_CORE_FILE_SUCCESS);
        }
        if (aVar != null) {
            aVar.m47330a(a.f39518q);
        }
        String strM47321b = m47321b(context, file2, aVar);
        if (!C13264p.m47395a(strM47321b)) {
            if (aVar != null) {
                IWaStat.WaStat.stat(IWaStat.SHARE_CORE_SDK_VERSION_VALUE, strM47321b);
            }
            Log.m47241d(f39493b, ".getLegalVersionsFromCoreDir ucmVersion: " + strM47321b + " of " + file2.getAbsolutePath());
            if (m47320a(str, strM47321b, aVar)) {
                String strM47382a = C13264p.m47382a(file2, "sdk_shell");
                if (!m47318a(context, new File(strM47382a), aVar)) {
                    if (aVar != null) {
                        aVar.m47330a(a.f39507f);
                    }
                    throw new UCKnownException(8005, String.format("[%s] verify failure.", strM47382a));
                }
            }
            UCCyclone.recursiveDelete(file2, false, null);
            return strM47321b;
        }
        if (aVar != null) {
            aVar.m47330a(a.f39503b);
        }
        strM47321b = null;
        UCCyclone.recursiveDelete(file2, false, null);
        return strM47321b;
    }
}
