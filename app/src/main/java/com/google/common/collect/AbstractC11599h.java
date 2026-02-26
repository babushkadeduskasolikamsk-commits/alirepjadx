package com.google.common.collect;

import com.google.common.base.AbstractC11267o;
import com.google.common.collect.AbstractC11634y0;
import com.google.common.collect.InterfaceC11604j0;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import javax.annotation.CheckForNull;

/* renamed from: com.google.common.collect.h */
/* loaded from: classes5.dex */
public abstract class AbstractC11599h extends AbstractC11588d implements InterfaceC11632x0 {

    @GwtTransient
    final Comparator<Object> comparator;

    @CheckForNull
    private transient InterfaceC11632x0 descendingMultiset;

    /* renamed from: com.google.common.collect.h$a */
    public class a extends AbstractC11617q {
        public a() {
        }

        @Override // com.google.common.collect.AbstractC11617q
        /* renamed from: d */
        public Iterator mo41444d() {
            return AbstractC11599h.this.descendingEntryIterator();
        }

        @Override // com.google.common.collect.AbstractC11617q
        /* renamed from: f */
        public InterfaceC11632x0 mo41445f() {
            return AbstractC11599h.this;
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return AbstractC11599h.this.descendingIterator();
        }
    }

    public AbstractC11599h() {
        this(Ordering.natural());
    }

    public Comparator comparator() {
        return this.comparator;
    }

    public InterfaceC11632x0 createDescendingMultiset() {
        return new a();
    }

    public abstract Iterator descendingEntryIterator();

    public Iterator<Object> descendingIterator() {
        return Multisets.m41267i(descendingMultiset());
    }

    public InterfaceC11632x0 descendingMultiset() {
        InterfaceC11632x0 interfaceC11632x0 = this.descendingMultiset;
        if (interfaceC11632x0 != null) {
            return interfaceC11632x0;
        }
        InterfaceC11632x0 interfaceC11632x0CreateDescendingMultiset = createDescendingMultiset();
        this.descendingMultiset = interfaceC11632x0CreateDescendingMultiset;
        return interfaceC11632x0CreateDescendingMultiset;
    }

    public InterfaceC11604j0.a firstEntry() {
        Iterator itEntryIterator = entryIterator();
        if (itEntryIterator.hasNext()) {
            return (InterfaceC11604j0.a) itEntryIterator.next();
        }
        return null;
    }

    public InterfaceC11604j0.a lastEntry() {
        Iterator itDescendingEntryIterator = descendingEntryIterator();
        if (itDescendingEntryIterator.hasNext()) {
            return (InterfaceC11604j0.a) itDescendingEntryIterator.next();
        }
        return null;
    }

    public InterfaceC11604j0.a pollFirstEntry() {
        Iterator itEntryIterator = entryIterator();
        if (!itEntryIterator.hasNext()) {
            return null;
        }
        InterfaceC11604j0.a aVar = (InterfaceC11604j0.a) itEntryIterator.next();
        InterfaceC11604j0.a aVarM41265g = Multisets.m41265g(aVar.getElement(), aVar.getCount());
        itEntryIterator.remove();
        return aVarM41265g;
    }

    public InterfaceC11604j0.a pollLastEntry() {
        Iterator itDescendingEntryIterator = descendingEntryIterator();
        if (!itDescendingEntryIterator.hasNext()) {
            return null;
        }
        InterfaceC11604j0.a aVar = (InterfaceC11604j0.a) itDescendingEntryIterator.next();
        InterfaceC11604j0.a aVarM41265g = Multisets.m41265g(aVar.getElement(), aVar.getCount());
        itDescendingEntryIterator.remove();
        return aVarM41265g;
    }

    public InterfaceC11632x0 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        AbstractC11267o.m40615p(boundType);
        AbstractC11267o.m40615p(boundType2);
        return tailMultiset(obj, boundType).headMultiset(obj2, boundType2);
    }

    public AbstractC11599h(Comparator comparator) {
        this.comparator = (Comparator) AbstractC11267o.m40615p(comparator);
    }

    @Override // com.google.common.collect.AbstractC11588d
    public NavigableSet<Object> createElementSet() {
        return new AbstractC11634y0.b(this);
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    public NavigableSet elementSet() {
        return (NavigableSet) super.elementSet();
    }
}
