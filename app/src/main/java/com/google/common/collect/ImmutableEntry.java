package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
class ImmutableEntry<K, V> extends AbstractC11582b implements Serializable {
    private static final long serialVersionUID = 0;

    @ParametricNullness
    final K key;

    @ParametricNullness
    final V value;

    public ImmutableEntry(@ParametricNullness K k11, @ParametricNullness V v11) {
        this.key = k11;
        this.value = v11;
    }

    @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
    @ParametricNullness
    public final K getKey() {
        return this.key;
    }

    @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
    @ParametricNullness
    public final V getValue() {
        return this.value;
    }

    @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
    @ParametricNullness
    public final V setValue(@ParametricNullness V v11) {
        throw new UnsupportedOperationException();
    }
}
