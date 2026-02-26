package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import androidx.core.util.C1610e;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import k10.AbstractC17643k;

/* renamed from: com.google.android.material.datepicker.i */
/* loaded from: classes5.dex */
public abstract class AbstractC10896i {
    /* renamed from: a */
    public static C1610e m38703a(Long l11, Long l12) {
        return m38704b(l11, l12, null);
    }

    /* renamed from: b */
    public static C1610e m38704b(Long l11, Long l12, SimpleDateFormat simpleDateFormat) {
        if (l11 == null && l12 == null) {
            return C1610e.m7158a(null, null);
        }
        if (l11 == null) {
            return C1610e.m7158a(null, m38706d(l12.longValue(), simpleDateFormat));
        }
        if (l12 == null) {
            return C1610e.m7158a(m38706d(l11.longValue(), simpleDateFormat), null);
        }
        Calendar calendarM38767p = AbstractC10907t.m38767p();
        Calendar calendarM38769r = AbstractC10907t.m38769r();
        calendarM38769r.setTimeInMillis(l11.longValue());
        Calendar calendarM38769r2 = AbstractC10907t.m38769r();
        calendarM38769r2.setTimeInMillis(l12.longValue());
        if (simpleDateFormat != null) {
            return C1610e.m7158a(simpleDateFormat.format(new Date(l11.longValue())), simpleDateFormat.format(new Date(l12.longValue())));
        }
        return calendarM38769r.get(1) == calendarM38769r2.get(1) ? calendarM38769r.get(1) == calendarM38767p.get(1) ? C1610e.m7158a(m38709g(l11.longValue(), Locale.getDefault()), m38709g(l12.longValue(), Locale.getDefault())) : C1610e.m7158a(m38709g(l11.longValue(), Locale.getDefault()), m38716n(l12.longValue(), Locale.getDefault())) : C1610e.m7158a(m38716n(l11.longValue(), Locale.getDefault()), m38716n(l12.longValue(), Locale.getDefault()));
    }

    /* renamed from: c */
    public static String m38705c(long j11) {
        return m38706d(j11, null);
    }

    /* renamed from: d */
    public static String m38706d(long j11, SimpleDateFormat simpleDateFormat) {
        return simpleDateFormat != null ? simpleDateFormat.format(new Date(j11)) : m38719q(j11) ? m38708f(j11) : m38715m(j11);
    }

    /* renamed from: e */
    public static String m38707e(Context context, long j11, boolean z11, boolean z12, boolean z13) {
        String strM38712j = m38712j(j11);
        if (z11) {
            strM38712j = String.format(context.getString(AbstractC17643k.f51172S), strM38712j);
        }
        return z12 ? String.format(context.getString(AbstractC17643k.f51168O), strM38712j) : z13 ? String.format(context.getString(AbstractC17643k.f51156C), strM38712j) : strM38712j;
    }

    /* renamed from: f */
    public static String m38708f(long j11) {
        return m38709g(j11, Locale.getDefault());
    }

    /* renamed from: g */
    public static String m38709g(long j11, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? AbstractC10907t.m38754c(locale).format(new Date(j11)) : AbstractC10907t.m38763l(locale).format(new Date(j11));
    }

    /* renamed from: h */
    public static String m38710h(long j11) {
        return m38711i(j11, Locale.getDefault());
    }

    /* renamed from: i */
    public static String m38711i(long j11, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? AbstractC10907t.m38764m(locale).format(new Date(j11)) : AbstractC10907t.m38761j(locale).format(new Date(j11));
    }

    /* renamed from: j */
    public static String m38712j(long j11) {
        return m38719q(j11) ? m38710h(j11) : m38717o(j11);
    }

    /* renamed from: k */
    public static String m38713k(Context context, int i11) {
        return AbstractC10907t.m38767p().get(1) == i11 ? String.format(context.getString(AbstractC17643k.f51161H), Integer.valueOf(i11)) : String.format(context.getString(AbstractC17643k.f51162I), Integer.valueOf(i11));
    }

    /* renamed from: l */
    public static String m38714l(long j11) {
        return Build.VERSION.SDK_INT >= 24 ? AbstractC10907t.m38772u(Locale.getDefault()).format(new Date(j11)) : DateUtils.formatDateTime(null, j11, 8228);
    }

    /* renamed from: m */
    public static String m38715m(long j11) {
        return m38716n(j11, Locale.getDefault());
    }

    /* renamed from: n */
    public static String m38716n(long j11, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? AbstractC10907t.m38771t(locale).format(new Date(j11)) : AbstractC10907t.m38762k(locale).format(new Date(j11));
    }

    /* renamed from: o */
    public static String m38717o(long j11) {
        return m38718p(j11, Locale.getDefault());
    }

    /* renamed from: p */
    public static String m38718p(long j11, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? AbstractC10907t.m38773v(locale).format(new Date(j11)) : AbstractC10907t.m38761j(locale).format(new Date(j11));
    }

    /* renamed from: q */
    public static boolean m38719q(long j11) {
        Calendar calendarM38767p = AbstractC10907t.m38767p();
        Calendar calendarM38769r = AbstractC10907t.m38769r();
        calendarM38769r.setTimeInMillis(j11);
        return calendarM38767p.get(1) == calendarM38769r.get(1);
    }
}
