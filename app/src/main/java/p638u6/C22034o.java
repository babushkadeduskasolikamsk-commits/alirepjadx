package p638u6;

import android.graphics.Color;
import com.airbnb.lottie.model.content.GradientColor;
import java.util.Arrays;
import java.util.List;
import p669v6.AbstractC22409b;
import p669v6.AbstractC22416i;

/* renamed from: u6.o */
/* loaded from: classes3.dex */
public class C22034o implements InterfaceC22033n0 {

    /* renamed from: a */
    public int f65515a;

    public C22034o(int i11) {
        this.f65515a = i11;
    }

    /* renamed from: e */
    public static float[] m70252e(float[] fArr, float[] fArr2) {
        if (fArr.length == 0) {
            return fArr2;
        }
        if (fArr2.length == 0) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < length; i14++) {
            float f11 = i12 < fArr.length ? fArr[i12] : Float.NaN;
            float f12 = i13 < fArr2.length ? fArr2[i13] : Float.NaN;
            if (Float.isNaN(f12) || f11 < f12) {
                fArr3[i14] = f11;
                i12++;
            } else if (Float.isNaN(f11) || f12 < f11) {
                fArr3[i14] = f12;
                i13++;
            } else {
                fArr3[i14] = f11;
                i12++;
                i13++;
                i11++;
            }
        }
        return i11 == 0 ? fArr3 : Arrays.copyOf(fArr3, length - i11);
    }

    /* renamed from: b */
    public final GradientColor m70253b(GradientColor gradientColor, List list) {
        int i11 = this.f65515a * 4;
        if (list.size() <= i11) {
            return gradientColor;
        }
        float[] positions = gradientColor.getPositions();
        int[] colors = gradientColor.getColors();
        int size = (list.size() - i11) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i12 = 0;
        while (i11 < list.size()) {
            if (i11 % 2 == 0) {
                fArr[i12] = ((Float) list.get(i11)).floatValue();
            } else {
                fArr2[i12] = ((Float) list.get(i11)).floatValue();
                i12++;
            }
            i11++;
        }
        float[] fArrM70252e = m70252e(gradientColor.getPositions(), fArr);
        int length = fArrM70252e.length;
        int[] iArr = new int[length];
        for (int i13 = 0; i13 < length; i13++) {
            float f11 = fArrM70252e[i13];
            int iBinarySearch = Arrays.binarySearch(positions, f11);
            int iBinarySearch2 = Arrays.binarySearch(fArr, f11);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                iArr[i13] = m70254c(f11, fArr2[iBinarySearch2], positions, colors);
            } else {
                iArr[i13] = m70255d(f11, colors[iBinarySearch], fArr, fArr2);
            }
        }
        return new GradientColor(fArrM70252e, iArr);
    }

    /* renamed from: c */
    public int m70254c(float f11, float f12, float[] fArr, int[] iArr) {
        if (iArr.length < 2 || f11 == fArr[0]) {
            return iArr[0];
        }
        for (int i11 = 1; i11 < fArr.length; i11++) {
            float f13 = fArr[i11];
            if (f13 >= f11 || i11 == fArr.length - 1) {
                if (i11 == fArr.length - 1 && f11 >= f13) {
                    return Color.argb((int) (f12 * 255.0f), Color.red(iArr[i11]), Color.green(iArr[i11]), Color.blue(iArr[i11]));
                }
                int i12 = i11 - 1;
                float f14 = fArr[i12];
                int iM71474c = AbstractC22409b.m71474c((f11 - f14) / (f13 - f14), iArr[i12], iArr[i11]);
                return Color.argb((int) (f12 * 255.0f), Color.red(iM71474c), Color.green(iM71474c), Color.blue(iM71474c));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* renamed from: d */
    public final int m70255d(float f11, int i11, float[] fArr, float[] fArr2) {
        float fM71516i;
        if (fArr2.length < 2 || f11 <= fArr[0]) {
            return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i11), Color.green(i11), Color.blue(i11));
        }
        for (int i12 = 1; i12 < fArr.length; i12++) {
            float f12 = fArr[i12];
            if (f12 >= f11 || i12 == fArr.length - 1) {
                if (f12 <= f11) {
                    fM71516i = fArr2[i12];
                } else {
                    int i13 = i12 - 1;
                    float f13 = fArr[i13];
                    fM71516i = AbstractC22416i.m71516i(fArr2[i13], fArr2[i12], (f11 - f13) / (f12 - f13));
                }
                return Color.argb((int) (fM71516i * 255.0f), Color.red(i11), Color.green(i11), Color.blue(i11));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d3  */
    @Override // p638u6.InterfaceC22033n0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.airbnb.lottie.model.content.GradientColor mo70201a(com.airbnb.lottie.parser.moshi.JsonReader r18, float r19) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p638u6.C22034o.mo70201a(com.airbnb.lottie.parser.moshi.JsonReader, float):com.airbnb.lottie.model.content.GradientColor");
    }
}
