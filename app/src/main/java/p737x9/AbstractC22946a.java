package p737x9;

import android.content.Context;
import p620t9.AbstractC21817j;

/* renamed from: x9.a */
/* loaded from: classes4.dex */
public abstract class AbstractC22946a {
    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m72757a(android.content.Context r16, long r17, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p737x9.AbstractC22946a.m72757a(android.content.Context, long, boolean, boolean):java.lang.String");
    }

    /* renamed from: b */
    public static String m72758b(Context context, long j11, boolean z11, boolean z12) {
        String str;
        String strValueOf;
        String strValueOf2;
        long jM72759c = m72759c(j11);
        long j12 = z11 ? jM72759c / 86400000 : 0L;
        long j13 = z12 ? z11 ? (jM72759c % 86400000) / 3600000 : jM72759c / 3600000 : 0L;
        long j14 = z12 ? (jM72759c % 3600000) / 60000 : jM72759c / 60000;
        long j15 = (jM72759c % 60000) / 1000;
        String strValueOf3 = "";
        if (z11) {
            str = j12 + String.format(" %s ", context.getString(AbstractC21817j.f64463g));
        } else {
            str = "";
        }
        if (z12) {
            if (j13 >= 10) {
                strValueOf3 = String.valueOf(j13);
            } else {
                strValueOf3 = "0" + j13;
            }
        }
        if (j14 >= 10) {
            strValueOf = String.valueOf(j14);
        } else {
            strValueOf = "0" + j14;
        }
        if (j15 >= 10) {
            strValueOf2 = String.valueOf(j15);
        } else {
            strValueOf2 = "0" + j15;
        }
        return !z12 ? String.format("%s:%s", strValueOf, strValueOf2) : j12 <= 0 ? String.format("%s:%s:%s", strValueOf3, strValueOf, strValueOf2) : String.format("%s%s:%s:%s", str, strValueOf3, strValueOf, strValueOf2);
    }

    /* renamed from: c */
    public static long m72759c(long j11) {
        return Math.round(j11 / 1000.0d) * 1000;
    }
}
