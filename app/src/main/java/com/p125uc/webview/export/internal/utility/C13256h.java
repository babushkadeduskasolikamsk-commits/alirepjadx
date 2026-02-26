package com.p125uc.webview.export.internal.utility;

import android.content.Context;
import com.p125uc.webview.export.cyclone.UCKnownException;
import com.p125uc.webview.export.internal.setup.UCSetupException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.uc.webview.export.internal.utility.h */
/* loaded from: classes5.dex */
public final class C13256h {

    /* renamed from: a */
    private static ConcurrentHashMap<ClassLoader, a> f39483a = new ConcurrentHashMap<>();

    /* renamed from: com.uc.webview.export.internal.utility.h$a */
    public static class a {

        /* renamed from: a */
        public String f39484a;

        /* renamed from: b */
        public String f39485b;

        /* renamed from: c */
        public String f39486c;

        /* renamed from: d */
        public String[][] f39487d;

        /* renamed from: e */
        public String[][] f39488e;

        private a() {
        }

        public final String toString() {
            return "coreVersion:" + this.f39484a + ", ucmVersion:" + this.f39485b + ", supportSdkMinVersion:" + this.f39486c;
        }
    }

    /* renamed from: a */
    public static String m47300a(ClassLoader classLoader) {
        a aVar = f39483a.get(classLoader);
        return aVar != null ? aVar.f39484a : (String) m47299a(classLoader, "com.uc.webview.browser.shell.Build", "CORE_VERSION");
    }

    /* renamed from: b */
    public static String m47302b(ClassLoader classLoader) {
        a aVar = f39483a.get(classLoader);
        return aVar != null ? aVar.f39485b : (String) m47299a(classLoader, "com.uc.webview.browser.shell.Build$Version", "NAME");
    }

    /* renamed from: c */
    public static String m47303c(ClassLoader classLoader) {
        a aVar = f39483a.get(classLoader);
        return aVar != null ? aVar.f39486c : (String) m47299a(classLoader, "com.uc.webview.browser.shell.Build$Version", "SUPPORT_SDK_MIN");
    }

    /* renamed from: d */
    public static String[][] m47304d(ClassLoader classLoader) {
        a aVar = f39483a.get(classLoader);
        return aVar != null ? aVar.f39487d : (String[][]) m47299a(classLoader, "com.uc.webview.browser.shell.NativeLibraries", "LIBRARIES");
    }

    /* renamed from: e */
    public static String[][] m47305e(ClassLoader classLoader) {
        a aVar = f39483a.get(classLoader);
        return aVar != null ? aVar.f39488e : (String[][]) m47299a(classLoader, "com.uc.webview.browser.shell.PakAssets", "ASSETS");
    }

    /* renamed from: f */
    public static String[] m47306f(ClassLoader classLoader) {
        String str;
        try {
            ArrayList arrayList = new ArrayList();
            for (String[] strArr : m47304d(classLoader)) {
                if (strArr != null && (str = strArr[0]) != null) {
                    arrayList.add(str);
                }
            }
            return (String[]) arrayList.toArray(new String[arrayList.size()]);
        } catch (Exception e11) {
            Log.m47242d("SdkShellUtils", "getCoreSoList failed", e11);
            return null;
        }
    }

    /* renamed from: a */
    public static void m47301a(UCMPackageInfo uCMPackageInfo, Context context, ClassLoader classLoader, ConcurrentHashMap<String, Object> concurrentHashMap) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Method method;
        Object[] objArr;
        int iIndexOf;
        try {
            Class<?> cls = Class.forName("com.uc.webview.browser.shell.SdkAuthentication", true, classLoader);
            int iM47410c = 0;
            try {
                try {
                    method = cls.getMethod("tryLoadUCCore", Context.class, UCMPackageInfo.class, HashMap.class);
                    HashMap map = new HashMap(concurrentHashMap.size());
                    map.putAll(concurrentHashMap);
                    objArr = new Object[]{context, uCMPackageInfo, map};
                } catch (NoSuchMethodException unused) {
                    method = cls.getMethod("tryLoadUCCore", Context.class, UCMPackageInfo.class);
                    objArr = new Object[]{context, uCMPackageInfo};
                }
                try {
                    if (C13264p.m47405b((Boolean) ReflectionUtil.invoke((Object) null, cls, method, objArr))) {
                        throw new UCSetupException(4017, "tryLoadUCCore return false.");
                    }
                } catch (UCKnownException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    String message = th2.getMessage();
                    if (message != null && (iIndexOf = message.indexOf("9")) == 0) {
                        try {
                            iM47410c = C13264p.m47410c(message.substring(iIndexOf, iIndexOf + 4));
                        } catch (Exception unused2) {
                        }
                    }
                    if (iM47410c >= 9000) {
                        throw new UCSetupException(iM47410c, th2);
                    }
                    throw new UCSetupException(4016, th2);
                }
            } catch (NoSuchMethodException e12) {
                throw new UCSetupException(4015, e12);
            }
        } catch (ClassNotFoundException e13) {
            throw new UCSetupException(4014, e13);
        }
    }

    /* renamed from: a */
    private static Object m47299a(ClassLoader classLoader, String str, String str2) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = Class.forName(str, true, classLoader).getDeclaredField(str2);
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception e11) {
            Log.m47242d("SdkShellUtils", "getValue failed, loader:" + classLoader, e11);
            return null;
        }
    }
}
