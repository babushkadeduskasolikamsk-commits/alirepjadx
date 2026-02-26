package com.google.common.collect;

import com.google.common.collect.AbstractC11634y0;
import com.google.common.collect.InterfaceC11604j0;
import com.google.common.collect.Multisets;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* renamed from: com.google.common.collect.q */
/* loaded from: classes5.dex */
public abstract class AbstractC11617q extends AbstractC11633y implements InterfaceC11632x0 {

    /* renamed from: a */
    public transient Comparator f35570a;

    /* renamed from: b */
    public transient NavigableSet f35571b;

    /* renamed from: c */
    public transient Set f35572c;

    /* renamed from: com.google.common.collect.q$a */
    public class a extends Multisets.AbstractC11518d {
        public a() {
        }

        @Override // com.google.common.collect.Multisets.AbstractC11518d
        /* renamed from: b */
        public InterfaceC11604j0 mo40836b() {
            return AbstractC11617q.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return AbstractC11617q.this.mo41444d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return AbstractC11617q.this.mo41445f().entrySet().size();
        }
    }

    /* renamed from: b */
    public Set m41531b() {
        return new a();
    }

    @Override // com.google.common.collect.InterfaceC11632x0, com.google.common.collect.InterfaceC11628v0
    public Comparator comparator() {
        Comparator comparator = this.f35570a;
        if (comparator != null) {
            return comparator;
        }
        Ordering orderingReverse = Ordering.from(mo41445f().comparator()).reverse();
        this.f35570a = orderingReverse;
        return orderingReverse;
    }

    /* renamed from: d */
    public abstract Iterator mo41444d();

    @Override // com.google.common.collect.InterfaceC11632x0
    public InterfaceC11632x0 descendingMultiset() {
        return mo41445f();
    }

    @Override // com.google.common.collect.AbstractC11633y, com.google.common.collect.InterfaceC11604j0
    public Set entrySet() {
        Set set = this.f35572c;
        if (set != null) {
            return set;
        }
        Set setM41531b = m41531b();
        this.f35572c = setM41531b;
        return setM41531b;
    }

    /* renamed from: f */
    public abstract InterfaceC11632x0 mo41445f();

    @Override // com.google.common.collect.InterfaceC11632x0
    public InterfaceC11604j0.a firstEntry() {
        return mo41445f().lastEntry();
    }

    @Override // com.google.common.collect.InterfaceC11632x0
    public InterfaceC11632x0 headMultiset(Object obj, BoundType boundType) {
        return mo41445f().tailMultiset(obj, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.InterfaceC11632x0
    public InterfaceC11604j0.a lastEntry() {
        return mo41445f().firstEntry();
    }

    @Override // com.google.common.collect.InterfaceC11632x0
    public InterfaceC11604j0.a pollFirstEntry() {
        return mo41445f().pollLastEntry();
    }

    @Override // com.google.common.collect.InterfaceC11632x0
    public InterfaceC11604j0.a pollLastEntry() {
        return mo41445f().pollFirstEntry();
    }

    @Override // com.google.common.collect.InterfaceC11632x0
    public InterfaceC11632x0 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return mo41445f().subMultiset(obj2, boundType2, obj, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.InterfaceC11632x0
    public InterfaceC11632x0 tailMultiset(Object obj, BoundType boundType) {
        return mo41445f().headMultiset(obj, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return standardToArray();
    }

    @Override // com.google.common.collect.AbstractC11635z
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.InterfaceC11604j0
    public NavigableSet elementSet() {
        NavigableSet navigableSet = this.f35571b;
        if (navigableSet != null) {
            return navigableSet;
        }
        AbstractC11634y0.b bVar = new AbstractC11634y0.b(this);
        this.f35571b = bVar;
        return bVar;
    }

    @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        return standardToArray(objArr);
    }

    @Override // com.google.common.collect.AbstractC11621s, com.google.common.collect.AbstractC11635z
    public InterfaceC11604j0 delegate() {
        return mo41445f();
    }
}
