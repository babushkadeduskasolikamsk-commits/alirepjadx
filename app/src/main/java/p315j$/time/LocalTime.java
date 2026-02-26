package p315j$.time;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.time.DurationKt;
import kotlin.time.InstantKt;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.format.DateTimeFormatter;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17010r;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.EnumC16993a;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.InterfaceC17005m;
import p315j$.time.temporal.InterfaceC17009q;
import p315j$.time.temporal.TemporalAccessor;
import p315j$.time.temporal.TemporalField;
import p315j$.time.temporal.TemporalQuery;
import p315j$.util.Objects;

/* loaded from: classes2.dex */
public final class LocalTime implements InterfaceC17004l, InterfaceC17005m, Comparable<LocalTime>, Serializable {
    public static final LocalTime MAX;
    public static final LocalTime MIN;

    /* renamed from: e */
    public static final LocalTime f49397e;

    /* renamed from: f */
    public static final LocalTime[] f49398f = new LocalTime[24];
    private static final long serialVersionUID = 6414437269572265201L;

    /* renamed from: a */
    public final byte f49399a;

    /* renamed from: b */
    public final byte f49400b;

    /* renamed from: c */
    public final byte f49401c;

    /* renamed from: d */
    public final int f49402d;

    static {
        int i11 = 0;
        while (true) {
            LocalTime[] localTimeArr = f49398f;
            if (i11 < localTimeArr.length) {
                localTimeArr[i11] = new LocalTime(i11, 0, 0, 0);
                i11++;
            } else {
                LocalTime localTime = localTimeArr[0];
                f49397e = localTime;
                LocalTime localTime2 = localTimeArr[12];
                MIN = localTime;
                MAX = new LocalTime(23, 59, 59, 999999999);
                return;
            }
        }
    }

    /* renamed from: of */
    public static LocalTime m56046of(int i11, int i12, int i13, int i14) {
        ChronoField.HOUR_OF_DAY.m56222D(i11);
        ChronoField.MINUTE_OF_HOUR.m56222D(i12);
        ChronoField.SECOND_OF_MINUTE.m56222D(i13);
        ChronoField.NANO_OF_SECOND.m56222D(i14);
        return m56043M(i11, i12, i13, i14);
    }

    public static LocalTime ofNanoOfDay(long j11) {
        ChronoField.NANO_OF_DAY.m56222D(j11);
        int i11 = (int) (j11 / 3600000000000L);
        long j12 = j11 - (i11 * 3600000000000L);
        int i12 = (int) (j12 / 60000000000L);
        long j13 = j12 - (i12 * 60000000000L);
        int i13 = (int) (j13 / 1000000000);
        return m56043M(i11, i12, i13, (int) (j13 - (i13 * 1000000000)));
    }

    /* renamed from: N */
    public static LocalTime m56044N(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        LocalTime localTime = (LocalTime) temporalAccessor.mo55984D(AbstractC17008p.f49651g);
        if (localTime != null) {
            return localTime;
        }
        throw new DateTimeException("Unable to obtain LocalTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    public static LocalTime parse(CharSequence charSequence) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.f49499f;
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalTime) dateTimeFormatter.parse(charSequence, new C16944d(2));
    }

    /* renamed from: M */
    public static LocalTime m56043M(int i11, int i12, int i13, int i14) {
        if ((i12 | i13 | i14) == 0) {
            return f49398f[i11];
        }
        return new LocalTime(i11, i12, i13, i14);
    }

    public LocalTime(int i11, int i12, int i13, int i14) {
        this.f49399a = (byte) i11;
        this.f49400b = (byte) i12;
        this.f49401c = (byte) i13;
        this.f49402d = i14;
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public final boolean mo55985d(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).m56223M();
        }
        return temporalField != null && temporalField.mo56224h(this);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        return AbstractC17008p.m56237d(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final int mo55986h(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return m56047O(temporalField);
        }
        return AbstractC17008p.m56234a(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final long mo55983B(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            if (temporalField == ChronoField.NANO_OF_DAY) {
                return m56053V();
            }
            if (temporalField == ChronoField.MICRO_OF_DAY) {
                return m56053V() / 1000;
            }
            return m56047O(temporalField);
        }
        return temporalField.mo56228w(this);
    }

    /* renamed from: O */
    public final int m56047O(TemporalField temporalField) {
        switch (AbstractC16979g.f49593a[((ChronoField) temporalField).ordinal()]) {
            case 1:
                return this.f49402d;
            case 2:
                throw new C17010r("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return this.f49402d / 1000;
            case 4:
                throw new C17010r("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case 5:
                return this.f49402d / DurationKt.NANOS_IN_MILLIS;
            case 6:
                return (int) (m56053V() / 1000000);
            case 7:
                return this.f49401c;
            case 8:
                return toSecondOfDay();
            case 9:
                return this.f49400b;
            case 10:
                return (this.f49399a * 60) + this.f49400b;
            case 11:
                return this.f49399a % 12;
            case 12:
                int i11 = this.f49399a % 12;
                if (i11 % 12 == 0) {
                    return 12;
                }
                return i11;
            case 13:
                return this.f49399a;
            case 14:
                byte b11 = this.f49399a;
                if (b11 == 0) {
                    return 24;
                }
                return b11;
            case 15:
                return this.f49399a / 12;
            default:
                throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
        }
    }

    public int getHour() {
        return this.f49399a;
    }

    public int getMinute() {
        return this.f49400b;
    }

    public int getSecond() {
        return this.f49401c;
    }

    public int getNano() {
        return this.f49402d;
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public final LocalTime mo55996b(TemporalField temporalField, long j11) {
        if (!(temporalField instanceof ChronoField)) {
            return (LocalTime) temporalField.mo56221B(this, j11);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        chronoField.m56222D(j11);
        switch (AbstractC16979g.f49593a[chronoField.ordinal()]) {
            case 1:
                return m56055X((int) j11);
            case 2:
                return ofNanoOfDay(j11);
            case 3:
                return m56055X(((int) j11) * 1000);
            case 4:
                return ofNanoOfDay(j11 * 1000);
            case 5:
                return m56055X(((int) j11) * DurationKt.NANOS_IN_MILLIS);
            case 6:
                return ofNanoOfDay(j11 * 1000000);
            case 7:
                int i11 = (int) j11;
                if (this.f49401c != i11) {
                    ChronoField.SECOND_OF_MINUTE.m56222D(i11);
                    return m56043M(this.f49399a, this.f49400b, i11, this.f49402d);
                }
                return this;
            case 8:
                return m56052T(j11 - toSecondOfDay());
            case 9:
                int i12 = (int) j11;
                if (this.f49400b != i12) {
                    ChronoField.MINUTE_OF_HOUR.m56222D(i12);
                    return m56043M(this.f49399a, i12, this.f49401c, this.f49402d);
                }
                return this;
            case 10:
                return m56050R(j11 - ((this.f49399a * 60) + this.f49400b));
            case 11:
                return m56049Q(j11 - (this.f49399a % 12));
            case 12:
                if (j11 == 12) {
                    j11 = 0;
                }
                return m56049Q(j11 - (this.f49399a % 12));
            case 13:
                int i13 = (int) j11;
                if (this.f49399a != i13) {
                    ChronoField.HOUR_OF_DAY.m56222D(i13);
                    return m56043M(i13, this.f49400b, this.f49401c, this.f49402d);
                }
                return this;
            case 14:
                if (j11 == 24) {
                    j11 = 0;
                }
                int i14 = (int) j11;
                if (this.f49399a != i14) {
                    ChronoField.HOUR_OF_DAY.m56222D(i14);
                    return m56043M(i14, this.f49400b, this.f49401c, this.f49402d);
                }
                return this;
            case 15:
                return m56049Q((j11 - (this.f49399a / 12)) * 12);
            default:
                throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
        }
    }

    /* renamed from: X */
    public final LocalTime m56055X(int i11) {
        if (this.f49402d == i11) {
            return this;
        }
        ChronoField.NANO_OF_SECOND.m56222D(i11);
        return m56043M(this.f49399a, this.f49400b, this.f49401c, i11);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public final LocalTime mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        if (interfaceC17009q instanceof EnumC16993a) {
            switch (AbstractC16979g.f49594b[((EnumC16993a) interfaceC17009q).ordinal()]) {
                case 1:
                    return m56051S(j11);
                case 2:
                    return m56051S((j11 % 86400000000L) * 1000);
                case 3:
                    return m56051S((j11 % 86400000) * 1000000);
                case 4:
                    return m56052T(j11);
                case 5:
                    return m56050R(j11);
                case 6:
                    return m56049Q(j11);
                case 7:
                    return m56049Q((j11 % 2) * 12);
                default:
                    throw new C17010r("Unsupported unit: " + interfaceC17009q);
            }
        }
        return (LocalTime) interfaceC17009q.mo56229h(this, j11);
    }

    /* renamed from: Q */
    public final LocalTime m56049Q(long j11) {
        return j11 == 0 ? this : m56043M(((((int) (j11 % 24)) + this.f49399a) + 24) % 24, this.f49400b, this.f49401c, this.f49402d);
    }

    /* renamed from: R */
    public final LocalTime m56050R(long j11) {
        if (j11 != 0) {
            int i11 = (this.f49399a * 60) + this.f49400b;
            int i12 = ((((int) (j11 % 1440)) + i11) + 1440) % 1440;
            if (i11 != i12) {
                return m56043M(i12 / 60, i12 % 60, this.f49401c, this.f49402d);
            }
        }
        return this;
    }

    /* renamed from: T */
    public final LocalTime m56052T(long j11) {
        if (j11 != 0) {
            int i11 = (this.f49400b * 60) + (this.f49399a * 3600) + this.f49401c;
            int i12 = ((((int) (j11 % 86400)) + i11) + 86400) % 86400;
            if (i11 != i12) {
                return m56043M(i12 / 3600, (i12 / 60) % 60, i12 % 60, this.f49402d);
            }
        }
        return this;
    }

    /* renamed from: S */
    public final LocalTime m56051S(long j11) {
        if (j11 != 0) {
            long jM56053V = m56053V();
            long j12 = (((j11 % 86400000000000L) + jM56053V) + 86400000000000L) % 86400000000000L;
            if (jM56053V != j12) {
                return m56043M((int) (j12 / 3600000000000L), (int) ((j12 / 60000000000L) % 60), (int) ((j12 / 1000000000) % 60), (int) (j12 % 1000000000));
            }
        }
        return this;
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: w */
    public final InterfaceC17004l mo55999w(long j11, EnumC16993a enumC16993a) {
        return j11 == Long.MIN_VALUE ? mo55997c(LongCompanionObject.MAX_VALUE, enumC16993a).mo55997c(1L, enumC16993a) : mo55997c(-j11, enumC16993a);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: D */
    public final Object mo55984D(TemporalQuery temporalQuery) {
        if (temporalQuery == AbstractC17008p.f49646b || temporalQuery == AbstractC17008p.f49645a || temporalQuery == AbstractC17008p.f49649e || temporalQuery == AbstractC17008p.f49648d) {
            return null;
        }
        if (temporalQuery == AbstractC17008p.f49651g) {
            return this;
        }
        if (temporalQuery == AbstractC17008p.f49650f) {
            return null;
        }
        if (temporalQuery == AbstractC17008p.f49647c) {
            return EnumC16993a.NANOS;
        }
        return temporalQuery.queryFrom(this);
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public final InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        return interfaceC17004l.mo55996b(ChronoField.NANO_OF_DAY, m56053V());
    }

    public int toSecondOfDay() {
        return (this.f49400b * 60) + (this.f49399a * 3600) + this.f49401c;
    }

    /* renamed from: V */
    public final long m56053V() {
        return (this.f49401c * 1000000000) + (this.f49400b * 60000000000L) + (this.f49399a * 3600000000000L) + this.f49402d;
    }

    @Override // java.lang.Comparable
    public int compareTo(LocalTime localTime) {
        int iCompare = Integer.compare(this.f49399a, localTime.f49399a);
        return (iCompare == 0 && (iCompare = Integer.compare(this.f49400b, localTime.f49400b)) == 0 && (iCompare = Integer.compare(this.f49401c, localTime.f49401c)) == 0) ? Integer.compare(this.f49402d, localTime.f49402d) : iCompare;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalTime) {
            LocalTime localTime = (LocalTime) obj;
            if (this.f49399a == localTime.f49399a && this.f49400b == localTime.f49400b && this.f49401c == localTime.f49401c && this.f49402d == localTime.f49402d) {
                return true;
            }
        }
        return false;
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: i */
    public final InterfaceC17004l mo56028v(LocalDate localDate) {
        return (LocalTime) AbstractC16906a.m55944a(localDate, this);
    }

    public int hashCode() {
        long jM56053V = m56053V();
        return (int) (jM56053V ^ (jM56053V >>> 32));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(18);
        byte b11 = this.f49399a;
        byte b12 = this.f49400b;
        byte b13 = this.f49401c;
        int i11 = this.f49402d;
        sb2.append(b11 < 10 ? "0" : "");
        sb2.append((int) b11);
        String str = StringUtils.PROCESS_POSTFIX_DELIMITER;
        sb2.append(b12 < 10 ? ":0" : StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb2.append((int) b12);
        if (b13 > 0 || i11 > 0) {
            if (b13 < 10) {
                str = ":0";
            }
            sb2.append(str);
            sb2.append((int) b13);
            if (i11 > 0) {
                sb2.append('.');
                if (i11 % DurationKt.NANOS_IN_MILLIS == 0) {
                    sb2.append(Integer.toString((i11 / DurationKt.NANOS_IN_MILLIS) + 1000).substring(1));
                } else if (i11 % 1000 == 0) {
                    sb2.append(Integer.toString((i11 / 1000) + DurationKt.NANOS_IN_MILLIS).substring(1));
                } else {
                    sb2.append(Integer.toString(i11 + InstantKt.NANOS_PER_SECOND).substring(1));
                }
            }
        }
        return sb2.toString();
    }

    private Object writeReplace() {
        return new C16987o((byte) 4, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    /* renamed from: Y */
    public final void m56056Y(DataOutput dataOutput) throws IOException {
        if (this.f49402d == 0) {
            if (this.f49401c == 0) {
                if (this.f49400b == 0) {
                    dataOutput.writeByte(~this.f49399a);
                    return;
                } else {
                    dataOutput.writeByte(this.f49399a);
                    dataOutput.writeByte(~this.f49400b);
                    return;
                }
            }
            dataOutput.writeByte(this.f49399a);
            dataOutput.writeByte(this.f49400b);
            dataOutput.writeByte(~this.f49401c);
            return;
        }
        dataOutput.writeByte(this.f49399a);
        dataOutput.writeByte(this.f49400b);
        dataOutput.writeByte(this.f49401c);
        dataOutput.writeInt(this.f49402d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [int] */
    /* renamed from: U */
    public static LocalTime m56045U(DataInput dataInput) throws IOException {
        int i11;
        int i12;
        int i13 = dataInput.readByte();
        byte b11 = 0;
        if (i13 >= 0) {
            byte b12 = dataInput.readByte();
            if (b12 < 0) {
                ?? r42 = ~b12;
                i11 = 0;
                b11 = r42;
                i12 = 0;
            } else {
                byte b13 = dataInput.readByte();
                if (b13 < 0) {
                    i12 = ~b13;
                    b11 = b12;
                } else {
                    i11 = dataInput.readInt();
                    b11 = b12;
                    i12 = b13;
                }
            }
            return m56046of(i13, b11, i12, i11);
        }
        i13 = ~i13;
        i12 = 0;
        i11 = 0;
        return m56046of(i13, b11, i12, i11);
    }
}
