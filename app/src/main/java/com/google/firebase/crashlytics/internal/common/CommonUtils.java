package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Debug;
import android.os.StatFs;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import kotlin.UByte;
import t30.C21734g;

/* loaded from: classes.dex */
public abstract class CommonUtils {

    /* renamed from: a */
    public static final char[] f36194a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.firebase.crashlytics.internal.common.CommonUtils$Architecture, still in use, count: 1, list:
  (r0v0 com.google.firebase.crashlytics.internal.common.CommonUtils$Architecture) from 0x0084: INVOKE (r5v5 java.util.HashMap), ("x86"), (r0v0 com.google.firebase.crashlytics.internal.common.CommonUtils$Architecture) INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)] (LINE:133)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Architecture {
        X86_32,
        X86_64,
        ARM_UNKNOWN,
        PPC,
        PPC64,
        ARMV6,
        ARMV7,
        UNKNOWN,
        ARMV7S,
        ARM64;

        private static final Map<String, Architecture> matcher;

        static {
            HashMap map = new HashMap(4);
            matcher = map;
            map.put("armeabi-v7a", new Architecture());
            map.put("armeabi", new Architecture());
            map.put("arm64-v8a", new Architecture());
            map.put("x86", new Architecture());
        }

        private Architecture() {
        }

        public static Architecture getValue() {
            String str = Build.CPU_ABI;
            if (TextUtils.isEmpty(str)) {
                C21734g.m69545f().m69553i("Architecture#getValue()::Build.CPU_ABI returned null or empty");
                return UNKNOWN;
            }
            Architecture architecture = matcher.get(str.toLowerCase(Locale.US));
            return architecture == null ? UNKNOWN : architecture;
        }

        public static Architecture valueOf(String str) {
            return (Architecture) Enum.valueOf(Architecture.class, str);
        }

        public static Architecture[] values() {
            return (Architecture[]) $VALUES.clone();
        }
    }

    /* renamed from: A */
    public static String m43114A(String str) {
        return m43134s(str, "SHA-1");
    }

    /* renamed from: B */
    public static String m43115B(InputStream inputStream) {
        Scanner scannerUseDelimiter = new Scanner(inputStream).useDelimiter("\\A");
        try {
            String next = scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
            scannerUseDelimiter.close();
            return next;
        } catch (Throwable th2) {
            if (scannerUseDelimiter != null) {
                try {
                    scannerUseDelimiter.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: a */
    public static long m43116a(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    /* renamed from: b */
    public static synchronized long m43117b(Context context) {
        ActivityManager.MemoryInfo memoryInfo;
        memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    /* renamed from: c */
    public static long m43118c(String str) {
        long blockSize = new StatFs(str).getBlockSize();
        return (r0.getBlockCount() * blockSize) - (blockSize * r0.getAvailableBlocks());
    }

    /* renamed from: d */
    public static boolean m43119d(Context context) {
        if (!m43120e(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return true;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    /* renamed from: e */
    public static boolean m43120e(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    /* renamed from: f */
    public static void m43121f(Closeable closeable, String str) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e11) {
                C21734g.m69545f().m69550e(str, e11);
            }
        }
    }

    /* renamed from: g */
    public static void m43122g(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: h */
    public static String m43123h(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                if (str != null) {
                    arrayList.add(str.replace("-", "").toLowerCase(Locale.US));
                }
            }
            Collections.sort(arrayList);
            StringBuilder sb2 = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb2.append((String) it.next());
            }
            String string = sb2.toString();
            if (string.length() > 0) {
                return m43114A(string);
            }
        }
        return null;
    }

    /* renamed from: i */
    public static boolean m43124i(Context context, String str, boolean z11) {
        Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            int iM43131p = m43131p(context, str, "bool");
            if (iM43131p > 0) {
                return resources.getBoolean(iM43131p);
            }
            int iM43131p2 = m43131p(context, str, "string");
            if (iM43131p2 > 0) {
                return Boolean.parseBoolean(context.getString(iM43131p2));
            }
        }
        return z11;
    }

    /* renamed from: j */
    public static List m43125j(Context context) {
        ArrayList arrayList = new ArrayList();
        int iM43131p = m43131p(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int iM43131p2 = m43131p(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int iM43131p3 = m43131p(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (iM43131p == 0 || iM43131p2 == 0 || iM43131p3 == 0) {
            C21734g.m69545f().m69547b(String.format("Could not find resources: %d %d %d", Integer.valueOf(iM43131p), Integer.valueOf(iM43131p2), Integer.valueOf(iM43131p3)));
            return arrayList;
        }
        String[] stringArray = context.getResources().getStringArray(iM43131p);
        String[] stringArray2 = context.getResources().getStringArray(iM43131p2);
        String[] stringArray3 = context.getResources().getStringArray(iM43131p3);
        if (stringArray.length != stringArray3.length || stringArray2.length != stringArray3.length) {
            C21734g.m69545f().m69547b(String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length)));
            return arrayList;
        }
        for (int i11 = 0; i11 < stringArray3.length; i11++) {
            arrayList.add(new C11993f(stringArray[i11], stringArray2[i11], stringArray3[i11]));
        }
        return arrayList;
    }

    /* renamed from: k */
    public static int m43126k() {
        return Architecture.getValue().ordinal();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* renamed from: l */
    public static int m43127l() {
        boolean zM43139x = m43139x();
        ?? r02 = zM43139x;
        if (m43140y()) {
            r02 = (zM43139x ? 1 : 0) | 2;
        }
        return m43138w() ? r02 | 4 : r02;
    }

    /* renamed from: m */
    public static String m43128m(Context context) {
        int iM43131p = m43131p(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (iM43131p == 0) {
            iM43131p = m43131p(context, "com.crashlytics.android.build_id", "string");
        }
        if (iM43131p != 0) {
            return context.getResources().getString(iM43131p);
        }
        return null;
    }

    /* renamed from: n */
    public static boolean m43129n(Context context) {
        return (m43139x() || ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) == null) ? false : true;
    }

    /* renamed from: o */
    public static String m43130o(Context context) throws Resources.NotFoundException {
        int i11 = context.getApplicationContext().getApplicationInfo().icon;
        if (i11 <= 0) {
            return context.getPackageName();
        }
        try {
            String resourcePackageName = context.getResources().getResourcePackageName(i11);
            return ConstantDeviceInfo.APP_PLATFORM.equals(resourcePackageName) ? context.getPackageName() : resourcePackageName;
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    /* renamed from: p */
    public static int m43131p(Context context, String str, String str2) {
        return context.getResources().getIdentifier(str, str2, m43130o(context));
    }

    /* renamed from: q */
    public static SharedPreferences m43132q(Context context) {
        return context.getSharedPreferences("com.google.firebase.crashlytics", 0);
    }

    /* renamed from: r */
    public static String m43133r(Context context) {
        int iM43131p = m43131p(context, "com.google.firebase.crashlytics.version_control_info", "string");
        if (iM43131p == 0) {
            return null;
        }
        return context.getResources().getString(iM43131p);
    }

    /* renamed from: s */
    public static String m43134s(String str, String str2) {
        return m43135t(str.getBytes(), str2);
    }

    /* renamed from: t */
    public static String m43135t(byte[] bArr, String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return m43136u(messageDigest.digest());
        } catch (NoSuchAlgorithmException e11) {
            C21734g.m69545f().m69550e("Could not create hashing algorithm: " + str + ", returning empty string.", e11);
            return "";
        }
    }

    /* renamed from: u */
    public static String m43136u(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i11 = 0; i11 < bArr.length; i11++) {
            byte b11 = bArr[i11];
            int i12 = b11 & UByte.MAX_VALUE;
            int i13 = i11 * 2;
            char[] cArr2 = f36194a;
            cArr[i13] = cArr2[i12 >>> 4];
            cArr[i13 + 1] = cArr2[b11 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: v */
    public static boolean m43137v(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    /* renamed from: w */
    public static boolean m43138w() {
        return Debug.isDebuggerConnected() || Debug.waitingForDebugger();
    }

    /* renamed from: x */
    public static boolean m43139x() {
        if (Build.PRODUCT.contains("sdk")) {
            return true;
        }
        String str = Build.HARDWARE;
        return str.contains("goldfish") || str.contains("ranchu");
    }

    /* renamed from: y */
    public static boolean m43140y() {
        boolean zM43139x = m43139x();
        String str = Build.TAGS;
        if ((zM43139x || str == null || !str.contains("test-keys")) && !new File("/system/app/Superuser.apk").exists()) {
            return !zM43139x && new File("/system/xbin/su").exists();
        }
        return true;
    }

    /* renamed from: z */
    public static boolean m43141z(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }
}
