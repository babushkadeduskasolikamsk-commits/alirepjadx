package p315j$.time.temporal;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p315j$.time.DateTimeException;

/* renamed from: j$.time.temporal.s */
/* loaded from: classes2.dex */
public final class C17011s implements Serializable {
    private static final long serialVersionUID = -7317881728594519368L;

    /* renamed from: a */
    public final long f49652a;

    /* renamed from: b */
    public final long f49653b;

    /* renamed from: c */
    public final long f49654c;

    /* renamed from: d */
    public final long f49655d;

    /* renamed from: f */
    public static C17011s m56239f(long j11, long j12) {
        if (j11 > j12) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new C17011s(j11, j11, j12, j12);
    }

    /* renamed from: g */
    public static C17011s m56240g(long j11, long j12, long j13) {
        if (j11 > 1) {
            throw new IllegalArgumentException("Smallest minimum value must be less than largest minimum value");
        }
        if (j12 > j13) {
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        if (1 > j13) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new C17011s(j11, 1L, j12, j13);
    }

    public C17011s(long j11, long j12, long j13, long j14) {
        this.f49652a = j11;
        this.f49653b = j12;
        this.f49654c = j13;
        this.f49655d = j14;
    }

    /* renamed from: d */
    public final boolean m56244d() {
        return this.f49652a >= -2147483648L && this.f49655d <= 2147483647L;
    }

    /* renamed from: e */
    public final boolean m56245e(long j11) {
        return j11 >= this.f49652a && j11 <= this.f49655d;
    }

    /* renamed from: a */
    public final int m56241a(TemporalField temporalField, long j11) {
        if (m56244d() && m56245e(j11)) {
            return (int) j11;
        }
        throw new DateTimeException(m56243c(temporalField, j11));
    }

    /* renamed from: b */
    public final void m56242b(TemporalField temporalField, long j11) {
        if (!m56245e(j11)) {
            throw new DateTimeException(m56243c(temporalField, j11));
        }
    }

    /* renamed from: c */
    public final String m56243c(TemporalField temporalField, long j11) {
        if (temporalField != null) {
            return "Invalid value for " + temporalField + " (valid values " + this + "): " + j11;
        }
        return "Invalid value (valid values " + this + "): " + j11;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        long j11 = this.f49652a;
        long j12 = this.f49653b;
        if (j11 > j12) {
            throw new InvalidObjectException("Smallest minimum value must be less than largest minimum value");
        }
        long j13 = this.f49654c;
        long j14 = this.f49655d;
        if (j13 > j14) {
            throw new InvalidObjectException("Smallest maximum value must be less than largest maximum value");
        }
        if (j12 > j14) {
            throw new InvalidObjectException("Minimum value must be less than maximum value");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C17011s) {
            C17011s c17011s = (C17011s) obj;
            if (this.f49652a == c17011s.f49652a && this.f49653b == c17011s.f49653b && this.f49654c == c17011s.f49654c && this.f49655d == c17011s.f49655d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f49652a;
        long j12 = this.f49653b;
        long j13 = j11 + (j12 << 16) + (j12 >> 48);
        long j14 = this.f49654c;
        long j15 = j13 + (j14 << 32) + (j14 >> 32);
        long j16 = this.f49655d;
        long j17 = j15 + (j16 << 48) + (j16 >> 16);
        return (int) (j17 ^ (j17 >>> 32));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f49652a);
        if (this.f49652a != this.f49653b) {
            sb2.append('/');
            sb2.append(this.f49653b);
        }
        sb2.append(" - ");
        sb2.append(this.f49654c);
        if (this.f49654c != this.f49655d) {
            sb2.append('/');
            sb2.append(this.f49655d);
        }
        return sb2.toString();
    }
}
