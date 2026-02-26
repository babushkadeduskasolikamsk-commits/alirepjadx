package com.google.common.collect;

import com.google.common.base.AbstractC11267o;
import java.util.Comparator;
import java.util.SortedSet;

/* renamed from: com.google.common.collect.w0 */
/* loaded from: classes5.dex */
public abstract class AbstractC11630w0 {
    /* renamed from: a */
    public static Comparator m41552a(SortedSet sortedSet) {
        Comparator comparator = sortedSet.comparator();
        return comparator == null ? Ordering.natural() : comparator;
    }

    /* renamed from: b */
    public static boolean m41553b(Comparator comparator, Iterable iterable) {
        Comparator comparator2;
        AbstractC11267o.m40615p(comparator);
        AbstractC11267o.m40615p(iterable);
        if (iterable instanceof SortedSet) {
            comparator2 = m41552a((SortedSet) iterable);
        } else {
            if (!(iterable instanceof InterfaceC11628v0)) {
                return false;
            }
            comparator2 = ((InterfaceC11628v0) iterable).comparator();
        }
        return comparator.equals(comparator2);
    }
}
