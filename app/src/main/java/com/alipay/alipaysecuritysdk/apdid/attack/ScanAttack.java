package com.alipay.alipaysecuritysdk.apdid.attack;

import android.content.Context;
import android.util.Base64;
import com.alipay.alipaysecuritysdk.apdid.attack.C8224b;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: classes.dex */
public class ScanAttack {
    public static int CHECK_ALL = -1;
    public static int CHECK_DEBUG = 2;
    public static int CHECK_HOOK = 1;
    public static int CHECK_VIRTUAL = 4;
    public static int MODE_DETAIL = 1;
    public static int MODE_SIMPLE;
    private static volatile ScanAttack mInstance;

    private ScanAttack() {
    }

    public static boolean cy1(Context context) {
        return scanPackage(context, new String(Base64.decode("Y29tLnNhdXJpay5zdWJzdHJhdGU=", 2)));
    }

    public static boolean cy2(Context context) throws Exception {
        context.getFilesDir();
        try {
            throw new Exception("凸一_一凸");
        } catch (Exception e11) {
            e11.getMessage();
            boolean z11 = false;
            int i11 = 0;
            for (StackTraceElement stackTraceElement : e11.getStackTrace()) {
                if (stackTraceElement.getClassName().equals(new String(Base64.decode("Y29tLmFuZHJvaWQuaW50ZXJuYWwub3MuWnlnb3RlSW5pdA==", 2))) && (i11 = i11 + 1) == 2) {
                    z11 = true;
                }
                if (stackTraceElement.getClassName().equals(new String(Base64.decode("Y29tLnNhdXJpay5zdWJzdHJhdGUuTVMkMg==", 2))) && stackTraceElement.getMethodName().equals(new String(Base64.decode("aW52b2tlZA==", 2)))) {
                    z11 = true;
                }
            }
            return z11;
        }
    }

    public static boolean cy3(Context context) throws ClassNotFoundException {
        Class<?> clsLoadClass;
        context.getFilesDir();
        try {
            clsLoadClass = ClassLoader.getSystemClassLoader().loadClass(new String(Base64.decode("Y29tLnNhdXJpay5zdWJzdHJhdGUuU3Vic3RyYXRlQ2xhc3NMb2FkZXI=", 2)));
        } catch (Exception unused) {
            clsLoadClass = null;
        }
        return clsLoadClass != null;
    }

    public static ScanAttack getInstance() {
        if (mInstance == null) {
            synchronized (ScanAttack.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new ScanAttack();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public static JSONArray methodToNative() {
        C8223a c8223a = new C8223a(2);
        for (C8224b.a aVar : C8224b.f25324a) {
            try {
                if (Modifier.isNative(Class.forName(aVar.f25326b).getMethod(aVar.f25327c, aVar.f25328d).getModifiers())) {
                    c8223a.m30940a("native", aVar.f25326b + "#" + aVar.f25327c);
                }
            } catch (Exception e11) {
                C8256b.m31039a("SEC_SDK-tool", e11);
            }
        }
        return c8223a.m30939a();
    }

    public static boolean scanPackage(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).packageName.equals(str);
        } catch (Exception e11) {
            e11.getMessage();
            return false;
        }
    }

    public static String vir1(Context context) {
        try {
            String str = new String(Base64.decode("L2RhdGEvZGF0YS8=", 2));
            String str2 = new String(Base64.decode("L2RhdGEvdXNlci8=", 2));
            String packageName = context.getPackageName();
            String absolutePath = context.getFilesDir().getAbsolutePath();
            if (absolutePath.startsWith(str2) && !absolutePath.substring(absolutePath.indexOf(47, str2.length()) + 1).startsWith(packageName)) {
                absolutePath = "^^^" + absolutePath;
            }
            if (!absolutePath.startsWith(str) || absolutePath.substring(str.length()).startsWith(packageName)) {
                return absolutePath;
            }
            return "^^^" + absolutePath;
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-tool", e11);
            return "";
        }
    }

    public static boolean xp1(Context context) {
        return scanPackage(context, new String(Base64.decode("ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5pbnN0YWxsZXI=", 2)));
    }

    public static boolean xp2(Context context) throws Exception {
        context.getFilesDir();
        try {
            throw new Exception("凸一_一凸");
        } catch (Exception e11) {
            e11.getMessage();
            boolean z11 = false;
            for (StackTraceElement stackTraceElement : e11.getStackTrace()) {
                if (stackTraceElement.getClassName().equals(new String(Base64.decode("ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5YcG9zZWRCcmlkZ2U=", 2))) && stackTraceElement.getMethodName().equals(new String(Base64.decode("bWFpbg==", 2)))) {
                    z11 = true;
                }
                if (stackTraceElement.getClassName().equals(new String(Base64.decode("ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5YcG9zZWRCcmlkZ2U=", 2))) && stackTraceElement.getMethodName().equals(new String(Base64.decode("aGFuZGxlSG9va2VkTWV0aG9k", 2)))) {
                    z11 = true;
                }
            }
            return z11;
        }
    }

    public static String xp3(Context context) throws NoSuchFieldException, SecurityException {
        context.getFilesDir();
        try {
            Field declaredField = ClassLoader.getSystemClassLoader().loadClass(new String(Base64.decode("ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5YcG9zZWRIZWxwZXJz", 2))).getDeclaredField(new String(Base64.decode("ZmllbGRDYWNoZQ==", 2)));
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(null);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(map.keySet());
            return new JSONArray((Collection) arrayList).toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String xp4(Context context) throws NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException {
        int i11;
        JSONArray jSONArrayM30939a;
        JSONArray jSONArrayMethodToNative;
        context.getFilesDir();
        C8223a c8223a = new C8223a(1);
        try {
            Field declaredField = ClassLoader.getSystemClassLoader().loadClass(new String(Base64.decode("ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5YcG9zZWRCcmlkZ2U=", 2))).getDeclaredField(new String(Base64.decode("c0hvb2tlZE1ldGhvZENhbGxiYWNrcw==", 2)));
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(null);
            Class<?> clsLoadClass = ClassLoader.getSystemClassLoader().loadClass(new String(Base64.decode("ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5YcG9zZWRCcmlkZ2UkQ29weU9uV3JpdGVTb3J0ZWRTZXQ=", 2)));
            Method declaredMethod = clsLoadClass.getDeclaredMethod(new String(Base64.decode("Z2V0U25hcHNob3Q=", 2)), null);
            Iterator it = map.entrySet().iterator();
            while (true) {
                i11 = 0;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                Member member = (Member) entry.getKey();
                Object value = entry.getValue();
                String strM30941a = C8224b.m30941a(member.toString());
                if (!"".equals(strM30941a) && clsLoadClass.isInstance(value)) {
                    Object[] objArr = (Object[]) declaredMethod.invoke(value, null);
                    int length = objArr.length;
                    while (i11 < length) {
                        String[] strArrSplit = objArr[i11].getClass().getClassLoader().toString().split("\"");
                        if (strArrSplit.length > 1) {
                            c8223a.m30940a(strArrSplit.length > 1 ? strArrSplit[1] : "", strM30941a);
                        }
                        i11++;
                    }
                }
            }
            jSONArrayM30939a = c8223a.m30939a();
            jSONArrayMethodToNative = methodToNative();
        } catch (Exception unused) {
        }
        if (jSONArrayM30939a == null) {
            if (jSONArrayMethodToNative != null) {
                return jSONArrayMethodToNative.toString();
            }
            return null;
        }
        if (jSONArrayMethodToNative != null) {
            while (i11 < jSONArrayMethodToNative.length()) {
                jSONArrayM30939a.put(jSONArrayMethodToNative.getJSONObject(i11));
                i11++;
            }
        }
        return jSONArrayM30939a.toString();
    }
}
