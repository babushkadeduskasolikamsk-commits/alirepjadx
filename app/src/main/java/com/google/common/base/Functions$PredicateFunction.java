package com.google.common.base;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
class Functions$PredicateFunction<T> implements InterfaceC11259g, Serializable {
    private static final long serialVersionUID = 0;
    private final InterfaceC11268p predicate;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.base.InterfaceC11259g
    public /* bridge */ /* synthetic */ Object apply(@ParametricNullness Object obj) {
        return apply((Functions$PredicateFunction<T>) obj);
    }

    @Override // com.google.common.base.InterfaceC11259g
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Functions$PredicateFunction) {
            return this.predicate.equals(((Functions$PredicateFunction) obj).predicate);
        }
        return false;
    }

    public int hashCode() {
        return this.predicate.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.predicate);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 24);
        sb2.append("Functions.forPredicate(");
        sb2.append(strValueOf);
        sb2.append(")");
        return sb2.toString();
    }

    private Functions$PredicateFunction(InterfaceC11268p interfaceC11268p) {
        this.predicate = (InterfaceC11268p) AbstractC11267o.m40615p(interfaceC11268p);
    }

    @Override // com.google.common.base.InterfaceC11259g
    public Boolean apply(@ParametricNullness T t11) {
        return Boolean.valueOf(this.predicate.apply(t11));
    }
}
