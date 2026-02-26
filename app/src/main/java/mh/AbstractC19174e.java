package mh;

import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.TimeZone;

/* renamed from: mh.e */
/* loaded from: classes.dex */
public abstract class AbstractC19174e {

    /* renamed from: a */
    public static Calendar f55902a = Calendar.getInstance();

    /* renamed from: b */
    public static final SimpleDateFormat f55903b = new SimpleDateFormat("HH:mm");

    /* renamed from: c */
    public static final SimpleDateFormat f55904c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: d */
    public static final SimpleDateFormat f55905d = new SimpleDateFormat("yyyy-MM-dd");

    /* renamed from: e */
    public static HashMap f55906e = new HashMap();

    /* renamed from: a */
    public static String m61473a() {
        try {
            return TimeZone.getDefault().getDisplayName(false, 0);
        } catch (AssertionError | Exception e11) {
            Log.e("", e11.toString());
            return "GMT-7:00";
        }
    }
}
