package p315j$.time;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17010r;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.InterfaceC17005m;
import p315j$.time.temporal.TemporalAccessor;
import p315j$.time.temporal.TemporalField;
import p315j$.time.temporal.TemporalQuery;
import p315j$.time.zone.ZoneRules;
import p315j$.util.Objects;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class ZoneOffset extends ZoneId implements TemporalAccessor, InterfaceC17005m, Comparable<ZoneOffset>, Serializable {
    private static final long serialVersionUID = 2357656521762053153L;

    /* renamed from: b */
    public final int f49411b;

    /* renamed from: c */
    public final transient String f49412c;

    /* renamed from: d */
    public static final ConcurrentHashMap f49407d = new ConcurrentHashMap(16, 0.75f, 4);

    /* renamed from: e */
    public static final ConcurrentHashMap f49408e = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ZoneOffset UTC = ofTotalSeconds(0);

    /* renamed from: f */
    public static final ZoneOffset f49409f = ofTotalSeconds(-64800);

    /* renamed from: g */
    public static final ZoneOffset f49410g = ofTotalSeconds(64800);

    @Override // java.lang.Comparable
    public final int compareTo(ZoneOffset zoneOffset) {
        return zoneOffset.f49411b - this.f49411b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p315j$.time.ZoneOffset m56065Q(java.lang.String r7) {
        /*
            java.lang.String r0 = "offsetId"
            p315j$.util.Objects.requireNonNull(r7, r0)
            j$.util.concurrent.ConcurrentHashMap r0 = p315j$.time.ZoneOffset.f49408e
            java.lang.Object r0 = r0.get(r7)
            j$.time.ZoneOffset r0 = (p315j$.time.ZoneOffset) r0
            if (r0 == 0) goto L10
            return r0
        L10:
            int r0 = r7.length()
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L63
            r1 = 3
            if (r0 == r1) goto L7f
            r4 = 5
            if (r0 == r4) goto L5a
            r5 = 6
            r6 = 4
            if (r0 == r5) goto L50
            r5 = 7
            if (r0 == r5) goto L43
            r1 = 9
            if (r0 != r1) goto L37
            int r0 = m56066R(r7, r2, r3)
            int r1 = m56066R(r7, r6, r2)
            int r2 = m56066R(r7, r5, r2)
            goto L85
        L37:
            j$.time.DateTimeException r0 = new j$.time.DateTimeException
            java.lang.String r1 = "Invalid ID for ZoneOffset, invalid format: "
            java.lang.String r7 = r1.concat(r7)
            r0.<init>(r7)
            throw r0
        L43:
            int r0 = m56066R(r7, r2, r3)
            int r1 = m56066R(r7, r1, r3)
            int r2 = m56066R(r7, r4, r3)
            goto L85
        L50:
            int r0 = m56066R(r7, r2, r3)
            int r1 = m56066R(r7, r6, r2)
        L58:
            r2 = 0
            goto L85
        L5a:
            int r0 = m56066R(r7, r2, r3)
            int r1 = m56066R(r7, r1, r3)
            goto L58
        L63:
            char r0 = r7.charAt(r3)
            char r7 = r7.charAt(r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "0"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
        L7f:
            int r0 = m56066R(r7, r2, r3)
            r1 = 0
            goto L58
        L85:
            char r3 = r7.charAt(r3)
            r4 = 43
            r5 = 45
            if (r3 == r4) goto L9e
            if (r3 != r5) goto L92
            goto L9e
        L92:
            j$.time.DateTimeException r0 = new j$.time.DateTimeException
            java.lang.String r1 = "Invalid ID for ZoneOffset, plus/minus not found when expected: "
            java.lang.String r7 = r1.concat(r7)
            r0.<init>(r7)
            throw r0
        L9e:
            if (r3 != r5) goto La8
            int r7 = -r0
            int r0 = -r1
            int r1 = -r2
            j$.time.ZoneOffset r7 = ofHoursMinutesSeconds(r7, r0, r1)
            return r7
        La8:
            j$.time.ZoneOffset r7 = ofHoursMinutesSeconds(r0, r1, r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.time.ZoneOffset.m56065Q(java.lang.String):j$.time.ZoneOffset");
    }

    @Override // p315j$.time.ZoneId
    public final ZoneRules getRules() {
        Objects.requireNonNull(this, "offset");
        return new ZoneRules(this);
    }

    /* renamed from: R */
    public static int m56066R(CharSequence charSequence, int i11, boolean z11) {
        if (z11) {
            String str = (String) charSequence;
            if (str.charAt(i11 - 1) != ':') {
                throw new DateTimeException("Invalid ID for ZoneOffset, colon not found when expected: " + ((Object) str));
            }
        }
        String str2 = (String) charSequence;
        char cCharAt = str2.charAt(i11);
        char cCharAt2 = str2.charAt(i11 + 1);
        if (cCharAt >= '0' && cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9') {
            return (cCharAt2 - '0') + ((cCharAt - '0') * 10);
        }
        throw new DateTimeException("Invalid ID for ZoneOffset, non numeric characters found: " + ((Object) str2));
    }

    public static ZoneOffset from(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        ZoneOffset zoneOffset = (ZoneOffset) temporalAccessor.mo55984D(AbstractC17008p.f49648d);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        throw new DateTimeException("Unable to obtain ZoneOffset from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    public static ZoneOffset ofHoursMinutesSeconds(int i11, int i12, int i13) {
        if (i11 < -18 || i11 > 18) {
            throw new DateTimeException("Zone offset hours not in valid range: value " + i11 + " is not in the range -18 to 18");
        }
        if (i11 > 0) {
            if (i12 < 0 || i13 < 0) {
                throw new DateTimeException("Zone offset minutes and seconds must be positive because hours is positive");
            }
        } else if (i11 < 0) {
            if (i12 > 0 || i13 > 0) {
                throw new DateTimeException("Zone offset minutes and seconds must be negative because hours is negative");
            }
        } else if ((i12 > 0 && i13 < 0) || (i12 < 0 && i13 > 0)) {
            throw new DateTimeException("Zone offset minutes and seconds must have the same sign");
        }
        if (i12 < -59 || i12 > 59) {
            throw new DateTimeException("Zone offset minutes not in valid range: value " + i12 + " is not in the range -59 to 59");
        }
        if (i13 < -59 || i13 > 59) {
            throw new DateTimeException("Zone offset seconds not in valid range: value " + i13 + " is not in the range -59 to 59");
        }
        if (Math.abs(i11) == 18 && (i12 | i13) != 0) {
            throw new DateTimeException("Zone offset not in valid range: -18:00 to +18:00");
        }
        return ofTotalSeconds((i12 * 60) + (i11 * 3600) + i13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ZoneOffset ofTotalSeconds(int i11) {
        if (i11 < -64800 || i11 > 64800) {
            throw new DateTimeException("Zone offset not in valid range: -18:00 to +18:00");
        }
        if (i11 % 900 == 0) {
            Integer numValueOf = Integer.valueOf(i11);
            ConcurrentHashMap concurrentHashMap = f49407d;
            ZoneOffset zoneOffset = (ZoneOffset) concurrentHashMap.get(numValueOf);
            if (zoneOffset != null) {
                return zoneOffset;
            }
            concurrentHashMap.putIfAbsent(numValueOf, new ZoneOffset(i11));
            ZoneOffset zoneOffset2 = (ZoneOffset) concurrentHashMap.get(numValueOf);
            f49408e.putIfAbsent(zoneOffset2.f49412c, zoneOffset2);
            return zoneOffset2;
        }
        return new ZoneOffset(i11);
    }

    public ZoneOffset(int i11) {
        String string;
        this.f49411b = i11;
        if (i11 == 0) {
            string = "Z";
        } else {
            int iAbs = Math.abs(i11);
            StringBuilder sb2 = new StringBuilder();
            int i12 = iAbs / 3600;
            int i13 = (iAbs / 60) % 60;
            sb2.append(i11 < 0 ? "-" : "+");
            sb2.append(i12 < 10 ? "0" : "");
            sb2.append(i12);
            String str = StringUtils.PROCESS_POSTFIX_DELIMITER;
            sb2.append(i13 < 10 ? ":0" : StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb2.append(i13);
            int i14 = iAbs % 60;
            if (i14 != 0) {
                sb2.append(i14 < 10 ? ":0" : str);
                sb2.append(i14);
            }
            string = sb2.toString();
        }
        this.f49412c = string;
    }

    public int getTotalSeconds() {
        return this.f49411b;
    }

    @Override // p315j$.time.ZoneId
    public final String getId() {
        return this.f49412c;
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public final boolean mo55985d(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField == ChronoField.OFFSET_SECONDS : temporalField != null && temporalField.mo56224h(this);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        return AbstractC17008p.m56237d(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final int mo55986h(TemporalField temporalField) {
        if (temporalField == ChronoField.OFFSET_SECONDS) {
            return this.f49411b;
        }
        if (temporalField instanceof ChronoField) {
            throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
        }
        return AbstractC17008p.m56237d(this, temporalField).m56241a(temporalField, mo55983B(temporalField));
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final long mo55983B(TemporalField temporalField) {
        if (temporalField == ChronoField.OFFSET_SECONDS) {
            return this.f49411b;
        }
        if (temporalField instanceof ChronoField) {
            throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
        }
        return temporalField.mo56228w(this);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: D */
    public final Object mo55984D(TemporalQuery temporalQuery) {
        return (temporalQuery == AbstractC17008p.f49648d || temporalQuery == AbstractC17008p.f49649e) ? this : AbstractC17008p.m56236c(this, temporalQuery);
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public final InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        return interfaceC17004l.mo55996b(ChronoField.OFFSET_SECONDS, this.f49411b);
    }

    @Override // p315j$.time.ZoneId
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZoneOffset) && this.f49411b == ((ZoneOffset) obj).f49411b;
    }

    @Override // p315j$.time.ZoneId
    public int hashCode() {
        return this.f49411b;
    }

    @Override // p315j$.time.ZoneId
    public String toString() {
        return this.f49412c;
    }

    private Object writeReplace() {
        return new C16987o((byte) 8, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // p315j$.time.ZoneId
    /* renamed from: P */
    public final void mo56064P(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(8);
        m56068T(dataOutput);
    }

    /* renamed from: T */
    public final void m56068T(DataOutput dataOutput) throws IOException {
        int i11 = this.f49411b;
        int i12 = i11 % 900 == 0 ? i11 / 900 : 127;
        dataOutput.writeByte(i12);
        if (i12 == 127) {
            dataOutput.writeInt(i11);
        }
    }

    /* renamed from: S */
    public static ZoneOffset m56067S(DataInput dataInput) throws IOException {
        byte b11 = dataInput.readByte();
        return b11 == 127 ? ofTotalSeconds(dataInput.readInt()) : ofTotalSeconds(b11 * 900);
    }
}
