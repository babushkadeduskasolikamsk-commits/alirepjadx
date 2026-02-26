package e90;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: e90.a */
/* loaded from: classes4.dex */
public abstract class AbstractC14194a {
    /* renamed from: a */
    public static String m50206a(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value;
    }

    /* renamed from: b */
    public static final boolean m50207b(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    /* renamed from: c */
    public static int m50208c(String str) {
        return str.hashCode();
    }

    /* renamed from: d */
    public static String m50209d(String str) {
        return "YPayButtonCashback(value=" + str + ")";
    }
}
