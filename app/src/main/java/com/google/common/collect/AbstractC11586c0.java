package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.base.AbstractC11267o;
import java.util.Comparator;
import java.util.SortedMap;
import javax.annotation.CheckForNull;

/* renamed from: com.google.common.collect.c0 */
/* loaded from: classes5.dex */
public abstract class AbstractC11586c0 extends AbstractC11627v implements SortedMap {
    public static int unsafeCompare(@CheckForNull Comparator<?> comparator, @CheckForNull Object obj, @CheckForNull Object obj2) {
        return comparator == null ? ((Comparable) obj).compareTo(obj2) : comparator.compare(obj, obj2);
    }

    @Override // java.util.SortedMap
    @CheckForNull
    public Comparator<Object> comparator() {
        return delegate().comparator();
    }

    @Override // com.google.common.collect.AbstractC11627v, com.google.common.collect.AbstractC11635z
    public abstract SortedMap delegate();

    @Override // java.util.SortedMap
    @ParametricNullness
    public Object firstKey() {
        return delegate().firstKey();
    }

    @Override // java.util.SortedMap
    @ParametricNullness
    public Object lastKey() {
        return delegate().lastKey();
    }

    @Override // com.google.common.collect.AbstractC11627v
    @Beta
    public boolean standardContainsKey(@CheckForNull Object obj) {
        return unsafeCompare(comparator(), tailMap(obj).firstKey(), obj) == 0;
    }

    @Beta
    public SortedMap<Object, Object> standardSubMap(Object obj, Object obj2) {
        AbstractC11267o.m40604e(unsafeCompare(comparator(), obj, obj2) <= 0, "fromKey must be <= toKey");
        return tailMap(obj).headMap(obj2);
    }

    public abstract SortedMap tailMap(Object obj);
}
