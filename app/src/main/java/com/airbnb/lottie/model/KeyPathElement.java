package com.airbnb.lottie.model;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.List;
import p699w6.C22681c;

@RestrictTo
/* loaded from: classes3.dex */
public interface KeyPathElement {
    <T> void addValueCallback(T t11, @Nullable C22681c c22681c);

    void resolveKeyPath(KeyPath keyPath, int i11, List<KeyPath> list, KeyPath keyPath2);
}
