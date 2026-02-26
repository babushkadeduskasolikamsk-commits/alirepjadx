package p315j$.time.format;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import p315j$.time.AbstractC16909b;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.TemporalField;
import p315j$.util.Objects;

/* renamed from: j$.time.format.g */
/* loaded from: classes2.dex */
public final class C16959g extends C16962j {

    /* renamed from: g */
    public final boolean f49533g;

    @Override // p315j$.time.format.C16962j
    /* renamed from: b */
    public final boolean mo56172b(C16974v c16974v) {
        return c16974v.f49581c && this.f49538b == this.f49539c && !this.f49533g;
    }

    @Override // p315j$.time.format.C16962j, p315j$.time.format.InterfaceC16957e
    /* renamed from: i */
    public final int mo56171i(C16974v c16974v, CharSequence charSequence, int i11) {
        boolean z11 = c16974v.f49581c;
        DateTimeFormatter dateTimeFormatter = c16974v.f49579a;
        int i12 = (z11 || mo56172b(c16974v)) ? this.f49538b : 0;
        int i13 = (c16974v.f49581c || mo56172b(c16974v)) ? this.f49539c : 9;
        int length = charSequence.length();
        if (i11 != length) {
            if (this.f49533g) {
                char cCharAt = charSequence.charAt(i11);
                dateTimeFormatter.f49504c.getClass();
                if (cCharAt == '.') {
                    i11++;
                } else if (i12 > 0) {
                    return ~i11;
                }
            }
            int i14 = i11;
            int i15 = i12 + i14;
            if (i15 > length) {
                return ~i14;
            }
            int iMin = Math.min(i13 + i14, length);
            int i16 = i14;
            int i17 = 0;
            while (true) {
                if (i16 >= iMin) {
                    break;
                }
                int i18 = i16 + 1;
                char cCharAt2 = charSequence.charAt(i16);
                dateTimeFormatter.f49504c.getClass();
                int i19 = cCharAt2 - '0';
                if (i19 < 0 || i19 > 9) {
                    i19 = -1;
                }
                if (i19 >= 0) {
                    i17 = (i17 * 10) + i19;
                    i16 = i18;
                } else if (i18 < i15) {
                    return ~i14;
                }
            }
            BigDecimal bigDecimalMovePointLeft = new BigDecimal(i17).movePointLeft(i16 - i14);
            C17011s c17011sMo56227m = this.f49537a.mo56227m();
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(c17011sMo56227m.f49652a);
            return c16974v.m56197f(this.f49537a, bigDecimalMovePointLeft.multiply(BigDecimal.valueOf(c17011sMo56227m.f49655d).subtract(bigDecimalValueOf).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(bigDecimalValueOf).longValueExact(), i14, i16);
        }
        if (i12 > 0) {
            return ~i11;
        }
        return i11;
    }

    public C16959g(TemporalField temporalField, int i11, int i12, boolean z11) {
        this(temporalField, i11, i12, z11, 0);
        Objects.requireNonNull(temporalField, "field");
        C17011s c17011sMo56227m = temporalField.mo56227m();
        if (c17011sMo56227m.f49652a != c17011sMo56227m.f49653b || c17011sMo56227m.f49654c != c17011sMo56227m.f49655d) {
            throw new IllegalArgumentException(AbstractC16909b.m56079a("Field must have a fixed set of values: ", temporalField));
        }
        if (i11 < 0 || i11 > 9) {
            throw new IllegalArgumentException("Minimum width must be from 0 to 9 inclusive but was " + i11);
        }
        if (i12 < 1 || i12 > 9) {
            throw new IllegalArgumentException("Maximum width must be from 1 to 9 inclusive but was " + i12);
        }
        if (i12 >= i11) {
            return;
        }
        throw new IllegalArgumentException("Maximum width must exceed or equal the minimum width but " + i12 + " < " + i11);
    }

    public C16959g(TemporalField temporalField, int i11, int i12, boolean z11, int i13) {
        super(temporalField, i11, i12, EnumC16950D.NOT_NEGATIVE, i13);
        this.f49533g = z11;
    }

    @Override // p315j$.time.format.C16962j
    /* renamed from: d */
    public final C16962j mo56173d() {
        if (this.f49541e == -1) {
            return this;
        }
        return new C16959g(this.f49537a, this.f49538b, this.f49539c, this.f49533g, -1);
    }

    @Override // p315j$.time.format.C16962j
    /* renamed from: e */
    public final C16962j mo56174e(int i11) {
        return new C16959g(this.f49537a, this.f49538b, this.f49539c, this.f49533g, this.f49541e + i11);
    }

    @Override // p315j$.time.format.C16962j, p315j$.time.format.InterfaceC16957e
    /* renamed from: h */
    public final boolean mo56170h(C16976x c16976x, StringBuilder sb2) {
        TemporalField temporalField = this.f49537a;
        Long lM56199a = c16976x.m56199a(temporalField);
        if (lM56199a == null) {
            return false;
        }
        C16948B c16948b = c16976x.f49589b.f49504c;
        long jLongValue = lM56199a.longValue();
        C17011s c17011sMo56227m = temporalField.mo56227m();
        c17011sMo56227m.m56242b(temporalField, jLongValue);
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(c17011sMo56227m.f49652a);
        BigDecimal bigDecimalAdd = BigDecimal.valueOf(c17011sMo56227m.f49655d).subtract(bigDecimalValueOf).add(BigDecimal.ONE);
        BigDecimal bigDecimalSubtract = BigDecimal.valueOf(jLongValue).subtract(bigDecimalValueOf);
        RoundingMode roundingMode = RoundingMode.FLOOR;
        BigDecimal bigDecimalDivide = bigDecimalSubtract.divide(bigDecimalAdd, 9, roundingMode);
        BigDecimal bigDecimal = BigDecimal.ZERO;
        if (bigDecimalDivide.compareTo(bigDecimal) != 0) {
            bigDecimal = bigDecimalDivide.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimalDivide.stripTrailingZeros();
        }
        int iScale = bigDecimal.scale();
        boolean z11 = this.f49533g;
        int i11 = this.f49538b;
        if (iScale != 0) {
            String strSubstring = bigDecimal.setScale(Math.min(Math.max(bigDecimal.scale(), i11), this.f49539c), roundingMode).toPlainString().substring(2);
            c16948b.getClass();
            if (z11) {
                sb2.append('.');
            }
            sb2.append(strSubstring);
            return true;
        }
        if (i11 > 0) {
            if (z11) {
                c16948b.getClass();
                sb2.append('.');
            }
            for (int i12 = 0; i12 < i11; i12++) {
                c16948b.getClass();
                sb2.append('0');
            }
        }
        return true;
    }

    @Override // p315j$.time.format.C16962j
    public final String toString() {
        return "Fraction(" + this.f49537a + "," + this.f49538b + "," + this.f49539c + (this.f49533g ? ",DecimalPoint" : "") + ")";
    }
}
