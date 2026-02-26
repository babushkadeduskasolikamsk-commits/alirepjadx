package com.airbnb.lottie.model.animatable;

import java.util.List;
import p509q6.AbstractC20371a;
import p509q6.C20382l;
import p699w6.C22679a;
import p699w6.C22682d;

/* loaded from: classes3.dex */
public class AnimatableScaleValue extends BaseAnimatableValue<C22682d, C22682d> {
    public AnimatableScaleValue(C22682d c22682d) {
        super(c22682d);
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public AbstractC20371a createAnimation() {
        return new C20382l(this.keyframes);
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

    public AnimatableScaleValue(List<C22679a> list) {
        super(list);
    }
}
