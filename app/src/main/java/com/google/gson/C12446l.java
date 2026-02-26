package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import java.math.BigInteger;
import p315j$.util.Objects;

/* renamed from: com.google.gson.l */
/* loaded from: classes.dex */
public final class C12446l extends AbstractC12373i {

    /* renamed from: a */
    public final Object f37411a;

    public C12446l(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f37411a = bool;
    }

    /* renamed from: w */
    public static boolean m44852w(C12446l c12446l) {
        Object obj = c12446l.f37411a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C12446l.class != obj.getClass()) {
            return false;
        }
        C12446l c12446l = (C12446l) obj;
        if (this.f37411a == null) {
            return c12446l.f37411a == null;
        }
        if (m44852w(this) && m44852w(c12446l)) {
            return m44856u().longValue() == c12446l.m44856u().longValue();
        }
        Object obj2 = this.f37411a;
        if (!(obj2 instanceof Number) || !(c12446l.f37411a instanceof Number)) {
            return obj2.equals(c12446l.f37411a);
        }
        double dDoubleValue = m44856u().doubleValue();
        double dDoubleValue2 = c12446l.m44856u().doubleValue();
        return dDoubleValue == dDoubleValue2 || (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2));
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f37411a == null) {
            return 31;
        }
        if (m44852w(this)) {
            jDoubleToLongBits = m44856u().longValue();
        } else {
            Object obj = this.f37411a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(m44856u().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    @Override // com.google.gson.AbstractC12373i
    /* renamed from: i */
    public long mo44625i() {
        return m44858x() ? m44856u().longValue() : Long.parseLong(mo44626k());
    }

    @Override // com.google.gson.AbstractC12373i
    /* renamed from: k */
    public String mo44626k() {
        Object obj = this.f37411a;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (m44858x()) {
            return m44856u().toString();
        }
        if (m44857v()) {
            return ((Boolean) this.f37411a).toString();
        }
        throw new AssertionError("Unexpected value type: " + this.f37411a.getClass());
    }

    /* renamed from: r */
    public boolean m44853r() {
        return m44857v() ? ((Boolean) this.f37411a).booleanValue() : Boolean.parseBoolean(mo44626k());
    }

    /* renamed from: s */
    public double m44854s() {
        return m44858x() ? m44856u().doubleValue() : Double.parseDouble(mo44626k());
    }

    /* renamed from: t */
    public int m44855t() {
        return m44858x() ? m44856u().intValue() : Integer.parseInt(mo44626k());
    }

    /* renamed from: u */
    public Number m44856u() {
        Object obj = this.f37411a;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new LazilyParsedNumber((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    /* renamed from: v */
    public boolean m44857v() {
        return this.f37411a instanceof Boolean;
    }

    /* renamed from: x */
    public boolean m44858x() {
        return this.f37411a instanceof Number;
    }

    /* renamed from: y */
    public boolean m44859y() {
        return this.f37411a instanceof String;
    }

    public C12446l(Number number) {
        Objects.requireNonNull(number);
        this.f37411a = number;
    }

    public C12446l(String str) {
        Objects.requireNonNull(str);
        this.f37411a = str;
    }
}
