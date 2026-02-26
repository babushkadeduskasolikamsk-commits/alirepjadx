package com.p125uc.webview.export.internal.utility;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Pair;
import com.adjust.sdk.Constants;
import com.alibaba.wireless.security.SecExceptionCode;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.setup.C13153af;
import com.p125uc.webview.export.internal.setup.C13194bt;
import com.p125uc.webview.export.internal.setup.C13209h;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.KotlinVersion;
import org.json.JSONException;
import org.json.JSONObject;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.uc.webview.export.internal.utility.m */
/* loaded from: classes5.dex */
public class C13261m {

    /* renamed from: a */
    public static String f39522a = "lastucm";

    /* renamed from: b */
    public static String f39523b = "SO_DIR_PATH";

    /* renamed from: c */
    public static String f39524c = "RES_DIR_PATH";

    /* renamed from: d */
    public static String f39525d = "DATA_DIR_PATH";

    /* renamed from: e */
    public static String f39526e = "BUILD.TIME";

    /* renamed from: f */
    public static String f39527f = "aarch";

    /* renamed from: g */
    public static String f39528g = "COREIMPL_FILE_PATH";

    /* renamed from: h */
    public static String f39529h = "COREIMPL_ODEX_DIR_PATH";

    /* renamed from: i */
    public static boolean f39530i = true;

    /* renamed from: j */
    public static String f39531j = "quickpath";

    /* renamed from: k */
    public static String f39532k = "PKG_NAME";

    /* renamed from: l */
    public static boolean f39533l = true;

    /* renamed from: n */
    static C13194bt f39535n;

    /* renamed from: m */
    public static final int[] f39534m = {SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR, 147, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, 241, 101, 198, 215, SecExceptionCode.SEC_ERROR_INIT_PACKAGE_NULL_ERROR};

    /* renamed from: o */
    static a f39536o = a.NUndefined;

    /* renamed from: p */
    static Object f39537p = new Object();

    /* renamed from: com.uc.webview.export.internal.utility.m$a */
    public enum a {
        NUndefined,
        NDisable,
        NNoFile,
        NEmptyFile,
        NEmptyLast,
        NNewZip,
        NNewDex,
        NNewLib,
        NNewKrl,
        NNewUrl,
        NBadLast,
        NExceptions,
        YLastOK,
        NEmptyJSON,
        NMisMatchVersion,
        NNoLastWebViewFlag,
        NDiffArch
    }

    /* renamed from: a */
    public static void m47348a(C13194bt c13194bt, ConcurrentHashMap<String, Object> concurrentHashMap) {
        if (c13194bt == null) {
            new Exception("info should not be null").printStackTrace();
            return;
        }
        if (concurrentHashMap.get(UCCore.OPTION_DEX_FILE_PATH) != null) {
            c13194bt.setInitInfo(UCCore.OPTION_DEX_FILE_PATH, (String) concurrentHashMap.get(UCCore.OPTION_DEX_FILE_PATH));
        }
        if (concurrentHashMap.get(UCCore.OPTION_SO_FILE_PATH) != null) {
            c13194bt.setInitInfo(UCCore.OPTION_SO_FILE_PATH, (String) concurrentHashMap.get(UCCore.OPTION_SO_FILE_PATH));
        }
        if (concurrentHashMap.get(UCCore.OPTION_RES_FILE_PATH) != null) {
            c13194bt.setInitInfo(UCCore.OPTION_RES_FILE_PATH, (String) concurrentHashMap.get(UCCore.OPTION_RES_FILE_PATH));
        }
        if (concurrentHashMap.get(UCCore.OPTION_UCM_ZIP_FILE) != null) {
            c13194bt.setInitInfo(UCCore.OPTION_UCM_ZIP_FILE, (String) concurrentHashMap.get(UCCore.OPTION_UCM_ZIP_FILE));
        }
        if (concurrentHashMap.get(UCCore.OPTION_UCM_LIB_DIR) != null) {
            c13194bt.setInitInfo(UCCore.OPTION_UCM_LIB_DIR, (String) concurrentHashMap.get(UCCore.OPTION_UCM_LIB_DIR));
        }
        if (concurrentHashMap.get(UCCore.OPTION_UCM_UPD_URL) != null) {
            c13194bt.setInitInfo(UCCore.OPTION_UCM_UPD_URL, (String) concurrentHashMap.get(UCCore.OPTION_UCM_UPD_URL));
        }
        if (concurrentHashMap.get(UCCore.OPTION_UCM_KRL_DIR) != null) {
            c13194bt.setInitInfo(UCCore.OPTION_UCM_KRL_DIR, (String) concurrentHashMap.get(UCCore.OPTION_UCM_KRL_DIR));
        }
    }

    /* renamed from: b */
    public static String m47356b(Context context) {
        return new File(context.getDir("ucmsdk", 0), f39522a).getAbsolutePath();
    }

    /* renamed from: c */
    public static void m47362c(Context context) {
        if (context == null) {
            return;
        }
        m47341a(context, m47356b(context));
    }

    /* renamed from: d */
    public static void m47365d(Context context) {
        try {
            new File(m47356b(context)).delete();
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private static JSONObject m47357b(String str) {
        if (C13264p.m47395a(str)) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static boolean m47363c() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 23) {
            return Process.is64Bit();
        }
        try {
            Object objInvoke = ClassLoader.class.getDeclaredMethod("findLibrary", String.class).invoke(C13261m.class.getClassLoader(), "art");
            if (objInvoke != null) {
                return ((String) objInvoke).contains("lib64");
            }
        } catch (Exception unused) {
        }
        String property = System.getProperty("os.arch");
        if (property != null) {
            property.contains("64");
        }
        return false;
    }

    /* renamed from: b */
    private static byte[] m47361b(byte[] bArr, int[] iArr) {
        if (bArr.length >= 2 && iArr != null && iArr.length == 8) {
            int length = bArr.length;
            int i11 = length - 2;
            try {
                byte[] bArr2 = new byte[i11];
                byte b11 = 0;
                for (int i12 = 0; i12 < i11; i12++) {
                    byte b12 = (byte) (bArr[i12] ^ iArr[i12 % 8]);
                    bArr2[i12] = b12;
                    b11 = (byte) (b11 ^ b12);
                }
                if (bArr[i11] == ((byte) ((iArr[0] ^ b11) & KotlinVersion.MAX_COMPONENT_VALUE)) && bArr[length - 1] == ((byte) ((iArr[1] ^ b11) & KotlinVersion.MAX_COMPONENT_VALUE))) {
                    return bArr2;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x01b8  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m47364c(android.content.Context r20, p315j$.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r21) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.utility.C13261m.m47364c(android.content.Context, j$.util.concurrent.ConcurrentHashMap):boolean");
    }

    /* renamed from: b */
    private static byte[] m47360b(String str, boolean z11) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[(int) file.length()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            return z11 ? m47361b(bArr, f39534m) : bArr;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m47358b() {
        C13194bt c13194bt = f39535n;
        return c13194bt != null && c13194bt.isFromDisk;
    }

    /* renamed from: b */
    public static boolean m47359b(Context context, ConcurrentHashMap<String, Object> concurrentHashMap) {
        if (!C13153af.m47022b()) {
            a aVar = a.NDisable;
            m47350a(aVar);
            if (f39530i) {
                Log.m47241d(f39531j, "willReuseOldCore false. rz=" + aVar);
            }
            return false;
        }
        if (!C13209h.m47106a(context)) {
            if (f39530i) {
                Log.m47241d(f39531j, "willReuseOldCore false. no lastwebview flag");
            }
            m47350a(a.NNoLastWebViewFlag);
            return false;
        }
        a aVar2 = f39536o;
        a aVar3 = a.YLastOK;
        if (aVar2.equals(aVar3)) {
            if (!f39530i) {
                return true;
            }
            Log.m47241d(f39531j, "willReuseOldCore true. rz=okincache");
            return true;
        }
        if (!f39536o.equals(aVar3) && !f39536o.equals(a.NUndefined)) {
            if (f39530i) {
                Log.m47241d(f39531j, "willReuseOldCore false. rz=" + f39536o);
            }
            return false;
        }
        boolean zM47364c = m47364c(context, concurrentHashMap);
        C13257i.m47307a().m47309a("gk_quick_path", Boolean.valueOf(zM47364c));
        return zM47364c;
    }

    /* renamed from: a */
    public static void m47349a(C13194bt c13194bt, String str) {
        C13233b.m47169a(324);
        if (c13194bt == null) {
            new Exception("info should not be null").printStackTrace();
            return;
        }
        if (f39530i) {
            Log.m47241d("quickpath", "saveInfoToJsonFile path=" + str + ",isFromDisk=" + c13194bt.isFromDisk);
        }
        if (c13194bt.isFromDisk) {
            return;
        }
        try {
            m47353a(m47346a(c13194bt).toString(), str, f39533l);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        C13233b.m47169a(325);
    }

    /* renamed from: a */
    private static JSONObject m47346a(C13194bt c13194bt) {
        JSONObject jSONObject = new JSONObject();
        try {
            m47351a(jSONObject, UCCore.OPTION_DEX_FILE_PATH, c13194bt.getInitInfo(UCCore.OPTION_DEX_FILE_PATH));
            m47351a(jSONObject, UCCore.OPTION_SO_FILE_PATH, c13194bt.getInitInfo(UCCore.OPTION_SO_FILE_PATH));
            m47351a(jSONObject, UCCore.OPTION_RES_FILE_PATH, c13194bt.getInitInfo(UCCore.OPTION_RES_FILE_PATH));
            m47351a(jSONObject, UCCore.OPTION_UCM_ZIP_FILE, c13194bt.getInitInfo(UCCore.OPTION_UCM_ZIP_FILE));
            m47351a(jSONObject, UCCore.OPTION_UCM_LIB_DIR, c13194bt.getInitInfo(UCCore.OPTION_UCM_LIB_DIR));
            m47351a(jSONObject, UCCore.OPTION_UCM_UPD_URL, c13194bt.getInitInfo(UCCore.OPTION_UCM_UPD_URL));
            m47351a(jSONObject, UCCore.OPTION_UCM_KRL_DIR, c13194bt.getInitInfo(UCCore.OPTION_UCM_KRL_DIR));
            m47351a(jSONObject, f39532k, c13194bt.pkgName);
            m47351a(jSONObject, f39523b, c13194bt.soDirPath);
            m47351a(jSONObject, f39524c, c13194bt.resDirPath);
            m47351a(jSONObject, f39525d, c13194bt.dataDir);
            m47351a(jSONObject, f39526e, com.p125uc.webview.export.Build.TIME);
            Pair<String, String> pair = c13194bt.coreImplModule;
            if (pair != null) {
                m47351a(jSONObject, f39528g, (String) pair.first);
            }
            m47351a(jSONObject, f39527f, m47363c() ? "1" : "0");
            return jSONObject;
        } catch (Exception e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: a */
    public static String m47343a(Context context) {
        String strM47356b = m47356b(context);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("path=");
        sb2.append(strM47356b);
        sb2.append("\ncontent=");
        if (new File(strM47356b).exists()) {
            sb2.append(m47344a(strM47356b, f39533l));
        } else {
            sb2.append("[Not Exists]");
        }
        return sb2.toString();
    }

    /* renamed from: a */
    private static C13194bt m47341a(Context context, String str) {
        C13194bt c13194bt = f39535n;
        if (c13194bt != null) {
            return c13194bt;
        }
        synchronized (f39537p) {
            try {
                C13233b.m47169a(322);
                C13194bt c13194bt2 = f39535n;
                if (c13194bt2 != null) {
                    return c13194bt2;
                }
                JSONObject jSONObjectM47347a = m47347a(str);
                if (jSONObjectM47347a == null) {
                    m47350a(a.NEmptyJSON);
                    return null;
                }
                C13194bt c13194btM47342a = m47342a(context, jSONObjectM47347a);
                f39535n = c13194btM47342a;
                if (c13194btM47342a == null) {
                    m47350a(a.NEmptyLast);
                }
                return f39535n;
            } finally {
                C13233b.m47169a(323);
            }
        }
    }

    /* renamed from: a */
    private static JSONObject m47347a(String str) {
        if (!new File(str).exists()) {
            m47350a(a.NNoFile);
            return null;
        }
        try {
            String strM47344a = m47344a(str, f39533l);
            if (strM47344a == null) {
                m47350a(a.NEmptyFile);
                return null;
            }
            C13233b.m47169a(513);
            JSONObject jSONObjectM47357b = m47357b(strM47344a);
            C13233b.m47169a(514);
            return jSONObjectM47357b;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static String m47345a(JSONObject jSONObject, String str) {
        try {
            return jSONObject.getString(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static void m47351a(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (str2 == null || str == null) {
            return;
        }
        try {
            jSONObject.put(str, str2);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    private static C13194bt m47342a(Context context, JSONObject jSONObject) {
        UCMPackageInfo uCMPackageInfo;
        UCMPackageInfo uCMPackageInfo2 = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            C13233b.m47169a(512);
            uCMPackageInfo = new UCMPackageInfo(context, m47345a(jSONObject, f39532k), m47345a(jSONObject, f39523b), m47345a(jSONObject, f39524c), m47345a(jSONObject, f39525d), null, null, m47345a(jSONObject, f39528g), null, false, true);
        } catch (Exception e11) {
            e = e11;
        }
        try {
            if (m47345a(jSONObject, f39526e) != null) {
                String str = f39526e;
                uCMPackageInfo.setInitInfo(str, m47345a(jSONObject, str));
            }
            if (m47345a(jSONObject, UCCore.OPTION_DEX_FILE_PATH) != null) {
                uCMPackageInfo.setInitInfo(UCCore.OPTION_DEX_FILE_PATH, m47345a(jSONObject, UCCore.OPTION_DEX_FILE_PATH));
            }
            if (m47345a(jSONObject, UCCore.OPTION_SO_FILE_PATH) != null) {
                uCMPackageInfo.setInitInfo(UCCore.OPTION_SO_FILE_PATH, m47345a(jSONObject, UCCore.OPTION_SO_FILE_PATH));
            }
            if (m47345a(jSONObject, UCCore.OPTION_RES_FILE_PATH) != null) {
                uCMPackageInfo.setInitInfo(UCCore.OPTION_RES_FILE_PATH, m47345a(jSONObject, UCCore.OPTION_RES_FILE_PATH));
            }
            if (m47345a(jSONObject, UCCore.OPTION_UCM_ZIP_FILE) != null) {
                uCMPackageInfo.setInitInfo(UCCore.OPTION_UCM_ZIP_FILE, m47345a(jSONObject, UCCore.OPTION_UCM_ZIP_FILE));
            }
            if (m47345a(jSONObject, UCCore.OPTION_UCM_LIB_DIR) != null) {
                uCMPackageInfo.setInitInfo(UCCore.OPTION_UCM_LIB_DIR, m47345a(jSONObject, UCCore.OPTION_UCM_LIB_DIR));
            }
            if (m47345a(jSONObject, UCCore.OPTION_UCM_UPD_URL) != null) {
                uCMPackageInfo.setInitInfo(UCCore.OPTION_UCM_UPD_URL, m47345a(jSONObject, UCCore.OPTION_UCM_UPD_URL));
            }
            if (m47345a(jSONObject, UCCore.OPTION_UCM_KRL_DIR) != null) {
                uCMPackageInfo.setInitInfo(UCCore.OPTION_UCM_KRL_DIR, m47345a(jSONObject, UCCore.OPTION_UCM_KRL_DIR));
            }
            if (m47345a(jSONObject, f39527f) != null) {
                String str2 = f39527f;
                uCMPackageInfo.setInitInfo(str2, m47345a(jSONObject, str2));
            }
            uCMPackageInfo.isFromDisk = true;
            C13233b.m47169a(515);
            return uCMPackageInfo;
        } catch (Exception e12) {
            e = e12;
            uCMPackageInfo2 = uCMPackageInfo;
            e.printStackTrace();
            return uCMPackageInfo2;
        }
    }

    /* renamed from: a */
    private static byte[] m47355a(byte[] bArr, int[] iArr) {
        byte[] bArr2 = null;
        if (bArr != null && iArr != null && iArr.length == 8) {
            int length = bArr.length;
            try {
                bArr2 = new byte[length + 2];
                byte b11 = 0;
                for (int i11 = 0; i11 < length; i11++) {
                    byte b12 = bArr[i11];
                    bArr2[i11] = (byte) (iArr[i11 % 8] ^ b12);
                    b11 = (byte) (b11 ^ b12);
                }
                bArr2[length] = (byte) (iArr[0] ^ b11);
                bArr2[length + 1] = (byte) (iArr[1] ^ b11);
            } catch (Exception unused) {
            }
        }
        return bArr2;
    }

    /* renamed from: a */
    private static boolean m47353a(String str, String str2, boolean z11) {
        if (f39530i) {
            Log.m47241d(f39531j, "saveStringToFile str=" + str);
        }
        try {
            m47354a(str.getBytes(Constants.ENCODING), str2, z11);
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return true;
        }
    }

    /* renamed from: a */
    private static String m47344a(String str, boolean z11) {
        byte[] bArrM47360b = m47360b(str, z11);
        if (bArrM47360b == null) {
            return null;
        }
        try {
            return new String(bArrM47360b, Constants.ENCODING);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static boolean m47354a(byte[] bArr, String str, boolean z11) throws IOException {
        try {
            File file = new File(str);
            File file2 = new File(file.getParent());
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            if (z11) {
                bArr = m47355a(bArr, f39534m);
            }
            fileOutputStream.write(bArr);
            fileOutputStream.close();
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static C13194bt m47340a() {
        return f39535n;
    }

    /* renamed from: a */
    public static boolean m47352a(Context context, ConcurrentHashMap<String, Object> concurrentHashMap) {
        if (context == null) {
            return true;
        }
        try {
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (!C13153af.m47022b()) {
            return true;
        }
        if (!f39536o.equals(a.YLastOK) && !f39536o.equals(a.NUndefined)) {
            return true;
        }
        if (f39535n == null) {
            f39535n = m47341a(context, m47356b(context));
        }
        C13194bt c13194bt = f39535n;
        if (c13194bt == null) {
            return true;
        }
        String initInfo = c13194bt.getInitInfo(UCCore.OPTION_UCM_UPD_URL);
        String str = (String) concurrentHashMap.get(UCCore.OPTION_UCM_UPD_URL);
        if (str != null) {
            return !str.equals(initInfo);
        }
        return false;
    }

    /* renamed from: a */
    private static void m47350a(a aVar) {
        f39536o = aVar;
        if (f39530i) {
            Log.m47241d(f39531j, "statQuickPathStatus st=" + aVar);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(aVar.ordinal());
        C13233b.m47171a(SecExceptionCode.SEC_ERROR_DYN_STORE_INVALID_PARAM, sb2.toString());
    }
}
