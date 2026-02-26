package com.alibaba.wireless.security.framework.utils;

import android.content.Context;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: com.alibaba.wireless.security.framework.utils.e */
/* loaded from: classes.dex */
public class C4552e {

    /* renamed from: a */
    private static String[] f16498a = {"armeabi", "armeabi-v7a", "x86", "arm64-v8a", "x86_64"};

    /* renamed from: b */
    private static boolean f16499b = true;

    /* renamed from: c */
    private static boolean f16500c = false;

    /* renamed from: d */
    private static boolean f16501d = true;

    /* renamed from: e */
    private static boolean f16502e = false;

    /* renamed from: f */
    private static boolean f16503f = true;

    /* renamed from: g */
    private static boolean f16504g = false;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        r4 = r2.processName;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        if (r4 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        return r4;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m19105a(android.content.Context r4) {
        /*
            java.lang.String r0 = ""
            int r1 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L2d
            if (r4 == 0) goto L2d
            java.lang.String r2 = "activity"
            java.lang.Object r4 = r4.getSystemService(r2)     // Catch: java.lang.Throwable -> L2d
            android.app.ActivityManager r4 = (android.app.ActivityManager) r4     // Catch: java.lang.Throwable -> L2d
            java.util.List r4 = r4.getRunningAppProcesses()     // Catch: java.lang.Throwable -> L2d
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L2d
        L18:
            boolean r2 = r4.hasNext()     // Catch: java.lang.Throwable -> L2d
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r4.next()     // Catch: java.lang.Throwable -> L2d
            android.app.ActivityManager$RunningAppProcessInfo r2 = (android.app.ActivityManager.RunningAppProcessInfo) r2     // Catch: java.lang.Throwable -> L2d
            int r3 = r2.pid     // Catch: java.lang.Throwable -> L2d
            if (r3 != r1) goto L18
            java.lang.String r4 = r2.processName     // Catch: java.lang.Throwable -> L2d
            if (r4 == 0) goto L2d
            return r4
        L2d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.utils.C4552e.m19105a(android.content.Context):java.lang.String");
    }

    /* renamed from: b */
    public static boolean m19111b(Context context) {
        if (f16503f) {
            try {
                String strM19105a = m19105a(context);
                String packageName = context.getPackageName();
                if ("com.ali.money.shield".equals(packageName)) {
                    packageName = packageName + ":fore";
                }
                f16504g = strM19105a.equals(packageName);
                f16503f = false;
            } catch (Exception unused) {
            }
        }
        return f16504g;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m19112c(android.content.Context r2) {
        /*
            boolean r0 = com.alibaba.wireless.security.framework.utils.C4552e.f16499b
            if (r0 == 0) goto L26
            android.content.pm.PackageManager r0 = r2.getPackageManager()
            r1 = 0
            java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.Throwable -> L21
            android.content.pm.PackageInfo r2 = r0.getPackageInfo(r2, r1)     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L21
            android.content.pm.ApplicationInfo r2 = r2.applicationInfo     // Catch: java.lang.Throwable -> L21
            int r2 = r2.flags     // Catch: java.lang.Throwable -> L21
            r0 = r2 & 1
            if (r0 == 0) goto L21
            r2 = r2 & 128(0x80, float:1.8E-43)
            if (r2 != 0) goto L21
            r2 = 1
            goto L22
        L21:
            r2 = 0
        L22:
            com.alibaba.wireless.security.framework.utils.C4552e.f16500c = r2
            com.alibaba.wireless.security.framework.utils.C4552e.f16499b = r1
        L26:
            boolean r2 = com.alibaba.wireless.security.framework.utils.C4552e.f16500c
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.utils.C4552e.m19112c(android.content.Context):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m19113d(android.content.Context r2) {
        /*
            boolean r0 = com.alibaba.wireless.security.framework.utils.C4552e.f16501d
            if (r0 == 0) goto L22
            android.content.pm.PackageManager r0 = r2.getPackageManager()
            r1 = 0
            java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.Throwable -> L1d
            android.content.pm.PackageInfo r2 = r0.getPackageInfo(r2, r1)     // Catch: java.lang.Throwable -> L1d
            if (r2 == 0) goto L1d
            android.content.pm.ApplicationInfo r2 = r2.applicationInfo     // Catch: java.lang.Throwable -> L1d
            int r2 = r2.flags     // Catch: java.lang.Throwable -> L1d
            r2 = r2 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L1d
            r2 = 1
            goto L1e
        L1d:
            r2 = 0
        L1e:
            com.alibaba.wireless.security.framework.utils.C4552e.f16502e = r2
            com.alibaba.wireless.security.framework.utils.C4552e.f16501d = r1
        L22:
            boolean r2 = com.alibaba.wireless.security.framework.utils.C4552e.f16502e
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.utils.C4552e.m19113d(android.content.Context):boolean");
    }

    /* renamed from: a */
    public static String m19106a(ClassLoader classLoader, String str) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (classLoader == null || str == null || "".equals(str)) {
            return null;
        }
        String strM19107a = m19107a(classLoader, str, true);
        return strM19107a == null ? m19107a(classLoader, str, false) : strM19107a;
    }

    /* renamed from: a */
    private static String m19107a(ClassLoader classLoader, String str, boolean z11) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (classLoader == null) {
            return null;
        }
        try {
            Method method = z11 ? classLoader.getClass().getMethod("findLibrary", String.class) : classLoader.getClass().getDeclaredMethod("findLibrary", String.class);
            if (method == null) {
                return null;
            }
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            Object objInvoke = method.invoke(classLoader, str);
            if (objInvoke != null && (objInvoke instanceof String)) {
                return (String) objInvoke;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m19108a() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* renamed from: a */
    public static boolean m19109a(String str, String str2, File file) throws Throwable {
        boolean zM19110a;
        ZipFile zipFile;
        boolean z11 = false;
        z11 = false;
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(str);
                try {
                    try {
                        zM19110a = false;
                        for (String str3 : f16498a) {
                            try {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("lib");
                                String str4 = File.separator;
                                sb2.append(str4);
                                sb2.append(str3);
                                sb2.append(str4);
                                sb2.append(str2);
                                ZipEntry entry = zipFile.getEntry(sb2.toString());
                                if (entry != null && entry.getSize() != 0 && C4548a.m19089a(entry.getName())) {
                                    zM19110a = m19110a(zipFile, entry, file);
                                }
                            } catch (IOException e11) {
                                e = e11;
                                z11 = zM19110a;
                                zipFile2 = zipFile;
                                FLOG.m19082w("", e);
                                if (zipFile2 == null) {
                                    return z11;
                                }
                                zM19110a = z11;
                                zipFile = zipFile2;
                                zipFile.close();
                                return zM19110a;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        zipFile2 = zipFile;
                        if (zipFile2 != null) {
                            try {
                                zipFile2.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException e12) {
                    e = e12;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e13) {
            e = e13;
        }
        try {
            zipFile.close();
        } catch (IOException unused2) {
        }
        return zM19110a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.io.FileOutputStream] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m19110a(java.util.zip.ZipFile r9, java.util.zip.ZipEntry r10, java.io.File r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.utils.C4552e.m19110a(java.util.zip.ZipFile, java.util.zip.ZipEntry, java.io.File):boolean");
    }
}
