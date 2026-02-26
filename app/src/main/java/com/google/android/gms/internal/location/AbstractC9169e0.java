package com.google.android.gms.internal.location;

import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.jvm.internal.LongCompanionObject;

/* renamed from: com.google.android.gms.internal.location.e0 */
/* loaded from: classes5.dex */
public abstract class AbstractC9169e0 {

    /* renamed from: a */
    public static final SimpleDateFormat f28864a;

    /* renamed from: b */
    public static final SimpleDateFormat f28865b;

    /* renamed from: c */
    public static final StringBuilder f28866c;

    static {
        Locale locale = Locale.ROOT;
        f28864a = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", locale);
        f28865b = new SimpleDateFormat("MM-dd HH:mm:ss", locale);
        f28866c = new StringBuilder(33);
    }

    /* renamed from: a */
    public static String m34667a(long j11) {
        String string;
        StringBuilder sb2 = f28866c;
        synchronized (sb2) {
            sb2.setLength(0);
            m34668b(j11, sb2);
            string = sb2.toString();
        }
        return string;
    }

    /* renamed from: b */
    public static void m34668b(long j11, StringBuilder sb2) {
        if (j11 == 0) {
            sb2.append("0s");
            return;
        }
        sb2.ensureCapacity(sb2.length() + 27);
        boolean z11 = false;
        if (j11 < 0) {
            sb2.append("-");
            if (j11 != Long.MIN_VALUE) {
                j11 = -j11;
            } else {
                j11 = LongCompanionObject.MAX_VALUE;
                z11 = true;
            }
        }
        if (j11 >= 86400000) {
            sb2.append(j11 / 86400000);
            sb2.append("d");
            j11 %= 86400000;
        }
        if (true == z11) {
            j11 = 25975808;
        }
        if (j11 >= 3600000) {
            sb2.append(j11 / 3600000);
            sb2.append("h");
            j11 %= 3600000;
        }
        if (j11 >= 60000) {
            sb2.append(j11 / 60000);
            sb2.append("m");
            j11 %= 60000;
        }
        if (j11 >= 1000) {
            sb2.append(j11 / 1000);
            sb2.append("s");
            j11 %= 1000;
        }
        if (j11 > 0) {
            sb2.append(j11);
            sb2.append("ms");
        }
    }
}
