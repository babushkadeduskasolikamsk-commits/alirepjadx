package coil.decode;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.exifinterface.media.ExifInterface;
import coil.util.AbstractC3817a;
import kotlin.jvm.internal.Intrinsics;
import okio.InterfaceC19785g;

/* renamed from: coil.decode.l */
/* loaded from: classes3.dex */
public final class C3748l {

    /* renamed from: a */
    public static final C3748l f12771a = new C3748l();

    /* renamed from: b */
    public static final Paint f12772b = new Paint(3);

    /* renamed from: a */
    public final C3746j m16159a(String str, InterfaceC19785g interfaceC19785g, ExifOrientationPolicy exifOrientationPolicy) {
        if (!AbstractC3749m.m16163c(exifOrientationPolicy, str)) {
            return C3746j.f12766d;
        }
        ExifInterface exifInterface = new ExifInterface(new C3747k(interfaceC19785g.peek().mo63812c2()));
        return new C3746j(exifInterface.m9361J(), exifInterface.m9409y());
    }

    /* renamed from: b */
    public final Bitmap m16160b(Bitmap bitmap, C3746j c3746j) {
        Bitmap bitmapCreateBitmap;
        if (!c3746j.m16157b() && !AbstractC3749m.m16161a(c3746j)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width = bitmap.getWidth() / 2.0f;
        float height = bitmap.getHeight() / 2.0f;
        if (c3746j.m16157b()) {
            matrix.postScale(-1.0f, 1.0f, width, height);
        }
        if (AbstractC3749m.m16161a(c3746j)) {
            matrix.postRotate(c3746j.m16156a(), width, height);
        }
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        float f11 = rectF.left;
        if (f11 != 0.0f || rectF.top != 0.0f) {
            matrix.postTranslate(-f11, -rectF.top);
        }
        if (AbstractC3749m.m16162b(c3746j)) {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getHeight(), bitmap.getWidth(), AbstractC3817a.m16508c(bitmap));
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), AbstractC3817a.m16508c(bitmap));
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
        }
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, matrix, f12772b);
        bitmap.recycle();
        return bitmapCreateBitmap;
    }
}
