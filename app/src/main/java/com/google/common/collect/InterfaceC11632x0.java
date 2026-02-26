package com.google.common.collect;

import com.google.common.collect.InterfaceC11604j0;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;

/* renamed from: com.google.common.collect.x0 */
/* loaded from: classes5.dex */
public interface InterfaceC11632x0 extends InterfaceC11604j0, InterfaceC11628v0 {
    @Override // com.google.common.collect.InterfaceC11628v0
    Comparator comparator();

    InterfaceC11632x0 descendingMultiset();

    @Override // com.google.common.collect.InterfaceC11604j0
    NavigableSet elementSet();

    @Override // com.google.common.collect.InterfaceC11604j0
    Set entrySet();

    InterfaceC11604j0.a firstEntry();

    InterfaceC11632x0 headMultiset(Object obj, BoundType boundType);

    InterfaceC11604j0.a lastEntry();

    InterfaceC11604j0.a pollFirstEntry();

    InterfaceC11604j0.a pollLastEntry();

    InterfaceC11632x0 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2);

    InterfaceC11632x0 tailMultiset(Object obj, BoundType boundType);
}
