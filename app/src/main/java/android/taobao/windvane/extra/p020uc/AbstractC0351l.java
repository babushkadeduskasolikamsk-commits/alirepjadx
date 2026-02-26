package android.taobao.windvane.extra.p020uc;

import android.os.Build;
import android.os.Process;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import p202f.C14319a;
import p235g0.AbstractC14671l;

/* renamed from: android.taobao.windvane.extra.uc.l */
/* loaded from: classes3.dex */
public abstract class AbstractC0351l {

    /* renamed from: a */
    public static String f913a;

    /* renamed from: b */
    public static String f914b;

    /* renamed from: c */
    public static String[] f915c;

    /* renamed from: d */
    public static String f916d;

    /* renamed from: e */
    public static String[] f917e;

    /* renamed from: f */
    public static String f918f;

    /* renamed from: a */
    public static void m1059a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public static String m1060b(String str) throws IOException {
        InputStreamReader inputStreamReader;
        FileInputStream fileInputStream;
        BufferedReader bufferedReader;
        try {
            fileInputStream = new FileInputStream(new File("/system/build.prop"));
            try {
                inputStreamReader = new InputStreamReader(fileInputStream);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            if (line.contains(str)) {
                                String[] strArrSplit = line.split("=");
                                if (strArrSplit.length == 2 && strArrSplit[0].trim().equals(str)) {
                                    return strArrSplit[1].trim();
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                th.printStackTrace();
                                return null;
                            } finally {
                                m1059a(bufferedReader);
                                m1059a(inputStreamReader);
                                m1059a(fileInputStream);
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                }
            } catch (Throwable th4) {
                th = th4;
                inputStreamReader = null;
                bufferedReader = null;
            }
        } catch (Throwable th5) {
            th = th5;
            inputStreamReader = null;
            fileInputStream = null;
            bufferedReader = null;
        }
    }

    /* renamed from: c */
    public static boolean m1061c() {
        if (Build.VERSION.SDK_INT < 23) {
            return m1063e();
        }
        boolean zIs64Bit = Process.is64Bit();
        AbstractC14671l.m51727i("WVUCUtils", "is 64 bit = [" + zIs64Bit + "]");
        return zIs64Bit;
    }

    /* renamed from: d */
    public static boolean m1062d() {
        String[] strArr = Build.SUPPORTED_ABIS;
        String str = strArr.length > 0 ? strArr[0] : null;
        return str != null && str.contains("arm64");
    }

    /* renamed from: e */
    public static boolean m1063e() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objInvoke = ClassLoader.class.getDeclaredMethod("findLibrary", String.class).invoke(C14319a.f42267y.getClassLoader(), "art");
            if (objInvoke != null) {
                return ((String) objInvoke).contains("lib64");
            }
            return false;
        } catch (Exception unused) {
            return m1062d();
        }
    }

    /* renamed from: f */
    public static boolean m1064f(String str) {
        String str2;
        String strM1060b;
        String str3;
        if (f918f == null) {
            f918f = System.getProperty("os.arch");
        }
        String str4 = f918f;
        if (str4 != null && str4.toLowerCase().contains(str)) {
            return true;
        }
        if (f913a == null) {
            try {
                f913a = Build.CPU_ABI;
                f914b = Build.CPU_ABI2;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        String str5 = f913a;
        if (str5 != null && str5.toLowerCase().contains(str)) {
            return true;
        }
        if (f915c == null) {
            try {
                f915c = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        String[] strArr = f915c;
        if (strArr != null && strArr.length > 0 && (str3 = strArr[0]) != null && str3.toLowerCase().contains(str)) {
            return true;
        }
        if (f916d == null) {
            f916d = m1060b("ro.product.cpu.abi");
        }
        String str6 = f916d;
        if (str6 != null && str6.toLowerCase().contains(str)) {
            return true;
        }
        if (f917e == null && (strM1060b = m1060b("ro.product.cpu.abilist")) != null && strM1060b.length() != 0) {
            f917e = strM1060b.split(",");
        }
        String[] strArr2 = f917e;
        return strArr2 != null && strArr2.length > 0 && (str2 = strArr2[0]) != null && str2.toLowerCase().contains(str);
    }
}
