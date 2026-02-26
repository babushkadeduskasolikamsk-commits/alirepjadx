package com.google.common.collect;

import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11271s;
import java.io.Serializable;
import java.lang.Enum;
import java.util.EnumSet;
import java.util.Set;

/* loaded from: classes5.dex */
final class MultimapBuilder$EnumSetSupplier<V extends Enum<V>> implements InterfaceC11271s, Serializable {
    private final Class<V> clazz;

    public MultimapBuilder$EnumSetSupplier(Class<V> cls) {
        this.clazz = (Class) AbstractC11267o.m40615p(cls);
    }

    @Override // com.google.common.base.InterfaceC11271s
    public Set<V> get() {
        return EnumSet.noneOf(this.clazz);
    }
}
