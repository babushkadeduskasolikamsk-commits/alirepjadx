package anetwork.channel.cache;

import anetwork.channel.cache.Cache;
import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import p315j$.util.DesugarTimeZone;
import p601s5.AbstractC21432e;

/* renamed from: anetwork.channel.cache.a */
/* loaded from: classes3.dex */
public abstract class AbstractC3071a {

    /* renamed from: a */
    public static final TimeZone f11219a;

    /* renamed from: b */
    public static final DateFormat f11220b;

    static {
        TimeZone timeZone = DesugarTimeZone.getTimeZone("GMT");
        f11219a = timeZone;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        f11220b = simpleDateFormat;
        simpleDateFormat.setTimeZone(timeZone);
    }

    /* renamed from: a */
    public static Cache.Entry m14432a(Map map) throws NumberFormatException {
        long j11;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM68806d = AbstractC21432e.m68806d(map, "Cache-Control");
        int i11 = 0;
        if (strM68806d != null) {
            String[] strArrSplit = strM68806d.split(",");
            j11 = 0;
            while (true) {
                if (i11 >= strArrSplit.length) {
                    break;
                }
                String strTrim = strArrSplit[i11].trim();
                if (strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.equals("no-cache")) {
                    j11 = 0;
                    break;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j11 = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                }
                i11++;
            }
            i11 = 1;
        } else {
            j11 = 0;
        }
        String strM68806d2 = AbstractC21432e.m68806d(map, "Date");
        long jM14433b = strM68806d2 != null ? m14433b(strM68806d2) : 0L;
        String strM68806d3 = AbstractC21432e.m68806d(map, "Expires");
        long jM14433b2 = strM68806d3 != null ? m14433b(strM68806d3) : 0L;
        String strM68806d4 = AbstractC21432e.m68806d(map, "Last-Modified");
        long jM14433b3 = strM68806d4 != null ? m14433b(strM68806d4) : 0L;
        String strM68806d5 = AbstractC21432e.m68806d(map, "ETag");
        if (i11 != 0) {
            jCurrentTimeMillis += j11 * 1000;
        } else if (jM14433b > 0 && jM14433b2 >= jM14433b) {
            jCurrentTimeMillis += jM14433b2 - jM14433b;
        } else if (jM14433b3 <= 0) {
            jCurrentTimeMillis = 0;
        }
        if (jCurrentTimeMillis == 0 && strM68806d5 == null) {
            return null;
        }
        Cache.Entry entry = new Cache.Entry();
        entry.etag = strM68806d5;
        entry.ttl = jCurrentTimeMillis;
        entry.serverDate = jM14433b;
        entry.lastModified = jM14433b3;
        entry.responseHeaders = map;
        return entry;
    }

    /* renamed from: b */
    public static long m14433b(String str) {
        if (str.length() == 0) {
            return 0L;
        }
        try {
            ParsePosition parsePosition = new ParsePosition(0);
            Date date = f11220b.parse(str, parsePosition);
            if (parsePosition.getIndex() == str.length()) {
                return date.getTime();
            }
        } catch (Exception unused) {
        }
        return 0L;
    }

    /* renamed from: c */
    public static String m14434c(long j11) {
        return f11220b.format(new Date(j11));
    }
}
