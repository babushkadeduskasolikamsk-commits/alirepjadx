package coil.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.decode.C3744h;
import coil.size.AbstractC3808b;
import coil.size.C3813g;
import coil.size.Scale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* renamed from: coil.util.l */
/* loaded from: classes3.dex */
public final class C3828l {

    /* renamed from: a */
    public static final C3828l f13118a = new C3828l();

    /* renamed from: a */
    public final Bitmap m16556a(Drawable drawable, Bitmap.Config config, C3813g c3813g, Scale scale, boolean z11) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (m16557b(bitmap, config) && m16558c(z11, bitmap, c3813g, scale)) {
                return bitmap;
            }
        }
        Drawable drawableMutate = drawable.mutate();
        int iM16544o = AbstractC3826j.m16544o(drawableMutate);
        if (iM16544o <= 0) {
            iM16544o = 512;
        }
        int iM16537h = AbstractC3826j.m16537h(drawableMutate);
        int i11 = iM16537h > 0 ? iM16537h : 512;
        double dM16154c = C3744h.m16154c(iM16544o, i11, AbstractC3808b.m16486a(c3813g) ? iM16544o : AbstractC3826j.m16554y(c3813g.m16491d(), scale), AbstractC3808b.m16486a(c3813g) ? i11 : AbstractC3826j.m16554y(c3813g.m16490c(), scale), scale);
        int iRoundToInt = MathKt.roundToInt(iM16544o * dM16154c);
        int iRoundToInt2 = MathKt.roundToInt(dM16154c * i11);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iRoundToInt, iRoundToInt2, AbstractC3817a.m16510e(config));
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
        Rect bounds = drawableMutate.getBounds();
        int i12 = bounds.left;
        int i13 = bounds.top;
        int i14 = bounds.right;
        int i15 = bounds.bottom;
        drawableMutate.setBounds(0, 0, iRoundToInt, iRoundToInt2);
        drawableMutate.draw(new Canvas(bitmapCreateBitmap));
        drawableMutate.setBounds(i12, i13, i14, i15);
        return bitmapCreateBitmap;
    }

    /* renamed from: b */
    public final boolean m16557b(Bitmap bitmap, Bitmap.Config config) {
        return bitmap.getConfig() == AbstractC3817a.m16510e(config);
    }

    /* renamed from: c */
    public final boolean m16558c(boolean z11, Bitmap bitmap, C3813g c3813g, Scale scale) {
        if (z11) {
            return true;
        }
        return C3744h.m16154c(bitmap.getWidth(), bitmap.getHeight(), AbstractC3808b.m16486a(c3813g) ? bitmap.getWidth() : AbstractC3826j.m16554y(c3813g.m16491d(), scale), AbstractC3808b.m16486a(c3813g) ? bitmap.getHeight() : AbstractC3826j.m16554y(c3813g.m16490c(), scale), scale) == 1.0d;
    }
}
