package com.alibaba.wireless.security.framework.utils;

import android.content.Context;
import android.os.Process;
import com.p129ut.mini.UTAnalytics;
import com.p129ut.mini.UTTracker;
import com.p129ut.mini.internal.UTOriginalCustomHitBuilder;
import com.taobao.accs.common.Constants;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.UByte;

/* loaded from: classes.dex */
public class UserTrackMethodJniBridge {

    /* renamed from: a */
    private static Context f16474a;

    /* renamed from: b */
    private static String f16475b;

    /* renamed from: c */
    private static volatile int f16476c;

    /* renamed from: d */
    private static volatile int f16477d;

    /* renamed from: e */
    private static volatile int f16478e;

    /* renamed from: f */
    private static volatile int f16479f;

    /* renamed from: g */
    private static Class f16480g;

    /* renamed from: h */
    private static Class f16481h;

    /* renamed from: i */
    private static Class f16482i;

    /* renamed from: j */
    private static Constructor f16483j;

    /* renamed from: k */
    private static Method f16484k;

    /* renamed from: l */
    private static Method f16485l;

    /* renamed from: m */
    private static Method f16486m;

    /* renamed from: n */
    private static Method f16487n;

    /* renamed from: o */
    private static String f16488o;

    /* renamed from: p */
    private static final char[] f16489p = "0123456789abcdef".toCharArray();

    /* renamed from: a */
    private static String m19083a() {
        String str = f16488o;
        if (str != null) {
            return str;
        }
        try {
            f16488o = C4548a.m19087a(new File(f16474a.getDir("SGLib", 0), ".mwua"));
        } catch (Exception unused) {
        }
        if (f16488o == null) {
            f16488o = "";
        }
        return f16488o;
    }

    public static int addUtRecord(String str, int i11, int i12, String str2, long j11, String str3, String str4, String str5, String str6, String str7) {
        Map map;
        Object objInvoke;
        Object objInvoke2;
        if (utAvaiable() != 0 && str != null && str.length() != 0) {
            if (str2 == null) {
                str2 = "";
            }
            try {
                String strValueOf = String.valueOf(i11);
                HashMap map2 = new HashMap();
                map2.put("plugin", String.valueOf(i12));
                map2.put(IpcMessageConstants.EXTRA_PID, String.valueOf(Process.myPid()));
                map2.put("tid", String.valueOf(Thread.currentThread().getId()));
                map2.put("time", String.valueOf(j11));
                if (f16477d == 0) {
                    f16476c = C4552e.m19111b(f16474a) ? 1 : 0;
                    f16477d = 1;
                }
                map2.put("ui", String.valueOf(f16476c));
                map2.put(Constants.KEY_SID, m19085b());
                map2.put(CommonUrlParts.UUID, m19086c());
                map2.put("msg", m19084a(str3));
                map2.put("rsv1", m19084a(str4));
                map2.put("rsv2", m19084a(str5));
                map2.put("rsv3", m19084a(str6));
                map2.put("rsv4", m19084a(str7));
                map2.put("mwua", m19083a());
                Object objNewInstance = f16483j.newInstance("Page_SecurityGuardSDK", 19997, str, str2, strValueOf, map2);
                if (objNewInstance != null && (map = (Map) f16484k.invoke(objNewInstance, null)) != null && map.size() != 0 && (objInvoke = f16485l.invoke(f16481h, null)) != null && (objInvoke2 = f16486m.invoke(objInvoke, null)) != null) {
                    f16487n.invoke(objInvoke2, map);
                }
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    /* renamed from: b */
    private static synchronized String m19085b() {
        String str;
        try {
            String str2 = f16475b;
            if (str2 == null || str2.length() == 0) {
                f16475b = m19086c();
            }
            str = f16475b;
        } catch (Throwable th2) {
            throw th2;
        }
        return str.substring(0, str.length() / 8);
    }

    public static String bytesToHex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i11 = 0; i11 < bArr.length; i11++) {
            byte b11 = bArr[i11];
            int i12 = b11 & UByte.MAX_VALUE;
            int i13 = i11 * 2;
            char[] cArr2 = f16489p;
            cArr[i13] = cArr2[i12 >>> 4];
            cArr[i13 + 1] = cArr2[b11 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: c */
    private static String m19086c() throws NoSuchAlgorithmException {
        try {
            String string = UUID.randomUUID().toString();
            String strValueOf = String.valueOf(System.nanoTime());
            return bytesToHex(MessageDigest.getInstance("SHA-1").digest((string + strValueOf).getBytes(com.adjust.sdk.Constants.ENCODING)));
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getStackTrace(int i11, int i12) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace == null || stackTrace.length <= 0 || i11 <= 0 || i12 <= 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int i13 = 0;
        for (int i14 = 0; i14 < stackTrace.length && i13 < i12 && sb2.length() < i11; i14++) {
            if (i14 > 1) {
                i13++;
                StackTraceElement stackTraceElement = stackTrace[i14];
                sb2.append(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName());
                if (i14 < stackTrace.length - 1) {
                    sb2.append("#");
                }
            }
        }
        return sb2.toString();
    }

    public static void init(Context context) {
        if (context != null) {
            f16474a = context;
        }
    }

    public static int utAvaiable() {
        if (f16479f == 0) {
            synchronized (UserTrackMethodJniBridge.class) {
                try {
                    if (f16479f == 0) {
                        try {
                            f16480g = UTOriginalCustomHitBuilder.class;
                            int i11 = UTAnalytics.f39587a;
                            f16481h = UTAnalytics.class;
                            int i12 = UTTracker.PAGE_STATUS_CODE_302;
                            f16482i = UTTracker.class;
                            f16483j = f16480g.getConstructor(String.class, Integer.TYPE, String.class, String.class, String.class, Map.class);
                            f16484k = f16480g.getMethod("build", null);
                            f16485l = f16481h.getMethod("getInstance", null);
                            f16486m = f16481h.getMethod("getDefaultTracker", null);
                            f16487n = f16482i.getMethod("send", Map.class);
                            f16478e = 1;
                        } catch (ClassNotFoundException | NoSuchMethodException unused) {
                        }
                        f16479f = 1;
                    }
                } finally {
                }
            }
        }
        return f16478e;
    }

    /* renamed from: a */
    private static String m19084a(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        try {
            return URLEncoder.encode(str, com.adjust.sdk.Constants.ENCODING);
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return "";
        }
    }
}
