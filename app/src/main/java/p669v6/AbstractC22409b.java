package p669v6;

import kotlin.KotlinVersion;

/* renamed from: v6.b */
/* loaded from: classes3.dex */
public abstract class AbstractC22409b {
    /* renamed from: a */
    public static float m71472a(float f11) {
        return f11 <= 0.04045f ? f11 / 12.92f : (float) Math.pow((f11 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    /* renamed from: b */
    public static float m71473b(float f11) {
        return f11 <= 0.0031308f ? f11 * 12.92f : (float) ((Math.pow(f11, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    /* renamed from: c */
    public static int m71474c(float f11, int i11, int i12) {
        if (i11 == i12 || f11 <= 0.0f) {
            return i11;
        }
        if (f11 >= 1.0f) {
            return i12;
        }
        float f12 = ((i11 >> 24) & KotlinVersion.MAX_COMPONENT_VALUE) / 255.0f;
        float f13 = ((i11 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE) / 255.0f;
        float f14 = ((i11 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE) / 255.0f;
        float f15 = ((i12 >> 24) & KotlinVersion.MAX_COMPONENT_VALUE) / 255.0f;
        float f16 = ((i12 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE) / 255.0f;
        float f17 = ((i12 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE) / 255.0f;
        float fM71472a = m71472a(f13);
        float fM71472a2 = m71472a(f14);
        float fM71472a3 = m71472a((i11 & KotlinVersion.MAX_COMPONENT_VALUE) / 255.0f);
        float fM71472a4 = m71472a(f16);
        float f18 = f12 + ((f15 - f12) * f11);
        float fM71472a5 = fM71472a2 + ((m71472a(f17) - fM71472a2) * f11);
        float fM71472a6 = fM71472a3 + (f11 * (m71472a((i12 & KotlinVersion.MAX_COMPONENT_VALUE) / 255.0f) - fM71472a3));
        return (Math.round(m71473b(fM71472a + ((fM71472a4 - fM71472a) * f11)) * 255.0f) << 16) | (Math.round(f18 * 255.0f) << 24) | (Math.round(m71473b(fM71472a5) * 255.0f) << 8) | Math.round(m71473b(fM71472a6) * 255.0f);
    }
}
