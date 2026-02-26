package com.facebook.shimmer;

import android.content.res.TypedArray;
import android.graphics.RectF;
import com.p125uc.webview.export.extension.UCExtension;
import gw.AbstractC14973a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes4.dex */
public class Shimmer {

    /* renamed from: a */
    public final float[] f26494a = new float[4];

    /* renamed from: b */
    public final int[] f26495b = new int[4];

    /* renamed from: c */
    public final RectF f26496c = new RectF();

    /* renamed from: d */
    public int f26497d = 0;

    /* renamed from: e */
    public int f26498e = -1;

    /* renamed from: f */
    public int f26499f = 1291845631;

    /* renamed from: g */
    public int f26500g = 0;

    /* renamed from: h */
    public int f26501h = 0;

    /* renamed from: i */
    public int f26502i = 0;

    /* renamed from: j */
    public float f26503j = 1.0f;

    /* renamed from: k */
    public float f26504k = 1.0f;

    /* renamed from: l */
    public float f26505l = 0.0f;

    /* renamed from: m */
    public float f26506m = 0.5f;

    /* renamed from: n */
    public float f26507n = 20.0f;

    /* renamed from: o */
    public boolean f26508o = true;

    /* renamed from: p */
    public boolean f26509p = true;

    /* renamed from: q */
    public boolean f26510q = true;

    /* renamed from: r */
    public int f26511r = -1;

    /* renamed from: s */
    public int f26512s = 1;

    /* renamed from: t */
    public long f26513t = 1000;

    /* renamed from: u */
    public long f26514u;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Direction {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Shape {
    }

    /* renamed from: com.facebook.shimmer.Shimmer$a */
    public static class C8544a extends AbstractC8545b {
        public C8544a() {
            this.f26515a.f26510q = true;
        }

        @Override // com.facebook.shimmer.Shimmer.AbstractC8545b
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public C8544a mo32358d() {
            return this;
        }
    }

    /* renamed from: com.facebook.shimmer.Shimmer$b */
    public static abstract class AbstractC8545b {

        /* renamed from: a */
        public final Shimmer f26515a = new Shimmer();

        /* renamed from: b */
        public static float m32360b(float f11, float f12, float f13) {
            return Math.min(f12, Math.max(f11, f13));
        }

        /* renamed from: a */
        public Shimmer m32361a() {
            this.f26515a.m32355b();
            this.f26515a.m32356c();
            return this.f26515a;
        }

        /* renamed from: c */
        public AbstractC8545b mo32362c(TypedArray typedArray) {
            if (typedArray.hasValue(AbstractC14973a.f44263e)) {
                m32365g(typedArray.getBoolean(AbstractC14973a.f44263e, this.f26515a.f26508o));
            }
            if (typedArray.hasValue(AbstractC14973a.f44260b)) {
                m32363e(typedArray.getBoolean(AbstractC14973a.f44260b, this.f26515a.f26509p));
            }
            if (typedArray.hasValue(AbstractC14973a.f44261c)) {
                m32364f(typedArray.getFloat(AbstractC14973a.f44261c, 0.3f));
            }
            if (typedArray.hasValue(AbstractC14973a.f44271m)) {
                m32372n(typedArray.getFloat(AbstractC14973a.f44271m, 1.0f));
            }
            if (typedArray.hasValue(AbstractC14973a.f44267i)) {
                m32368j(typedArray.getInt(AbstractC14973a.f44267i, (int) this.f26515a.f26513t));
            }
            if (typedArray.hasValue(AbstractC14973a.f44274p)) {
                m32374p(typedArray.getInt(AbstractC14973a.f44274p, this.f26515a.f26511r));
            }
            if (typedArray.hasValue(AbstractC14973a.f44275q)) {
                m32375q(typedArray.getInt(AbstractC14973a.f44275q, (int) this.f26515a.f26514u));
            }
            if (typedArray.hasValue(AbstractC14973a.f44276r)) {
                m32376r(typedArray.getInt(AbstractC14973a.f44276r, this.f26515a.f26512s));
            }
            if (typedArray.hasValue(AbstractC14973a.f44265g)) {
                int i11 = typedArray.getInt(AbstractC14973a.f44265g, this.f26515a.f26497d);
                if (i11 == 1) {
                    m32366h(1);
                } else if (i11 == 2) {
                    m32366h(2);
                } else if (i11 != 3) {
                    m32366h(0);
                } else {
                    m32366h(3);
                }
            }
            if (typedArray.hasValue(AbstractC14973a.f44277s)) {
                if (typedArray.getInt(AbstractC14973a.f44277s, this.f26515a.f26500g) != 1) {
                    m32377s(0);
                } else {
                    m32377s(1);
                }
            }
            if (typedArray.hasValue(AbstractC14973a.f44266h)) {
                m32367i(typedArray.getFloat(AbstractC14973a.f44266h, this.f26515a.f26506m));
            }
            if (typedArray.hasValue(AbstractC14973a.f44269k)) {
                m32370l(typedArray.getDimensionPixelSize(AbstractC14973a.f44269k, this.f26515a.f26501h));
            }
            if (typedArray.hasValue(AbstractC14973a.f44268j)) {
                m32369k(typedArray.getDimensionPixelSize(AbstractC14973a.f44268j, this.f26515a.f26502i));
            }
            if (typedArray.hasValue(AbstractC14973a.f44273o)) {
                m32373o(typedArray.getFloat(AbstractC14973a.f44273o, this.f26515a.f26505l));
            }
            if (typedArray.hasValue(AbstractC14973a.f44279u)) {
                m32379u(typedArray.getFloat(AbstractC14973a.f44279u, this.f26515a.f26503j));
            }
            if (typedArray.hasValue(AbstractC14973a.f44270l)) {
                m32371m(typedArray.getFloat(AbstractC14973a.f44270l, this.f26515a.f26504k));
            }
            if (typedArray.hasValue(AbstractC14973a.f44278t)) {
                m32378t(typedArray.getFloat(AbstractC14973a.f44278t, this.f26515a.f26507n));
            }
            return mo32358d();
        }

        /* renamed from: d */
        public abstract AbstractC8545b mo32358d();

        /* renamed from: e */
        public AbstractC8545b m32363e(boolean z11) {
            this.f26515a.f26509p = z11;
            return mo32358d();
        }

        /* renamed from: f */
        public AbstractC8545b m32364f(float f11) {
            int iM32360b = (int) (m32360b(0.0f, 1.0f, f11) * 255.0f);
            Shimmer shimmer = this.f26515a;
            shimmer.f26499f = (iM32360b << 24) | (shimmer.f26499f & 16777215);
            return mo32358d();
        }

        /* renamed from: g */
        public AbstractC8545b m32365g(boolean z11) {
            this.f26515a.f26508o = z11;
            return mo32358d();
        }

        /* renamed from: h */
        public AbstractC8545b m32366h(int i11) {
            this.f26515a.f26497d = i11;
            return mo32358d();
        }

        /* renamed from: i */
        public AbstractC8545b m32367i(float f11) {
            if (f11 >= 0.0f) {
                this.f26515a.f26506m = f11;
                return mo32358d();
            }
            throw new IllegalArgumentException("Given invalid dropoff value: " + f11);
        }

        /* renamed from: j */
        public AbstractC8545b m32368j(long j11) {
            if (j11 >= 0) {
                this.f26515a.f26513t = j11;
                return mo32358d();
            }
            throw new IllegalArgumentException("Given a negative duration: " + j11);
        }

        /* renamed from: k */
        public AbstractC8545b m32369k(int i11) {
            if (i11 >= 0) {
                this.f26515a.f26502i = i11;
                return mo32358d();
            }
            throw new IllegalArgumentException("Given invalid height: " + i11);
        }

        /* renamed from: l */
        public AbstractC8545b m32370l(int i11) {
            if (i11 >= 0) {
                this.f26515a.f26501h = i11;
                return mo32358d();
            }
            throw new IllegalArgumentException("Given invalid width: " + i11);
        }

        /* renamed from: m */
        public AbstractC8545b m32371m(float f11) {
            if (f11 >= 0.0f) {
                this.f26515a.f26504k = f11;
                return mo32358d();
            }
            throw new IllegalArgumentException("Given invalid height ratio: " + f11);
        }

        /* renamed from: n */
        public AbstractC8545b m32372n(float f11) {
            int iM32360b = (int) (m32360b(0.0f, 1.0f, f11) * 255.0f);
            Shimmer shimmer = this.f26515a;
            shimmer.f26498e = (iM32360b << 24) | (shimmer.f26498e & 16777215);
            return mo32358d();
        }

        /* renamed from: o */
        public AbstractC8545b m32373o(float f11) {
            if (f11 >= 0.0f) {
                this.f26515a.f26505l = f11;
                return mo32358d();
            }
            throw new IllegalArgumentException("Given invalid intensity value: " + f11);
        }

        /* renamed from: p */
        public AbstractC8545b m32374p(int i11) {
            this.f26515a.f26511r = i11;
            return mo32358d();
        }

        /* renamed from: q */
        public AbstractC8545b m32375q(long j11) {
            if (j11 >= 0) {
                this.f26515a.f26514u = j11;
                return mo32358d();
            }
            throw new IllegalArgumentException("Given a negative repeat delay: " + j11);
        }

        /* renamed from: r */
        public AbstractC8545b m32376r(int i11) {
            this.f26515a.f26512s = i11;
            return mo32358d();
        }

        /* renamed from: s */
        public AbstractC8545b m32377s(int i11) {
            this.f26515a.f26500g = i11;
            return mo32358d();
        }

        /* renamed from: t */
        public AbstractC8545b m32378t(float f11) {
            this.f26515a.f26507n = f11;
            return mo32358d();
        }

        /* renamed from: u */
        public AbstractC8545b m32379u(float f11) {
            if (f11 >= 0.0f) {
                this.f26515a.f26503j = f11;
                return mo32358d();
            }
            throw new IllegalArgumentException("Given invalid width ratio: " + f11);
        }
    }

    /* renamed from: com.facebook.shimmer.Shimmer$c */
    public static class C8546c extends AbstractC8545b {
        public C8546c() {
            this.f26515a.f26510q = false;
        }

        @Override // com.facebook.shimmer.Shimmer.AbstractC8545b
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public C8546c mo32362c(TypedArray typedArray) {
            super.mo32362c(typedArray);
            if (typedArray.hasValue(AbstractC14973a.f44262d)) {
                m32382x(typedArray.getColor(AbstractC14973a.f44262d, this.f26515a.f26499f));
            }
            if (typedArray.hasValue(AbstractC14973a.f44272n)) {
                m32383y(typedArray.getColor(AbstractC14973a.f44272n, this.f26515a.f26498e));
            }
            return mo32358d();
        }

        @Override // com.facebook.shimmer.Shimmer.AbstractC8545b
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public C8546c mo32358d() {
            return this;
        }

        /* renamed from: x */
        public C8546c m32382x(int i11) {
            Shimmer shimmer = this.f26515a;
            shimmer.f26499f = (i11 & 16777215) | (shimmer.f26499f & UCExtension.EXTEND_INPUT_TYPE_MASK);
            return mo32358d();
        }

        /* renamed from: y */
        public C8546c m32383y(int i11) {
            this.f26515a.f26498e = i11;
            return mo32358d();
        }
    }

    /* renamed from: a */
    public int m32354a(int i11) {
        int i12 = this.f26502i;
        return i12 > 0 ? i12 : Math.round(this.f26504k * i11);
    }

    /* renamed from: b */
    public void m32355b() {
        if (this.f26500g != 1) {
            int[] iArr = this.f26495b;
            int i11 = this.f26499f;
            iArr[0] = i11;
            int i12 = this.f26498e;
            iArr[1] = i12;
            iArr[2] = i12;
            iArr[3] = i11;
            return;
        }
        int[] iArr2 = this.f26495b;
        int i13 = this.f26498e;
        iArr2[0] = i13;
        iArr2[1] = i13;
        int i14 = this.f26499f;
        iArr2[2] = i14;
        iArr2[3] = i14;
    }

    /* renamed from: c */
    public void m32356c() {
        if (this.f26500g != 1) {
            this.f26494a[0] = Math.max(((1.0f - this.f26505l) - this.f26506m) / 2.0f, 0.0f);
            this.f26494a[1] = Math.max(((1.0f - this.f26505l) - 0.001f) / 2.0f, 0.0f);
            this.f26494a[2] = Math.min(((this.f26505l + 1.0f) + 0.001f) / 2.0f, 1.0f);
            this.f26494a[3] = Math.min(((this.f26505l + 1.0f) + this.f26506m) / 2.0f, 1.0f);
            return;
        }
        float[] fArr = this.f26494a;
        fArr[0] = 0.0f;
        fArr[1] = Math.min(this.f26505l, 1.0f);
        this.f26494a[2] = Math.min(this.f26505l + this.f26506m, 1.0f);
        this.f26494a[3] = 1.0f;
    }

    /* renamed from: d */
    public int m32357d(int i11) {
        int i12 = this.f26501h;
        return i12 > 0 ? i12 : Math.round(this.f26503j * i11);
    }
}
