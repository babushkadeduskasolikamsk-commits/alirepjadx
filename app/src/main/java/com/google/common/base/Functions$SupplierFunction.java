package com.google.common.base;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
class Functions$SupplierFunction<F, T> implements InterfaceC11259g, Serializable {
    private static final long serialVersionUID = 0;
    private final InterfaceC11271s supplier;

    @Override // com.google.common.base.InterfaceC11259g
    @ParametricNullness
    public T apply(@ParametricNullness F f11) {
        return (T) this.supplier.get();
    }

    @Override // com.google.common.base.InterfaceC11259g
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Functions$SupplierFunction) {
            return this.supplier.equals(((Functions$SupplierFunction) obj).supplier);
        }
        return false;
    }

    public int hashCode() {
        return this.supplier.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.supplier);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 23);
        sb2.append("Functions.forSupplier(");
        sb2.append(strValueOf);
        sb2.append(")");
        return sb2.toString();
    }

    private Functions$SupplierFunction(InterfaceC11271s interfaceC11271s) {
        this.supplier = (InterfaceC11271s) AbstractC11267o.m40615p(interfaceC11271s);
    }
}
