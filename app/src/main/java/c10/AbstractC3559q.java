package c10;

/* renamed from: c10.q */
/* loaded from: classes5.dex */
public abstract class AbstractC3559q {
    /* renamed from: a */
    public static String m15525a(int i11) {
        if (i11 == 0) {
            return "THROTTLE_BACKGROUND";
        }
        if (i11 == 1) {
            return "THROTTLE_ALWAYS";
        }
        if (i11 == 2) {
            return "THROTTLE_NEVER";
        }
        throw new IllegalArgumentException();
    }
}
