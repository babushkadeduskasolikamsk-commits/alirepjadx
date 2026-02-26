package p315j$.time.format;

import java.util.ArrayList;
import java.util.HashMap;
import p315j$.time.ZoneId;
import p315j$.time.temporal.TemporalField;
import p315j$.util.Objects;

/* renamed from: j$.time.format.v */
/* loaded from: classes2.dex */
public final class C16974v {

    /* renamed from: a */
    public final DateTimeFormatter f49579a;

    /* renamed from: b */
    public boolean f49580b = true;

    /* renamed from: c */
    public boolean f49581c = true;

    /* renamed from: d */
    public final ArrayList f49582d;

    /* renamed from: e */
    public ArrayList f49583e;

    public C16974v(DateTimeFormatter dateTimeFormatter) {
        ArrayList arrayList = new ArrayList();
        this.f49582d = arrayList;
        this.f49583e = null;
        this.f49579a = dateTimeFormatter;
        arrayList.add(new C16949C());
    }

    /* renamed from: a */
    public final boolean m56193a(char c11, char c12) {
        if (this.f49580b) {
            return c11 == c12;
        }
        return m56192b(c11, c12);
    }

    /* renamed from: g */
    public final boolean m56198g(CharSequence charSequence, int i11, CharSequence charSequence2, int i12, int i13) {
        if (i11 + i13 <= charSequence.length() && i12 + i13 <= charSequence2.length()) {
            if (this.f49580b) {
                for (int i14 = 0; i14 < i13; i14++) {
                    if (charSequence.charAt(i11 + i14) == charSequence2.charAt(i12 + i14)) {
                    }
                }
                return true;
            }
            for (int i15 = 0; i15 < i13; i15++) {
                char cCharAt = charSequence.charAt(i11 + i15);
                char cCharAt2 = charSequence2.charAt(i12 + i15);
                if (cCharAt == cCharAt2 || Character.toUpperCase(cCharAt) == Character.toUpperCase(cCharAt2) || Character.toLowerCase(cCharAt) == Character.toLowerCase(cCharAt2)) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m56192b(char c11, char c12) {
        return c11 == c12 || Character.toUpperCase(c11) == Character.toUpperCase(c12) || Character.toLowerCase(c11) == Character.toLowerCase(c12);
    }

    /* renamed from: c */
    public final C16949C m56194c() {
        return (C16949C) this.f49582d.get(r0.size() - 1);
    }

    /* renamed from: d */
    public final Long m56195d(TemporalField temporalField) {
        return (Long) ((HashMap) m56194c().f49490a).get(temporalField);
    }

    /* renamed from: f */
    public final int m56197f(TemporalField temporalField, long j11, int i11, int i12) {
        Objects.requireNonNull(temporalField, "field");
        Long l11 = (Long) ((HashMap) m56194c().f49490a).put(temporalField, Long.valueOf(j11));
        return (l11 == null || l11.longValue() == j11) ? i12 : ~i11;
    }

    /* renamed from: e */
    public final void m56196e(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        m56194c().f49491b = zoneId;
    }

    public final String toString() {
        return m56194c().toString();
    }
}
