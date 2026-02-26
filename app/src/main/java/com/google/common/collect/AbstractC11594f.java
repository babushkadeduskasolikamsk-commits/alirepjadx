package com.google.common.collect;

import java.util.Iterator;

/* renamed from: com.google.common.collect.f */
/* loaded from: classes5.dex */
public abstract class AbstractC11594f implements InterfaceC11620r0 {
    public abstract void add(Range range);

    public void addAll(InterfaceC11620r0 interfaceC11620r0) {
        addAll(interfaceC11620r0.asRanges());
    }

    public void clear() {
        remove(Range.all());
    }

    public boolean contains(Comparable comparable) {
        return rangeContaining(comparable) != null;
    }

    @Override // com.google.common.collect.InterfaceC11620r0
    public abstract boolean encloses(Range range);

    public boolean enclosesAll(InterfaceC11620r0 interfaceC11620r0) {
        return enclosesAll(interfaceC11620r0.asRanges());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC11620r0) {
            return asRanges().equals(((InterfaceC11620r0) obj).asRanges());
        }
        return false;
    }

    public final int hashCode() {
        return asRanges().hashCode();
    }

    @Override // com.google.common.collect.InterfaceC11620r0
    public boolean isEmpty() {
        return asRanges().isEmpty();
    }

    public abstract Range rangeContaining(Comparable comparable);

    public abstract void remove(Range range);

    @Override // com.google.common.collect.InterfaceC11620r0
    public void removeAll(InterfaceC11620r0 interfaceC11620r0) {
        removeAll(interfaceC11620r0.asRanges());
    }

    public final String toString() {
        return asRanges().toString();
    }

    public void addAll(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            add((Range) it.next());
        }
    }

    public boolean enclosesAll(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (!encloses((Range) it.next())) {
                return false;
            }
        }
        return true;
    }

    public void removeAll(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            remove((Range) it.next());
        }
    }
}
