package p017aj;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import androidx.core.content.ContextCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: aj.a */
/* loaded from: classes4.dex */
public final class C0240a extends DynamicDrawableSpan {

    /* renamed from: a */
    public final Drawable f593a;

    public C0240a(Context context, int i11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawableM6903g = ContextCompat.m6903g(context, i11);
        if (drawableM6903g != null) {
            drawableM6903g.setBounds(0, 0, drawableM6903g.getIntrinsicWidth(), drawableM6903g.getIntrinsicHeight());
        }
        this.f593a = drawableM6903g;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i11, int i12, float f11, int i13, int i14, int i15, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Drawable drawable = this.f593a;
        if (drawable != null) {
            canvas.save();
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i16 = fontMetricsInt.descent;
            canvas.translate(f11, ((i14 + i16) - ((i16 - fontMetricsInt.ascent) / 2)) - (intrinsicHeight / 2));
            drawable.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        return this.f593a;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i11, int i12, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Drawable drawable = this.f593a;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return 0;
    }
}
