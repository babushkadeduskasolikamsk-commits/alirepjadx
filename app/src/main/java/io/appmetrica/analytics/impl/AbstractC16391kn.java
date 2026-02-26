package io.appmetrica.analytics.impl;

import android.database.Cursor;
import android.text.TextUtils;
import java.io.Closeable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;
import kotlin.time.DurationKt;

/* renamed from: io.appmetrica.analytics.impl.kn */
/* loaded from: classes6.dex */
public abstract class AbstractC16391kn {
    /* renamed from: a */
    public static boolean m55072a(Object obj) {
        return obj != null;
    }

    /* renamed from: a */
    public static void m55071a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m55070a(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    /* renamed from: a */
    public static boolean m55073a(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    /* renamed from: a */
    public static boolean m55075a(Map map) {
        return map == null || map.size() == 0;
    }

    /* renamed from: a */
    public static boolean m55074a(Collection collection) {
        return collection == null || collection.size() == 0;
    }

    /* renamed from: a */
    public static String m55068a(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 36) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(str);
        sb2.replace(8, str.length() - 4, "-xxxx-xxxx-xxxx-xxxxxxxx");
        return sb2.toString();
    }

    /* renamed from: a */
    public static BigDecimal m55069a(long j11) {
        return new BigDecimal(j11).divide(new BigDecimal(DurationKt.NANOS_IN_MILLIS), 6, 6);
    }

    /* renamed from: a */
    public static double m55067a(double d11) {
        if (Double.isNaN(d11) || Double.isInfinite(d11)) {
            return 0.0d;
        }
        return d11;
    }
}
