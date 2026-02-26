package com.google.common.collect;

import com.google.common.collect.InterfaceC11604j0;
import com.google.common.collect.Multisets;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* renamed from: com.google.common.collect.y0 */
/* loaded from: classes5.dex */
public abstract class AbstractC11634y0 {

    /* renamed from: com.google.common.collect.y0$a */
    public static class a extends Multisets.AbstractC11517c implements SortedSet {

        /* renamed from: a */
        public final InterfaceC11632x0 f35579a;

        public a(InterfaceC11632x0 interfaceC11632x0) {
            this.f35579a = interfaceC11632x0;
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return mo41276b().comparator();
        }

        @Override // com.google.common.collect.Multisets.AbstractC11517c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public final InterfaceC11632x0 mo41276b() {
            return this.f35579a;
        }

        @Override // java.util.SortedSet
        public Object first() {
            return AbstractC11634y0.m41557d(mo41276b().firstEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            return mo41276b().headMultiset(obj, BoundType.OPEN).elementSet();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Multisets.m41263e(mo41276b().entrySet().iterator());
        }

        @Override // java.util.SortedSet
        public Object last() {
            return AbstractC11634y0.m41557d(mo41276b().lastEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            return mo41276b().subMultiset(obj, BoundType.CLOSED, obj2, BoundType.OPEN).elementSet();
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            return mo41276b().tailMultiset(obj, BoundType.CLOSED).elementSet();
        }
    }

    /* renamed from: com.google.common.collect.y0$b */
    public static class b extends a implements NavigableSet {
        public b(InterfaceC11632x0 interfaceC11632x0) {
            super(interfaceC11632x0);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return AbstractC11634y0.m41556c(mo41276b().tailMultiset(obj, BoundType.CLOSED).firstEntry());
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return new b(mo41276b().descendingMultiset());
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return AbstractC11634y0.m41556c(mo41276b().headMultiset(obj, BoundType.CLOSED).lastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z11) {
            return new b(mo41276b().headMultiset(obj, BoundType.forBoolean(z11)));
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return AbstractC11634y0.m41556c(mo41276b().tailMultiset(obj, BoundType.OPEN).firstEntry());
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return AbstractC11634y0.m41556c(mo41276b().headMultiset(obj, BoundType.OPEN).lastEntry());
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return AbstractC11634y0.m41556c(mo41276b().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return AbstractC11634y0.m41556c(mo41276b().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z11, Object obj2, boolean z12) {
            return new b(mo41276b().subMultiset(obj, BoundType.forBoolean(z11), obj2, BoundType.forBoolean(z12)));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z11) {
            return new b(mo41276b().tailMultiset(obj, BoundType.forBoolean(z11)));
        }
    }

    /* renamed from: c */
    public static Object m41556c(InterfaceC11604j0.a aVar) {
        if (aVar == null) {
            return null;
        }
        return aVar.getElement();
    }

    /* renamed from: d */
    public static Object m41557d(InterfaceC11604j0.a aVar) {
        if (aVar != null) {
            return aVar.getElement();
        }
        throw new NoSuchElementException();
    }
}
