package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.NoSuchElementException;
import java.util.Queue;
import javax.annotation.CheckForNull;

/* renamed from: com.google.common.collect.a0 */
/* loaded from: classes5.dex */
public abstract class AbstractC11580a0 extends AbstractC11621s implements Queue {
    @Override // com.google.common.collect.AbstractC11621s, com.google.common.collect.AbstractC11635z
    public abstract Queue delegate();

    @Override // java.util.Queue
    @ParametricNullness
    public Object element() {
        return delegate().element();
    }

    @Override // java.util.Queue
    @CheckForNull
    public Object peek() {
        return delegate().peek();
    }

    @Override // java.util.Queue
    @CanIgnoreReturnValue
    @CheckForNull
    public Object poll() {
        return delegate().poll();
    }

    @Override // java.util.Queue
    @ParametricNullness
    @CanIgnoreReturnValue
    public Object remove() {
        return delegate().remove();
    }

    public boolean standardOffer(@ParametricNullness Object obj) {
        try {
            return add(obj);
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    @CheckForNull
    public Object standardPeek() {
        try {
            return element();
        } catch (NoSuchElementException unused) {
            return null;
        }
    }

    @CheckForNull
    public Object standardPoll() {
        try {
            return remove();
        } catch (NoSuchElementException unused) {
            return null;
        }
    }
}
