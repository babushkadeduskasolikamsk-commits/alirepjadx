package com.google.common.base;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
class Functions$FunctionComposition<A, B, C> implements InterfaceC11259g, Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: f */
    private final InterfaceC11259g f34922f;

    /* renamed from: g */
    private final InterfaceC11259g f34923g;

    public Functions$FunctionComposition(InterfaceC11259g interfaceC11259g, InterfaceC11259g interfaceC11259g2) {
        this.f34923g = (InterfaceC11259g) AbstractC11267o.m40615p(interfaceC11259g);
        this.f34922f = (InterfaceC11259g) AbstractC11267o.m40615p(interfaceC11259g2);
    }

    @Override // com.google.common.base.InterfaceC11259g
    @ParametricNullness
    public C apply(@ParametricNullness A a11) {
        return (C) this.f34923g.apply(this.f34922f.apply(a11));
    }

    @Override // com.google.common.base.InterfaceC11259g
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Functions$FunctionComposition) {
            Functions$FunctionComposition functions$FunctionComposition = (Functions$FunctionComposition) obj;
            if (this.f34922f.equals(functions$FunctionComposition.f34922f) && this.f34923g.equals(functions$FunctionComposition.f34923g)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f34922f.hashCode() ^ this.f34923g.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f34923g);
        String strValueOf2 = String.valueOf(this.f34922f);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 2 + strValueOf2.length());
        sb2.append(strValueOf);
        sb2.append("(");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
