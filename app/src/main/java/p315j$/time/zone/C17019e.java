package p315j$.time.zone;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.KotlinVersion;
import p315j$.time.DayOfWeek;
import p315j$.time.EnumC16981i;
import p315j$.time.LocalTime;
import p315j$.time.ZoneOffset;
import p315j$.time.temporal.ChronoField;
import p315j$.util.Objects;

/* renamed from: j$.time.zone.e */
/* loaded from: classes2.dex */
public final class C17019e implements Serializable {
    private static final long serialVersionUID = 6889046316657758795L;

    /* renamed from: a */
    public final EnumC16981i f49695a;

    /* renamed from: b */
    public final byte f49696b;

    /* renamed from: c */
    public final DayOfWeek f49697c;

    /* renamed from: d */
    public final LocalTime f49698d;

    /* renamed from: e */
    public final boolean f49699e;

    /* renamed from: f */
    public final EnumC17018d f49700f;

    /* renamed from: g */
    public final ZoneOffset f49701g;

    /* renamed from: h */
    public final ZoneOffset f49702h;

    /* renamed from: i */
    public final ZoneOffset f49703i;

    public C17019e(EnumC16981i enumC16981i, int i11, DayOfWeek dayOfWeek, LocalTime localTime, boolean z11, EnumC17018d enumC17018d, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        this.f49695a = enumC16981i;
        this.f49696b = (byte) i11;
        this.f49697c = dayOfWeek;
        this.f49698d = localTime;
        this.f49699e = z11;
        this.f49700f = enumC17018d;
        this.f49701g = zoneOffset;
        this.f49702h = zoneOffset2;
        this.f49703i = zoneOffset3;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C17015a((byte) 3, this);
    }

    /* renamed from: b */
    public final void m56269b(DataOutput dataOutput) {
        int secondOfDay = this.f49699e ? 86400 : this.f49698d.toSecondOfDay();
        int totalSeconds = this.f49701g.getTotalSeconds();
        int totalSeconds2 = this.f49702h.getTotalSeconds() - totalSeconds;
        int totalSeconds3 = this.f49703i.getTotalSeconds() - totalSeconds;
        int hour = secondOfDay % 3600 == 0 ? this.f49699e ? 24 : this.f49698d.getHour() : 31;
        int i11 = totalSeconds % 900 == 0 ? (totalSeconds / 900) + 128 : KotlinVersion.MAX_COMPONENT_VALUE;
        int i12 = (totalSeconds2 == 0 || totalSeconds2 == 1800 || totalSeconds2 == 3600) ? totalSeconds2 / 1800 : 3;
        int i13 = (totalSeconds3 == 0 || totalSeconds3 == 1800 || totalSeconds3 == 3600) ? totalSeconds3 / 1800 : 3;
        DayOfWeek dayOfWeek = this.f49697c;
        dataOutput.writeInt((this.f49695a.getValue() << 28) + ((this.f49696b + 32) << 22) + ((dayOfWeek == null ? 0 : dayOfWeek.getValue()) << 19) + (hour << 14) + (this.f49700f.ordinal() << 12) + (i11 << 4) + (i12 << 2) + i13);
        if (hour == 31) {
            dataOutput.writeInt(secondOfDay);
        }
        if (i11 == 255) {
            dataOutput.writeInt(totalSeconds);
        }
        if (i12 == 3) {
            dataOutput.writeInt(this.f49702h.getTotalSeconds());
        }
        if (i13 == 3) {
            dataOutput.writeInt(this.f49703i.getTotalSeconds());
        }
    }

    /* renamed from: a */
    public static C17019e m56268a(DataInput dataInput) {
        EnumC17018d enumC17018d;
        LocalTime localTimeM56043M;
        int i11 = dataInput.readInt();
        EnumC16981i enumC16981iM56202P = EnumC16981i.m56202P(i11 >>> 28);
        int i12 = ((264241152 & i11) >>> 22) - 32;
        int i13 = (3670016 & i11) >>> 19;
        DayOfWeek dayOfWeekM55982M = i13 == 0 ? null : DayOfWeek.m55982M(i13);
        int i14 = (507904 & i11) >>> 14;
        EnumC17018d enumC17018d2 = EnumC17018d.values()[(i11 & 12288) >>> 12];
        int i15 = (i11 & 4080) >>> 4;
        int i16 = (i11 & 12) >>> 2;
        int i17 = i11 & 3;
        if (i14 == 31) {
            long j11 = dataInput.readInt();
            LocalTime localTime = LocalTime.MIN;
            ChronoField.SECOND_OF_DAY.m56222D(j11);
            int i18 = (int) (j11 / 3600);
            enumC17018d = enumC17018d2;
            long j12 = j11 - (i18 * 3600);
            localTimeM56043M = LocalTime.m56043M(i18, (int) (j12 / 60), (int) (j12 - (r8 * 60)), 0);
        } else {
            enumC17018d = enumC17018d2;
            int i19 = i14 % 24;
            LocalTime localTime2 = LocalTime.MIN;
            ChronoField.HOUR_OF_DAY.m56222D(i19);
            localTimeM56043M = LocalTime.f49398f[i19];
        }
        ZoneOffset zoneOffsetOfTotalSeconds = ZoneOffset.ofTotalSeconds(i15 == 255 ? dataInput.readInt() : (i15 - 128) * 900);
        ZoneOffset zoneOffsetOfTotalSeconds2 = ZoneOffset.ofTotalSeconds(i16 == 3 ? dataInput.readInt() : (i16 * 1800) + zoneOffsetOfTotalSeconds.getTotalSeconds());
        ZoneOffset zoneOffsetOfTotalSeconds3 = ZoneOffset.ofTotalSeconds(i17 == 3 ? dataInput.readInt() : (i17 * 1800) + zoneOffsetOfTotalSeconds.getTotalSeconds());
        boolean z11 = i14 == 24;
        Objects.requireNonNull(enumC16981iM56202P, "month");
        Objects.requireNonNull(localTimeM56043M, "time");
        Objects.requireNonNull(enumC17018d, "timeDefnition");
        Objects.requireNonNull(zoneOffsetOfTotalSeconds, "standardOffset");
        Objects.requireNonNull(zoneOffsetOfTotalSeconds2, "offsetBefore");
        Objects.requireNonNull(zoneOffsetOfTotalSeconds3, "offsetAfter");
        if (i12 < -28 || i12 > 31 || i12 == 0) {
            throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
        }
        if (z11 && !localTimeM56043M.equals(LocalTime.f49397e)) {
            throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
        }
        if (localTimeM56043M.getNano() != 0) {
            throw new IllegalArgumentException("Time's nano-of-second must be zero");
        }
        return new C17019e(enumC16981iM56202P, i12, dayOfWeekM55982M, localTimeM56043M, z11, enumC17018d, zoneOffsetOfTotalSeconds, zoneOffsetOfTotalSeconds2, zoneOffsetOfTotalSeconds3);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C17019e) {
            C17019e c17019e = (C17019e) obj;
            if (this.f49695a == c17019e.f49695a && this.f49696b == c17019e.f49696b && this.f49697c == c17019e.f49697c && this.f49700f == c17019e.f49700f && this.f49698d.equals(c17019e.f49698d) && this.f49699e == c17019e.f49699e && this.f49701g.equals(c17019e.f49701g) && this.f49702h.equals(c17019e.f49702h) && this.f49703i.equals(c17019e.f49703i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int secondOfDay = ((this.f49698d.toSecondOfDay() + (this.f49699e ? 1 : 0)) << 15) + (this.f49695a.ordinal() << 11) + ((this.f49696b + 32) << 5);
        DayOfWeek dayOfWeek = this.f49697c;
        return ((this.f49701g.hashCode() ^ (this.f49700f.ordinal() + (secondOfDay + ((dayOfWeek == null ? 7 : dayOfWeek.ordinal()) << 2)))) ^ this.f49702h.hashCode()) ^ this.f49703i.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TransitionRule[");
        ZoneOffset zoneOffset = this.f49702h;
        ZoneOffset zoneOffset2 = this.f49703i;
        zoneOffset.getClass();
        sb2.append(zoneOffset2.f49411b - zoneOffset.f49411b > 0 ? "Gap " : "Overlap ");
        sb2.append(this.f49702h);
        sb2.append(" to ");
        sb2.append(this.f49703i);
        sb2.append(AVFSCacheConstants.COMMA_SEP);
        DayOfWeek dayOfWeek = this.f49697c;
        if (dayOfWeek != null) {
            byte b11 = this.f49696b;
            if (b11 == -1) {
                sb2.append(dayOfWeek.name());
                sb2.append(" on or before last day of ");
                sb2.append(this.f49695a.name());
            } else if (b11 < 0) {
                sb2.append(dayOfWeek.name());
                sb2.append(" on or before last day minus ");
                sb2.append((-this.f49696b) - 1);
                sb2.append(" of ");
                sb2.append(this.f49695a.name());
            } else {
                sb2.append(dayOfWeek.name());
                sb2.append(" on or after ");
                sb2.append(this.f49695a.name());
                sb2.append(' ');
                sb2.append((int) this.f49696b);
            }
        } else {
            sb2.append(this.f49695a.name());
            sb2.append(' ');
            sb2.append((int) this.f49696b);
        }
        sb2.append(" at ");
        sb2.append(this.f49699e ? "24:00" : this.f49698d.toString());
        sb2.append(" ");
        sb2.append(this.f49700f);
        sb2.append(", standard offset ");
        sb2.append(this.f49701g);
        sb2.append(']');
        return sb2.toString();
    }
}
