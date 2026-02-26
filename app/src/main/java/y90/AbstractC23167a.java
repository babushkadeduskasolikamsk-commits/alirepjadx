package y90;

/* renamed from: y90.a */
/* loaded from: classes3.dex */
public abstract class AbstractC23167a {
    /* renamed from: a */
    public static final double m73434a(double d11) {
        if (d11 <= 8.0d) {
            return 3.0d;
        }
        if (d11 <= 36.0d) {
            return 4.0d;
        }
        if (d11 <= 48.0d) {
            return 6.0d;
        }
        if (d11 <= 72.0d) {
            return 8.0d;
        }
        return d11 <= 88.0d ? 10.0d : 12.0d;
    }
}
