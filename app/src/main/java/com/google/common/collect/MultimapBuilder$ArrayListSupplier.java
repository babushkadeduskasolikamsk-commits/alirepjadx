package com.google.common.collect;

import com.google.common.base.InterfaceC11271s;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
final class MultimapBuilder$ArrayListSupplier<V> implements InterfaceC11271s, Serializable {
    private final int expectedValuesPerKey;

    public MultimapBuilder$ArrayListSupplier(int i11) {
        this.expectedValuesPerKey = AbstractC11609m.m41460b(i11, "expectedValuesPerKey");
    }

    @Override // com.google.common.base.InterfaceC11271s
    public List<V> get() {
        return new ArrayList(this.expectedValuesPerKey);
    }
}
