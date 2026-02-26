package p315j$.time.zone;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.TimeZone;
import kotlin.KotlinVersion;
import kotlin.UByte;
import p315j$.time.ZoneOffset;

/* renamed from: j$.time.zone.a */
/* loaded from: classes2.dex */
public final class C17015a implements Externalizable {
    private static final long serialVersionUID = -8885321777449118786L;

    /* renamed from: a */
    public byte f49686a;

    /* renamed from: b */
    public Object f49687b;

    public C17015a() {
    }

    public C17015a(byte b11, Object obj) {
        this.f49686a = b11;
        this.f49687b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b11 = this.f49686a;
        Object obj = this.f49687b;
        objectOutput.writeByte(b11);
        if (b11 != 1) {
            if (b11 == 2) {
                C17016b c17016b = (C17016b) obj;
                m56265c(c17016b.f49689a, objectOutput);
                m56266d(c17016b.f49691c, objectOutput);
                m56266d(c17016b.f49692d, objectOutput);
                return;
            }
            if (b11 == 3) {
                ((C17019e) obj).m56269b(objectOutput);
                return;
            } else {
                if (b11 != 100) {
                    throw new InvalidClassException("Unknown serialized type");
                }
                objectOutput.writeUTF(((ZoneRules) obj).f49684g.getID());
                return;
            }
        }
        ZoneRules zoneRules = (ZoneRules) obj;
        objectOutput.writeInt(zoneRules.f49678a.length);
        for (long j11 : zoneRules.f49678a) {
            m56265c(j11, objectOutput);
        }
        for (ZoneOffset zoneOffset : zoneRules.f49679b) {
            m56266d(zoneOffset, objectOutput);
        }
        objectOutput.writeInt(zoneRules.f49680c.length);
        for (long j12 : zoneRules.f49680c) {
            m56265c(j12, objectOutput);
        }
        for (ZoneOffset zoneOffset2 : zoneRules.f49682e) {
            m56266d(zoneOffset2, objectOutput);
        }
        objectOutput.writeByte(zoneRules.f49683f.length);
        for (C17019e c17019e : zoneRules.f49683f) {
            c17019e.m56269b(objectOutput);
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Object zoneRules;
        byte b11 = objectInput.readByte();
        this.f49686a = b11;
        if (b11 == 1) {
            long[] jArr = ZoneRules.f49674i;
            int i11 = objectInput.readInt();
            long[] jArr2 = i11 == 0 ? jArr : new long[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                jArr2[i12] = m56263a(objectInput);
            }
            int i13 = i11 + 1;
            ZoneOffset[] zoneOffsetArr = new ZoneOffset[i13];
            for (int i14 = 0; i14 < i13; i14++) {
                zoneOffsetArr[i14] = m56264b(objectInput);
            }
            int i15 = objectInput.readInt();
            if (i15 != 0) {
                jArr = new long[i15];
            }
            long[] jArr3 = jArr;
            for (int i16 = 0; i16 < i15; i16++) {
                jArr3[i16] = m56263a(objectInput);
            }
            int i17 = i15 + 1;
            ZoneOffset[] zoneOffsetArr2 = new ZoneOffset[i17];
            for (int i18 = 0; i18 < i17; i18++) {
                zoneOffsetArr2[i18] = m56264b(objectInput);
            }
            int i19 = objectInput.readByte();
            C17019e[] c17019eArr = i19 == 0 ? ZoneRules.f49675j : new C17019e[i19];
            for (int i21 = 0; i21 < i19; i21++) {
                c17019eArr[i21] = C17019e.m56268a(objectInput);
            }
            zoneRules = new ZoneRules(jArr2, zoneOffsetArr, jArr3, zoneOffsetArr2, c17019eArr);
        } else if (b11 == 2) {
            int i22 = C17016b.f49688e;
            long jM56263a = m56263a(objectInput);
            ZoneOffset zoneOffsetM56264b = m56264b(objectInput);
            ZoneOffset zoneOffsetM56264b2 = m56264b(objectInput);
            if (zoneOffsetM56264b.equals(zoneOffsetM56264b2)) {
                throw new IllegalArgumentException("Offsets must not be equal");
            }
            zoneRules = new C17016b(jM56263a, zoneOffsetM56264b, zoneOffsetM56264b2);
        } else if (b11 == 3) {
            zoneRules = C17019e.m56268a(objectInput);
        } else {
            if (b11 != 100) {
                throw new StreamCorruptedException("Unknown serialized type");
            }
            zoneRules = new ZoneRules(TimeZone.getTimeZone(objectInput.readUTF()));
        }
        this.f49687b = zoneRules;
    }

    private Object readResolve() {
        return this.f49687b;
    }

    /* renamed from: d */
    public static void m56266d(ZoneOffset zoneOffset, DataOutput dataOutput) throws IOException {
        int totalSeconds = zoneOffset.getTotalSeconds();
        int i11 = totalSeconds % 900 == 0 ? totalSeconds / 900 : 127;
        dataOutput.writeByte(i11);
        if (i11 == 127) {
            dataOutput.writeInt(totalSeconds);
        }
    }

    /* renamed from: b */
    public static ZoneOffset m56264b(DataInput dataInput) throws IOException {
        byte b11 = dataInput.readByte();
        return b11 == 127 ? ZoneOffset.ofTotalSeconds(dataInput.readInt()) : ZoneOffset.ofTotalSeconds(b11 * 900);
    }

    /* renamed from: c */
    public static void m56265c(long j11, DataOutput dataOutput) throws IOException {
        if (j11 >= -4575744000L && j11 < 10413792000L && j11 % 900 == 0) {
            int i11 = (int) ((j11 + 4575744000L) / 900);
            dataOutput.writeByte((i11 >>> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
            dataOutput.writeByte((i11 >>> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
            dataOutput.writeByte(i11 & KotlinVersion.MAX_COMPONENT_VALUE);
            return;
        }
        dataOutput.writeByte(KotlinVersion.MAX_COMPONENT_VALUE);
        dataOutput.writeLong(j11);
    }

    /* renamed from: a */
    public static long m56263a(DataInput dataInput) {
        if ((dataInput.readByte() & UByte.MAX_VALUE) == 255) {
            return dataInput.readLong();
        }
        return ((((r0 << 16) + ((dataInput.readByte() & UByte.MAX_VALUE) << 8)) + (dataInput.readByte() & UByte.MAX_VALUE)) * 900) - 4575744000L;
    }
}
