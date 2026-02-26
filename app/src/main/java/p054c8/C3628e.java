package p054c8;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import com.bumptech.glide.load.resource.bitmap.AbstractC8404g;
import java.security.MessageDigest;
import p197ev.InterfaceC14298b;

/* renamed from: c8.e */
/* loaded from: classes4.dex */
public class C3628e extends AbstractC8404g {

    /* renamed from: b */
    public float f12455b;

    public C3628e() {
        this.f12455b = 10.0f;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.AbstractC8404g
    /* renamed from: b */
    public Bitmap mo15775b(InterfaceC8339d interfaceC8339d, Bitmap bitmap, int i11, int i12) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapMo31456c = interfaceC8339d.mo31456c(width, height, Bitmap.Config.ARGB_8888);
        bitmapMo31456c.setHasAlpha(true);
        Canvas canvas = new Canvas(bitmapMo31456c);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        m15778c(canvas, paint, width, height);
        return bitmapMo31456c;
    }

    /* renamed from: c */
    public final void m15778c(Canvas canvas, Paint paint, int i11, int i12) {
        RectF rectF = new RectF(0.0f, 0.0f, i11, i12);
        float f11 = this.f12455b;
        canvas.drawRoundRect(rectF, f11, f11, paint);
    }

    /* renamed from: d */
    public final String m15779d() {
        return "com.alibaba.aliexpress.painter.image.plugin.glide.transformation.RoundCornerTransformation" + this.f12455b;
    }

    @Override // p197ev.InterfaceC14298b
    public boolean equals(Object obj) {
        return (obj instanceof C3628e) && ((C3628e) obj).f12455b == this.f12455b;
    }

    @Override // p197ev.InterfaceC14298b
    public int hashCode() {
        return m15779d().hashCode();
    }

    @Override // p197ev.InterfaceC14298b
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(m15779d().getBytes(InterfaceC14298b.f42224a));
    }

    public C3628e(int i11) {
        this.f12455b = 10.0f;
        if (i11 > 0) {
            this.f12455b = i11;
        }
    }
}
