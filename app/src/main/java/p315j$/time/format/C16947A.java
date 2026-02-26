package p315j$.time.format;

import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.AbstractMap;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import p315j$.time.chrono.C16934q;
import p315j$.time.chrono.InterfaceC16927j;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.TemporalField;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.format.A */
/* loaded from: classes2.dex */
public class C16947A {

    /* renamed from: a */
    public static final ConcurrentHashMap f49486a = new ConcurrentHashMap(16, 0.75f, 2);

    /* renamed from: b */
    public static final C16977y f49487b = new C16977y();

    /* renamed from: c */
    public static final C16947A f49488c = new C16947A();

    /* renamed from: d */
    public String mo56141d(TemporalField temporalField, long j11, EnumC16951E enumC16951E, Locale locale) {
        Object objM56138a = m56138a(temporalField, locale);
        if (objM56138a instanceof C16978z) {
            return ((C16978z) objM56138a).m56201a(j11, enumC16951E);
        }
        return null;
    }

    /* renamed from: c */
    public String mo56140c(InterfaceC16927j interfaceC16927j, TemporalField temporalField, long j11, EnumC16951E enumC16951E, Locale locale) {
        if (interfaceC16927j == C16934q.f49465c || !(temporalField instanceof ChronoField)) {
            return mo56141d(temporalField, j11, enumC16951E, locale);
        }
        return null;
    }

    /* renamed from: f */
    public Iterator mo56143f(TemporalField temporalField, EnumC16951E enumC16951E, Locale locale) {
        List list;
        Object objM56138a = m56138a(temporalField, locale);
        if (!(objM56138a instanceof C16978z) || (list = (List) ((HashMap) ((C16978z) objM56138a).f49592b).get(enumC16951E)) == null) {
            return null;
        }
        return list.iterator();
    }

    /* renamed from: e */
    public Iterator mo56142e(InterfaceC16927j interfaceC16927j, TemporalField temporalField, EnumC16951E enumC16951E, Locale locale) {
        if (interfaceC16927j == C16934q.f49465c || !(temporalField instanceof ChronoField)) {
            return mo56143f(temporalField, enumC16951E, locale);
        }
        return null;
    }

    /* renamed from: b */
    public static String m56139b(String str) {
        return str.substring(0, Character.charCount(str.codePointAt(0)));
    }

    /* renamed from: a */
    public static Object m56138a(TemporalField temporalField, Locale locale) {
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry;
        ConcurrentHashMap concurrentHashMap;
        Object c16978z;
        ConcurrentHashMap concurrentHashMap2;
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry2 = new AbstractMap.SimpleImmutableEntry(temporalField, locale);
        ConcurrentHashMap concurrentHashMap3 = f49486a;
        V v11 = concurrentHashMap3.get(simpleImmutableEntry2);
        if (v11 != 0) {
            return v11;
        }
        HashMap map = new HashMap();
        int i11 = 0;
        if (temporalField == ChronoField.ERA) {
            DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(locale);
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            String[] eras = dateFormatSymbols.getEras();
            while (i11 < eras.length) {
                if (!eras[i11].isEmpty()) {
                    long j11 = i11;
                    map2.put(Long.valueOf(j11), eras[i11]);
                    map3.put(Long.valueOf(j11), m56139b(eras[i11]));
                }
                i11++;
            }
            if (!map2.isEmpty()) {
                map.put(EnumC16951E.FULL, map2);
                map.put(EnumC16951E.SHORT, map2);
                map.put(EnumC16951E.NARROW, map3);
            }
            c16978z = new C16978z(map);
            simpleImmutableEntry = simpleImmutableEntry2;
            concurrentHashMap2 = concurrentHashMap3;
        } else {
            int i12 = 1;
            if (temporalField == ChronoField.MONTH_OF_YEAR) {
                DateFormatSymbols dateFormatSymbols2 = DateFormatSymbols.getInstance(locale);
                int length = dateFormatSymbols2.getMonths().length;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                while (i12 < length) {
                    TimeZone timeZone = TimeZone.getTimeZone("UTC");
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("LLLL", locale);
                    simpleDateFormat.setTimeZone(timeZone);
                    Calendar calendar = Calendar.getInstance();
                    calendar.set(0, i12, 0);
                    String str = simpleDateFormat.format(calendar.getTime());
                    AbstractMap.SimpleImmutableEntry simpleImmutableEntry3 = simpleImmutableEntry2;
                    long j12 = i12;
                    linkedHashMap.put(Long.valueOf(j12), str);
                    DateFormatSymbols dateFormatSymbols3 = dateFormatSymbols2;
                    linkedHashMap2.put(Long.valueOf(j12), str.substring(0, Character.charCount(str.codePointAt(0))));
                    TimeZone timeZone2 = TimeZone.getTimeZone("UTC");
                    SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("LLL", locale);
                    simpleDateFormat2.setTimeZone(timeZone2);
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.set(0, i12, 0);
                    linkedHashMap3.put(Long.valueOf(j12), simpleDateFormat2.format(calendar2.getTime()));
                    i12++;
                    dateFormatSymbols2 = dateFormatSymbols3;
                    simpleImmutableEntry2 = simpleImmutableEntry3;
                    concurrentHashMap3 = concurrentHashMap3;
                }
                DateFormatSymbols dateFormatSymbols4 = dateFormatSymbols2;
                simpleImmutableEntry = simpleImmutableEntry2;
                concurrentHashMap = concurrentHashMap3;
                if (length > 0) {
                    long j13 = length;
                    linkedHashMap.put(Long.valueOf(j13), "");
                    linkedHashMap2.put(Long.valueOf(j13), "");
                    linkedHashMap3.put(Long.valueOf(j13), "");
                    map.put(EnumC16951E.FULL_STANDALONE, linkedHashMap);
                    map.put(EnumC16951E.NARROW_STANDALONE, linkedHashMap2);
                    map.put(EnumC16951E.SHORT_STANDALONE, linkedHashMap3);
                }
                HashMap map4 = new HashMap();
                HashMap map5 = new HashMap();
                String[] months = dateFormatSymbols4.getMonths();
                for (int i13 = 0; i13 < months.length; i13++) {
                    if (!months[i13].isEmpty()) {
                        long j14 = i13 + 1;
                        map4.put(Long.valueOf(j14), months[i13]);
                        map5.put(Long.valueOf(j14), m56139b(months[i13]));
                    }
                }
                if (!map4.isEmpty()) {
                    map.put(EnumC16951E.FULL, map4);
                    map.put(EnumC16951E.NARROW, map5);
                }
                HashMap map6 = new HashMap();
                String[] shortMonths = dateFormatSymbols4.getShortMonths();
                while (i11 < shortMonths.length) {
                    if (!shortMonths[i11].isEmpty()) {
                        map6.put(Long.valueOf(i11 + 1), shortMonths[i11]);
                    }
                    i11++;
                }
                if (!map6.isEmpty()) {
                    map.put(EnumC16951E.SHORT, map6);
                }
                c16978z = new C16978z(map);
            } else {
                simpleImmutableEntry = simpleImmutableEntry2;
                concurrentHashMap = concurrentHashMap3;
                if (temporalField == ChronoField.DAY_OF_WEEK) {
                    DateFormatSymbols dateFormatSymbols5 = DateFormatSymbols.getInstance(locale);
                    HashMap map7 = new HashMap();
                    String[] weekdays = dateFormatSymbols5.getWeekdays();
                    map7.put(1L, weekdays[2]);
                    map7.put(2L, weekdays[3]);
                    map7.put(3L, weekdays[4]);
                    map7.put(4L, weekdays[5]);
                    map7.put(5L, weekdays[6]);
                    map7.put(6L, weekdays[7]);
                    map7.put(7L, weekdays[1]);
                    map.put(EnumC16951E.FULL, map7);
                    HashMap map8 = new HashMap();
                    map8.put(1L, m56139b(weekdays[2]));
                    map8.put(2L, m56139b(weekdays[3]));
                    map8.put(3L, m56139b(weekdays[4]));
                    map8.put(4L, m56139b(weekdays[5]));
                    map8.put(5L, m56139b(weekdays[6]));
                    map8.put(6L, m56139b(weekdays[7]));
                    map8.put(7L, m56139b(weekdays[1]));
                    map.put(EnumC16951E.NARROW, map8);
                    HashMap map9 = new HashMap();
                    String[] shortWeekdays = dateFormatSymbols5.getShortWeekdays();
                    map9.put(1L, shortWeekdays[2]);
                    map9.put(2L, shortWeekdays[3]);
                    map9.put(3L, shortWeekdays[4]);
                    map9.put(4L, shortWeekdays[5]);
                    map9.put(5L, shortWeekdays[6]);
                    map9.put(6L, shortWeekdays[7]);
                    map9.put(7L, shortWeekdays[1]);
                    map.put(EnumC16951E.SHORT, map9);
                    c16978z = new C16978z(map);
                } else if (temporalField == ChronoField.AMPM_OF_DAY) {
                    DateFormatSymbols dateFormatSymbols6 = DateFormatSymbols.getInstance(locale);
                    HashMap map10 = new HashMap();
                    HashMap map11 = new HashMap();
                    String[] amPmStrings = dateFormatSymbols6.getAmPmStrings();
                    while (i11 < amPmStrings.length) {
                        if (!amPmStrings[i11].isEmpty()) {
                            long j15 = i11;
                            map10.put(Long.valueOf(j15), amPmStrings[i11]);
                            map11.put(Long.valueOf(j15), m56139b(amPmStrings[i11]));
                        }
                        i11++;
                    }
                    if (!map10.isEmpty()) {
                        map.put(EnumC16951E.FULL, map10);
                        map.put(EnumC16951E.SHORT, map10);
                        map.put(EnumC16951E.NARROW, map11);
                    }
                    c16978z = new C16978z(map);
                } else {
                    c16978z = "";
                }
            }
            concurrentHashMap2 = concurrentHashMap;
        }
        concurrentHashMap2.putIfAbsent(simpleImmutableEntry, c16978z);
        return concurrentHashMap2.get(simpleImmutableEntry);
    }
}
