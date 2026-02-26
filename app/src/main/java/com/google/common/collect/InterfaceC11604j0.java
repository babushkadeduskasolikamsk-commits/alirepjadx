package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: com.google.common.collect.j0 */
/* loaded from: classes5.dex */
public interface InterfaceC11604j0 extends Collection {

    /* renamed from: com.google.common.collect.j0$a */
    public interface a {
        int getCount();

        Object getElement();

        String toString();
    }

    int add(Object obj, int i11);

    @Override // java.util.Collection, com.google.common.collect.InterfaceC11604j0
    boolean contains(Object obj);

    @Override // java.util.Collection
    boolean containsAll(Collection collection);

    int count(Object obj);

    Set elementSet();

    Set entrySet();

    @Override // com.google.common.collect.InterfaceC11604j0
    boolean equals(Object obj);

    @Override // com.google.common.collect.InterfaceC11604j0
    int hashCode();

    @Override // java.util.Collection, java.lang.Iterable, com.google.common.collect.InterfaceC11604j0
    Iterator iterator();

    int remove(Object obj, int i11);

    @Override // java.util.Collection, com.google.common.collect.InterfaceC11604j0
    boolean remove(Object obj);

    int setCount(Object obj, int i11);

    boolean setCount(Object obj, int i11, int i12);

    @Override // java.util.Collection, com.google.common.collect.InterfaceC11604j0
    int size();
}
