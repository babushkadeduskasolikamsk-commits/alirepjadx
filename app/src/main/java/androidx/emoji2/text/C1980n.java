package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* renamed from: androidx.emoji2.text.n */
/* loaded from: classes3.dex */
public final class C1980n extends AbstractC1974h {

    /* renamed from: g */
    public static Paint f7072g;

    /* renamed from: f */
    public TextPaint f7073f;

    public C1980n(TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        super(typefaceEmojiRasterizer);
    }

    /* renamed from: e */
    public static Paint m9330e() {
        if (f7072g == null) {
            TextPaint textPaint = new TextPaint();
            f7072g = textPaint;
            textPaint.setColor(EmojiCompat.m9172c().m9177d());
            f7072g.setStyle(Paint.Style.FILL);
        }
        return f7072g;
    }

    /* renamed from: c */
    public final TextPaint m9331c(CharSequence charSequence, int i11, int i12, Paint paint) {
        if (!(charSequence instanceof Spanned)) {
            if (paint instanceof TextPaint) {
                return (TextPaint) paint;
            }
            return null;
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i11, i12, CharacterStyle.class);
        if (characterStyleArr.length != 0) {
            if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                TextPaint textPaint = this.f7073f;
                if (textPaint == null) {
                    textPaint = new TextPaint();
                    this.f7073f = textPaint;
                }
                textPaint.set(paint);
                for (CharacterStyle characterStyle : characterStyleArr) {
                    characterStyle.updateDrawState(textPaint);
                }
                return textPaint;
            }
        }
        if (paint instanceof TextPaint) {
            return (TextPaint) paint;
        }
        return null;
    }

    /* renamed from: d */
    public void m9332d(Canvas canvas, TextPaint textPaint, float f11, float f12, float f13, float f14) {
        int color = textPaint.getColor();
        Paint.Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f11, f13, f12, f14, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i11, int i12, float f11, int i13, int i14, int i15, Paint paint) {
        TextPaint textPaintM9331c = m9331c(charSequence, i11, i12, paint);
        if (textPaintM9331c != null && textPaintM9331c.bgColor != 0) {
            m9332d(canvas, textPaintM9331c, f11, f11 + m9289b(), i13, i15);
        }
        Paint paint2 = textPaintM9331c;
        if (EmojiCompat.m9172c().m9179j()) {
            canvas.drawRect(f11, i13, f11 + m9289b(), i15, m9330e());
        }
        TypefaceEmojiRasterizer typefaceEmojiRasterizerM9288a = m9288a();
        float f12 = i14;
        if (paint2 == null) {
            paint2 = paint;
        }
        typefaceEmojiRasterizerM9288a.m9211a(canvas, f11, f12, paint2);
    }
}
