package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* renamed from: com.google.android.material.datepicker.r */
/* loaded from: classes5.dex */
public class C10905r {

    /* renamed from: c */
    public static final C10905r f33420c = new C10905r(null, null);

    /* renamed from: a */
    public final Long f33421a;

    /* renamed from: b */
    public final TimeZone f33422b;

    public C10905r(Long l11, TimeZone timeZone) {
        this.f33421a = l11;
        this.f33422b = timeZone;
    }

    /* renamed from: c */
    public static C10905r m38748c() {
        return f33420c;
    }

    /* renamed from: a */
    public Calendar m38749a() {
        return m38750b(this.f33422b);
    }

    /* renamed from: b */
    public Calendar m38750b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l11 = this.f33421a;
        if (l11 != null) {
            calendar.setTimeInMillis(l11.longValue());
        }
        return calendar;
    }
}
