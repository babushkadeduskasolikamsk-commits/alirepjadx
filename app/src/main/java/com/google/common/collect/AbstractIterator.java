package com.google.common.collect;

import com.google.common.base.AbstractC11267o;
import java.util.NoSuchElementException;

/* loaded from: classes5.dex */
public abstract class AbstractIterator extends AbstractC11593e1 {

    /* renamed from: a */
    public State f35113a = State.NOT_READY;

    /* renamed from: b */
    public Object f35114b;

    public enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* renamed from: com.google.common.collect.AbstractIterator$a */
    public static /* synthetic */ class C11345a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f35115a;

        static {
            int[] iArr = new int[State.values().length];
            f35115a = iArr;
            try {
                iArr[State.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35115a[State.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public abstract Object mo40768a();

    /* renamed from: b */
    public final Object m40769b() {
        this.f35113a = State.DONE;
        return null;
    }

    /* renamed from: c */
    public final boolean m40770c() {
        this.f35113a = State.FAILED;
        this.f35114b = mo40768a();
        if (this.f35113a == State.DONE) {
            return false;
        }
        this.f35113a = State.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        AbstractC11267o.m40620u(this.f35113a != State.FAILED);
        int i11 = C11345a.f35115a[this.f35113a.ordinal()];
        if (i11 == 1) {
            return false;
        }
        if (i11 != 2) {
            return m40770c();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f35113a = State.NOT_READY;
        Object objM41447a = AbstractC11606k0.m41447a(this.f35114b);
        this.f35114b = null;
        return objM41447a;
    }
}
