package android.taobao.windvane.jsbridge.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.taobao.windvane.cache.C0288a;
import android.taobao.windvane.cache.C0291d;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationManagerCompat;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import p235g0.AbstractC14663d;
import p235g0.AbstractC14671l;
import p418n.AbstractC19261b;

/* loaded from: classes3.dex */
public class WVUtils {
    public static final String LOCAL_CAPTURE_IMAGE = "//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=";
    public static final String URL_DATA_CHAR = "?";
    public static final String URL_SEPARATOR = "//";

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0022: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:35), block:B:8:0x0022 */
    public static String bitmapToBase64(Bitmap bitmap) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        String strEncodeToString;
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        try {
            if (bitmap != null) {
                try {
                    byteArrayOutputStream2 = new ByteArrayOutputStream();
                } catch (IOException e11) {
                    e = e11;
                    byteArrayOutputStream2 = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (byteArrayOutputStream3 != null) {
                        try {
                            byteArrayOutputStream3.flush();
                            byteArrayOutputStream3.close();
                        } catch (Exception unused) {
                        }
                    }
                    throw th;
                }
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream2);
                    byteArrayOutputStream2.flush();
                    byteArrayOutputStream2.close();
                    strEncodeToString = Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 0);
                    byteArrayOutputStream3 = byteArrayOutputStream2;
                } catch (IOException e12) {
                    e = e12;
                    e.printStackTrace();
                    if (byteArrayOutputStream2 == null) {
                        return null;
                    }
                    try {
                        byteArrayOutputStream2.flush();
                        byteArrayOutputStream2.close();
                        return null;
                    } catch (Exception unused2) {
                        return null;
                    }
                }
            } else {
                strEncodeToString = null;
            }
            if (byteArrayOutputStream3 != null) {
                try {
                    byteArrayOutputStream3.flush();
                    byteArrayOutputStream3.close();
                } catch (Exception unused3) {
                }
            }
            return strEncodeToString;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream3 = byteArrayOutputStream;
        }
    }

    public static String getHost(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf(URL_DATA_CHAR);
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf);
        }
        if (str.startsWith(URL_SEPARATOR)) {
            str = "http:" + str;
        } else if (!str.contains("://")) {
            str = "http://" + str;
        }
        Uri uri = Uri.parse(str);
        if (uri == null) {
            return null;
        }
        return uri.getHost();
    }

    public static String getVirtualPath(Long l11) {
        return "//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=" + l11;
    }

    public static boolean isNotificationEnabled(Context context) {
        return NotificationManagerCompat.m6702b(context).m6703a();
    }

    public static long saveBitmapToCache(Bitmap bitmap) throws Throwable {
        FileOutputStream fileOutputStream;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0291d c0291d = new C0291d();
        c0291d.f725c = AbstractC14663d.m51687c("//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=" + jCurrentTimeMillis);
        c0291d.f726d = "image/jpeg";
        c0291d.f723a = System.currentTimeMillis() + 2592000000L;
        C0288a.m914c().m919f(c0291d, new byte[]{0});
        File file = new File(C0288a.m914c().m916b(true), c0291d.f725c);
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (Exception unused) {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.close();
            return jCurrentTimeMillis;
        } catch (Exception unused2) {
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 == null) {
                return 0L;
            }
            fileOutputStream2.close();
            return 0L;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            throw th;
        }
    }

    public static long saveBitmapToCache(File file) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        File file2 = new File(C0288a.m914c().m916b(true), AbstractC14663d.m51687c("//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=" + jCurrentTimeMillis));
        if (file != null && file.exists() && AbstractC19261b.m61821a(file, file2)) {
            return jCurrentTimeMillis;
        }
        AbstractC14671l.m51739u("WVUtils", "fail to copy " + file.getAbsolutePath());
        return 0L;
    }
}
