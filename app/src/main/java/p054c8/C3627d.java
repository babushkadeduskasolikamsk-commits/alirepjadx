package p054c8;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import com.bumptech.glide.load.resource.bitmap.AbstractC8404g;
import java.security.MessageDigest;
import p197ev.InterfaceC14298b;

/* renamed from: c8.d */
/* loaded from: classes4.dex */
public class C3627d extends AbstractC8404g {

    /* renamed from: b */
    public static final byte[] f12454b = "com.alibaba.aliexpress.painter.image.plugin.glide.transformation.MaskTransformation".getBytes(InterfaceC14298b.f42224a);

    public C3627d(Context context) {
    }

    @Override // com.bumptech.glide.load.resource.bitmap.AbstractC8404g
    /* renamed from: b */
    public Bitmap mo15775b(InterfaceC8339d interfaceC8339d, Bitmap bitmap, int i11, int i12) {
        return m15777c(interfaceC8339d, bitmap);
    }

    /* renamed from: c */
    public Bitmap m15777c(InterfaceC8339d interfaceC8339d, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapMo31456c = interfaceC8339d.mo31456c(width, height, config);
        if (bitmapMo31456c == null) {
            bitmapMo31456c = Bitmap.createBitmap(width, height, config);
        }
        Canvas canvas = new Canvas(bitmapMo31456c);
        Rect rect = new Rect(0, 0, width, height);
        Paint paint = new Paint();
        canvas.drawBitmap(bitmap, rect, rect, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        canvas.drawARGB(108, 0, 0, 0);
        return bitmapMo31456c;
    }

    @Override // p197ev.InterfaceC14298b
    public boolean equals(Object obj) {
        return obj instanceof C3627d;
    }

    @Override // p197ev.InterfaceC14298b
    public int hashCode() {
        return 243134281;
    }

    @Override // p197ev.InterfaceC14298b
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f12454b);
    }
}
