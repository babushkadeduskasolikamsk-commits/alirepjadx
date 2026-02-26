package androidx.emoji2.text;

import android.os.Build;
import android.text.TextPaint;
import androidx.emoji2.text.EmojiCompat;
import p598s2.AbstractC21375d;

/* renamed from: androidx.emoji2.text.d */
/* loaded from: classes.dex */
public class C1967d implements EmojiCompat.InterfaceC1954e {

    /* renamed from: b */
    public static final ThreadLocal f7015b = new ThreadLocal();

    /* renamed from: a */
    public final TextPaint f7016a;

    public C1967d() {
        TextPaint textPaint = new TextPaint();
        this.f7016a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    /* renamed from: b */
    public static StringBuilder m9240b() {
        ThreadLocal threadLocal = f7015b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return (StringBuilder) threadLocal.get();
    }

    @Override // androidx.emoji2.text.EmojiCompat.InterfaceC1954e
    /* renamed from: a */
    public boolean mo9201a(CharSequence charSequence, int i11, int i12, int i13) {
        int i14 = Build.VERSION.SDK_INT;
        if (i14 < 23 && i13 > i14) {
            return false;
        }
        StringBuilder sbM9240b = m9240b();
        sbM9240b.setLength(0);
        while (i11 < i12) {
            sbM9240b.append(charSequence.charAt(i11));
            i11++;
        }
        return AbstractC21375d.m68594a(this.f7016a, sbM9240b.toString());
    }
}
