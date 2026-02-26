package p315j$.time;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import p315j$.time.temporal.ChronoField;
import p315j$.util.Objects;

/* renamed from: j$.time.o */
/* loaded from: classes2.dex */
public final class C16987o implements Externalizable {
    private static final long serialVersionUID = -7683839454370182990L;

    /* renamed from: a */
    public byte f49610a;

    /* renamed from: b */
    public Object f49611b;

    public C16987o() {
    }

    public C16987o(byte b11, Object obj) {
        this.f49610a = b11;
        this.f49611b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b11 = this.f49610a;
        Object obj = this.f49611b;
        objectOutput.writeByte(b11);
        switch (b11) {
            case 1:
                Duration duration = (Duration) obj;
                objectOutput.writeLong(duration.f49388a);
                objectOutput.writeInt(duration.f49389b);
                return;
            case 2:
                Instant instant = (Instant) obj;
                objectOutput.writeLong(instant.f49390a);
                objectOutput.writeInt(instant.f49391b);
                return;
            case 3:
                LocalDate localDate = (LocalDate) obj;
                objectOutput.writeInt(localDate.f49392a);
                objectOutput.writeByte(localDate.f49393b);
                objectOutput.writeByte(localDate.f49394c);
                return;
            case 4:
                ((LocalTime) obj).m56056Y(objectOutput);
                return;
            case 5:
                LocalDateTime localDateTime = (LocalDateTime) obj;
                LocalDate localDate2 = localDateTime.f49395a;
                objectOutput.writeInt(localDate2.f49392a);
                objectOutput.writeByte(localDate2.f49393b);
                objectOutput.writeByte(localDate2.f49394c);
                localDateTime.f49396b.m56056Y(objectOutput);
                return;
            case 6:
                ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
                LocalDateTime localDateTime2 = zonedDateTime.f49413a;
                LocalDate localDate3 = localDateTime2.f49395a;
                objectOutput.writeInt(localDate3.f49392a);
                objectOutput.writeByte(localDate3.f49393b);
                objectOutput.writeByte(localDate3.f49394c);
                localDateTime2.f49396b.m56056Y(objectOutput);
                zonedDateTime.f49414b.m56068T(objectOutput);
                zonedDateTime.f49415c.mo56064P(objectOutput);
                return;
            case 7:
                objectOutput.writeUTF(((C16992t) obj).f49622b);
                return;
            case 8:
                ((ZoneOffset) obj).m56068T(objectOutput);
                return;
            case 9:
                C16985m c16985m = (C16985m) obj;
                c16985m.f49604a.m56056Y(objectOutput);
                c16985m.f49605b.m56068T(objectOutput);
                return;
            case 10:
                OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
                LocalDateTime localDateTime3 = offsetDateTime.f49404a;
                LocalDate localDate4 = localDateTime3.f49395a;
                objectOutput.writeInt(localDate4.f49392a);
                objectOutput.writeByte(localDate4.f49393b);
                objectOutput.writeByte(localDate4.f49394c);
                localDateTime3.f49396b.m56056Y(objectOutput);
                offsetDateTime.f49405b.m56068T(objectOutput);
                return;
            case 11:
                objectOutput.writeInt(((C16989q) obj).f49615a);
                return;
            case 12:
                C16991s c16991s = (C16991s) obj;
                objectOutput.writeInt(c16991s.f49619a);
                objectOutput.writeByte(c16991s.f49620b);
                return;
            case 13:
                C16983k c16983k = (C16983k) obj;
                objectOutput.writeByte(c16983k.f49600a);
                objectOutput.writeByte(c16983k.f49601b);
                return;
            case 14:
                C16986n c16986n = (C16986n) obj;
                objectOutput.writeInt(c16986n.f49607a);
                objectOutput.writeInt(c16986n.f49608b);
                objectOutput.writeInt(c16986n.f49609c);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        byte b11 = objectInput.readByte();
        this.f49610a = b11;
        this.f49611b = m56209a(b11, objectInput);
    }

    /* renamed from: a */
    public static Object m56209a(byte b11, ObjectInput objectInput) throws IOException {
        switch (b11) {
            case 1:
                Duration duration = Duration.f49387c;
                return Duration.ofSeconds(objectInput.readLong(), objectInput.readInt());
            case 2:
                Instant instant = Instant.EPOCH;
                return Instant.ofEpochSecond(objectInput.readLong(), objectInput.readInt());
            case 3:
                LocalDate localDate = LocalDate.MIN;
                return LocalDate.m56006of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
            case 4:
                return LocalTime.m56045U(objectInput);
            case 5:
                LocalDateTime localDateTime = LocalDateTime.MIN;
                LocalDate localDate2 = LocalDate.MIN;
                return LocalDateTime.m56032of(LocalDate.m56006of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), LocalTime.m56045U(objectInput));
            case 6:
                LocalDateTime localDateTime2 = LocalDateTime.MIN;
                LocalDate localDate3 = LocalDate.MIN;
                LocalDateTime localDateTimeM56032of = LocalDateTime.m56032of(LocalDate.m56006of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), LocalTime.m56045U(objectInput));
                ZoneOffset zoneOffsetM56067S = ZoneOffset.m56067S(objectInput);
                ZoneId zoneId = (ZoneId) m56209a(objectInput.readByte(), objectInput);
                Objects.requireNonNull(localDateTimeM56032of, "localDateTime");
                Objects.requireNonNull(zoneOffsetM56067S, "offset");
                Objects.requireNonNull(zoneId, "zone");
                if (!(zoneId instanceof ZoneOffset) || zoneOffsetM56067S.equals(zoneId)) {
                    return new ZonedDateTime(localDateTimeM56032of, zoneId, zoneOffsetM56067S);
                }
                throw new IllegalArgumentException("ZoneId must match ZoneOffset");
            case 7:
                int i11 = C16992t.f49621d;
                return ZoneId.m56060M(objectInput.readUTF(), false);
            case 8:
                return ZoneOffset.m56067S(objectInput);
            case 9:
                int i12 = C16985m.f49603c;
                return new C16985m(LocalTime.m56045U(objectInput), ZoneOffset.m56067S(objectInput));
            case 10:
                int i13 = OffsetDateTime.f49403c;
                LocalDate localDate4 = LocalDate.MIN;
                return new OffsetDateTime(LocalDateTime.m56032of(LocalDate.m56006of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), LocalTime.m56045U(objectInput)), ZoneOffset.m56067S(objectInput));
            case 11:
                int i14 = C16989q.f49614b;
                return C16989q.m56210M(objectInput.readInt());
            case 12:
                int i15 = C16991s.f49618c;
                int i16 = objectInput.readInt();
                byte b12 = objectInput.readByte();
                ChronoField.YEAR.m56222D(i16);
                ChronoField.MONTH_OF_YEAR.m56222D(b12);
                return new C16991s(i16, b12);
            case 13:
                int i17 = C16983k.f49599c;
                byte b13 = objectInput.readByte();
                byte b14 = objectInput.readByte();
                EnumC16981i enumC16981iM56202P = EnumC16981i.m56202P(b13);
                Objects.requireNonNull(enumC16981iM56202P, "month");
                ChronoField.DAY_OF_MONTH.m56222D(b14);
                if (b14 <= enumC16981iM56202P.m56205O()) {
                    return new C16983k(enumC16981iM56202P.getValue(), b14);
                }
                throw new DateTimeException("Illegal value for DayOfMonth field, value " + ((int) b14) + " is not valid for month " + enumC16981iM56202P.name());
            case 14:
                C16986n c16986n = C16986n.f49606d;
                return C16986n.m56208a(objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
    }

    private Object readResolve() {
        return this.f49611b;
    }
}
