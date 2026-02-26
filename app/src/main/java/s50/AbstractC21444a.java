package s50;

/* renamed from: s50.a */
/* loaded from: classes5.dex */
public abstract class AbstractC21444a {
    /* renamed from: a */
    public static float m68868a(float f11, float f12, float f13, float f14) {
        float f15 = f11 - f13;
        float f16 = f12 - f14;
        return (float) Math.sqrt((f15 * f15) + (f16 * f16));
    }

    /* renamed from: b */
    public static float m68869b(int i11, int i12, int i13, int i14) {
        int i15 = i11 - i13;
        int i16 = i12 - i14;
        return (float) Math.sqrt((i15 * i15) + (i16 * i16));
    }

    /* renamed from: c */
    public static int m68870c(float f11) {
        return (int) (f11 + (f11 < 0.0f ? -0.5f : 0.5f));
    }
}
