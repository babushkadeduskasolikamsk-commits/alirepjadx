package p551rc;

import android.text.TextUtils;

/* renamed from: rc.m */
/* loaded from: classes4.dex */
public abstract class AbstractC20737m {
    /* renamed from: a */
    public static String m66409a(long j11, long j12) {
        return "aliabtest" + j11 + "_" + j12;
    }

    /* renamed from: b */
    public static String m66410b(Object obj) {
        return (obj instanceof String ? (String) obj : obj.getClass().getSimpleName()) + obj.hashCode();
    }

    /* renamed from: c */
    public static String[] m66411c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.split("\\.");
    }
}
