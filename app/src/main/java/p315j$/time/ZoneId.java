package p315j$.time;

import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.zone.C17020f;
import p315j$.time.zone.C17022h;
import p315j$.time.zone.ZoneRules;
import p315j$.util.Objects;

/* loaded from: classes2.dex */
public abstract class ZoneId implements Serializable {

    /* renamed from: a */
    public static final Map f49406a;
    private static final long serialVersionUID = 8352817235686L;

    /* renamed from: P */
    public abstract void mo56064P(DataOutput dataOutput);

    public abstract String getId();

    public abstract ZoneRules getRules();

    static {
        Map.Entry[] entryArr = {AbstractC16906a.m55935R("ACT", "Australia/Darwin"), AbstractC16906a.m55935R("AET", "Australia/Sydney"), AbstractC16906a.m55935R("AGT", "America/Argentina/Buenos_Aires"), AbstractC16906a.m55935R("ART", "Africa/Cairo"), AbstractC16906a.m55935R("AST", "America/Anchorage"), AbstractC16906a.m55935R("BET", "America/Sao_Paulo"), AbstractC16906a.m55935R("BST", "Asia/Dhaka"), AbstractC16906a.m55935R("CAT", "Africa/Harare"), AbstractC16906a.m55935R("CNT", "America/St_Johns"), AbstractC16906a.m55935R("CST", "America/Chicago"), AbstractC16906a.m55935R("CTT", "Asia/Shanghai"), AbstractC16906a.m55935R("EAT", "Africa/Addis_Ababa"), AbstractC16906a.m55935R("ECT", "Europe/Paris"), AbstractC16906a.m55935R("IET", "America/Indiana/Indianapolis"), AbstractC16906a.m55935R("IST", "Asia/Kolkata"), AbstractC16906a.m55935R("JST", "Asia/Tokyo"), AbstractC16906a.m55935R("MIT", "Pacific/Apia"), AbstractC16906a.m55935R("NET", "Asia/Yerevan"), AbstractC16906a.m55935R("NST", "Pacific/Auckland"), AbstractC16906a.m55935R("PLT", "Asia/Karachi"), AbstractC16906a.m55935R("PNT", "America/Phoenix"), AbstractC16906a.m55935R("PRT", "America/Puerto_Rico"), AbstractC16906a.m55935R("PST", "America/Los_Angeles"), AbstractC16906a.m55935R("SST", "Pacific/Guadalcanal"), AbstractC16906a.m55935R("VST", "Asia/Ho_Chi_Minh"), AbstractC16906a.m55935R("EST", "-05:00"), AbstractC16906a.m55935R("MST", "-07:00"), AbstractC16906a.m55935R("HST", "-10:00")};
        HashMap map = new HashMap(28);
        for (int i11 = 0; i11 < 28; i11++) {
            Map.Entry entry = entryArr[i11];
            Object objRequireNonNull = Objects.requireNonNull(entry.getKey());
            if (map.put(objRequireNonNull, Objects.requireNonNull(entry.getValue())) != null) {
                throw new IllegalArgumentException("duplicate key: " + objRequireNonNull);
            }
        }
        f49406a = Collections.unmodifiableMap(map);
    }

    public static ZoneId systemDefault() {
        String id2 = TimeZone.getDefault().getID();
        Map map = f49406a;
        Objects.requireNonNull(id2, "zoneId");
        Objects.requireNonNull(map, "aliasMap");
        return m56063of((String) Objects.requireNonNullElse((String) map.get(id2), id2));
    }

    public static Set<String> getAvailableZoneIds() {
        return new HashSet(C17022h.f49707d);
    }

    /* renamed from: of */
    public static ZoneId m56063of(String str) {
        return m56060M(str, true);
    }

    /* renamed from: N */
    public static ZoneId m56061N(String str, ZoneOffset zoneOffset) {
        Objects.requireNonNull(str, "prefix");
        Objects.requireNonNull(zoneOffset, "offset");
        if (str.isEmpty()) {
            return zoneOffset;
        }
        if (!str.equals("GMT") && !str.equals("UTC") && !str.equals("UT")) {
            throw new IllegalArgumentException("prefix should be GMT, UTC or UT, is: ".concat(str));
        }
        if (zoneOffset.getTotalSeconds() != 0) {
            str = str.concat(zoneOffset.f49412c);
        }
        return new C16992t(str, zoneOffset.getRules());
    }

    /* renamed from: M */
    public static ZoneId m56060M(String str, boolean z11) {
        Objects.requireNonNull(str, "zoneId");
        if (str.length() <= 1 || str.startsWith("+") || str.startsWith("-")) {
            return ZoneOffset.m56065Q(str);
        }
        if (str.startsWith("UTC") || str.startsWith("GMT")) {
            return m56062O(str, 3, z11);
        }
        if (str.startsWith("UT")) {
            return m56062O(str, 2, z11);
        }
        return C16992t.m56220Q(str, z11);
    }

    /* renamed from: O */
    public static ZoneId m56062O(String str, int i11, boolean z11) {
        String strSubstring = str.substring(0, i11);
        if (str.length() == i11) {
            return m56061N(strSubstring, ZoneOffset.UTC);
        }
        if (str.charAt(i11) != '+' && str.charAt(i11) != '-') {
            return C16992t.m56220Q(str, z11);
        }
        try {
            ZoneOffset zoneOffsetM56065Q = ZoneOffset.m56065Q(str.substring(i11));
            if (zoneOffsetM56065Q == ZoneOffset.UTC) {
                return m56061N(strSubstring, zoneOffsetM56065Q);
            }
            return m56061N(strSubstring, zoneOffsetM56065Q);
        } catch (DateTimeException e11) {
            throw new DateTimeException("Invalid ID for offset-based ZoneId: ".concat(str), e11);
        }
    }

    public ZoneId() {
        if (getClass() != ZoneOffset.class && getClass() != C16992t.class) {
            throw new AssertionError("Invalid subclass");
        }
    }

    public ZoneId normalized() {
        try {
            ZoneRules rules = getRules();
            if (rules.isFixedOffset()) {
                return rules.m56259d(Instant.EPOCH);
            }
        } catch (C17020f unused) {
        }
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZoneId) {
            return getId().equals(((ZoneId) obj).getId());
        }
        return false;
    }

    public int hashCode() {
        return getId().hashCode();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public String toString() {
        return getId();
    }

    private Object writeReplace() {
        return new C16987o((byte) 7, this);
    }
}
