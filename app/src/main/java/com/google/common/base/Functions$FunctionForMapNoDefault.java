package com.google.common.base;

import java.io.Serializable;
import java.util.Map;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
class Functions$FunctionForMapNoDefault<K, V> implements InterfaceC11259g, Serializable {
    private static final long serialVersionUID = 0;
    final Map<K, V> map;

    public Functions$FunctionForMapNoDefault(Map<K, V> map) {
        this.map = (Map) AbstractC11267o.m40615p(map);
    }

    @Override // com.google.common.base.InterfaceC11259g
    @ParametricNullness
    public V apply(@ParametricNullness K k11) {
        V v11 = this.map.get(k11);
        AbstractC11267o.m40610k(v11 != null || this.map.containsKey(k11), "Key '%s' not present in map", k11);
        return (V) AbstractC11263k.m40588a(v11);
    }

    @Override // com.google.common.base.InterfaceC11259g
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Functions$FunctionForMapNoDefault) {
            return this.map.equals(((Functions$FunctionForMapNoDefault) obj).map);
        }
        return false;
    }

    public int hashCode() {
        return this.map.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.map);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 18);
        sb2.append("Functions.forMap(");
        sb2.append(strValueOf);
        sb2.append(")");
        return sb2.toString();
    }
}
