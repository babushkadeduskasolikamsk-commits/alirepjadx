package androidx.camera.core.impl.utils;

import android.graphics.RectF;
import android.util.Rational;
import android.util.Size;
import androidx.core.util.AbstractC1614i;
import java.util.Comparator;
import p405m1.AbstractC19013c;

/* renamed from: androidx.camera.core.impl.utils.a */
/* loaded from: classes3.dex */
public abstract class AbstractC1094a {

    /* renamed from: a */
    public static final Rational f3857a = new Rational(4, 3);

    /* renamed from: b */
    public static final Rational f3858b = new Rational(3, 4);

    /* renamed from: c */
    public static final Rational f3859c = new Rational(16, 9);

    /* renamed from: d */
    public static final Rational f3860d = new Rational(9, 16);

    /* renamed from: androidx.camera.core.impl.utils.a$a */
    public static final class a implements Comparator {

        /* renamed from: a */
        public final Rational f3861a;

        /* renamed from: b */
        public final RectF f3862b;

        /* renamed from: c */
        public final Rational f3863c;

        public a(Rational rational, Rational rational2) {
            this.f3861a = rational;
            this.f3863c = rational2 == null ? new Rational(4, 3) : rational2;
            this.f3862b = m4312d(rational);
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Rational rational, Rational rational2) {
            if (rational.equals(rational2)) {
                return 0;
            }
            RectF rectFM4312d = m4312d(rational);
            RectF rectFM4312d2 = m4312d(rational2);
            boolean zM4313e = m4313e(rectFM4312d, this.f3862b);
            boolean zM4313e2 = m4313e(rectFM4312d2, this.f3862b);
            if (zM4313e && zM4313e2) {
                return (int) Math.signum(m4310b(rectFM4312d) - m4310b(rectFM4312d2));
            }
            if (zM4313e) {
                return -1;
            }
            if (zM4313e2) {
                return 1;
            }
            return -((int) Math.signum(m4311c(rectFM4312d, this.f3862b) - m4311c(rectFM4312d2, this.f3862b)));
        }

        /* renamed from: b */
        public final float m4310b(RectF rectF) {
            return rectF.width() * rectF.height();
        }

        /* renamed from: c */
        public final float m4311c(RectF rectF, RectF rectF2) {
            return (rectF.width() < rectF2.width() ? rectF.width() : rectF2.width()) * (rectF.height() < rectF2.height() ? rectF.height() : rectF2.height());
        }

        /* renamed from: d */
        public final RectF m4312d(Rational rational) {
            return rational.floatValue() == this.f3863c.floatValue() ? new RectF(0.0f, 0.0f, this.f3863c.getNumerator(), this.f3863c.getDenominator()) : rational.floatValue() > this.f3863c.floatValue() ? new RectF(0.0f, 0.0f, this.f3863c.getNumerator(), (rational.getDenominator() * this.f3863c.getNumerator()) / rational.getNumerator()) : new RectF(0.0f, 0.0f, (rational.getNumerator() * this.f3863c.getDenominator()) / rational.getDenominator(), this.f3863c.getDenominator());
        }

        /* renamed from: e */
        public final boolean m4313e(RectF rectF, RectF rectF2) {
            return rectF.width() >= rectF2.width() && rectF.height() >= rectF2.height();
        }
    }

    /* renamed from: a */
    public static boolean m4305a(Size size, Rational rational) {
        return m4306b(size, rational, AbstractC19013c.f55385c);
    }

    /* renamed from: b */
    public static boolean m4306b(Size size, Rational rational, Size size2) {
        if (rational == null) {
            return false;
        }
        if (rational.equals(new Rational(size.getWidth(), size.getHeight()))) {
            return true;
        }
        if (AbstractC19013c.m60979c(size) >= AbstractC19013c.m60979c(size2)) {
            return m4307c(size, rational);
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m4307c(Size size, Rational rational) {
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rational2 = new Rational(rational.getDenominator(), rational.getNumerator());
        int i11 = width % 16;
        if (i11 == 0 && height % 16 == 0) {
            return m4308d(Math.max(0, height + (-16)), width, rational) || m4308d(Math.max(0, width + (-16)), height, rational2);
        }
        if (i11 == 0) {
            return m4308d(height, width, rational);
        }
        if (height % 16 == 0) {
            return m4308d(width, height, rational2);
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m4308d(int i11, int i12, Rational rational) {
        AbstractC1614i.m7162a(i12 % 16 == 0);
        double numerator = (i11 * rational.getNumerator()) / rational.getDenominator();
        return numerator > ((double) Math.max(0, i12 + (-16))) && numerator < ((double) (i12 + 16));
    }
}
