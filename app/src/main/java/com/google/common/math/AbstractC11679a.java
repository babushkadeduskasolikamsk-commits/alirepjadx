package com.google.common.math;

import java.math.RoundingMode;

/* renamed from: com.google.common.math.a */
/* loaded from: classes5.dex */
public abstract class AbstractC11679a {

    /* renamed from: a */
    public static final double f35626a = Math.log(2.0d);

    /* renamed from: b */
    public static final double[] f35627b = {1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};

    /* renamed from: com.google.common.math.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f35628a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f35628a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35628a[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35628a[RoundingMode.CEILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f35628a[RoundingMode.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f35628a[RoundingMode.UP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f35628a[RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f35628a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f35628a[RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m41616a(double d11) {
        if (AbstractC11680b.m41621c(d11)) {
            return d11 == 0.0d || 52 - Long.numberOfTrailingZeros(AbstractC11680b.m41620b(d11)) <= Math.getExponent(d11);
        }
        return false;
    }

    /* renamed from: b */
    public static double m41617b(double d11, RoundingMode roundingMode) {
        if (!AbstractC11680b.m41621c(d11)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (a.f35628a[roundingMode.ordinal()]) {
            case 1:
                AbstractC11683e.m41636d(m41616a(d11));
                return d11;
            case 2:
                return (d11 >= 0.0d || m41616a(d11)) ? d11 : ((long) d11) - 1;
            case 3:
                return (d11 <= 0.0d || m41616a(d11)) ? d11 : ((long) d11) + 1;
            case 4:
                return d11;
            case 5:
                if (m41616a(d11)) {
                    return d11;
                }
                return ((long) d11) + (d11 > 0.0d ? 1 : -1);
            case 6:
                return Math.rint(d11);
            case 7:
                double dRint = Math.rint(d11);
                return Math.abs(d11 - dRint) == 0.5d ? d11 + Math.copySign(0.5d, d11) : dRint;
            case 8:
                double dRint2 = Math.rint(d11);
                return Math.abs(d11 - dRint2) == 0.5d ? d11 : dRint2;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: c */
    public static long m41618c(double d11, RoundingMode roundingMode) {
        double dM41617b = m41617b(d11, roundingMode);
        AbstractC11683e.m41633a(((-9.223372036854776E18d) - dM41617b < 1.0d) & (dM41617b < 9.223372036854776E18d), d11, roundingMode);
        return (long) dM41617b;
    }
}
