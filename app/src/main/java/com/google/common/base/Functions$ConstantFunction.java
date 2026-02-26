package com.google.common.base;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
class Functions$ConstantFunction<E> implements InterfaceC11259g, Serializable {
    private static final long serialVersionUID = 0;

    @ParametricNullness
    private final E value;

    public Functions$ConstantFunction(@ParametricNullness E e11) {
        this.value = e11;
    }

    @Override // com.google.common.base.InterfaceC11259g
    @ParametricNullness
    public E apply(@CheckForNull Object obj) {
        return this.value;
    }

    @Override // com.google.common.base.InterfaceC11259g
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Functions$ConstantFunction) {
            return AbstractC11264l.m40589a(this.value, ((Functions$ConstantFunction) obj).value);
        }
        return false;
    }

    public int hashCode() {
        E e11 = this.value;
        if (e11 == null) {
            return 0;
        }
        return e11.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.value);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 20);
        sb2.append("Functions.constant(");
        sb2.append(strValueOf);
        sb2.append(")");
        return sb2.toString();
    }
}
