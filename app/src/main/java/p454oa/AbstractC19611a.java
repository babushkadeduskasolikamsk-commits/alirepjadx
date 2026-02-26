package p454oa;

import android.content.Context;
import android.graphics.Bitmap;

/* renamed from: oa.a */
/* loaded from: classes4.dex */
public abstract class AbstractC19611a {
    /* renamed from: a */
    public static Bitmap m62623a(Context context, Bitmap bitmap, int i11, int i12, boolean z11) {
        if (bitmap == null) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i11, i12, z11);
        if (context != null && context.getResources() != null) {
            bitmapCreateScaledBitmap.setDensity(context.getResources().getDisplayMetrics().densityDpi);
        }
        return bitmapCreateScaledBitmap;
    }
}
