package r10;

import android.view.View;
import com.google.android.material.carousel.C10841b;

/* renamed from: r10.f */
/* loaded from: classes5.dex */
public abstract class AbstractC20609f {
    /* renamed from: a */
    public static int[] m65924a(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr2[i11] = iArr[i11] * 2;
        }
        return iArr2;
    }

    /* renamed from: b */
    public static float m65925b(float f11, float f12, float f13) {
        return 1.0f - ((f11 - f13) / (f12 - f13));
    }

    /* renamed from: c */
    public boolean m65926c() {
        return true;
    }

    /* renamed from: d */
    public abstract C10841b mo65927d(InterfaceC20605b interfaceC20605b, View view);

    /* renamed from: e */
    public abstract boolean mo65928e(InterfaceC20605b interfaceC20605b, int i11);
}
