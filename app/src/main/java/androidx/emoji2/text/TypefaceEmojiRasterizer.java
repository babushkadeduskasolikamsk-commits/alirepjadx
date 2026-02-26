package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.flatbuffer.C1970a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class TypefaceEmojiRasterizer {

    /* renamed from: d */
    public static final ThreadLocal f7009d = new ThreadLocal();

    /* renamed from: a */
    public final int f7010a;

    /* renamed from: b */
    public final C1978l f7011b;

    /* renamed from: c */
    public volatile int f7012c = 0;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface HasGlyph {
    }

    public TypefaceEmojiRasterizer(C1978l c1978l, int i11) {
        this.f7011b = c1978l;
        this.f7010a = i11;
    }

    /* renamed from: a */
    public void m9211a(Canvas canvas, float f11, float f12, Paint paint) {
        Typeface typefaceM9313g = this.f7011b.m9313g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(typefaceM9313g);
        canvas.drawText(this.f7011b.m9309c(), this.f7010a * 2, 2, f11, f12, paint);
        paint.setTypeface(typeface);
    }

    /* renamed from: b */
    public int m9212b(int i11) {
        return m9217g().m9247h(i11);
    }

    /* renamed from: c */
    public int m9213c() {
        return m9217g().m9248i();
    }

    /* renamed from: d */
    public int m9214d() {
        return this.f7012c & 3;
    }

    /* renamed from: e */
    public int m9215e() {
        return m9217g().m9250k();
    }

    /* renamed from: f */
    public int m9216f() {
        return m9217g().m9251l();
    }

    /* renamed from: g */
    public final C1970a m9217g() {
        ThreadLocal threadLocal = f7009d;
        C1970a c1970a = (C1970a) threadLocal.get();
        if (c1970a == null) {
            c1970a = new C1970a();
            threadLocal.set(c1970a);
        }
        this.f7011b.m9310d().m9258j(c1970a, this.f7010a);
        return c1970a;
    }

    /* renamed from: h */
    public short m9218h() {
        return m9217g().m9252m();
    }

    /* renamed from: i */
    public int m9219i() {
        return m9217g().m9253n();
    }

    /* renamed from: j */
    public boolean m9220j() {
        return m9217g().m9249j();
    }

    /* renamed from: k */
    public boolean m9221k() {
        return (this.f7012c & 4) > 0;
    }

    /* renamed from: l */
    public void m9222l(boolean z11) {
        int iM9214d = m9214d();
        if (z11) {
            this.f7012c = iM9214d | 4;
        } else {
            this.f7012c = iM9214d;
        }
    }

    /* renamed from: m */
    public void m9223m(boolean z11) {
        int i11 = this.f7012c & 4;
        this.f7012c = z11 ? i11 | 2 : i11 | 1;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        sb2.append(Integer.toHexString(m9216f()));
        sb2.append(", codepoints:");
        int iM9213c = m9213c();
        for (int i11 = 0; i11 < iM9213c; i11++) {
            sb2.append(Integer.toHexString(m9212b(i11)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
