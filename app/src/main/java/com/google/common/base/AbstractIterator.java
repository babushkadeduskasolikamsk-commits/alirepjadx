package com.google.common.base;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes5.dex */
public abstract class AbstractIterator implements Iterator {

    /* renamed from: a */
    public State f34915a = State.NOT_READY;

    /* renamed from: b */
    public Object f34916b;

    public enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* renamed from: com.google.common.base.AbstractIterator$a */
    public static /* synthetic */ class C11237a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f34917a;

        static {
            int[] iArr = new int[State.values().length];
            f34917a = iArr;
            try {
                iArr[State.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34917a[State.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public abstract Object mo40534a();

    /* renamed from: b */
    public final Object m40535b() {
        this.f34915a = State.DONE;
        return null;
    }

    /* renamed from: c */
    public final boolean m40536c() {
        this.f34915a = State.FAILED;
        this.f34916b = mo40534a();
        if (this.f34915a == State.DONE) {
            return false;
        }
        this.f34915a = State.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        AbstractC11267o.m40620u(this.f34915a != State.FAILED);
        int i11 = C11237a.f34917a[this.f34915a.ordinal()];
        if (i11 == 1) {
            return false;
        }
        if (i11 != 2) {
            return m40536c();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f34915a = State.NOT_READY;
        Object objM40588a = AbstractC11263k.m40588a(this.f34916b);
        this.f34916b = null;
        return objM40588a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
