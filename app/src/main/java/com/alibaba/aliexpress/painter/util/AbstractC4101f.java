package com.alibaba.aliexpress.painter.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import com.aliexpress.service.utils.AbstractC8190i;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: com.alibaba.aliexpress.painter.util.f */
/* loaded from: classes.dex */
public abstract class AbstractC4101f {

    /* renamed from: a */
    public static boolean f14027a = true;

    /* renamed from: b */
    public static int f14028b = -1;

    /* renamed from: com.alibaba.aliexpress.painter.util.f$a */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a */
        public int f14029a;

        /* renamed from: b */
        public Bitmap f14030b;

        /* renamed from: c */
        public File f14031c;
    }

    /* renamed from: a */
    public static File m17309a(Context context, String str, String str2, int i11, int i12) throws IOException {
        a aVarM17310b = m17310b(context, str, str2, i11, i12);
        if (aVarM17310b != null) {
            return aVarM17310b.f14031c;
        }
        return null;
    }

    /* renamed from: b */
    public static a m17310b(Context context, String str, String str2, int i11, int i12) throws IOException {
        int attributeInt;
        try {
            File file = new File(AbstractC4098c.m17293g(context), str2);
            File parentFile = file.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            try {
                file.createNewFile();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            try {
                attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 1);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            int i13 = attributeInt != 3 ? attributeInt != 6 ? attributeInt != 8 ? 0 : 270 : 90 : 180;
            a aVarM17315g = m17315g(str, i11, i11);
            Bitmap bitmap = aVarM17315g.f14030b;
            if (i13 > 0) {
                Matrix matrix = new Matrix();
                matrix.postRotate(i13);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                bitmap.recycle();
                bitmap = bitmapCreateBitmap;
            }
            int i14 = 110;
            int length = i12;
            while (length >= i12 && i14 > 0) {
                i14 -= 10;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, i14, byteArrayOutputStream);
                length = byteArrayOutputStream.toByteArray().length;
                if (AbstractC4096a.m17282b()) {
                    AbstractC8190i.m30863a("ImageUtil", "IMG Size: " + length + "//IMG Quality: " + i14, new Object[0]);
                }
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                bitmap.compress(Bitmap.CompressFormat.JPEG, i14, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Exception unused) {
                AbstractC8190i.m30865c("ImageUtil", "Error on saving file", new Object[0]);
            }
            aVarM17315g.f14031c = file;
            return aVarM17315g;
        } catch (Exception e13) {
            AbstractC8190i.m30866d("ImageUtil", e13, new Object[0]);
            return null;
        }
    }

    /* renamed from: c */
    public static a m17311c(Context context, String str, String str2, int i11, int i12) throws IOException {
        File file = new File(AbstractC4098c.m17293g(context), str2);
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        try {
            file.createNewFile();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        a aVarM17315g = m17315g(str, i11, i11);
        Bitmap bitmap = aVarM17315g.f14030b;
        int i13 = 110;
        int length = i12;
        while (length >= i12 && i13 > 0) {
            i13 -= 10;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i13, byteArrayOutputStream);
            length = byteArrayOutputStream.toByteArray().length;
            if (AbstractC4096a.m17282b()) {
                AbstractC8190i.m30863a("ImageUtil", "IMG Size: " + length + "//IMG Quality: " + i13, new Object[0]);
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, i13, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception unused) {
            AbstractC8190i.m30865c("ImageUtil", "Error on saving file", new Object[0]);
        }
        aVarM17315g.f14031c = file;
        return aVarM17315g;
    }

    /* renamed from: d */
    public static void m17312d() {
        int i11 = f14028b;
        if (i11 > 0) {
            if (f14027a && (i11 & 4) != 4) {
                f14027a = false;
            }
            if (f14027a || (i11 & 1) == 1) {
                return;
            }
            f14027a = true;
        }
    }

    /* renamed from: e */
    public static Bitmap m17313e(Context context, String str, int i11, int i12, float f11) {
        return m17314f(context, str, i11, i12, f11, Bitmap.Config.ARGB_8888);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0201 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0241 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x024b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:201:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.io.InputStream, t7.f] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.io.InputStream, t7.f] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap m17314f(android.content.Context r16, java.lang.String r17, int r18, int r19, float r20, android.graphics.Bitmap.Config r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 596
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpress.painter.util.AbstractC4101f.m17314f(android.content.Context, java.lang.String, int, int, float, android.graphics.Bitmap$Config):android.graphics.Bitmap");
    }

    /* renamed from: g */
    public static a m17315g(String str, int i11, int i12) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int iM17319k = (i11 > 0 || i12 > 0) ? m17319k(Math.max(1, Math.max((options.outWidth / i11) + 1, (options.outHeight / i12) + 1))) : 1;
        options.inJustDecodeBounds = false;
        options.inSampleSize = iM17319k;
        options.inPurgeable = true;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
        a aVar = new a();
        aVar.f14029a = options.inSampleSize;
        aVar.f14030b = bitmapDecodeFile;
        return aVar;
    }

    /* renamed from: h */
    public static int m17316h(int i11, int i12) {
        return (int) (((i11 * 1.0f) / i12) + 0.5f);
    }

    /* renamed from: i */
    public static boolean m17317i(String str, int i11, int i12) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        if (Math.max(options.outWidth, options.outHeight) > i11) {
            return true;
        }
        return m17318j(str, i12);
    }

    /* renamed from: j */
    public static boolean m17318j(String str, int i11) {
        return (AbstractC4098c.m17292f(new File(str)) * 1000.0d) - ((double) i11) > 0.0d;
    }

    /* renamed from: k */
    public static int m17319k(int i11) {
        if (i11 <= 0 || i11 > 1073741824) {
            throw new IllegalArgumentException();
        }
        int i12 = i11 - 1;
        int i13 = i12 | (i12 >> 16);
        int i14 = i13 | (i13 >> 8);
        int i15 = i14 | (i14 >> 4);
        int i16 = i15 | (i15 >> 2);
        return (i16 | (i16 >> 1)) + 1;
    }

    /* renamed from: l */
    public static void m17320l(boolean z11) {
        f14027a = z11;
        m17312d();
    }

    /* renamed from: m */
    public static void m17321m(int i11) {
        f14028b = i11;
        m17312d();
    }
}
