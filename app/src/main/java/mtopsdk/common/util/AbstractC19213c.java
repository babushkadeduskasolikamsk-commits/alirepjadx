package mtopsdk.common.util;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import android.os.Process;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import dc0.AbstractC14009a;
import java.io.IOException;
import java.lang.Character;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import nb0.C19421d;
import org.json.JSONObject;
import p315j$.util.DesugarTimeZone;
import ya0.AbstractC23171c;

/* renamed from: mtopsdk.common.util.c */
/* loaded from: classes3.dex */
public abstract class AbstractC19213c {

    /* renamed from: d */
    public static volatile Context f56053d;

    /* renamed from: e */
    public static volatile String f56054e;

    /* renamed from: a */
    public static AtomicInteger f56050a = new AtomicInteger();

    /* renamed from: b */
    public static AtomicInteger f56051b = new AtomicInteger();

    /* renamed from: c */
    public static final List f56052c = Collections.singletonList("mtop.common.gettimestamp$*");

    /* renamed from: f */
    public static final char[] f56055f = {'E', 'T', 'A', 'O', 'I', 'N', 'S', 'R', 'H', 'L', 'D', 'C', 'U', 'M', 'F', 'P', 'G', 'W', 'Y', 'B', 'V', 'K', 'X', 'J', 'Q', 'Z'};

    /* renamed from: g */
    public static final char[] f56056g = {'e', 't', 'a', 'o', 'i', 'n', 's', 'r', 'h', 'l', 'd', 'c', 'u', 'm', 'f', 'p', 'g', 'w', 'y', 'b', 'v', 'k', 'x', 'j', 'q', 'z'};

    /* renamed from: h */
    public static final char[] f56057h = {'8', '6', '1', '5', '9', '2', '3', '0', '4', '7'};

    /* renamed from: a */
    public static String m61568a(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                cCharAt = f56055f[cCharAt - 'A'];
            } else if (cCharAt >= 'a' && cCharAt <= 'z') {
                cCharAt = f56056g[cCharAt - 'a'];
            } else if (cCharAt >= '0' && cCharAt <= '9') {
                cCharAt = f56057h[cCharAt - '0'];
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static long m61569b(String str) throws ParseException {
        Date date;
        if (AbstractC23171c.m73456c(str)) {
            return -1L;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
        try {
            date = simpleDateFormat.parse(str);
        } catch (Exception unused) {
            TBSdkLog.m61546d("mtopsdk.MtopUtils", "[convertTimeFormatGMT2Long]parse gmt timeformat error");
            date = null;
        }
        if (date != null) {
            return date.getTime() / 1000;
        }
        return -1L;
    }

    /* renamed from: c */
    public static String m61570c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.startsWith(WVUtils.URL_SEPARATOR)) {
            str = "http:" + str;
        }
        try {
            int iIndexOf = str.indexOf(WVUtils.URL_DATA_CHAR);
            if (iIndexOf != -1) {
                return str.substring(0, iIndexOf);
            }
            int iIndexOf2 = str.indexOf("#");
            return iIndexOf2 != -1 ? str.substring(0, iIndexOf2) : str;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: d */
    public static int m61571d() {
        return f56050a.incrementAndGet() & Integer.MAX_VALUE;
    }

    /* renamed from: e */
    public static Context m61572e() {
        if (f56053d == null) {
            synchronized (AbstractC19213c.class) {
                if (f56053d == null) {
                    try {
                        Class<?> cls = Class.forName("android.app.ActivityThread");
                        Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(cls, null);
                        f56053d = (Context) objInvoke.getClass().getMethod("getApplication", null).invoke(objInvoke, null);
                    } catch (Exception unused) {
                        TBSdkLog.m61546d("mtopsdk.MtopUtils", "getContext through reflection error.");
                    }
                }
            }
        }
        return f56053d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        mtopsdk.common.util.AbstractC19213c.f56054e = r2.processName;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        if (mtopsdk.common.util.TBSdkLog.m61552j(mtopsdk.common.util.TBSdkLog.LogEnable.InfoEnable) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        mtopsdk.common.util.TBSdkLog.m61550h("mtopsdk.MtopUtils", "get current processName succeed,processName=" + mtopsdk.common.util.AbstractC19213c.f56054e);
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m61573f(android.content.Context r4) {
        /*
            if (r4 != 0) goto L5
            java.lang.String r4 = mtopsdk.common.util.AbstractC19213c.f56054e
            return r4
        L5:
            java.lang.String r0 = mtopsdk.common.util.AbstractC19213c.f56054e
            if (r0 != 0) goto L6f
            java.lang.Class<mtopsdk.common.util.c> r0 = mtopsdk.common.util.AbstractC19213c.class
            monitor-enter(r0)
            java.lang.String r1 = mtopsdk.common.util.AbstractC19213c.f56054e     // Catch: java.lang.Throwable -> L61
            if (r1 != 0) goto L6b
            int r1 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            java.lang.String r2 = "activity"
            java.lang.Object r4 = r4.getSystemService(r2)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            android.app.ActivityManager r4 = (android.app.ActivityManager) r4     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            java.util.List r4 = r4.getRunningAppProcesses()     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            if (r4 == 0) goto L6b
            int r2 = r4.size()     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            if (r2 <= 0) goto L6b
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
        L2c:
            boolean r2 = r4.hasNext()     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            if (r2 == 0) goto L6b
            java.lang.Object r2 = r4.next()     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            android.app.ActivityManager$RunningAppProcessInfo r2 = (android.app.ActivityManager.RunningAppProcessInfo) r2     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            int r3 = r2.pid     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            if (r3 != r1) goto L2c
            java.lang.String r4 = r2.processName     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            mtopsdk.common.util.AbstractC19213c.f56054e = r4     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            mtopsdk.common.util.TBSdkLog$LogEnable r4 = mtopsdk.common.util.TBSdkLog.LogEnable.InfoEnable     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            boolean r4 = mtopsdk.common.util.TBSdkLog.m61552j(r4)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            if (r4 == 0) goto L6b
            java.lang.String r4 = "mtopsdk.MtopUtils"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            r1.<init>()     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            java.lang.String r2 = "get current processName succeed,processName="
            r1.append(r2)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            java.lang.String r2 = mtopsdk.common.util.AbstractC19213c.f56054e     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            r1.append(r2)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            mtopsdk.common.util.TBSdkLog.m61550h(r4, r1)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            goto L6b
        L61:
            r4 = move-exception
            goto L6d
        L63:
            r4 = move-exception
            java.lang.String r1 = "mtopsdk.MtopUtils"
            java.lang.String r2 = "get current processName failed."
            mtopsdk.common.util.TBSdkLog.m61549g(r1, r2, r4)     // Catch: java.lang.Throwable -> L61
        L6b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L61
            goto L6f
        L6d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L61
            throw r4
        L6f:
            java.lang.String r4 = mtopsdk.common.util.AbstractC19213c.f56054e
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: mtopsdk.common.util.AbstractC19213c.m61573f(android.content.Context):java.lang.String");
    }

    /* renamed from: g */
    public static boolean m61574g(Context context) {
        if (context == null) {
            context = m61572e();
        }
        if (context != null) {
            return (context.getApplicationInfo().flags & 2) != 0;
        }
        TBSdkLog.m61546d("mtopsdk.MtopUtils", "[isApkDebug] context is null!");
        return false;
    }

    /* renamed from: h */
    public static boolean m61575h(Context context) throws IOException {
        if (context == null) {
            context = m61572e();
        }
        if (context == null) {
            TBSdkLog.m61546d("mtopsdk.MtopUtils", "[isAppOpenMock] context is null!");
            return false;
        }
        try {
            byte[] bArrM61579l = m61579l(context.getFilesDir().getCanonicalPath() + "/mock/openMock.json");
            if (bArrM61579l != null) {
                try {
                    return new JSONObject(new String(bArrM61579l)).getBoolean("openMock");
                } catch (Exception e11) {
                    TBSdkLog.m61549g("mtopsdk.MtopUtils", "[isAppOpenMock]parse openMock flag error in isOpenMock.json .", e11);
                }
            }
            return false;
        } catch (IOException e12) {
            TBSdkLog.m61549g("mtopsdk.MtopUtils", "[isAppOpenMock] parse ExternalFilesDir/mock/openMock.json filePath error.", e12);
            return false;
        }
    }

    /* renamed from: i */
    public static final boolean m61576i(String str) {
        Character.UnicodeBlock unicodeBlockOf;
        if (str == null) {
            return false;
        }
        for (char c11 : str.toCharArray()) {
            try {
                unicodeBlockOf = Character.UnicodeBlock.of(c11);
            } catch (Throwable unused) {
                if (c11 < 19968) {
                    continue;
                } else if (c11 <= 40959) {
                    return true;
                }
            }
            if (unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS || unicodeBlockOf == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS || unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A || unicodeBlockOf == Character.UnicodeBlock.GENERAL_PUNCTUATION || unicodeBlockOf == Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION || unicodeBlockOf == Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public static boolean m61577j(Context context) {
        if (!C19421d.m62241o().m62264p()) {
            return AbstractC14009a.m49581g();
        }
        if (context == null) {
            return false;
        }
        try {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null && runningAppProcesses.size() > 0) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        z = runningAppProcessInfo.importance != 100;
                        TBSdkLog.m61546d("mtopsdk.MtopUtils", "get current process is background succeed, result=" + z);
                        return z;
                    }
                }
            }
            return false;
        } catch (Throwable th2) {
            TBSdkLog.m61546d("mtopsdk.MtopUtils", "get current process whether background exception, " + th2.getMessage());
            return z;
        }
    }

    /* renamed from: k */
    public static boolean m61578k() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x006c A[PHI: r3 r4 r5
  0x006c: PHI (r3v4 byte[]) = (r3v0 byte[]), (r3v0 byte[]), (r3v5 byte[]) binds: [B:27:0x0050, B:36:0x0069, B:14:0x002c] A[DONT_GENERATE, DONT_INLINE]
  0x006c: PHI (r4v5 java.io.ByteArrayOutputStream) = (r4v3 java.io.ByteArrayOutputStream), (r4v4 java.io.ByteArrayOutputStream), (r4v6 java.io.ByteArrayOutputStream) binds: [B:27:0x0050, B:36:0x0069, B:14:0x002c] A[DONT_GENERATE, DONT_INLINE]
  0x006c: PHI (r5v5 java.io.FileInputStream) = (r5v3 java.io.FileInputStream), (r5v4 java.io.FileInputStream), (r5v6 java.io.FileInputStream) binds: [B:27:0x0050, B:36:0x0069, B:14:0x002c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x002c A[EXC_TOP_SPLITTER, PHI: r3 r4 r5
  0x002c: PHI (r3v5 byte[]) = (r3v0 byte[]), (r3v0 byte[]), (r3v8 byte[]), (r3v8 byte[]) binds: [B:27:0x0050, B:36:0x0069, B:46:0x002c, B:13:0x0029] A[DONT_GENERATE, DONT_INLINE]
  0x002c: PHI (r4v6 java.io.ByteArrayOutputStream) = 
  (r4v3 java.io.ByteArrayOutputStream)
  (r4v4 java.io.ByteArrayOutputStream)
  (r4v10 java.io.ByteArrayOutputStream)
  (r4v10 java.io.ByteArrayOutputStream)
 binds: [B:27:0x0050, B:36:0x0069, B:46:0x002c, B:13:0x0029] A[DONT_GENERATE, DONT_INLINE]
  0x002c: PHI (r5v6 java.io.FileInputStream) = 
  (r5v3 java.io.FileInputStream)
  (r5v4 java.io.FileInputStream)
  (r5v7 java.io.FileInputStream)
  (r5v7 java.io.FileInputStream)
 binds: [B:27:0x0050, B:36:0x0069, B:46:0x002c, B:13:0x0029] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m61579l(java.lang.String r9) throws java.io.IOException {
        /*
            java.lang.String r0 = "mtopsdk.MtopUtils"
            r1 = 1
            r2 = 0
            r3 = 0
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L35 java.io.FileNotFoundException -> L39
            r4.<init>(r9)     // Catch: java.lang.Throwable -> L35 java.io.FileNotFoundException -> L39
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L35 java.io.FileNotFoundException -> L39
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L35 java.io.FileNotFoundException -> L39
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L30 java.io.FileNotFoundException -> L33
            r4.<init>()     // Catch: java.lang.Throwable -> L30 java.io.FileNotFoundException -> L33
            r6 = 4096(0x1000, float:5.74E-42)
            byte[] r6 = new byte[r6]     // Catch: java.lang.Throwable -> L23 java.io.FileNotFoundException -> L55
        L18:
            int r7 = r5.read(r6)     // Catch: java.lang.Throwable -> L23 java.io.FileNotFoundException -> L55
            r8 = -1
            if (r7 == r8) goto L25
            r4.write(r6, r2, r7)     // Catch: java.lang.Throwable -> L23 java.io.FileNotFoundException -> L55
            goto L18
        L23:
            r6 = move-exception
            goto L3c
        L25:
            byte[] r3 = r4.toByteArray()     // Catch: java.lang.Throwable -> L23 java.io.FileNotFoundException -> L55
            r4.close()     // Catch: java.io.IOException -> L2c
        L2c:
            r5.close()     // Catch: java.io.IOException -> L6c
            goto L6c
        L30:
            r6 = move-exception
            r4 = r3
            goto L3c
        L33:
            r4 = r3
            goto L55
        L35:
            r6 = move-exception
            r4 = r3
            r5 = r4
            goto L3c
        L39:
            r4 = r3
            r5 = r4
            goto L55
        L3c:
            java.lang.String r7 = "readFile error.filePath={%s}"
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L53
            r1[r2] = r9     // Catch: java.lang.Throwable -> L53
            java.lang.String r9 = java.lang.String.format(r7, r1)     // Catch: java.lang.Throwable -> L53
            mtopsdk.common.util.TBSdkLog.m61562t(r0, r9, r6)     // Catch: java.lang.Throwable -> L53
            if (r4 == 0) goto L50
            r4.close()     // Catch: java.io.IOException -> L4f
            goto L50
        L4f:
        L50:
            if (r5 == 0) goto L6c
            goto L2c
        L53:
            r9 = move-exception
            goto L6d
        L55:
            java.lang.String r6 = "readFile error.filePath={%s} is not found."
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L53
            r1[r2] = r9     // Catch: java.lang.Throwable -> L53
            java.lang.String r9 = java.lang.String.format(r6, r1)     // Catch: java.lang.Throwable -> L53
            mtopsdk.common.util.TBSdkLog.m61559q(r0, r9)     // Catch: java.lang.Throwable -> L53
            if (r4 == 0) goto L69
            r4.close()     // Catch: java.io.IOException -> L68
            goto L69
        L68:
        L69:
            if (r5 == 0) goto L6c
            goto L2c
        L6c:
            return r3
        L6d:
            if (r4 == 0) goto L74
            r4.close()     // Catch: java.io.IOException -> L73
            goto L74
        L73:
        L74:
            if (r5 == 0) goto L79
            r5.close()     // Catch: java.io.IOException -> L79
        L79:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: mtopsdk.common.util.AbstractC19213c.m61579l(java.lang.String):byte[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0025 A[EXC_TOP_SPLITTER, PHI: r2 r3
  0x0025: PHI (r2v3 java.io.FileInputStream) = (r2v2 java.io.FileInputStream), (r2v5 java.io.FileInputStream) binds: [B:19:0x0047, B:8:0x0022] A[DONT_GENERATE, DONT_INLINE]
  0x0025: PHI (r3v4 java.io.Serializable) = (r3v2 java.io.Serializable), (r3v8 java.io.Serializable) binds: [B:19:0x0047, B:8:0x0022] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.Serializable m61580m(java.io.File r7, java.lang.String r8) throws java.io.IOException {
        /*
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L2f
            r1.<init>(r7, r8)     // Catch: java.lang.Throwable -> L2f
            boolean r2 = r1.exists()     // Catch: java.lang.Throwable -> L2f
            if (r2 != 0) goto Ld
            return r0
        Ld:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L2f
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L2f
            java.io.ObjectInputStream r1 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L2b
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L2b
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L2b
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r3 = r1.readObject()     // Catch: java.lang.Throwable -> L2b
            java.io.Serializable r3 = (java.io.Serializable) r3     // Catch: java.lang.Throwable -> L2b
            r1.close()     // Catch: java.lang.Throwable -> L29
        L25:
            r2.close()     // Catch: java.io.IOException -> L4a
            goto L4a
        L29:
            r0 = move-exception
            goto L33
        L2b:
            r1 = move-exception
            r3 = r0
        L2d:
            r0 = r1
            goto L33
        L2f:
            r1 = move-exception
            r2 = r0
            r3 = r2
            goto L2d
        L33:
            java.lang.String r1 = "mtopsdk.MtopUtils"
            java.lang.String r4 = "readObject error.fileDir={%s},fileName={%s}"
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L4b
            r6 = 0
            r5[r6] = r7     // Catch: java.lang.Throwable -> L4b
            r7 = 1
            r5[r7] = r8     // Catch: java.lang.Throwable -> L4b
            java.lang.String r7 = java.lang.String.format(r4, r5)     // Catch: java.lang.Throwable -> L4b
            mtopsdk.common.util.TBSdkLog.m61562t(r1, r7, r0)     // Catch: java.lang.Throwable -> L4b
            if (r2 == 0) goto L4a
            goto L25
        L4a:
            return r3
        L4b:
            r7 = move-exception
            if (r2 == 0) goto L51
            r2.close()     // Catch: java.io.IOException -> L51
        L51:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: mtopsdk.common.util.AbstractC19213c.m61580m(java.io.File, java.lang.String):java.io.Serializable");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m61581n(java.io.Serializable r9, java.io.File r10, java.lang.String r11) throws java.io.IOException {
        /*
            r0 = 1
            r1 = 0
            boolean r2 = r10.exists()     // Catch: java.lang.Throwable -> Lc
            if (r2 != 0) goto L10
            r10.mkdirs()     // Catch: java.lang.Throwable -> Lc
            goto L10
        Lc:
            r2 = move-exception
            r3 = r2
            r2 = r1
            goto L53
        L10:
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> Lc
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc
            r3.<init>()     // Catch: java.lang.Throwable -> Lc
            r3.append(r11)     // Catch: java.lang.Throwable -> Lc
            java.util.Random r4 = new java.util.Random     // Catch: java.lang.Throwable -> Lc
            r4.<init>()     // Catch: java.lang.Throwable -> Lc
            r5 = 10
            int r4 = r4.nextInt(r5)     // Catch: java.lang.Throwable -> Lc
            r3.append(r4)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> Lc
            r2.<init>(r10, r3)     // Catch: java.lang.Throwable -> Lc
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L52
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L52
            java.io.ObjectOutputStream r1 = new java.io.ObjectOutputStream     // Catch: java.lang.Throwable -> L4d
            java.io.BufferedOutputStream r4 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L4d
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L4d
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L4d
            r1.writeObject(r9)     // Catch: java.lang.Throwable -> L4d
            r1.flush()     // Catch: java.lang.Throwable -> L4d
            r1.close()     // Catch: java.lang.Throwable -> L4d
            r3.close()     // Catch: java.io.IOException -> L4b
            goto L71
        L4b:
            goto L71
        L4d:
            r1 = move-exception
            r8 = r3
            r3 = r1
            r1 = r8
            goto L53
        L52:
            r3 = move-exception
        L53:
            java.lang.String r4 = "mtopsdk.MtopUtils"
            java.lang.String r5 = "writeObject error.fileDir={%s},fileName={%s},object={%s}"
            r6 = 3
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L7d
            r7 = 0
            r6[r7] = r10     // Catch: java.lang.Throwable -> L7d
            r6[r0] = r11     // Catch: java.lang.Throwable -> L7d
            r0 = 2
            r6[r0] = r9     // Catch: java.lang.Throwable -> L7d
            java.lang.String r9 = java.lang.String.format(r5, r6)     // Catch: java.lang.Throwable -> L7d
            mtopsdk.common.util.TBSdkLog.m61562t(r4, r9, r3)     // Catch: java.lang.Throwable -> L7d
            if (r1 == 0) goto L70
            r1.close()     // Catch: java.io.IOException -> L6f
            goto L70
        L6f:
        L70:
            r0 = 0
        L71:
            if (r0 == 0) goto L7c
            java.io.File r9 = new java.io.File
            r9.<init>(r10, r11)
            boolean r0 = r2.renameTo(r9)
        L7c:
            return r0
        L7d:
            r9 = move-exception
            if (r1 == 0) goto L83
            r1.close()     // Catch: java.io.IOException -> L83
        L83:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: mtopsdk.common.util.AbstractC19213c.m61581n(java.io.Serializable, java.io.File, java.lang.String):boolean");
    }
}
