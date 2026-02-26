package kr;

import com.aliexpress.service.utils.AbstractC8190i;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;

/* renamed from: kr.c */
/* loaded from: classes.dex */
public abstract class AbstractC18763c {

    /* renamed from: a */
    public static Calendar f54339a = Calendar.getInstance();

    /* renamed from: b */
    public static final SimpleDateFormat f54340b = new SimpleDateFormat("HH:mm");

    /* renamed from: c */
    public static final SimpleDateFormat f54341c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: d */
    public static final SimpleDateFormat f54342d = new SimpleDateFormat("yyyy-MM-dd");

    /* renamed from: e */
    public static HashMap f54343e = new HashMap();

    /* renamed from: a */
    public static long m60377a(long j11) {
        return j11 / 60;
    }

    /* renamed from: b */
    public static long m60378b(long j11) {
        return j11 / 1000;
    }

    /* renamed from: c */
    public static String m60379c(long j11) {
        return new SimpleDateFormat("MMM dd, HH:mm").format(new Date(j11));
    }

    /* renamed from: d */
    public static String m60380d(Date date) {
        return date == null ? "" : m60379c(date.getTime());
    }

    /* renamed from: e */
    public static String m60381e() {
        try {
            return TimeZone.getDefault().getDisplayName(false, 0);
        } catch (AssertionError | Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            return "GMT-7:00";
        }
    }

    /* renamed from: f */
    public static String m60382f(long j11) {
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        long j12 = j11 / 3600000;
        long j13 = (j11 % 3600000) / 60000;
        long j14 = (j11 % 60000) / 1000;
        if (j12 >= 10) {
            strValueOf = String.valueOf(j12);
        } else {
            strValueOf = "0" + j12;
        }
        if (j13 >= 10) {
            strValueOf2 = String.valueOf(j13);
        } else {
            strValueOf2 = "0" + j13;
        }
        if (j14 >= 10) {
            strValueOf3 = String.valueOf(j14);
        } else {
            strValueOf3 = "0" + j14;
        }
        return j12 > 0 ? String.format("%s:%s:%s", strValueOf, strValueOf2, strValueOf3) : String.format("%s:%s", strValueOf2, strValueOf3);
    }

    /* renamed from: g */
    public static Integer m60383g() {
        Calendar calendar = Calendar.getInstance();
        int i11 = calendar.get(5);
        int i12 = calendar.get(2);
        int i13 = calendar.get(1);
        if (i11 == 1 && i12 == 0) {
            i13++;
        }
        return Integer.valueOf(i13);
    }
}
