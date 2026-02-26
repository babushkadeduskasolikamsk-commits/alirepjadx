package com.p125uc.webview.export.internal.p126cd;

import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.utility.C13262n;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.uc.webview.export.internal.cd.a */
/* loaded from: classes5.dex */
public final class C13141a {

    /* renamed from: a */
    private static Map<String, String> f39052a;

    /* renamed from: b */
    private static String f39053b;

    /* renamed from: a */
    public static void m46970a(String str) {
        int iIndexOf;
        int iIndexOf2;
        if (str != null && !str.startsWith("JSON_CMD") && (iIndexOf2 = str.indexOf("JSON_CMD")) != -1) {
            str = str.substring(iIndexOf2);
        }
        if (!C13264p.m47395a(str) && str.startsWith("JSON_CMD")) {
            a.m46974a(str);
        }
        if (str != null && !str.startsWith("JSON_CD") && (iIndexOf = str.indexOf("JSON_CD")) != -1) {
            str = str.substring(iIndexOf);
        }
        if (!C13264p.m47395a(str) && str.startsWith("JSON_CD")) {
            str.contains("pub_key");
        }
        f39053b = str;
    }

    /* renamed from: b */
    public static String m46971b(String str) {
        return a.m46975b(str);
    }

    /* renamed from: c */
    public static Boolean m46972c(String str) {
        Map<String, String> map = f39052a;
        String str2 = map == null ? null : map.get(str);
        return Boolean.valueOf(str2 == null ? true : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(str2));
    }

    /* renamed from: com.uc.webview.export.internal.cd.a$a */
    public static class a {

        /* renamed from: a */
        private static String f39054a = "InnerImpl";

        /* renamed from: b */
        private static Object f39055b = new Object();

        /* renamed from: c */
        private static String f39056c = null;

        /* renamed from: d */
        private static Map<String, String> f39057d = null;

        /* renamed from: e */
        private static boolean f39058e = false;

        /* renamed from: a */
        public static void m46974a(String str) {
            if (str.startsWith("JSON_CMD")) {
                synchronized (f39055b) {
                    f39056c = str.substring(8);
                    f39057d = null;
                    f39058e = false;
                }
                try {
                    C13262n.m47368a(new RunnableC13142b());
                } catch (Exception e11) {
                    Log.m47244e(f39054a, "parser", e11);
                }
            }
        }

        /* renamed from: b */
        public static String m46975b(String str) {
            Map<String, String> map;
            m46973a();
            if (f39056c == null || f39057d == null) {
                return null;
            }
            synchronized (f39055b) {
                try {
                    if (f39056c == null || (map = f39057d) == null) {
                        return null;
                    }
                    return map.get(str);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
        /* renamed from: a */
        public static void m46973a() {
            if (f39056c == null || f39057d != null || f39058e) {
                return;
            }
            synchronized (f39055b) {
                if (f39056c != null && f39057d == null && !f39058e) {
                    boolean z11 = 1;
                    try {
                        try {
                            try {
                                Log.m47241d(f39054a, ".parser sCD : " + f39056c);
                                IWaStat.WaStat.stat(IWaStat.CD_JOSN_CMD_PARSR_COUNT);
                                HashMap map = new HashMap();
                                JSONObject jSONObject = new JSONObject(f39056c);
                                Iterator<String> itKeys = jSONObject.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    String string = jSONObject.get(next).toString();
                                    Log.m47241d(f39054a, ".parser key : " + next + " value: " + string);
                                    map.put(next, string);
                                }
                                f39057d = map;
                                IWaStat.WaStat.stat(IWaStat.CD_JOSN_CMD_PARSR_SUCCESS);
                            } catch (JSONException e11) {
                                Log.m47241d(f39054a, ".parser cd exception org.json.JSONException " + e11);
                                Log.m47241d(f39054a, ".parser faulure!!");
                                f39058e = true;
                                z11 = IWaStat.CD_JOSN_CMD_PARSR_FAILUE;
                                IWaStat.WaStat.stat(IWaStat.CD_JOSN_CMD_PARSR_FAILUE);
                            } catch (Throwable th2) {
                                Log.m47241d(f39054a, ".parser cd exception java.lang.Throwable " + th2);
                                Log.m47241d(f39054a, ".parser faulure!!");
                                f39058e = true;
                                z11 = IWaStat.CD_JOSN_CMD_PARSR_FAILUE;
                                IWaStat.WaStat.stat(IWaStat.CD_JOSN_CMD_PARSR_FAILUE);
                            }
                        } catch (ClassCastException e12) {
                            Log.m47241d(f39054a, ".parser cd exception java.lang.ClassCastException " + e12);
                            Log.m47241d(f39054a, ".parser faulure!!");
                            f39058e = true;
                            z11 = IWaStat.CD_JOSN_CMD_PARSR_FAILUE;
                            IWaStat.WaStat.stat(IWaStat.CD_JOSN_CMD_PARSR_FAILUE);
                        }
                    } catch (Throwable th3) {
                        Log.m47241d(f39054a, ".parser faulure!!");
                        f39058e = z11;
                        IWaStat.WaStat.stat(IWaStat.CD_JOSN_CMD_PARSR_FAILUE);
                        throw th3;
                    }
                }
            }
        }
    }
}
