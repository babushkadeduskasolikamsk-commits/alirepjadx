package com.aliexpress.common.util;

/* renamed from: com.aliexpress.common.util.i */
/* loaded from: classes.dex */
public abstract class AbstractC7867i {
    /* renamed from: a */
    public static String m29453a(Throwable th2) {
        if (th2 == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("");
        sb2.append(th2.toString());
        String property = System.getProperty("line.separator");
        sb2.append(property);
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            sb2.append(stackTraceElement);
            sb2.append(property);
        }
        return sb2.toString();
    }
}
