package p315j$.time.format;

import java.text.ParsePosition;
import java.util.AbstractMap;
import java.util.Map;
import java.util.Set;
import p315j$.time.DateTimeException;
import p315j$.time.ZoneId;
import p315j$.time.ZoneOffset;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.TemporalQuery;
import p315j$.time.zone.C17022h;

/* renamed from: j$.time.format.t */
/* loaded from: classes2.dex */
public class C16972t implements InterfaceC16957e {

    /* renamed from: c */
    public static volatile Map.Entry f49570c;

    /* renamed from: d */
    public static volatile Map.Entry f49571d;

    /* renamed from: a */
    public final TemporalQuery f49572a;

    /* renamed from: b */
    public final String f49573b;

    /* renamed from: a */
    public C16966n mo56191a(C16974v c16974v) {
        Set<String> set = C17022h.f49707d;
        int size = set.size();
        Map.Entry simpleImmutableEntry = c16974v.f49580b ? f49570c : f49571d;
        if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
            synchronized (this) {
                try {
                    simpleImmutableEntry = c16974v.f49580b ? f49570c : f49571d;
                    if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
                        Integer numValueOf = Integer.valueOf(size);
                        C16966n c16966n = c16974v.f49580b ? new C16966n("", null, null) : new C16965m("", null, null);
                        for (String str : set) {
                            c16966n.m56187a(str, str);
                        }
                        simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(numValueOf, c16966n);
                        if (c16974v.f49580b) {
                            f49570c = simpleImmutableEntry;
                        } else {
                            f49571d = simpleImmutableEntry;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return (C16966n) simpleImmutableEntry.getValue();
    }

    public C16972t(TemporalQuery temporalQuery, String str) {
        this.f49572a = temporalQuery;
        this.f49573b = str;
    }

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: h */
    public boolean mo56170h(C16976x c16976x, StringBuilder sb2) {
        ZoneId zoneId = (ZoneId) c16976x.m56200b(this.f49572a);
        if (zoneId == null) {
            return false;
        }
        sb2.append(zoneId.getId());
        return true;
    }

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: i */
    public final int mo56171i(C16974v c16974v, CharSequence charSequence, int i11) {
        int i12;
        int length = charSequence.length();
        if (i11 > length) {
            throw new IndexOutOfBoundsException();
        }
        if (i11 == length) {
            return ~i11;
        }
        char cCharAt = charSequence.charAt(i11);
        if (cCharAt == '+' || cCharAt == '-') {
            return m56190b(c16974v, charSequence, i11, i11, C16963k.f49543e);
        }
        int i13 = i11 + 2;
        if (length >= i13) {
            char cCharAt2 = charSequence.charAt(i11 + 1);
            if (c16974v.m56193a(cCharAt, 'U') && c16974v.m56193a(cCharAt2, 'T')) {
                int i14 = i11 + 3;
                if (length >= i14 && c16974v.m56193a(charSequence.charAt(i13), 'C')) {
                    return m56190b(c16974v, charSequence, i11, i14, C16963k.f49544f);
                }
                return m56190b(c16974v, charSequence, i11, i13, C16963k.f49544f);
            }
            if (c16974v.m56193a(cCharAt, 'G') && length >= (i12 = i11 + 3) && c16974v.m56193a(cCharAt2, 'M') && c16974v.m56193a(charSequence.charAt(i13), 'T')) {
                int i15 = i11 + 4;
                if (length >= i15 && c16974v.m56193a(charSequence.charAt(i12), '0')) {
                    c16974v.m56196e(ZoneId.m56063of("GMT0"));
                    return i15;
                }
                return m56190b(c16974v, charSequence, i11, i12, C16963k.f49544f);
            }
        }
        C16966n c16966nMo56191a = mo56191a(c16974v);
        ParsePosition parsePosition = new ParsePosition(i11);
        String strM56188c = c16966nMo56191a.m56188c(charSequence, parsePosition);
        if (strM56188c == null) {
            if (!c16974v.m56193a(cCharAt, 'Z')) {
                return ~i11;
            }
            c16974v.m56196e(ZoneOffset.UTC);
            return i11 + 1;
        }
        c16974v.m56196e(ZoneId.m56063of(strM56188c));
        return parsePosition.getIndex();
    }

    /* renamed from: b */
    public static int m56190b(C16974v c16974v, CharSequence charSequence, int i11, int i12, C16963k c16963k) {
        String upperCase = charSequence.subSequence(i11, i12).toString().toUpperCase();
        if (i12 >= charSequence.length()) {
            c16974v.m56196e(ZoneId.m56063of(upperCase));
            return i12;
        }
        if (charSequence.charAt(i12) != '0' && !c16974v.m56193a(charSequence.charAt(i12), 'Z')) {
            C16974v c16974v2 = new C16974v(c16974v.f49579a);
            c16974v2.f49580b = c16974v.f49580b;
            c16974v2.f49581c = c16974v.f49581c;
            int iMo56171i = c16963k.mo56171i(c16974v2, charSequence, i12);
            try {
                if (iMo56171i < 0) {
                    if (c16963k == C16963k.f49543e) {
                        return ~i11;
                    }
                    c16974v.m56196e(ZoneId.m56063of(upperCase));
                    return i12;
                }
                c16974v.m56196e(ZoneId.m56061N(upperCase, ZoneOffset.ofTotalSeconds((int) c16974v2.m56195d(ChronoField.OFFSET_SECONDS).longValue())));
                return iMo56171i;
            } catch (DateTimeException unused) {
                return ~i11;
            }
        }
        c16974v.m56196e(ZoneId.m56063of(upperCase));
        return i12;
    }

    public final String toString() {
        return this.f49573b;
    }
}
