package com.aliexpress.service.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: com.aliexpress.service.utils.f */
/* loaded from: classes4.dex */
public abstract class AbstractC8187f {

    /* renamed from: a */
    public static long f25216a;

    /* renamed from: b */
    public static long f25217b;

    /* renamed from: c */
    public static long f25218c;

    /* renamed from: d */
    public static long f25219d;

    /* renamed from: e */
    public static long f25220e;

    static {
        long j11 = 1000 * 60;
        f25216a = j11;
        f25217b = 10 * j11;
        f25218c = 60 * j11;
        f25219d = 240 * j11;
        f25220e = j11 * 600;
    }

    /* renamed from: a */
    public static String m30858a(long j11) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(j11));
        } catch (Error unused) {
            return "";
        }
    }
}
