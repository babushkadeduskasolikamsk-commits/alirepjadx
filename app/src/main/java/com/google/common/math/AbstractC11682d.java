package com.google.common.math;

import com.google.common.base.AbstractC11267o;

/* renamed from: com.google.common.math.d */
/* loaded from: classes5.dex */
public abstract class AbstractC11682d {

    /* renamed from: com.google.common.math.d$b */
    public static final class b {

        /* renamed from: a */
        public final double f35635a;

        /* renamed from: b */
        public final double f35636b;

        /* renamed from: a */
        public AbstractC11682d m41632a(double d11) {
            AbstractC11267o.m40603d(!Double.isNaN(d11));
            return AbstractC11680b.m41621c(d11) ? new d(d11, this.f35636b - (this.f35635a * d11)) : new e(this.f35635a);
        }

        public b(double d11, double d12) {
            this.f35635a = d11;
            this.f35636b = d12;
        }
    }

    /* renamed from: com.google.common.math.d$c */
    public static final class c extends AbstractC11682d {

        /* renamed from: a */
        public static final c f35637a = new c();

        public String toString() {
            return "NaN";
        }
    }

    /* renamed from: com.google.common.math.d$d */
    public static final class d extends AbstractC11682d {

        /* renamed from: a */
        public final double f35638a;

        /* renamed from: b */
        public final double f35639b;

        /* renamed from: c */
        public AbstractC11682d f35640c = null;

        public d(double d11, double d12) {
            this.f35638a = d11;
            this.f35639b = d12;
        }

        public String toString() {
            return String.format("y = %g * x + %g", Double.valueOf(this.f35638a), Double.valueOf(this.f35639b));
        }
    }

    /* renamed from: com.google.common.math.d$e */
    public static final class e extends AbstractC11682d {

        /* renamed from: a */
        public final double f35641a;

        /* renamed from: b */
        public AbstractC11682d f35642b = null;

        public e(double d11) {
            this.f35641a = d11;
        }

        public String toString() {
            return String.format("x = %g", Double.valueOf(this.f35641a));
        }
    }

    /* renamed from: a */
    public static AbstractC11682d m41628a() {
        return c.f35637a;
    }

    /* renamed from: b */
    public static AbstractC11682d m41629b(double d11) {
        AbstractC11267o.m40603d(AbstractC11680b.m41621c(d11));
        return new d(0.0d, d11);
    }

    /* renamed from: c */
    public static b m41630c(double d11, double d12) {
        AbstractC11267o.m40603d(AbstractC11680b.m41621c(d11) && AbstractC11680b.m41621c(d12));
        return new b(d11, d12);
    }

    /* renamed from: d */
    public static AbstractC11682d m41631d(double d11) {
        AbstractC11267o.m40603d(AbstractC11680b.m41621c(d11));
        return new e(d11);
    }
}
