package com.google.android.material.internal;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.core.util.AbstractC1614i;
import java.lang.reflect.Constructor;

/* loaded from: classes5.dex */
public final class StaticLayoutBuilderCompat {

    /* renamed from: n */
    public static final int f33638n;

    /* renamed from: o */
    public static boolean f33639o;

    /* renamed from: p */
    public static Constructor f33640p;

    /* renamed from: q */
    public static Object f33641q;

    /* renamed from: a */
    public CharSequence f33642a;

    /* renamed from: b */
    public final TextPaint f33643b;

    /* renamed from: c */
    public final int f33644c;

    /* renamed from: e */
    public int f33646e;

    /* renamed from: l */
    public boolean f33653l;

    /* renamed from: d */
    public int f33645d = 0;

    /* renamed from: f */
    public Layout.Alignment f33647f = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: g */
    public int f33648g = Integer.MAX_VALUE;

    /* renamed from: h */
    public float f33649h = 0.0f;

    /* renamed from: i */
    public float f33650i = 1.0f;

    /* renamed from: j */
    public int f33651j = f33638n;

    /* renamed from: k */
    public boolean f33652k = true;

    /* renamed from: m */
    public TextUtils.TruncateAt f33654m = null;

    public static class StaticLayoutBuilderCompatException extends Exception {
        public StaticLayoutBuilderCompatException(Throwable th2) {
            super("Error thrown initializing StaticLayout " + th2.getMessage(), th2);
        }
    }

    static {
        f33638n = Build.VERSION.SDK_INT >= 23 ? 1 : 0;
    }

    public StaticLayoutBuilderCompat(CharSequence charSequence, TextPaint textPaint, int i11) {
        this.f33642a = charSequence;
        this.f33643b = textPaint;
        this.f33644c = i11;
        this.f33646e = charSequence.length();
    }

    /* renamed from: c */
    public static StaticLayoutBuilderCompat m38968c(CharSequence charSequence, TextPaint textPaint, int i11) {
        return new StaticLayoutBuilderCompat(charSequence, textPaint, i11);
    }

    /* renamed from: a */
    public StaticLayout m38969a() throws NoSuchMethodException, SecurityException, StaticLayoutBuilderCompatException {
        if (this.f33642a == null) {
            this.f33642a = "";
        }
        int iMax = Math.max(0, this.f33644c);
        CharSequence charSequenceEllipsize = this.f33642a;
        if (this.f33648g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f33643b, iMax, this.f33654m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f33646e);
        this.f33646e = iMin;
        if (Build.VERSION.SDK_INT < 23) {
            m38970b();
            try {
                return (StaticLayout) ((Constructor) AbstractC1614i.m7168g(f33640p)).newInstance(charSequenceEllipsize, Integer.valueOf(this.f33645d), Integer.valueOf(this.f33646e), this.f33643b, Integer.valueOf(iMax), this.f33647f, AbstractC1614i.m7168g(f33641q), Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f33652k), null, Integer.valueOf(iMax), Integer.valueOf(this.f33648g));
            } catch (Exception e11) {
                throw new StaticLayoutBuilderCompatException(e11);
            }
        }
        if (this.f33653l && this.f33648g == 1) {
            this.f33647f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f33645d, iMin, this.f33643b, iMax);
        builderObtain.setAlignment(this.f33647f);
        builderObtain.setIncludePad(this.f33652k);
        builderObtain.setTextDirection(this.f33653l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f33654m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f33648g);
        float f11 = this.f33649h;
        if (f11 != 0.0f || this.f33650i != 1.0f) {
            builderObtain.setLineSpacing(f11, this.f33650i);
        }
        if (this.f33648g > 1) {
            builderObtain.setHyphenationFrequency(this.f33651j);
        }
        return builderObtain.build();
    }

    /* renamed from: b */
    public final void m38970b() throws NoSuchMethodException, SecurityException, StaticLayoutBuilderCompatException {
        if (f33639o) {
            return;
        }
        try {
            f33641q = this.f33653l && Build.VERSION.SDK_INT >= 23 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            Class cls = Integer.TYPE;
            Class cls2 = Float.TYPE;
            Constructor declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
            f33640p = declaredConstructor;
            declaredConstructor.setAccessible(true);
            f33639o = true;
        } catch (Exception e11) {
            throw new StaticLayoutBuilderCompatException(e11);
        }
    }

    /* renamed from: d */
    public StaticLayoutBuilderCompat m38971d(Layout.Alignment alignment) {
        this.f33647f = alignment;
        return this;
    }

    /* renamed from: e */
    public StaticLayoutBuilderCompat m38972e(TextUtils.TruncateAt truncateAt) {
        this.f33654m = truncateAt;
        return this;
    }

    /* renamed from: f */
    public StaticLayoutBuilderCompat m38973f(int i11) {
        this.f33651j = i11;
        return this;
    }

    /* renamed from: g */
    public StaticLayoutBuilderCompat m38974g(boolean z11) {
        this.f33652k = z11;
        return this;
    }

    /* renamed from: h */
    public StaticLayoutBuilderCompat m38975h(boolean z11) {
        this.f33653l = z11;
        return this;
    }

    /* renamed from: i */
    public StaticLayoutBuilderCompat m38976i(float f11, float f12) {
        this.f33649h = f11;
        this.f33650i = f12;
        return this;
    }

    /* renamed from: j */
    public StaticLayoutBuilderCompat m38977j(int i11) {
        this.f33648g = i11;
        return this;
    }

    /* renamed from: k */
    public StaticLayoutBuilderCompat m38978k(InterfaceC10964v interfaceC10964v) {
        return this;
    }
}
