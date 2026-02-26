package p525qn;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.aliexpress.service.utils.AbstractC8190i;
import com.google.zxing.C12596b;
import com.google.zxing.C12598d;
import com.google.zxing.C12601e;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.p125uc.webview.export.extension.UCExtension;
import java.util.Hashtable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r50.C20673i;
import u50.C22004a;

/* renamed from: qn.a */
/* loaded from: classes4.dex */
public final class C20497a {

    /* renamed from: b */
    public static final a f60271b = new a(null);

    /* renamed from: a */
    public final C22004a f60272a = new C22004a();

    /* renamed from: qn.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    public final C12601e m65505a(Bitmap bitmap) {
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            C12596b c12596b = new C12596b(new C20673i(new C12598d(width, height, iArr)));
            try {
                Hashtable hashtable = new Hashtable();
                hashtable.put(DecodeHintType.CHARACTER_SET, "UTF8");
                return this.f60272a.m70196a(c12596b, hashtable);
            } catch (ChecksumException e11) {
                AbstractC8190i.m30864b("BarcodeScanner", "Checksum failed", e11, new Object[0]);
                return null;
            } catch (FormatException e12) {
                AbstractC8190i.m30864b("BarcodeScanner", "Format problem", e12, new Object[0]);
                return null;
            } catch (NotFoundException unused) {
                AbstractC8190i.m30867e("BarcodeScanner", "QR not found", new Object[0]);
                return null;
            }
        } catch (Throwable th2) {
            AbstractC8190i.m30864b("BarcodeScanner", "Failed to decode", th2, new Object[0]);
            return null;
        }
    }

    /* renamed from: b */
    public final Bitmap m65506b(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth() + 20, bitmap.getHeight() + 20, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(UCExtension.EXTEND_INPUT_TYPE_MASK);
        canvas.drawBitmap(bitmap, 10.0f, 10.0f, new Paint());
        return bitmapCreateBitmap;
    }

    /* renamed from: c */
    public final C12601e m65507c(Bitmap imageBitmap) {
        Intrinsics.checkNotNullParameter(imageBitmap, "imageBitmap");
        try {
            Hashtable hashtable = new Hashtable();
            hashtable.put(DecodeHintType.CHARACTER_SET, "UTF8");
            int width = imageBitmap.getWidth();
            int height = imageBitmap.getHeight();
            int[] iArr = new int[width * height];
            imageBitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            try {
                return this.f60272a.m70196a(new C12596b(new C20673i(new C12598d(width, height, iArr))), hashtable);
            } catch (ChecksumException e11) {
                AbstractC8190i.m30864b("BarcodeScanner", "Checksum failed", e11, new Object[0]);
                return null;
            } catch (FormatException e12) {
                AbstractC8190i.m30864b("BarcodeScanner", "Format problem", e12, new Object[0]);
                return m65505a(m65506b(imageBitmap));
            } catch (NotFoundException unused) {
                AbstractC8190i.m30867e("BarcodeScanner", "QR not found", new Object[0]);
                return null;
            }
        } catch (Throwable th2) {
            AbstractC8190i.m30864b("BarcodeScanner", "Failed to decode", th2, new Object[0]);
            return null;
        }
    }
}
