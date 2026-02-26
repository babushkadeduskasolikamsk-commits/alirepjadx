package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* renamed from: com.google.common.collect.z0 */
/* loaded from: classes5.dex */
public interface InterfaceC11636z0 extends InterfaceC11626u0 {
    @Override // com.google.common.collect.InterfaceC11626u0, com.google.common.collect.InterfaceC11602i0
    SortedSet get(Object obj);

    @Override // com.google.common.collect.InterfaceC11626u0, com.google.common.collect.InterfaceC11602i0
    SortedSet removeAll(Object obj);

    @Override // com.google.common.collect.InterfaceC11626u0, com.google.common.collect.InterfaceC11602i0
    SortedSet replaceValues(Object obj, Iterable iterable);

    Comparator valueComparator();
}
