package p315j$.time;

import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import p315j$.time.zone.C17020f;
import p315j$.time.zone.C17022h;
import p315j$.time.zone.ZoneRules;
import p315j$.util.Objects;

/* renamed from: j$.time.t */
/* loaded from: classes2.dex */
public final class C16992t extends ZoneId {

    /* renamed from: d */
    public static final /* synthetic */ int f49621d = 0;
    private static final long serialVersionUID = 8386373296231747096L;

    /* renamed from: b */
    public final String f49622b;

    /* renamed from: c */
    public final transient ZoneRules f49623c;

    /* renamed from: Q */
    public static C16992t m56220Q(String str, boolean z11) {
        ZoneRules zoneRulesM56270a;
        Objects.requireNonNull(str, "zoneId");
        int length = str.length();
        if (length >= 2) {
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = str.charAt(i11);
                if ((cCharAt < 'a' || cCharAt > 'z') && ((cCharAt < 'A' || cCharAt > 'Z') && ((cCharAt != '/' || i11 == 0) && ((cCharAt < '0' || cCharAt > '9' || i11 == 0) && ((cCharAt != '~' || i11 == 0) && ((cCharAt != '.' || i11 == 0) && ((cCharAt != '_' || i11 == 0) && ((cCharAt != '+' || i11 == 0) && (cCharAt != '-' || i11 == 0))))))))) {
                    throw new DateTimeException("Invalid ID for region-based ZoneId, invalid format: ".concat(str));
                }
            }
            try {
                zoneRulesM56270a = C17022h.m56270a(str);
            } catch (C17020f e11) {
                if (z11) {
                    throw e11;
                }
                zoneRulesM56270a = null;
            }
            return new C16992t(str, zoneRulesM56270a);
        }
        throw new DateTimeException("Invalid ID for region-based ZoneId, invalid format: ".concat(str));
    }

    public C16992t(String str, ZoneRules zoneRules) {
        this.f49622b = str;
        this.f49623c = zoneRules;
    }

    @Override // p315j$.time.ZoneId
    public final String getId() {
        return this.f49622b;
    }

    @Override // p315j$.time.ZoneId
    public final ZoneRules getRules() {
        ZoneRules zoneRules = this.f49623c;
        return zoneRules != null ? zoneRules : C17022h.m56270a(this.f49622b);
    }

    private Object writeReplace() {
        return new C16987o((byte) 7, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // p315j$.time.ZoneId
    /* renamed from: P */
    public final void mo56064P(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(7);
        dataOutput.writeUTF(this.f49622b);
    }
}
