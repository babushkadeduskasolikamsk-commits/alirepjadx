package androidx.camera.core;

import android.util.Rational;
import androidx.annotation.RestrictTo;
import androidx.core.util.AbstractC1614i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public final class ViewPort {

    /* renamed from: a */
    public int f3428a;

    /* renamed from: b */
    public Rational f3429b;

    /* renamed from: c */
    public int f3430c;

    /* renamed from: d */
    public int f3431d;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface LayoutDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ScaleType {
    }

    /* renamed from: androidx.camera.core.ViewPort$a */
    public static final class C0956a {

        /* renamed from: b */
        public final Rational f3433b;

        /* renamed from: c */
        public final int f3434c;

        /* renamed from: a */
        public int f3432a = 1;

        /* renamed from: d */
        public int f3435d = 0;

        public C0956a(Rational rational, int i11) {
            this.f3433b = rational;
            this.f3434c = i11;
        }

        /* renamed from: a */
        public ViewPort m3777a() {
            AbstractC1614i.m7169h(this.f3433b, "The crop aspect ratio must be set.");
            return new ViewPort(this.f3432a, this.f3433b, this.f3434c, this.f3435d);
        }

        /* renamed from: b */
        public C0956a m3778b(int i11) {
            this.f3435d = i11;
            return this;
        }

        /* renamed from: c */
        public C0956a m3779c(int i11) {
            this.f3432a = i11;
            return this;
        }
    }

    public ViewPort(int i11, Rational rational, int i12, int i13) {
        this.f3428a = i11;
        this.f3429b = rational;
        this.f3430c = i12;
        this.f3431d = i13;
    }

    /* renamed from: a */
    public Rational m3773a() {
        return this.f3429b;
    }

    /* renamed from: b */
    public int m3774b() {
        return this.f3431d;
    }

    /* renamed from: c */
    public int m3775c() {
        return this.f3430c;
    }

    /* renamed from: d */
    public int m3776d() {
        return this.f3428a;
    }
}
