package com.airbnb.lottie.model.animatable;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p699w6.C22679a;

/* loaded from: classes3.dex */
abstract class BaseAnimatableValue<V, O> implements AnimatableValue<V, O> {
    final List<C22679a> keyframes;

    public BaseAnimatableValue(V v11) {
        this((List<C22679a>) Collections.singletonList(new C22679a(v11)));
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public List<C22679a> getKeyframes() {
        return this.keyframes;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public boolean isStatic() {
        return this.keyframes.isEmpty() || (this.keyframes.size() == 1 && this.keyframes.get(0).m72245i());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.keyframes.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.keyframes.toArray()));
        }
        return sb2.toString();
    }

    public BaseAnimatableValue(List<C22679a> list) {
        this.keyframes = list;
    }
}
