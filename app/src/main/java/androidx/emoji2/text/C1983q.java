package androidx.emoji2.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import p315j$.util.stream.IntStream;
import p802z2.AbstractC23302d;

/* renamed from: androidx.emoji2.text.q */
/* loaded from: classes.dex */
public class C1983q implements Spannable {

    /* renamed from: a */
    public boolean f7074a = false;

    /* renamed from: b */
    public Spannable f7075b;

    /* renamed from: androidx.emoji2.text.q$a */
    /* loaded from: classes3.dex */
    public static class a {
        /* renamed from: a */
        public static IntStream m9338a(CharSequence charSequence) {
            return IntStream.VivifiedWrapper.convert(charSequence.chars());
        }

        /* renamed from: b */
        public static IntStream m9339b(CharSequence charSequence) {
            return IntStream.VivifiedWrapper.convert(charSequence.codePoints());
        }
    }

    /* renamed from: androidx.emoji2.text.q$b */
    /* loaded from: classes3.dex */
    public static class b {
        /* renamed from: a */
        public boolean mo9340a(CharSequence charSequence) {
            return charSequence instanceof AbstractC23302d;
        }
    }

    /* renamed from: androidx.emoji2.text.q$c */
    /* loaded from: classes3.dex */
    public static class c extends b {
        @Override // androidx.emoji2.text.C1983q.b
        /* renamed from: a */
        public boolean mo9340a(CharSequence charSequence) {
            return C1984r.m9341a(charSequence) || (charSequence instanceof AbstractC23302d);
        }
    }

    public C1983q(Spannable spannable) {
        this.f7075b = spannable;
    }

    /* renamed from: c */
    public static b m9335c() {
        return Build.VERSION.SDK_INT < 28 ? new b() : new c();
    }

    /* renamed from: a */
    public final void m9336a() {
        Spannable spannable = this.f7075b;
        if (!this.f7074a && m9335c().mo9340a(spannable)) {
            this.f7075b = new SpannableString(spannable);
        }
        this.f7074a = true;
    }

    /* renamed from: b */
    public Spannable m9337b() {
        return this.f7075b;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i11) {
        return this.f7075b.charAt(i11);
    }

    @Override // java.lang.CharSequence
    public /* synthetic */ java.util.stream.IntStream chars() {
        return IntStream.Wrapper.convert(chars());
    }

    @Override // java.lang.CharSequence
    public /* synthetic */ java.util.stream.IntStream codePoints() {
        return IntStream.Wrapper.convert(codePoints());
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f7075b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f7075b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f7075b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public Object[] getSpans(int i11, int i12, Class cls) {
        return this.f7075b.getSpans(i11, i12, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f7075b.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i11, int i12, Class cls) {
        return this.f7075b.nextSpanTransition(i11, i12, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        m9336a();
        this.f7075b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i11, int i12, int i13) {
        m9336a();
        this.f7075b.setSpan(obj, i11, i12, i13);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i11, int i12) {
        return this.f7075b.subSequence(i11, i12);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f7075b.toString();
    }

    @Override // java.lang.CharSequence
    public IntStream chars() {
        return a.m9338a(this.f7075b);
    }

    @Override // java.lang.CharSequence
    public IntStream codePoints() {
        return a.m9339b(this.f7075b);
    }

    public C1983q(CharSequence charSequence) {
        this.f7075b = new SpannableString(charSequence);
    }
}
