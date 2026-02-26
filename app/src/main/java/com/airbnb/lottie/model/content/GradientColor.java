package com.airbnb.lottie.model.content;

import java.util.Arrays;
import p669v6.AbstractC22409b;
import p669v6.AbstractC22416i;

/* loaded from: classes3.dex */
public class GradientColor {
    private final int[] colors;
    private final float[] positions;

    public GradientColor(float[] fArr, int[] iArr) {
        this.positions = fArr;
        this.colors = iArr;
    }

    private void copyFrom(GradientColor gradientColor) {
        int i11 = 0;
        while (true) {
            int[] iArr = gradientColor.colors;
            if (i11 >= iArr.length) {
                return;
            }
            this.positions[i11] = gradientColor.positions[i11];
            this.colors[i11] = iArr[i11];
            i11++;
        }
    }

    private int getColorForPosition(float f11) {
        int iBinarySearch = Arrays.binarySearch(this.positions, f11);
        if (iBinarySearch >= 0) {
            return this.colors[iBinarySearch];
        }
        int i11 = -(iBinarySearch + 1);
        if (i11 == 0) {
            return this.colors[0];
        }
        int[] iArr = this.colors;
        if (i11 == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.positions;
        int i12 = i11 - 1;
        float f12 = fArr[i12];
        return AbstractC22409b.m71474c((f11 - f12) / (fArr[i11] - f12), iArr[i12], iArr[i11]);
    }

    public GradientColor copyWithPositions(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i11 = 0; i11 < fArr.length; i11++) {
            iArr[i11] = getColorForPosition(fArr[i11]);
        }
        return new GradientColor(fArr, iArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            GradientColor gradientColor = (GradientColor) obj;
            if (Arrays.equals(this.positions, gradientColor.positions) && Arrays.equals(this.colors, gradientColor.colors)) {
                return true;
            }
        }
        return false;
    }

    public int[] getColors() {
        return this.colors;
    }

    public float[] getPositions() {
        return this.positions;
    }

    public int getSize() {
        return this.colors.length;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.positions) * 31) + Arrays.hashCode(this.colors);
    }

    public void lerp(GradientColor gradientColor, GradientColor gradientColor2, float f11) {
        int[] iArr;
        if (gradientColor.equals(gradientColor2)) {
            copyFrom(gradientColor);
            return;
        }
        if (f11 <= 0.0f) {
            copyFrom(gradientColor);
            return;
        }
        if (f11 >= 1.0f) {
            copyFrom(gradientColor2);
            return;
        }
        if (gradientColor.colors.length != gradientColor2.colors.length) {
            throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + gradientColor.colors.length + " vs " + gradientColor2.colors.length + ")");
        }
        int i11 = 0;
        while (true) {
            iArr = gradientColor.colors;
            if (i11 >= iArr.length) {
                break;
            }
            this.positions[i11] = AbstractC22416i.m71516i(gradientColor.positions[i11], gradientColor2.positions[i11], f11);
            this.colors[i11] = AbstractC22409b.m71474c(f11, gradientColor.colors[i11], gradientColor2.colors[i11]);
            i11++;
        }
        int length = iArr.length;
        while (true) {
            float[] fArr = this.positions;
            if (length >= fArr.length) {
                return;
            }
            int[] iArr2 = gradientColor.colors;
            fArr[length] = fArr[iArr2.length - 1];
            int[] iArr3 = this.colors;
            iArr3[length] = iArr3[iArr2.length - 1];
            length++;
        }
    }
}
