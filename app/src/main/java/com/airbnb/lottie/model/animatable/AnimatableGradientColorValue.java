package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.model.content.GradientColor;
import java.util.Arrays;
import java.util.List;
import p509q6.AbstractC20371a;
import p509q6.C20375e;
import p699w6.C22679a;

/* loaded from: classes3.dex */
public class AnimatableGradientColorValue extends BaseAnimatableValue<GradientColor, GradientColor> {
    public AnimatableGradientColorValue(List<C22679a> list) {
        super(ensureInterpolatableKeyframes(list));
    }

    private static C22679a ensureInterpolatableKeyframe(C22679a c22679a) {
        GradientColor gradientColor = (GradientColor) c22679a.f67420b;
        GradientColor gradientColor2 = (GradientColor) c22679a.f67421c;
        if (gradientColor == null || gradientColor2 == null || gradientColor.getPositions().length == gradientColor2.getPositions().length) {
            return c22679a;
        }
        float[] fArrMergePositions = mergePositions(gradientColor.getPositions(), gradientColor2.getPositions());
        return c22679a.m72238b(gradientColor.copyWithPositions(fArrMergePositions), gradientColor2.copyWithPositions(fArrMergePositions));
    }

    private static List<C22679a> ensureInterpolatableKeyframes(List<C22679a> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            list.set(i11, ensureInterpolatableKeyframe(list.get(i11)));
        }
        return list;
    }

    public static float[] mergePositions(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f11 = Float.NaN;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            float f12 = fArr3[i12];
            if (f12 != f11) {
                fArr3[i11] = f12;
                i11++;
                f11 = fArr3[i12];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i11);
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public AbstractC20371a createAnimation() {
        return new C20375e(this.keyframes);
    }

    @Override // com.airbnb.lottie.model.animatable.BaseAnimatableValue, com.airbnb.lottie.model.animatable.AnimatableValue
    public /* bridge */ /* synthetic */ List getKeyframes() {
        return super.getKeyframes();
    }

    @Override // com.airbnb.lottie.model.animatable.BaseAnimatableValue, com.airbnb.lottie.model.animatable.AnimatableValue
    public /* bridge */ /* synthetic */ boolean isStatic() {
        return super.isStatic();
    }

    @Override // com.airbnb.lottie.model.animatable.BaseAnimatableValue
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
