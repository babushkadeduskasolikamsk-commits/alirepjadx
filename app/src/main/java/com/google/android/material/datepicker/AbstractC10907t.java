package com.google.android.material.datepicker;

import android.content.res.Resources;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import k10.AbstractC17643k;
import p315j$.util.DesugarTimeZone;

/* renamed from: com.google.android.material.datepicker.t */
/* loaded from: classes5.dex */
public abstract class AbstractC10907t {

    /* renamed from: a */
    public static AtomicReference f33423a = new AtomicReference();

    /* renamed from: a */
    public static long m38752a(long j11) {
        Calendar calendarM38769r = m38769r();
        calendarM38769r.setTimeInMillis(j11);
        return m38757f(calendarM38769r).getTimeInMillis();
    }

    /* renamed from: b */
    public static int m38753b(String str, String str2, int i11, int i12) {
        while (i12 >= 0 && i12 < str.length() && str2.indexOf(str.charAt(i12)) == -1) {
            if (str.charAt(i12) == '\'') {
                do {
                    i12 += i11;
                    if (i12 < 0 || i12 >= str.length()) {
                        break;
                    }
                } while (str.charAt(i12) != '\'');
            }
            i12 += i11;
        }
        return i12;
    }

    /* renamed from: c */
    public static DateFormat m38754c(Locale locale) {
        return m38755d("MMMd", locale);
    }

    /* renamed from: d */
    public static DateFormat m38755d(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(m38768q());
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return instanceForSkeleton;
    }

    /* renamed from: e */
    public static String m38756e(String str) {
        return str.replaceAll("[^dMy/\\-.]", "").replaceAll("d{1,2}", "dd").replaceAll("M{1,2}", "MM").replaceAll("y{1,4}", "yyyy").replaceAll("\\.$", "").replaceAll("My", "M/y");
    }

    /* renamed from: f */
    public static Calendar m38757f(Calendar calendar) {
        Calendar calendarM38770s = m38770s(calendar);
        Calendar calendarM38769r = m38769r();
        calendarM38769r.set(calendarM38770s.get(1), calendarM38770s.get(2), calendarM38770s.get(5));
        return calendarM38769r;
    }

    /* renamed from: g */
    public static SimpleDateFormat m38758g() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(m38756e(((SimpleDateFormat) java.text.DateFormat.getDateInstance(3, Locale.getDefault())).toPattern()), Locale.getDefault());
        simpleDateFormat.setTimeZone(m38766o());
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    /* renamed from: h */
    public static String m38759h(Resources resources, SimpleDateFormat simpleDateFormat) throws Resources.NotFoundException {
        String pattern = simpleDateFormat.toPattern();
        String string = resources.getString(AbstractC17643k.f51171R);
        String string2 = resources.getString(AbstractC17643k.f51170Q);
        String string3 = resources.getString(AbstractC17643k.f51169P);
        if (Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage())) {
            pattern = pattern.replaceAll("d+", "d").replaceAll("M+", "M").replaceAll("y+", "y");
        }
        return pattern.replace("d", string3).replace("M", string2).replace("y", string);
    }

    /* renamed from: i */
    public static java.text.DateFormat m38760i(int i11, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i11, locale);
        dateInstance.setTimeZone(m38766o());
        return dateInstance;
    }

    /* renamed from: j */
    public static java.text.DateFormat m38761j(Locale locale) {
        return m38760i(0, locale);
    }

    /* renamed from: k */
    public static java.text.DateFormat m38762k(Locale locale) {
        return m38760i(2, locale);
    }

    /* renamed from: l */
    public static java.text.DateFormat m38763l(Locale locale) {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) m38762k(locale);
        simpleDateFormat.applyPattern(m38774w(simpleDateFormat.toPattern()));
        return simpleDateFormat;
    }

    /* renamed from: m */
    public static DateFormat m38764m(Locale locale) {
        return m38755d("MMMMEEEEd", locale);
    }

    /* renamed from: n */
    public static C10905r m38765n() {
        C10905r c10905r = (C10905r) f33423a.get();
        return c10905r == null ? C10905r.m38748c() : c10905r;
    }

    /* renamed from: o */
    public static TimeZone m38766o() {
        return DesugarTimeZone.getTimeZone("UTC");
    }

    /* renamed from: p */
    public static Calendar m38767p() {
        Calendar calendarM38749a = m38765n().m38749a();
        calendarM38749a.set(11, 0);
        calendarM38749a.set(12, 0);
        calendarM38749a.set(13, 0);
        calendarM38749a.set(14, 0);
        calendarM38749a.setTimeZone(m38766o());
        return calendarM38749a;
    }

    /* renamed from: q */
    public static android.icu.util.TimeZone m38768q() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    /* renamed from: r */
    public static Calendar m38769r() {
        return m38770s(null);
    }

    /* renamed from: s */
    public static Calendar m38770s(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(m38766o());
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }

    /* renamed from: t */
    public static DateFormat m38771t(Locale locale) {
        return m38755d("yMMMd", locale);
    }

    /* renamed from: u */
    public static DateFormat m38772u(Locale locale) {
        return m38755d("yMMMM", locale);
    }

    /* renamed from: v */
    public static DateFormat m38773v(Locale locale) {
        return m38755d("yMMMMEEEEd", locale);
    }

    /* renamed from: w */
    public static String m38774w(String str) {
        int iM38753b = m38753b(str, "yY", 1, 0);
        if (iM38753b >= str.length()) {
            return str;
        }
        String str2 = "EMd";
        int iM38753b2 = m38753b(str, "EMd", 1, iM38753b);
        if (iM38753b2 < str.length()) {
            str2 = "EMd,";
        }
        return str.replace(str.substring(m38753b(str, str2, -1, iM38753b) + 1, iM38753b2), " ").trim();
    }
}
