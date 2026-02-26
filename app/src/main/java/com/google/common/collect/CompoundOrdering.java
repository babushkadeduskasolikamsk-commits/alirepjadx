package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import javax.annotation.CheckForNull;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
final class CompoundOrdering<T> extends Ordering implements Serializable {
    private static final long serialVersionUID = 0;
    final Comparator<? super T>[] comparators;

    public CompoundOrdering(Comparator<? super T> comparator, Comparator<? super T> comparator2) {
        this.comparators = new Comparator[]{comparator, comparator2};
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(@ParametricNullness T t11, @ParametricNullness T t12) {
        int i11 = 0;
        while (true) {
            Comparator<? super T>[] comparatorArr = this.comparators;
            if (i11 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i11].compare(t11, t12);
            if (iCompare != 0) {
                return iCompare;
            }
            i11++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CompoundOrdering) {
            return Arrays.equals(this.comparators, ((CompoundOrdering) obj).comparators);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.comparators);
    }

    public String toString() {
        String string = Arrays.toString(this.comparators);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 19);
        sb2.append("Ordering.compound(");
        sb2.append(string);
        sb2.append(")");
        return sb2.toString();
    }

    public CompoundOrdering(Iterable<? extends Comparator<? super T>> iterable) {
        this.comparators = (Comparator[]) AbstractC11598g0.m41441l(iterable, new Comparator[0]);
    }
}
