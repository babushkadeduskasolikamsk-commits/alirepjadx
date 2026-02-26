package com.alipay.alipaysecuritysdk.apdid.p095e;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.p102b.C8253b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.e.e */
/* loaded from: classes.dex */
public final class C8236e {

    /* renamed from: a */
    private static Map<String, String> f25345a;

    /* renamed from: b */
    private static final String[] f25346b = {"AD1", "AD2", "AD3", "AD8", "AD9", "AD10", "AD11", "AD12", "AD14", "AD15", "AD16", "AD18", "AD20", "AD23", "AD24", "AD27", "AD28", "AD29", "AD30", "AD31", "AD34", "AA1", "AA2", "AA3", "AA4", "AC4", "AC10", "AE1", "AE2", "AE3", "AE4", "AE5", "AE6", "AE7", "AE8", "AE9", "AE10", "AE11", "AE12", "AE13", "AE14", "AE15"};

    /* renamed from: a */
    public static synchronized Map<String, String> m30962a(Context context, Map<String, String> map) {
        try {
            if (f25345a == null) {
                m30965c(context, map);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f25345a;
    }

    /* renamed from: b */
    public static synchronized String m30964b(Context context, Map<String, String> map) {
        TreeMap treeMap;
        try {
            if (f25345a == null) {
                m30965c(context, map);
            }
            treeMap = new TreeMap();
            for (String str : f25346b) {
                if (f25345a.containsKey(str)) {
                    treeMap.put(str, f25345a.get(str));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return C8253b.m31029a(m30961a(treeMap));
    }

    /* renamed from: c */
    private static synchronized void m30965c(Context context, Map<String, String> map) {
        TreeMap treeMap = new TreeMap();
        f25345a = treeMap;
        treeMap.putAll(C8233b.m30957a(context, map));
        f25345a.putAll(C8235d.m30960a(context));
        f25345a.putAll(C8234c.m30958a(context));
        f25345a.putAll(C8232a.m30956a(context, map));
    }

    /* renamed from: a */
    public static synchronized void m30963a() {
        f25345a = null;
    }

    /* renamed from: a */
    private static String m30961a(Map<String, String> map) {
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            String str = (String) arrayList.get(i11);
            String str2 = map.get(str);
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            StringBuilder sb2 = new StringBuilder();
            if (i11 != 0) {
                str3 = "&";
            }
            sb2.append(str3);
            sb2.append(str);
            sb2.append("=");
            sb2.append(str2);
            stringBuffer.append(sb2.toString());
        }
        return stringBuffer.toString();
    }
}
