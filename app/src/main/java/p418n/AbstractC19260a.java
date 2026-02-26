package p418n;

import java.io.File;
import java.nio.ByteBuffer;

/* renamed from: n.a */
/* loaded from: classes.dex */
public abstract class AbstractC19260a {
    /* renamed from: a */
    public static boolean m61813a(File file) {
        return m61814b(file, true);
    }

    /* renamed from: b */
    public static boolean m61814b(File file, boolean z11) {
        if (file != null && file.exists()) {
            if (file.isDirectory()) {
                try {
                    for (File file2 : file.listFiles()) {
                        if (file2.isDirectory()) {
                            m61814b(file2, true);
                        } else {
                            try {
                                file2.delete();
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                } catch (NullPointerException e12) {
                    e12.printStackTrace();
                }
            }
            if (z11) {
                try {
                    return file.delete();
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m61815c(String str) {
        if (str == null) {
            return false;
        }
        return m61814b(new File(str), true);
    }

    /* renamed from: d */
    public static boolean m61816d(String str) {
        if (str == null) {
            return false;
        }
        return new File(str).exists();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m61817e(java.io.File r5) throws java.lang.Throwable {
        /*
            r0 = 0
            boolean r1 = r5.exists()     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L36
            if (r1 != 0) goto L8
            return r0
        L8:
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L36
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L36
            java.nio.channels.FileChannel r5 = r1.getChannel()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            long r2 = r5.size()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L38
            int r3 = (int) r2     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L38
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r3)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L38
            r5.read(r2)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L38
            byte[] r0 = r2.array()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L38
            r1.close()     // Catch: java.io.IOException -> L24
        L24:
            r5.close()     // Catch: java.io.IOException -> L27
        L27:
            return r0
        L28:
            r0 = move-exception
            goto L4c
        L2a:
            r5 = move-exception
            r4 = r0
            r0 = r5
            r5 = r4
            goto L4c
        L2f:
            r5 = r0
            goto L38
        L31:
            r5 = move-exception
            r1 = r0
            r0 = r5
            r5 = r1
            goto L4c
        L36:
            r5 = r0
            r1 = r5
        L38:
            java.lang.String r2 = "FileAccesser"
            java.lang.String r3 = "read loacl file failed"
            p235g0.AbstractC14671l.m51739u(r2, r3)     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto L46
            r1.close()     // Catch: java.io.IOException -> L45
            goto L46
        L45:
        L46:
            if (r5 == 0) goto L4b
            r5.close()     // Catch: java.io.IOException -> L4b
        L4b:
            return r0
        L4c:
            if (r1 == 0) goto L53
            r1.close()     // Catch: java.io.IOException -> L52
            goto L53
        L52:
        L53:
            if (r5 == 0) goto L58
            r5.close()     // Catch: java.io.IOException -> L58
        L58:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p418n.AbstractC19260a.m61817e(java.io.File):byte[]");
    }

    /* renamed from: f */
    public static byte[] m61818f(String str) {
        if (str == null) {
            return null;
        }
        return m61817e(new File(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m61819g(java.io.File r6, java.nio.ByteBuffer r7) throws java.lang.Throwable {
        /*
            r0 = 0
            r1 = 0
            boolean r2 = r6.exists()     // Catch: java.lang.Throwable -> L16 java.lang.Exception -> L1a
            if (r2 != 0) goto L1d
            java.io.File r2 = r6.getParentFile()     // Catch: java.lang.Throwable -> L16 java.lang.Exception -> L1a
            if (r2 != 0) goto Lf
            return r0
        Lf:
            r2.mkdirs()     // Catch: java.lang.Throwable -> L16 java.lang.Exception -> L1a
            r6.createNewFile()     // Catch: java.lang.Throwable -> L16 java.lang.Exception -> L1a
            goto L1d
        L16:
            r6 = move-exception
            r2 = r1
            goto L80
        L1a:
            r7 = move-exception
            r2 = r1
            goto L4a
        L1d:
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L16 java.lang.Exception -> L1a
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L16 java.lang.Exception -> L1a
            java.nio.channels.FileChannel r1 = r2.getChannel()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L46
            r7.position(r0)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L46
            r1.write(r7)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L46
            r7 = 1
            r1.force(r7)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L46
            r2.close()     // Catch: java.io.IOException -> L34
            goto L38
        L34:
            r6 = move-exception
            r6.printStackTrace()
        L38:
            r1.close()     // Catch: java.io.IOException -> L3c
            goto L40
        L3c:
            r6 = move-exception
            r6.printStackTrace()
        L40:
            return r7
        L41:
            r6 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
            goto L80
        L46:
            r7 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
        L4a:
            java.lang.String r3 = r7.getMessage()     // Catch: java.lang.Throwable -> L61
            if (r3 == 0) goto L63
            java.lang.String r4 = "ENOSPC"
            boolean r3 = r3.contains(r4)     // Catch: java.lang.Throwable -> L61
            if (r3 != 0) goto L59
            goto L63
        L59:
            android.taobao.windvane.file.NotEnoughSpace r6 = new android.taobao.windvane.file.NotEnoughSpace     // Catch: java.lang.Throwable -> L61
            java.lang.String r7 = "not enouth space in flash"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L61
            throw r6     // Catch: java.lang.Throwable -> L61
        L61:
            r6 = move-exception
            goto L80
        L63:
            if (r6 == 0) goto L68
            r6.delete()     // Catch: java.lang.Throwable -> L61
        L68:
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L61
            if (r1 == 0) goto L75
            r1.close()     // Catch: java.io.IOException -> L71
            goto L75
        L71:
            r6 = move-exception
            r6.printStackTrace()
        L75:
            if (r2 == 0) goto L7f
            r2.close()     // Catch: java.io.IOException -> L7b
            goto L7f
        L7b:
            r6 = move-exception
            r6.printStackTrace()
        L7f:
            return r0
        L80:
            if (r1 == 0) goto L8a
            r1.close()     // Catch: java.io.IOException -> L86
            goto L8a
        L86:
            r7 = move-exception
            r7.printStackTrace()
        L8a:
            if (r2 == 0) goto L94
            r2.close()     // Catch: java.io.IOException -> L90
            goto L94
        L90:
            r7 = move-exception
            r7.printStackTrace()
        L94:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p418n.AbstractC19260a.m61819g(java.io.File, java.nio.ByteBuffer):boolean");
    }

    /* renamed from: h */
    public static boolean m61820h(String str, ByteBuffer byteBuffer) {
        if (str == null) {
            return false;
        }
        return m61819g(new File(str), byteBuffer);
    }
}
