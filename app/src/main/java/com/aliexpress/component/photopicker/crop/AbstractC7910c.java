package com.aliexpress.component.photopicker.crop;

import android.content.ContentResolver;
import android.content.Context;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Handler;
import com.aliexpress.component.photopicker.crop.AbstractActivityC7911d;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.tao.log.TLogConstant;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: com.aliexpress.component.photopicker.crop.c */
/* loaded from: classes4.dex */
public abstract class AbstractC7910c {

    /* renamed from: com.aliexpress.component.photopicker.crop.c$a */
    public static class a extends AbstractActivityC7911d.a implements Runnable {

        /* renamed from: a */
        public final AbstractActivityC7911d f24356a;

        /* renamed from: b */
        public final Runnable f24357b;

        /* renamed from: c */
        public final Handler f24358c;

        /* renamed from: d */
        public final Runnable f24359d = new RunnableC23676a();

        /* renamed from: com.aliexpress.component.photopicker.crop.c$a$a, reason: collision with other inner class name */
        public class RunnableC23676a implements Runnable {
            public RunnableC23676a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f24356a.mo29701i2(a.this);
            }
        }

        public a(AbstractActivityC7911d abstractActivityC7911d, Runnable runnable, Handler handler) {
            this.f24356a = abstractActivityC7911d;
            this.f24357b = runnable;
            abstractActivityC7911d.mo29700h2(this);
            this.f24358c = handler;
        }

        @Override // com.aliexpress.component.photopicker.crop.AbstractActivityC7911d.b
        /* renamed from: b */
        public void mo29760b(AbstractActivityC7911d abstractActivityC7911d) {
        }

        @Override // com.aliexpress.component.photopicker.crop.AbstractActivityC7911d.b
        /* renamed from: c */
        public void mo29761c(AbstractActivityC7911d abstractActivityC7911d) {
            this.f24359d.run();
            this.f24358c.removeCallbacks(this.f24359d);
        }

        @Override // com.aliexpress.component.photopicker.crop.AbstractActivityC7911d.b
        /* renamed from: d */
        public void mo29762d(AbstractActivityC7911d abstractActivityC7911d) {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f24357b.run();
            } finally {
                this.f24358c.post(this.f24359d);
            }
        }
    }

    /* renamed from: a */
    public static void m29752a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static boolean m29753b(File file, File file2) throws IOException {
        if (file != null && file2 != null) {
            try {
                ExifInterface exifInterface = new ExifInterface(file.getAbsolutePath());
                ExifInterface exifInterface2 = new ExifInterface(file2.getAbsolutePath());
                exifInterface2.setAttribute("Orientation", exifInterface.getAttribute("Orientation"));
                exifInterface2.saveAttributes();
                return true;
            } catch (IOException e11) {
                AbstractC8190i.m30866d("Error copying Exif data", e11, new Object[0]);
            }
        }
        return false;
    }

    /* renamed from: c */
    public static int m29754c(File file) {
        if (file == null) {
            return 0;
        }
        try {
            int attributeInt = new ExifInterface(file.getAbsolutePath()).getAttributeInt("Orientation", 0);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e11) {
            AbstractC8190i.m30866d("Error getting Exif data", e11, new Object[0]);
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0074 A[PHI: r10
  0x0074: PHI (r10v3 android.database.Cursor) = (r10v2 android.database.Cursor), (r10v4 android.database.Cursor) binds: [B:36:0x007d, B:31:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.File m29755d(android.content.Context r9, android.content.ContentResolver r10, android.net.Uri r11) throws java.lang.Throwable {
        /*
            r1 = 0
            if (r11 != 0) goto L4
            return r1
        L4:
            java.lang.String r0 = "file"
            java.lang.String r2 = r11.getScheme()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L1a
            java.io.File r9 = new java.io.File
            java.lang.String r10 = r11.getPath()
            r9.<init>(r10)
            return r9
        L1a:
            java.lang.String r0 = "content"
            java.lang.String r2 = r11.getScheme()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L90
            java.lang.String r0 = "_data"
            java.lang.String r2 = "_display_name"
            java.lang.String[] r5 = new java.lang.String[]{r0, r2}
            r7 = 0
            r8 = 0
            r6 = 0
            r3 = r10
            r4 = r11
            android.database.Cursor r10 = r3.query(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L78 java.lang.SecurityException -> L7b java.lang.IllegalArgumentException -> L80
            if (r10 == 0) goto L72
            boolean r11 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L50 java.lang.SecurityException -> L54 java.lang.IllegalArgumentException -> L56
            if (r11 == 0) goto L72
            java.lang.String r11 = r4.toString()     // Catch: java.lang.Throwable -> L50 java.lang.SecurityException -> L54 java.lang.IllegalArgumentException -> L56
            java.lang.String r5 = "content://com.google.android.gallery3d"
            boolean r11 = r11.startsWith(r5)     // Catch: java.lang.Throwable -> L50 java.lang.SecurityException -> L54 java.lang.IllegalArgumentException -> L56
            if (r11 == 0) goto L58
            int r11 = r10.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L50 java.lang.SecurityException -> L54 java.lang.IllegalArgumentException -> L56
            goto L5c
        L50:
            r0 = move-exception
            r9 = r0
            r1 = r10
            goto L8a
        L54:
            goto L7d
        L56:
            r1 = r10
            goto L80
        L58:
            int r11 = r10.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L50 java.lang.SecurityException -> L54 java.lang.IllegalArgumentException -> L56
        L5c:
            r0 = -1
            if (r11 == r0) goto L72
            java.lang.String r11 = r10.getString(r11)     // Catch: java.lang.Throwable -> L50 java.lang.SecurityException -> L54 java.lang.IllegalArgumentException -> L56
            boolean r0 = android.text.TextUtils.isEmpty(r11)     // Catch: java.lang.Throwable -> L50 java.lang.SecurityException -> L54 java.lang.IllegalArgumentException -> L56
            if (r0 != 0) goto L72
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L50 java.lang.SecurityException -> L54 java.lang.IllegalArgumentException -> L56
            r0.<init>(r11)     // Catch: java.lang.Throwable -> L50 java.lang.SecurityException -> L54 java.lang.IllegalArgumentException -> L56
            r10.close()
            return r0
        L72:
            if (r10 == 0) goto L90
        L74:
            r10.close()
            goto L90
        L78:
            r0 = move-exception
            r9 = r0
            goto L8a
        L7b:
            r10 = r1
        L7d:
            if (r10 == 0) goto L90
            goto L74
        L80:
            java.io.File r9 = m29756e(r9, r3, r4)     // Catch: java.lang.Throwable -> L78
            if (r1 == 0) goto L89
            r1.close()
        L89:
            return r9
        L8a:
            if (r1 == 0) goto L8f
            r1.close()
        L8f:
            throw r9
        L90:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.component.photopicker.crop.AbstractC7910c.m29755d(android.content.Context, android.content.ContentResolver, android.net.Uri):java.io.File");
    }

    /* renamed from: e */
    public static File m29756e(Context context, ContentResolver contentResolver, Uri uri) throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        if (uri == null) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(contentResolver.openFileDescriptor(uri, "r").getFileDescriptor());
            try {
                String strM29757f = m29757f(context);
                fileOutputStream = new FileOutputStream(strM29757f);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i11 = fileInputStream.read(bArr);
                        if (i11 == -1) {
                            File file = new File(strM29757f);
                            m29752a(fileInputStream);
                            m29752a(fileOutputStream);
                            return file;
                        }
                        fileOutputStream.write(bArr, 0, i11);
                    }
                } catch (IOException unused) {
                    m29752a(fileInputStream);
                    m29752a(fileOutputStream);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    m29752a(fileInputStream2);
                    m29752a(fileOutputStream);
                    throw th;
                }
            } catch (IOException unused2) {
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (IOException unused3) {
            fileOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* renamed from: f */
    public static String m29757f(Context context) {
        return File.createTempFile("image", TLogConstant.RUBBISH_DIR, context.getCacheDir()).getAbsolutePath();
    }

    /* renamed from: g */
    public static void m29758g(AbstractActivityC7911d abstractActivityC7911d, String str, String str2, Runnable runnable, Handler handler) {
        new Thread(new a(abstractActivityC7911d, runnable, handler)).start();
    }
}
