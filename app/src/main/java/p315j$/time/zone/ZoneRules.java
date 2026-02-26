package p315j$.time.zone;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TimeZone;
import kotlin.jvm.internal.LongCompanionObject;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.Clock;
import p315j$.time.DayOfWeek;
import p315j$.time.EnumC16981i;
import p315j$.time.Instant;
import p315j$.time.LocalDate;
import p315j$.time.LocalDateTime;
import p315j$.time.LocalTime;
import p315j$.time.ZoneOffset;
import p315j$.time.chrono.C16934q;
import p315j$.time.temporal.C17006n;
import p315j$.time.temporal.ChronoField;
import p315j$.util.Objects;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class ZoneRules implements Serializable {

    /* renamed from: i */
    public static final long[] f49674i = new long[0];

    /* renamed from: j */
    public static final C17019e[] f49675j = new C17019e[0];

    /* renamed from: k */
    public static final LocalDateTime[] f49676k = new LocalDateTime[0];

    /* renamed from: l */
    public static final C17016b[] f49677l = new C17016b[0];
    private static final long serialVersionUID = 3044319355680032515L;

    /* renamed from: a */
    public final long[] f49678a;

    /* renamed from: b */
    public final ZoneOffset[] f49679b;

    /* renamed from: c */
    public final long[] f49680c;

    /* renamed from: d */
    public final LocalDateTime[] f49681d;

    /* renamed from: e */
    public final ZoneOffset[] f49682e;

    /* renamed from: f */
    public final C17019e[] f49683f;

    /* renamed from: g */
    public final TimeZone f49684g;

    /* renamed from: h */
    public final transient ConcurrentHashMap f49685h = new ConcurrentHashMap();

    /* renamed from: a */
    public static Object m56255a(LocalDateTime localDateTime, C17016b c17016b) {
        LocalDateTime localDateTime2 = c17016b.f49690b;
        if (c17016b.m56267h()) {
            if (localDateTime.m56034O(localDateTime2)) {
                return c17016b.f49691c;
            }
            if (!localDateTime.m56034O(c17016b.f49690b.m56036R(c17016b.f49692d.getTotalSeconds() - c17016b.f49691c.getTotalSeconds()))) {
                return c17016b.f49692d;
            }
        } else {
            if (!localDateTime.m56034O(localDateTime2)) {
                return c17016b.f49692d;
            }
            if (localDateTime.m56034O(c17016b.f49690b.m56036R(c17016b.f49692d.getTotalSeconds() - c17016b.f49691c.getTotalSeconds()))) {
                return c17016b.f49691c;
            }
        }
        return c17016b;
    }

    public ZoneRules(long[] jArr, ZoneOffset[] zoneOffsetArr, long[] jArr2, ZoneOffset[] zoneOffsetArr2, C17019e[] c17019eArr) {
        this.f49678a = jArr;
        this.f49679b = zoneOffsetArr;
        this.f49680c = jArr2;
        this.f49682e = zoneOffsetArr2;
        this.f49683f = c17019eArr;
        if (jArr2.length == 0) {
            this.f49681d = f49676k;
        } else {
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            while (i11 < jArr2.length) {
                int i12 = i11 + 1;
                C17016b c17016b = new C17016b(jArr2[i11], zoneOffsetArr2[i11], zoneOffsetArr2[i12]);
                if (c17016b.m56267h()) {
                    arrayList.add(c17016b.f49690b);
                    arrayList.add(c17016b.f49690b.m56036R(c17016b.f49692d.getTotalSeconds() - c17016b.f49691c.getTotalSeconds()));
                } else {
                    arrayList.add(c17016b.f49690b.m56036R(c17016b.f49692d.getTotalSeconds() - c17016b.f49691c.getTotalSeconds()));
                    arrayList.add(c17016b.f49690b);
                }
                i11 = i12;
            }
            this.f49681d = (LocalDateTime[]) arrayList.toArray(new LocalDateTime[arrayList.size()]);
        }
        this.f49684g = null;
    }

    public ZoneRules(ZoneOffset zoneOffset) {
        ZoneOffset[] zoneOffsetArr = {zoneOffset};
        this.f49679b = zoneOffsetArr;
        long[] jArr = f49674i;
        this.f49678a = jArr;
        this.f49680c = jArr;
        this.f49681d = f49676k;
        this.f49682e = zoneOffsetArr;
        this.f49683f = f49675j;
        this.f49684g = null;
    }

    public ZoneRules(TimeZone timeZone) {
        ZoneOffset[] zoneOffsetArr = {m56257h(timeZone.getRawOffset())};
        this.f49679b = zoneOffsetArr;
        long[] jArr = f49674i;
        this.f49678a = jArr;
        this.f49680c = jArr;
        this.f49681d = f49676k;
        this.f49682e = zoneOffsetArr;
        this.f49683f = f49675j;
        this.f49684g = timeZone;
    }

    /* renamed from: h */
    public static ZoneOffset m56257h(int i11) {
        return ZoneOffset.ofTotalSeconds(i11 / 1000);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C17015a(this.f49684g != null ? (byte) 100 : (byte) 1, this);
    }

    public boolean isFixedOffset() {
        C17016b c17016b;
        TimeZone timeZone = this.f49684g;
        if (timeZone != null) {
            if (timeZone.useDaylightTime() || this.f49684g.getDSTSavings() != 0) {
                return false;
            }
            Instant instantNow = Instant.now();
            C17016b c17016b2 = null;
            if (this.f49684g != null) {
                long epochSecond = instantNow.getEpochSecond();
                if (instantNow.getNano() > 0 && epochSecond < LongCompanionObject.MAX_VALUE) {
                    epochSecond++;
                }
                int iM56256c = m56256c(epochSecond, m56259d(instantNow));
                C17016b[] c17016bArrM56258b = m56258b(iM56256c);
                int length = c17016bArrM56258b.length - 1;
                while (true) {
                    if (length >= 0) {
                        c17016b = c17016bArrM56258b[length];
                        if (epochSecond > c17016b.f49689a) {
                            break;
                        }
                        length--;
                    } else if (iM56256c > 1800) {
                        C17016b[] c17016bArrM56258b2 = m56258b(iM56256c - 1);
                        for (int length2 = c17016bArrM56258b2.length - 1; length2 >= 0; length2--) {
                            c17016b = c17016bArrM56258b2[length2];
                            if (epochSecond <= c17016b.f49689a) {
                            }
                        }
                        long jMin = Math.min(epochSecond - 31104000, (Clock.systemUTC().mo55981a() / 1000) + 31968000);
                        int offset = this.f49684g.getOffset((epochSecond - 1) * 1000);
                        long epochDay = LocalDate.m56006of(1800, 1, 1).toEpochDay() * 86400;
                        while (true) {
                            if (epochDay > jMin) {
                                break;
                            }
                            int offset2 = this.f49684g.getOffset(jMin * 1000);
                            if (offset != offset2) {
                                int iM56256c2 = m56256c(jMin, m56257h(offset2));
                                C17016b[] c17016bArrM56258b3 = m56258b(iM56256c2 + 1);
                                int length3 = c17016bArrM56258b3.length - 1;
                                while (true) {
                                    if (length3 < 0) {
                                        C17016b[] c17016bArrM56258b4 = m56258b(iM56256c2);
                                        c17016b2 = c17016bArrM56258b4[c17016bArrM56258b4.length - 1];
                                        break;
                                    }
                                    c17016b2 = c17016bArrM56258b3[length3];
                                    if (epochSecond > c17016b2.f49689a) {
                                        break;
                                    }
                                    length3--;
                                }
                            } else {
                                jMin -= 7776000;
                            }
                        }
                    }
                }
                c17016b2 = c17016b;
            } else if (this.f49680c.length != 0) {
                long epochSecond2 = instantNow.getEpochSecond();
                if (instantNow.getNano() > 0 && epochSecond2 < LongCompanionObject.MAX_VALUE) {
                    epochSecond2++;
                }
                long[] jArr = this.f49680c;
                long j11 = jArr[jArr.length - 1];
                if (this.f49683f.length <= 0 || epochSecond2 <= j11) {
                    int iBinarySearch = Arrays.binarySearch(this.f49680c, epochSecond2);
                    if (iBinarySearch < 0) {
                        iBinarySearch = (-iBinarySearch) - 1;
                    }
                    if (iBinarySearch > 0) {
                        int i11 = iBinarySearch - 1;
                        long j12 = this.f49680c[i11];
                        ZoneOffset[] zoneOffsetArr = this.f49682e;
                        c17016b2 = new C17016b(j12, zoneOffsetArr[i11], zoneOffsetArr[iBinarySearch]);
                    }
                } else {
                    ZoneOffset[] zoneOffsetArr2 = this.f49682e;
                    ZoneOffset zoneOffset = zoneOffsetArr2[zoneOffsetArr2.length - 1];
                    int iM56256c3 = m56256c(epochSecond2, zoneOffset);
                    C17016b[] c17016bArrM56258b5 = m56258b(iM56256c3);
                    int length4 = c17016bArrM56258b5.length - 1;
                    while (true) {
                        if (length4 < 0) {
                            int i12 = iM56256c3 - 1;
                            if (i12 > m56256c(j11, zoneOffset)) {
                                C17016b[] c17016bArrM56258b6 = m56258b(i12);
                                c17016b2 = c17016bArrM56258b6[c17016bArrM56258b6.length - 1];
                            }
                        } else {
                            C17016b c17016b3 = c17016bArrM56258b5[length4];
                            if (epochSecond2 > c17016b3.f49689a) {
                                c17016b2 = c17016b3;
                                break;
                            }
                            length4--;
                        }
                    }
                }
            }
            if (c17016b2 != null) {
                return false;
            }
        } else if (this.f49680c.length != 0) {
            return false;
        }
        return true;
    }

    /* renamed from: d */
    public final ZoneOffset m56259d(Instant instant) {
        TimeZone timeZone = this.f49684g;
        if (timeZone != null) {
            return m56257h(timeZone.getOffset(instant.toEpochMilli()));
        }
        if (this.f49680c.length == 0) {
            return this.f49679b[0];
        }
        long epochSecond = instant.getEpochSecond();
        if (this.f49683f.length > 0) {
            if (epochSecond > this.f49680c[r8.length - 1]) {
                C17016b[] c17016bArrM56258b = m56258b(m56256c(epochSecond, this.f49682e[r8.length - 1]));
                C17016b c17016b = null;
                for (int i11 = 0; i11 < c17016bArrM56258b.length; i11++) {
                    c17016b = c17016bArrM56258b[i11];
                    if (epochSecond < c17016b.f49689a) {
                        return c17016b.f49691c;
                    }
                }
                return c17016b.f49692d;
            }
        }
        int iBinarySearch = Arrays.binarySearch(this.f49680c, epochSecond);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        }
        return this.f49682e[iBinarySearch + 1];
    }

    /* renamed from: f */
    public final List m56261f(LocalDateTime localDateTime) {
        Object objM56260e = m56260e(localDateTime);
        if (!(objM56260e instanceof C17016b)) {
            return Collections.singletonList((ZoneOffset) objM56260e);
        }
        C17016b c17016b = (C17016b) objM56260e;
        return c17016b.m56267h() ? Collections.EMPTY_LIST : AbstractC16906a.m55934Q(new Object[]{c17016b.f49691c, c17016b.f49692d});
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0063, code lost:
    
        if (r9.m56033M(r0) > 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008e, code lost:
    
        if (r9.toLocalTime().m56053V() <= r0.toLocalTime().m56053V()) goto L44;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m56260e(p315j$.time.LocalDateTime r9) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.time.zone.ZoneRules.m56260e(j$.time.LocalDateTime):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final C17016b[] m56258b(int i11) {
        LocalDate localDateM56000N;
        C17016b[] c17016bArr = f49677l;
        Integer numValueOf = Integer.valueOf(i11);
        C17016b[] c17016bArr2 = (C17016b[]) this.f49685h.get(numValueOf);
        if (c17016bArr2 != null) {
            return c17016bArr2;
        }
        long j11 = 1;
        int i12 = 0;
        int i13 = 1;
        if (this.f49684g != null) {
            if (i11 < 1800) {
                return c17016bArr;
            }
            LocalDateTime localDateTime = LocalDateTime.MIN;
            LocalDate localDateM56006of = LocalDate.m56006of(i11 - 1, 12, 31);
            ChronoField.HOUR_OF_DAY.m56222D(0);
            long jM55969z = AbstractC16906a.m55969z(new LocalDateTime(localDateM56006of, LocalTime.f49398f[0]), this.f49679b[0]);
            long j12 = 1000;
            int offset = this.f49684g.getOffset(jM55969z * 1000);
            long j13 = 31968000 + jM55969z;
            while (jM55969z < j13) {
                long j14 = jM55969z + 7776000;
                long j15 = j12;
                if (offset != this.f49684g.getOffset(j14 * j15)) {
                    while (j14 - jM55969z > j11) {
                        long jM55938U = AbstractC16906a.m55938U(j14 + jM55969z, 2L);
                        if (this.f49684g.getOffset(jM55938U * j15) == offset) {
                            jM55969z = jM55938U;
                        } else {
                            j14 = jM55938U;
                        }
                        j11 = 1;
                    }
                    if (this.f49684g.getOffset(jM55969z * j15) == offset) {
                        jM55969z = j14;
                    }
                    ZoneOffset zoneOffsetM56257h = m56257h(offset);
                    int offset2 = this.f49684g.getOffset(jM55969z * j15);
                    ZoneOffset zoneOffsetM56257h2 = m56257h(offset2);
                    if (m56256c(jM55969z, zoneOffsetM56257h2) == i11) {
                        c17016bArr = (C17016b[]) Arrays.copyOf(c17016bArr, c17016bArr.length + 1);
                        c17016bArr[c17016bArr.length - 1] = new C17016b(jM55969z, zoneOffsetM56257h, zoneOffsetM56257h2);
                    }
                    offset = offset2;
                } else {
                    jM55969z = j14;
                }
                j12 = j15;
                j11 = 1;
            }
            if (1916 <= i11 && i11 < 2100) {
                this.f49685h.putIfAbsent(numValueOf, c17016bArr);
            }
            return c17016bArr;
        }
        C17019e[] c17019eArr = this.f49683f;
        C17016b[] c17016bArr3 = new C17016b[c17019eArr.length];
        int i14 = 0;
        while (i14 < c17019eArr.length) {
            C17019e c17019e = c17019eArr[i14];
            byte b11 = c17019e.f49696b;
            if (b11 < 0) {
                EnumC16981i enumC16981i = c17019e.f49695a;
                long j16 = i11;
                int iM56204N = enumC16981i.m56204N(C16934q.f49465c.mo56083K(j16)) + 1 + c17019e.f49696b;
                LocalDate localDate = LocalDate.MIN;
                ChronoField.YEAR.m56222D(j16);
                Objects.requireNonNull(enumC16981i, "month");
                ChronoField.DAY_OF_MONTH.m56222D(iM56204N);
                localDateM56000N = LocalDate.m56000N(i11, enumC16981i.getValue(), iM56204N);
                DayOfWeek dayOfWeek = c17019e.f49697c;
                if (dayOfWeek != null) {
                    localDateM56000N = localDateM56000N.mo55998i(new C17006n(dayOfWeek.getValue(), i13));
                }
            } else {
                EnumC16981i enumC16981i2 = c17019e.f49695a;
                LocalDate localDate2 = LocalDate.MIN;
                ChronoField.YEAR.m56222D(i11);
                Objects.requireNonNull(enumC16981i2, "month");
                ChronoField.DAY_OF_MONTH.m56222D(b11);
                localDateM56000N = LocalDate.m56000N(i11, enumC16981i2.getValue(), b11);
                DayOfWeek dayOfWeek2 = c17019e.f49697c;
                if (dayOfWeek2 != null) {
                    localDateM56000N = localDateM56000N.mo55998i(new C17006n(dayOfWeek2.getValue(), i12));
                }
            }
            if (c17019e.f49699e) {
                localDateM56000N = localDateM56000N.m56018Y(1L);
            }
            LocalDateTime localDateTimeM56032of = LocalDateTime.m56032of(localDateM56000N, c17019e.f49698d);
            EnumC17018d enumC17018d = c17019e.f49700f;
            ZoneOffset zoneOffset = c17019e.f49701g;
            ZoneOffset zoneOffset2 = c17019e.f49702h;
            enumC17018d.getClass();
            int i15 = AbstractC17017c.f49693a[enumC17018d.ordinal()];
            if (i15 == 1) {
                localDateTimeM56032of = localDateTimeM56032of.m56036R(zoneOffset2.getTotalSeconds() - ZoneOffset.UTC.getTotalSeconds());
            } else if (i15 == 2) {
                localDateTimeM56032of = localDateTimeM56032of.m56036R(zoneOffset2.getTotalSeconds() - zoneOffset.getTotalSeconds());
            }
            c17016bArr3[i14] = new C17016b(localDateTimeM56032of, c17019e.f49702h, c17019e.f49703i);
            i14++;
            i12 = 0;
        }
        if (i11 < 2100) {
            this.f49685h.putIfAbsent(numValueOf, c17016bArr3);
        }
        return c17016bArr3;
    }

    /* renamed from: g */
    public final boolean m56262g(Instant instant) {
        ZoneOffset zoneOffsetM56257h;
        TimeZone timeZone = this.f49684g;
        if (timeZone != null) {
            zoneOffsetM56257h = m56257h(timeZone.getRawOffset());
        } else if (this.f49680c.length == 0) {
            zoneOffsetM56257h = this.f49679b[0];
        } else {
            int iBinarySearch = Arrays.binarySearch(this.f49678a, instant.getEpochSecond());
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            zoneOffsetM56257h = this.f49679b[iBinarySearch + 1];
        }
        return !zoneOffsetM56257h.equals(m56259d(instant));
    }

    /* renamed from: c */
    public static int m56256c(long j11, ZoneOffset zoneOffset) {
        return LocalDate.m56003V(AbstractC16906a.m55938U(j11 + zoneOffset.getTotalSeconds(), 86400)).getYear();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZoneRules) {
            ZoneRules zoneRules = (ZoneRules) obj;
            if (Objects.equals(this.f49684g, zoneRules.f49684g) && Arrays.equals(this.f49678a, zoneRules.f49678a) && Arrays.equals(this.f49679b, zoneRules.f49679b) && Arrays.equals(this.f49680c, zoneRules.f49680c) && Arrays.equals(this.f49682e, zoneRules.f49682e) && Arrays.equals(this.f49683f, zoneRules.f49683f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Objects.hashCode(this.f49684g) ^ Arrays.hashCode(this.f49678a)) ^ Arrays.hashCode(this.f49679b)) ^ Arrays.hashCode(this.f49680c)) ^ Arrays.hashCode(this.f49682e)) ^ Arrays.hashCode(this.f49683f);
    }

    public final String toString() {
        TimeZone timeZone = this.f49684g;
        if (timeZone != null) {
            return "ZoneRules[timeZone=" + timeZone.getID() + "]";
        }
        return "ZoneRules[currentStandardOffset=" + this.f49679b[r0.length - 1] + "]";
    }
}
