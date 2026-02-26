package com.p125uc.webview.export.internal.utility;

import android.os.Bundle;
import com.p125uc.webview.export.cyclone.Log;
import com.p125uc.webview.export.extension.UCCore;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.uc.webview.export.internal.utility.d */
/* loaded from: classes5.dex */
public final class C13252d {

    /* renamed from: a */
    private static Class f39464a;

    /* renamed from: b */
    private static Object f39465b;

    /* renamed from: c */
    private static Method f39466c;

    /* renamed from: d */
    private static Method f39467d;

    /* renamed from: com.uc.webview.export.internal.utility.d$a */
    public static class a {

        /* renamed from: c */
        Throwable f39470c;

        /* renamed from: a */
        boolean f39468a = true;

        /* renamed from: b */
        boolean f39469b = false;

        /* renamed from: d */
        ArrayList<String> f39471d = new ArrayList<>(9);

        /* renamed from: e */
        ArrayList<String> f39472e = new ArrayList<>(5);

        public a(String str, Throwable th2) {
            m47281a("k_ct", UCCore.EVENT_EXCEPTION);
            m47281a("k_ac", str);
            this.f39470c = th2;
        }

        /* renamed from: a */
        public final a m47281a(String str, String str2) {
            this.f39471d.add(str + ": " + str2);
            return this;
        }

        /* renamed from: b */
        public final a m47282b(String str, String str2) {
            this.f39472e.add(str + ":\n" + str2);
            return this;
        }
    }

    /* renamed from: a */
    public static void m47278a(String str, String str2) {
        Method methodM47279b;
        try {
            Object objM47276a = m47276a();
            if (objM47276a == null || (methodM47279b = m47279b()) == null) {
                return;
            }
            if (!str.startsWith("uc")) {
                str = "uc_" + str;
            }
            methodM47279b.invoke(objM47276a, str, str2);
            Log.m46909d("CrashSdkUtils", "addHeaderInfo " + str + "=" + str2);
        } catch (Throwable th2) {
            Log.m46916w("CrashSdkUtils", "addHeaderInfo failed", th2);
        }
    }

    /* renamed from: b */
    private static synchronized Method m47279b() throws Exception {
        try {
            if (f39466c == null) {
                f39466c = ReflectionUtil.getMethod(f39464a, "addHeaderInfo", String.class, String.class);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f39466c;
    }

    /* renamed from: c */
    private static synchronized Method m47280c() throws Exception {
        try {
            if (f39467d == null) {
                f39467d = ReflectionUtil.getMethod(f39464a, "generateCustomLog", StringBuffer.class, String.class, Bundle.class);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f39467d;
    }

    /* renamed from: a */
    public static void m47277a(a aVar) {
        Method methodM47280c;
        try {
            Object objM47276a = m47276a();
            if (objM47276a == null || (methodM47280c = m47280c()) == null) {
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            Iterator<String> it = aVar.f39471d.iterator();
            while (it.hasNext()) {
                stringBuffer.append(it.next());
                stringBuffer.append("\n");
            }
            stringBuffer.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\nException message:\nBack traces starts.\n");
            stringBuffer.append(Log.getStackTraceString(aVar.f39470c));
            stringBuffer.append("Back traces ends.\n");
            Iterator<String> it2 = aVar.f39472e.iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                stringBuffer.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
                stringBuffer.append(next);
                stringBuffer.append("\n");
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("mAddLogcat", aVar.f39468a);
            bundle.putBoolean("mUploadNow", aVar.f39469b);
            bundle.putBoolean("mAddThreadsDump", true);
            bundle.putBoolean("mAddBuildId", true);
            methodM47280c.invoke(objM47276a, stringBuffer, UCCore.EVENT_EXCEPTION, bundle);
            Log.m46909d("CrashSdkUtils", "generateCustomeLogInfo size:" + stringBuffer.length());
        } catch (Throwable th2) {
            Log.rInfo("CrashSdkUtils", "generateCustomeLogInfo failed", th2);
        }
    }

    /* renamed from: a */
    private static synchronized Object m47276a() throws Exception {
        try {
            if (f39465b == null) {
                if (f39464a == null) {
                    f39464a = Class.forName("com.uc.crashsdk.export.CrashApi");
                }
                f39465b = ReflectionUtil.invoke((Class<?>) f39464a, "getInstance", (Class[]) null, (Object[]) null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f39465b;
    }
}
