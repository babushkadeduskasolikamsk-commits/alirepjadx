package p229fv;

import android.net.Uri;
import com.aliexpress.module.productdesc.service.pojo.Block;

/* renamed from: fv.b */
/* loaded from: classes.dex */
public abstract class AbstractC14642b {
    /* renamed from: a */
    public static boolean m51609a(Uri uri) {
        return m51611c(uri) && uri.getPathSegments().contains("picker");
    }

    /* renamed from: b */
    public static boolean m51610b(Uri uri) {
        return m51611c(uri) && !m51614f(uri);
    }

    /* renamed from: c */
    public static boolean m51611c(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && Block.BLOCK_TYPE_MEDIA.equals(uri.getAuthority());
    }

    /* renamed from: d */
    public static boolean m51612d(Uri uri) {
        return m51611c(uri) && m51614f(uri);
    }

    /* renamed from: e */
    public static boolean m51613e(int i11, int i12) {
        return i11 != Integer.MIN_VALUE && i12 != Integer.MIN_VALUE && i11 <= 512 && i12 <= 384;
    }

    /* renamed from: f */
    public static boolean m51614f(Uri uri) {
        return uri.getPathSegments().contains("video");
    }
}
