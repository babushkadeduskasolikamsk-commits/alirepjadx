package p525qn;

import android.graphics.Bitmap;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* renamed from: qn.b */
/* loaded from: classes4.dex */
public abstract class AbstractC20498b {
    /* renamed from: a */
    public static final Bitmap m65508a(Bitmap bitmap, int i11) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        return bitmap.getByteCount() <= i11 ? bitmap : Bitmap.createScaledBitmap(bitmap, MathKt.roundToInt(bitmap.getWidth() / 2.0f), MathKt.roundToInt(bitmap.getHeight() / 2.0f), true);
    }

    /* renamed from: b */
    public static final String m65509b(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 52, byteArrayOutputStream);
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}
