package com.airbnb.lottie.model.animatable;

import android.graphics.PointF;
import java.util.List;
import p509q6.AbstractC20371a;
import p509q6.C20380j;
import p509q6.C20381k;
import p699w6.C22679a;

/* loaded from: classes3.dex */
public class AnimatablePathValue implements AnimatableValue<PointF, PointF> {
    private final List<C22679a> keyframes;

    public AnimatablePathValue(List<C22679a> list) {
        this.keyframes = list;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public AbstractC20371a createAnimation() {
        return this.keyframes.get(0).m72245i() ? new C20381k(this.keyframes) : new C20380j(this.keyframes);
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public List<C22679a> getKeyframes() {
        return this.keyframes;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public boolean isStatic() {
        return this.keyframes.size() == 1 && this.keyframes.get(0).m72245i();
    }
}
