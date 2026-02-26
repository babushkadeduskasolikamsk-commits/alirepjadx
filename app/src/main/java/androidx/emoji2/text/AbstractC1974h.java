package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.core.util.AbstractC1614i;

/* renamed from: androidx.emoji2.text.h */
/* loaded from: classes.dex */
public abstract class AbstractC1974h extends ReplacementSpan {

    /* renamed from: b */
    public final TypefaceEmojiRasterizer f7043b;

    /* renamed from: a */
    public final Paint.FontMetricsInt f7042a = new Paint.FontMetricsInt();

    /* renamed from: c */
    public short f7044c = -1;

    /* renamed from: d */
    public short f7045d = -1;

    /* renamed from: e */
    public float f7046e = 1.0f;

    public AbstractC1974h(TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        AbstractC1614i.m7169h(typefaceEmojiRasterizer, "rasterizer cannot be null");
        this.f7043b = typefaceEmojiRasterizer;
    }

    /* renamed from: a */
    public final TypefaceEmojiRasterizer m9288a() {
        return this.f7043b;
    }

    /* renamed from: b */
    public final int m9289b() {
        return this.f7044c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i11, int i12, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f7042a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f7042a;
        this.f7046e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f7043b.m9215e();
        this.f7045d = (short) (this.f7043b.m9215e() * this.f7046e);
        short sM9219i = (short) (this.f7043b.m9219i() * this.f7046e);
        this.f7044c = sM9219i;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f7042a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sM9219i;
    }
}
