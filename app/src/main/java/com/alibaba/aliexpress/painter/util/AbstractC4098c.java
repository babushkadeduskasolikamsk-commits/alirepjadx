package com.alibaba.aliexpress.painter.util;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.io.FileInputStream;

/* renamed from: com.alibaba.aliexpress.painter.util.c */
/* loaded from: classes4.dex */
public abstract class AbstractC4098c {
    /* renamed from: a */
    public static boolean m17287a(File file, File file2) {
        if (file.exists()) {
            return m17288b(new FileInputStream(file), file2);
        }
        throw new NullPointerException("No source file!");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m17288b(java.io.InputStream r6, java.io.File r7) throws java.lang.Throwable {
        /*
            if (r6 == 0) goto L97
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r7.getPath()
            r1.append(r2)
            java.lang.String r2 = ".tmp"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            r1 = 0
            r2 = 0
            java.io.BufferedOutputStream r3 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6e
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6e
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6e
            r5 = 8192(0x2000, float:1.148E-41)
            r3.<init>(r4, r5)     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6e
            r2 = 4096(0x1000, float:5.74E-42)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
        L2e:
            int r4 = r6.read(r2)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            r5 = -1
            if (r4 == r5) goto L3f
            r3.write(r2, r1, r4)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            goto L2e
        L39:
            r7 = move-exception
            r2 = r3
            goto L82
        L3c:
            r7 = move-exception
            r2 = r3
            goto L70
        L3f:
            r3.flush()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            boolean r7 = r0.renameTo(r7)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            if (r7 == 0) goto L5a
            r3.close()     // Catch: java.lang.Exception -> L4c
            goto L50
        L4c:
            r7 = move-exception
            r7.printStackTrace()
        L50:
            r6.close()     // Catch: java.lang.Exception -> L54
            goto L58
        L54:
            r6 = move-exception
            r6.printStackTrace()
        L58:
            r6 = 1
            return r6
        L5a:
            r3.close()     // Catch: java.lang.Exception -> L5e
            goto L62
        L5e:
            r7 = move-exception
            r7.printStackTrace()
        L62:
            r6.close()     // Catch: java.lang.Exception -> L66
            goto L80
        L66:
            r6 = move-exception
            r6.printStackTrace()
            goto L80
        L6b:
            r7 = move-exception
            r6 = r2
            goto L82
        L6e:
            r7 = move-exception
            r6 = r2
        L70:
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L7d
            r2.close()     // Catch: java.lang.Exception -> L79
            goto L7d
        L79:
            r7 = move-exception
            r7.printStackTrace()
        L7d:
            if (r6 == 0) goto L80
            goto L62
        L80:
            return r1
        L81:
            r7 = move-exception
        L82:
            if (r2 == 0) goto L8c
            r2.close()     // Catch: java.lang.Exception -> L88
            goto L8c
        L88:
            r0 = move-exception
            r0.printStackTrace()
        L8c:
            if (r6 == 0) goto L96
            r6.close()     // Catch: java.lang.Exception -> L92
            goto L96
        L92:
            r6 = move-exception
            r6.printStackTrace()
        L96:
            throw r7
        L97:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r7 = "No source file!"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpress.painter.util.AbstractC4098c.m17288b(java.io.InputStream, java.io.File):boolean");
    }

    /* renamed from: c */
    public static void m17289c(File file) {
        if (file != null && file.exists() && file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    file2.delete();
                } else {
                    m17289c(file2);
                }
            }
            file.delete();
        }
    }

    /* renamed from: d */
    public static void m17290d(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            file.delete();
        } else {
            m17289c(file);
        }
    }

    /* renamed from: e */
    public static long m17291e(File file) {
        long jM17291e = 0;
        if (file == null) {
            return 0L;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return 0L;
        }
        for (int i11 = 0; i11 < fileArrListFiles.length; i11++) {
            jM17291e += fileArrListFiles[i11].isDirectory() ? m17291e(fileArrListFiles[i11]) : fileArrListFiles[i11].length();
        }
        return jM17291e;
    }

    /* renamed from: f */
    public static double m17292f(File file) {
        try {
            return Double.parseDouble(AbstractC4104i.m17326a(m17291e(file) / 1024.0d, 2));
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    /* renamed from: g */
    public static String m17293g(Context context) {
        return Environment.getExternalStorageDirectory() + "/Android/data/" + context.getPackageName() + "/cache/temp";
    }
}
