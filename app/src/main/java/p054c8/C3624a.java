package p054c8;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import com.bumptech.glide.load.resource.bitmap.AbstractC8404g;
import java.security.MessageDigest;
import p197ev.InterfaceC14298b;

/* renamed from: c8.a */
/* loaded from: classes4.dex */
public class C3624a extends AbstractC8404g {

    /* renamed from: b */
    public static final byte[] f12451b = "com.alibaba.aliexpress.painter.image.plugin.glide.transformation.CropCircleTransformation".getBytes(InterfaceC14298b.f42224a);

    @Override // com.bumptech.glide.load.resource.bitmap.AbstractC8404g
    /* renamed from: b */
    public Bitmap mo15775b(InterfaceC8339d interfaceC8339d, Bitmap bitmap, int i11, int i12) {
        int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
        int width = (bitmap.getWidth() - iMin) / 2;
        int height = (bitmap.getHeight() - iMin) / 2;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapMo31456c = interfaceC8339d.mo31456c(iMin, iMin, config);
        if (bitmapMo31456c == null) {
            bitmapMo31456c = Bitmap.createBitmap(iMin, iMin, config);
        }
        Canvas canvas = new Canvas(bitmapMo31456c);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        if (width != 0 || height != 0) {
            Matrix matrix = new Matrix();
            matrix.setTranslate(-width, -height);
            bitmapShader.setLocalMatrix(matrix);
        }
        paint.setShader(bitmapShader);
        paint.setAntiAlias(true);
        float f11 = iMin / 2.0f;
        canvas.drawCircle(f11, f11, f11, paint);
        return bitmapMo31456c;
    }

    @Override // p197ev.InterfaceC14298b
    public boolean equals(Object obj) {
        return obj instanceof C3624a;
    }

    @Override // p197ev.InterfaceC14298b
    public int hashCode() {
        return 1973032413;
    }

    @Override // p197ev.InterfaceC14298b
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f12451b);
    }
}
