package p315j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigInteger;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.temporal.EnumC16993a;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.InterfaceC17007o;

/* loaded from: classes2.dex */
public final class Duration implements InterfaceC17007o, Comparable<Duration>, Serializable {

    /* renamed from: c */
    public static final Duration f49387c = new Duration(0, 0);
    private static final long serialVersionUID = 3078945930695997490L;

    /* renamed from: a */
    public final long f49388a;

    /* renamed from: b */
    public final int f49389b;

    @Override // java.lang.Comparable
    public final int compareTo(Duration duration) {
        Duration duration2 = duration;
        int iCompare = Long.compare(this.f49388a, duration2.f49388a);
        return iCompare != 0 ? iCompare : this.f49389b - duration2.f49389b;
    }

    static {
        BigInteger.valueOf(1000000000L);
    }

    public static Duration ofMinutes(long j11) {
        return m55989i(AbstractC16906a.m55939V(j11, 60), 0);
    }

    public static Duration ofSeconds(long j11, long j12) {
        return m55989i(AbstractC16906a.m55933P(j11, AbstractC16906a.m55938U(j12, 1000000000L)), (int) AbstractC16906a.m55937T(j12, 1000000000L));
    }

    /* renamed from: j */
    public static Duration m55990j(long j11) {
        long j12 = j11 / 1000000000;
        int i11 = (int) (j11 % 1000000000);
        if (i11 < 0) {
            i11 = (int) (i11 + 1000000000);
            j12--;
        }
        return m55989i(j12, i11);
    }

    /* renamed from: i */
    public static Duration m55989i(long j11, int i11) {
        if ((i11 | j11) == 0) {
            return f49387c;
        }
        return new Duration(j11, i11);
    }

    public Duration(long j11, int i11) {
        this.f49388a = j11;
        this.f49389b = i11;
    }

    public long getSeconds() {
        return this.f49388a;
    }

    public int getNano() {
        return this.f49389b;
    }

    @Override // p315j$.time.temporal.InterfaceC17007o
    /* renamed from: h */
    public final InterfaceC17004l mo55991h(InterfaceC17004l interfaceC17004l) {
        long j11 = this.f49388a;
        if (j11 != 0) {
            interfaceC17004l = interfaceC17004l.mo55997c(j11, EnumC16993a.SECONDS);
        }
        int i11 = this.f49389b;
        return i11 != 0 ? interfaceC17004l.mo55997c(i11, EnumC16993a.NANOS) : interfaceC17004l;
    }

    public long toMillis() {
        long j11 = this.f49388a;
        long j12 = this.f49389b;
        if (j11 < 0) {
            j11++;
            j12 -= 1000000000;
        }
        return AbstractC16906a.m55933P(AbstractC16906a.m55939V(j11, 1000), j12 / 1000000);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Duration) {
            Duration duration = (Duration) obj;
            if (this.f49388a == duration.f49388a && this.f49389b == duration.f49389b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f49388a;
        return (this.f49389b * 51) + ((int) (j11 ^ (j11 >>> 32)));
    }

    public final String toString() {
        if (this == f49387c) {
            return "PT0S";
        }
        long j11 = this.f49388a;
        if (j11 < 0 && this.f49389b > 0) {
            j11++;
        }
        long j12 = j11 / 3600;
        int i11 = (int) ((j11 % 3600) / 60);
        int i12 = (int) (j11 % 60);
        StringBuilder sb2 = new StringBuilder(24);
        sb2.append("PT");
        if (j12 != 0) {
            sb2.append(j12);
            sb2.append('H');
        }
        if (i11 != 0) {
            sb2.append(i11);
            sb2.append('M');
        }
        if (i12 == 0 && this.f49389b == 0 && sb2.length() > 2) {
            return sb2.toString();
        }
        if (this.f49388a < 0 && this.f49389b > 0 && i12 == 0) {
            sb2.append("-0");
        } else {
            sb2.append(i12);
        }
        if (this.f49389b > 0) {
            int length = sb2.length();
            if (this.f49388a < 0) {
                sb2.append(2000000000 - this.f49389b);
            } else {
                sb2.append(this.f49389b + 1000000000);
            }
            while (sb2.charAt(sb2.length() - 1) == '0') {
                sb2.setLength(sb2.length() - 1);
            }
            sb2.setCharAt(length, '.');
        }
        sb2.append('S');
        return sb2.toString();
    }

    private Object writeReplace() {
        return new C16987o((byte) 1, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
