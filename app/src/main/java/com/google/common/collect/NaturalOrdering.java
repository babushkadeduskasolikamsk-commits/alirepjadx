package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.AbstractC11267o;
import java.io.Serializable;
import javax.annotation.CheckForNull;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
final class NaturalOrdering extends Ordering implements Serializable {
    static final NaturalOrdering INSTANCE = new NaturalOrdering();
    private static final long serialVersionUID = 0;

    @CheckForNull
    private transient Ordering nullsFirst;

    @CheckForNull
    private transient Ordering nullsLast;

    private NaturalOrdering() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.collect.Ordering
    public <S extends Comparable<?>> Ordering nullsFirst() {
        Ordering ordering = this.nullsFirst;
        if (ordering != null) {
            return ordering;
        }
        Ordering orderingNullsFirst = super.nullsFirst();
        this.nullsFirst = orderingNullsFirst;
        return orderingNullsFirst;
    }

    @Override // com.google.common.collect.Ordering
    public <S extends Comparable<?>> Ordering nullsLast() {
        Ordering ordering = this.nullsLast;
        if (ordering != null) {
            return ordering;
        }
        Ordering orderingNullsLast = super.nullsLast();
        this.nullsLast = orderingNullsLast;
        return orderingNullsLast;
    }

    @Override // com.google.common.collect.Ordering
    public <S extends Comparable<?>> Ordering reverse() {
        return ReverseNaturalOrdering.INSTANCE;
    }

    public String toString() {
        return "Ordering.natural()";
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        AbstractC11267o.m40615p(comparable);
        AbstractC11267o.m40615p(comparable2);
        return comparable.compareTo(comparable2);
    }
}
