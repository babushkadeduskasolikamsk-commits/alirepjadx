package com.google.common.collect;

import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11271s;
import java.io.Serializable;
import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;

/* loaded from: classes5.dex */
final class MultimapBuilder$TreeSetSupplier<V> implements InterfaceC11271s, Serializable {
    private final Comparator<? super V> comparator;

    public MultimapBuilder$TreeSetSupplier(Comparator<? super V> comparator) {
        this.comparator = (Comparator) AbstractC11267o.m40615p(comparator);
    }

    @Override // com.google.common.base.InterfaceC11271s
    public SortedSet<V> get() {
        return new TreeSet(this.comparator);
    }
}
