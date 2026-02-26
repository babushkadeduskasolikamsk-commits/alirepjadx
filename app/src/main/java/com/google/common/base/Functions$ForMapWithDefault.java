package com.google.common.base;

import java.io.Serializable;
import java.util.Map;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
class Functions$ForMapWithDefault<K, V> implements InterfaceC11259g, Serializable {
    private static final long serialVersionUID = 0;

    @ParametricNullness
    final V defaultValue;
    final Map<K, ? extends V> map;

    public Functions$ForMapWithDefault(Map<K, ? extends V> map, @ParametricNullness V v11) {
        this.map = (Map) AbstractC11267o.m40615p(map);
        this.defaultValue = v11;
    }

    @Override // com.google.common.base.InterfaceC11259g
    @ParametricNullness
    public V apply(@ParametricNullness K k11) {
        V v11 = this.map.get(k11);
        return (v11 != null || this.map.containsKey(k11)) ? (V) AbstractC11263k.m40588a(v11) : this.defaultValue;
    }

    @Override // com.google.common.base.InterfaceC11259g
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Functions$ForMapWithDefault) {
            Functions$ForMapWithDefault functions$ForMapWithDefault = (Functions$ForMapWithDefault) obj;
            if (this.map.equals(functions$ForMapWithDefault.map) && AbstractC11264l.m40589a(this.defaultValue, functions$ForMapWithDefault.defaultValue)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC11264l.m40590b(this.map, this.defaultValue);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.map);
        String strValueOf2 = String.valueOf(this.defaultValue);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 33 + strValueOf2.length());
        sb2.append("Functions.forMap(");
        sb2.append(strValueOf);
        sb2.append(", defaultValue=");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
