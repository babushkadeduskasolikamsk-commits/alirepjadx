package p315j$.time.format;

import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Calendar;
import java.util.Locale;
import p315j$.time.DayOfWeek;
import p315j$.time.temporal.C17012t;
import p315j$.time.temporal.C17013u;
import p315j$.util.Objects;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.format.s */
/* loaded from: classes2.dex */
public final class C16971s extends C16962j {

    /* renamed from: g */
    public final char f49568g;

    /* renamed from: h */
    public final int f49569h;

    @Override // p315j$.time.format.C16962j, p315j$.time.format.InterfaceC16957e
    /* renamed from: i */
    public final int mo56171i(C16974v c16974v, CharSequence charSequence, int i11) {
        return m56189f(c16974v.f49579a.f49503b).mo56171i(c16974v, charSequence, i11);
    }

    @Override // p315j$.time.format.C16962j, p315j$.time.format.InterfaceC16957e
    /* renamed from: h */
    public final boolean mo56170h(C16976x c16976x, StringBuilder sb2) {
        return m56189f(c16976x.f49589b.f49503b).mo56170h(c16976x, sb2);
    }

    public C16971s(char c11, int i11, int i12, int i13, int i14) {
        super(null, i12, i13, EnumC16950D.NOT_NEGATIVE, i14);
        this.f49568g = c11;
        this.f49569h = i11;
    }

    @Override // p315j$.time.format.C16962j
    /* renamed from: d */
    public final C16962j mo56173d() {
        if (this.f49541e == -1) {
            return this;
        }
        return new C16971s(this.f49568g, this.f49569h, this.f49538b, this.f49539c, -1);
    }

    @Override // p315j$.time.format.C16962j
    /* renamed from: e */
    public final C16962j mo56174e(int i11) {
        return new C16971s(this.f49568g, this.f49569h, this.f49538b, this.f49539c, this.f49541e + i11);
    }

    /* renamed from: f */
    public final C16962j m56189f(Locale locale) {
        C17012t c17012t;
        ConcurrentHashMap concurrentHashMap = C17013u.f49665g;
        Objects.requireNonNull(locale, CommonUrlParts.LOCALE);
        C17013u c17013uM56254a = C17013u.m56254a(DayOfWeek.f49385a[((((int) ((r7.getFirstDayOfWeek() - 1) % 7)) + 7) + DayOfWeek.SUNDAY.ordinal()) % 7], Calendar.getInstance(new Locale(locale.getLanguage(), locale.getCountry())).getMinimalDaysInFirstWeek());
        char c11 = this.f49568g;
        if (c11 == 'W') {
            c17012t = c17013uM56254a.f49670d;
        } else {
            if (c11 == 'Y') {
                C17012t c17012t2 = c17013uM56254a.f49672f;
                int i11 = this.f49569h;
                if (i11 == 2) {
                    return new C16968p(c17012t2, 2, 2, C16968p.f49561h, this.f49541e);
                }
                return new C16962j(c17012t2, i11, 19, i11 < 4 ? EnumC16950D.NORMAL : EnumC16950D.EXCEEDS_PAD, this.f49541e);
            }
            if (c11 == 'c' || c11 == 'e') {
                c17012t = c17013uM56254a.f49669c;
            } else {
                if (c11 != 'w') {
                    throw new IllegalStateException("unreachable");
                }
                c17012t = c17013uM56254a.f49671e;
            }
        }
        return new C16962j(c17012t, this.f49538b, this.f49539c, EnumC16950D.NOT_NEGATIVE, this.f49541e);
    }

    @Override // p315j$.time.format.C16962j
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(30);
        sb2.append("Localized(");
        int i11 = this.f49569h;
        char c11 = this.f49568g;
        if (c11 != 'Y') {
            if (c11 == 'W') {
                sb2.append("WeekOfMonth");
            } else if (c11 == 'c' || c11 == 'e') {
                sb2.append("DayOfWeek");
            } else if (c11 == 'w') {
                sb2.append("WeekOfWeekBasedYear");
            }
            sb2.append(",");
            sb2.append(i11);
        } else if (i11 == 1) {
            sb2.append("WeekBasedYear");
        } else if (i11 == 2) {
            sb2.append("ReducedValue(WeekBasedYear,2,2,2000-01-01)");
        } else {
            sb2.append("WeekBasedYear,");
            sb2.append(i11);
            sb2.append(",19,");
            sb2.append(i11 < 4 ? EnumC16950D.NORMAL : EnumC16950D.EXCEEDS_PAD);
        }
        sb2.append(")");
        return sb2.toString();
    }
}
