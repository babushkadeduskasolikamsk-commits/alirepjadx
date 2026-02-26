package com.airbnb.lottie.model.animatable;

import java.util.List;
import p509q6.AbstractC20371a;
import p699w6.C22679a;

/* loaded from: classes3.dex */
public interface AnimatableValue<K, A> {
    AbstractC20371a createAnimation();

    List<C22679a> getKeyframes();

    boolean isStatic();
}
