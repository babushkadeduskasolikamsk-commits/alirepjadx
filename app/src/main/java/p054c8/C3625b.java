package p054c8;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import com.bumptech.glide.load.resource.bitmap.AbstractC8400d0;
import com.bumptech.glide.load.resource.bitmap.AbstractC8404g;
import java.security.MessageDigest;
import p197ev.InterfaceC14298b;

/* renamed from: c8.b */
/* loaded from: classes4.dex */
public class C3625b extends AbstractC8404g {

    /* renamed from: b */
    public static final byte[] f12452b = "com.alibaba.aliexpress.painter.image.plugin.glide.transformation.CropTopTransformation".getBytes(InterfaceC14298b.f42224a);

    public C3625b(Context context) {
    }

    @Override // com.bumptech.glide.load.resource.bitmap.AbstractC8404g
    /* renamed from: b */
    public Bitmap mo15775b(InterfaceC8339d interfaceC8339d, Bitmap bitmap, int i11, int i12) {
        return m15776c(interfaceC8339d.mo31456c(i11, i12, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888), bitmap, i11, i12);
    }

    /* renamed from: c */
    public final Bitmap m15776c(Bitmap bitmap, Bitmap bitmap2, int i11, int i12) {
        float width;
        float width2;
        if (bitmap2 == null) {
            return null;
        }
        if (bitmap2.getWidth() == i11 && bitmap2.getHeight() == i12) {
            return bitmap2;
        }
        Matrix matrix = new Matrix();
        if (bitmap2.getWidth() * i12 > bitmap2.getHeight() * i11) {
            width = i12 / bitmap2.getHeight();
            width2 = (i11 - (bitmap2.getWidth() * width)) * 0.5f;
        } else {
            width = i11 / bitmap2.getWidth();
            bitmap2.getHeight();
            width2 = 0.0f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), 0.0f);
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(i11, i12, bitmap2.getConfig() != null ? bitmap2.getConfig() : Bitmap.Config.ARGB_8888);
        }
        AbstractC8400d0.m31691r(bitmap2, bitmap);
        new Canvas(bitmap).drawBitmap(bitmap2, matrix, new Paint(6));
        return bitmap;
    }

    @Override // p197ev.InterfaceC14298b
    public boolean equals(Object obj) {
        return obj instanceof C3625b;
    }

    @Override // p197ev.InterfaceC14298b
    public int hashCode() {
        return 719219802;
    }

    @Override // p197ev.InterfaceC14298b
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f12452b);
    }
}
