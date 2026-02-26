package p802z2;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.core.util.AbstractC1609d;

/* renamed from: z2.d */
/* loaded from: classes3.dex */
public abstract class AbstractC23302d implements Spannable {

    /* renamed from: z2.d$a */
    public static final class a {

        /* renamed from: a */
        public final TextPaint f69360a;

        /* renamed from: b */
        public final TextDirectionHeuristic f69361b;

        /* renamed from: c */
        public final int f69362c;

        /* renamed from: d */
        public final int f69363d;

        /* renamed from: e */
        public final PrecomputedText.Params f69364e;

        /* renamed from: z2.d$a$a, reason: collision with other inner class name */
        public static class C23871a {

            /* renamed from: a */
            public final TextPaint f69365a;

            /* renamed from: b */
            public TextDirectionHeuristic f69366b;

            /* renamed from: c */
            public int f69367c;

            /* renamed from: d */
            public int f69368d;

            public C23871a(TextPaint textPaint) {
                this.f69365a = textPaint;
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f69367c = 1;
                    this.f69368d = 1;
                } else {
                    this.f69368d = 0;
                    this.f69367c = 0;
                }
                this.f69366b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
            }

            /* renamed from: a */
            public a m73726a() {
                return new a(this.f69365a, this.f69366b, this.f69367c, this.f69368d);
            }

            /* renamed from: b */
            public C23871a m73727b(int i11) {
                this.f69367c = i11;
                return this;
            }

            /* renamed from: c */
            public C23871a m73728c(int i11) {
                this.f69368d = i11;
                return this;
            }

            /* renamed from: d */
            public C23871a m73729d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f69366b = textDirectionHeuristic;
                return this;
            }
        }

        public a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i11, int i12) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f69364e = AbstractC23301c.m73720a(textPaint).setBreakStrategy(i11).setHyphenationFrequency(i12).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f69364e = null;
            }
            this.f69360a = textPaint;
            this.f69361b = textDirectionHeuristic;
            this.f69362c = i11;
            this.f69363d = i12;
        }

        /* renamed from: a */
        public boolean m73721a(a aVar) {
            int i11 = Build.VERSION.SDK_INT;
            if ((i11 >= 23 && (this.f69362c != aVar.m73722b() || this.f69363d != aVar.m73723c())) || this.f69360a.getTextSize() != aVar.m73725e().getTextSize() || this.f69360a.getTextScaleX() != aVar.m73725e().getTextScaleX() || this.f69360a.getTextSkewX() != aVar.m73725e().getTextSkewX() || this.f69360a.getLetterSpacing() != aVar.m73725e().getLetterSpacing() || !TextUtils.equals(this.f69360a.getFontFeatureSettings(), aVar.m73725e().getFontFeatureSettings()) || this.f69360a.getFlags() != aVar.m73725e().getFlags()) {
                return false;
            }
            if (i11 >= 24) {
                if (!this.f69360a.getTextLocales().equals(aVar.m73725e().getTextLocales())) {
                    return false;
                }
            } else if (!this.f69360a.getTextLocale().equals(aVar.m73725e().getTextLocale())) {
                return false;
            }
            return this.f69360a.getTypeface() == null ? aVar.m73725e().getTypeface() == null : this.f69360a.getTypeface().equals(aVar.m73725e().getTypeface());
        }

        /* renamed from: b */
        public int m73722b() {
            return this.f69362c;
        }

        /* renamed from: c */
        public int m73723c() {
            return this.f69363d;
        }

        /* renamed from: d */
        public TextDirectionHeuristic m73724d() {
            return this.f69361b;
        }

        /* renamed from: e */
        public TextPaint m73725e() {
            return this.f69360a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return m73721a(aVar) && this.f69361b == aVar.m73724d();
        }

        public int hashCode() {
            return Build.VERSION.SDK_INT >= 24 ? AbstractC1609d.m7152b(Float.valueOf(this.f69360a.getTextSize()), Float.valueOf(this.f69360a.getTextScaleX()), Float.valueOf(this.f69360a.getTextSkewX()), Float.valueOf(this.f69360a.getLetterSpacing()), Integer.valueOf(this.f69360a.getFlags()), this.f69360a.getTextLocales(), this.f69360a.getTypeface(), Boolean.valueOf(this.f69360a.isElegantTextHeight()), this.f69361b, Integer.valueOf(this.f69362c), Integer.valueOf(this.f69363d)) : AbstractC1609d.m7152b(Float.valueOf(this.f69360a.getTextSize()), Float.valueOf(this.f69360a.getTextScaleX()), Float.valueOf(this.f69360a.getTextSkewX()), Float.valueOf(this.f69360a.getLetterSpacing()), Integer.valueOf(this.f69360a.getFlags()), this.f69360a.getTextLocale(), this.f69360a.getTypeface(), Boolean.valueOf(this.f69360a.isElegantTextHeight()), this.f69361b, Integer.valueOf(this.f69362c), Integer.valueOf(this.f69363d));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f69360a.getTextSize());
            sb2.append(", textScaleX=" + this.f69360a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f69360a.getTextSkewX());
            int i11 = Build.VERSION.SDK_INT;
            sb2.append(", letterSpacing=" + this.f69360a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f69360a.isElegantTextHeight());
            if (i11 >= 24) {
                sb2.append(", textLocale=" + this.f69360a.getTextLocales());
            } else {
                sb2.append(", textLocale=" + this.f69360a.getTextLocale());
            }
            sb2.append(", typeface=" + this.f69360a.getTypeface());
            if (i11 >= 26) {
                sb2.append(", variationSettings=" + this.f69360a.getFontVariationSettings());
            }
            sb2.append(", textDir=" + this.f69361b);
            sb2.append(", breakStrategy=" + this.f69362c);
            sb2.append(", hyphenationFrequency=" + this.f69363d);
            sb2.append("}");
            return sb2.toString();
        }

        public a(PrecomputedText.Params params) {
            this.f69360a = params.getTextPaint();
            this.f69361b = params.getTextDirection();
            this.f69362c = params.getBreakStrategy();
            this.f69363d = params.getHyphenationFrequency();
            this.f69364e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
