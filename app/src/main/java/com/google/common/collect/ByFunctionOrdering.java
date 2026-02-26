package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11259g;
import java.io.Serializable;
import javax.annotation.CheckForNull;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
final class ByFunctionOrdering<F, T> extends Ordering implements Serializable {
    private static final long serialVersionUID = 0;
    final InterfaceC11259g function;
    final Ordering ordering;

    public ByFunctionOrdering(InterfaceC11259g interfaceC11259g, Ordering ordering) {
        this.function = (InterfaceC11259g) AbstractC11267o.m40615p(interfaceC11259g);
        this.ordering = (Ordering) AbstractC11267o.m40615p(ordering);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(@ParametricNullness F f11, @ParametricNullness F f12) {
        return this.ordering.compare(this.function.apply(f11), this.function.apply(f12));
    }

    @Override // java.util.Comparator
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByFunctionOrdering) {
            ByFunctionOrdering byFunctionOrdering = (ByFunctionOrdering) obj;
            if (this.function.equals(byFunctionOrdering.function) && this.ordering.equals(byFunctionOrdering.ordering)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC11264l.m40590b(this.function, this.ordering);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.ordering);
        String strValueOf2 = String.valueOf(this.function);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 13 + strValueOf2.length());
        sb2.append(strValueOf);
        sb2.append(".onResultOf(");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
