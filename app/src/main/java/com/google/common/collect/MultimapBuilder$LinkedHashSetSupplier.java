package com.google.common.collect;

import com.google.common.base.InterfaceC11271s;
import java.io.Serializable;
import java.util.Set;

/* loaded from: classes5.dex */
final class MultimapBuilder$LinkedHashSetSupplier<V> implements InterfaceC11271s, Serializable {
    private final int expectedValuesPerKey;

    public MultimapBuilder$LinkedHashSetSupplier(int i11) {
        this.expectedValuesPerKey = AbstractC11609m.m41460b(i11, "expectedValuesPerKey");
    }

    @Override // com.google.common.base.InterfaceC11271s
    public Set<V> get() {
        return AbstractC11616p0.m41527f(this.expectedValuesPerKey);
    }
}
