package com.google.common.collect;

import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11268p;
import com.google.common.base.Optional;
import java.util.Iterator;

/* renamed from: com.google.common.collect.r */
/* loaded from: classes5.dex */
public abstract class AbstractC11619r implements Iterable {

    /* renamed from: a */
    public final Optional f35574a;

    /* renamed from: com.google.common.collect.r$a */
    public class a extends AbstractC11619r {

        /* renamed from: b */
        public final /* synthetic */ Iterable f35575b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Iterable iterable, Iterable iterable2) {
            super(iterable);
            this.f35575b = iterable2;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f35575b.iterator();
        }
    }

    /* renamed from: com.google.common.collect.r$b */
    public class b extends AbstractC11619r {

        /* renamed from: b */
        public final /* synthetic */ Iterable[] f35576b;

        /* renamed from: com.google.common.collect.r$b$a */
        public class a extends AbstractC11579a {
            public a(int i11) {
                super(i11);
            }

            @Override // com.google.common.collect.AbstractC11579a
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Iterator mo40811a(int i11) {
                return b.this.f35576b[i11].iterator();
            }
        }

        public b(Iterable[] iterableArr) {
            this.f35576b = iterableArr;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return Iterators.m41066e(new a(this.f35576b.length));
        }
    }

    public AbstractC11619r() {
        this.f35574a = Optional.absent();
    }

    /* renamed from: b */
    public static AbstractC11619r m41532b(Iterable iterable, Iterable iterable2) {
        return m41533d(iterable, iterable2);
    }

    /* renamed from: d */
    public static AbstractC11619r m41533d(Iterable... iterableArr) {
        for (Iterable iterable : iterableArr) {
            AbstractC11267o.m40615p(iterable);
        }
        return new b(iterableArr);
    }

    /* renamed from: i */
    public static AbstractC11619r m41534i(Iterable iterable) {
        return iterable instanceof AbstractC11619r ? (AbstractC11619r) iterable : new a(iterable, iterable);
    }

    /* renamed from: f */
    public final AbstractC11619r m41535f(InterfaceC11268p interfaceC11268p) {
        return m41534i(AbstractC11598g0.m41433d(m41536k(), interfaceC11268p));
    }

    /* renamed from: k */
    public final Iterable m41536k() {
        return (Iterable) this.f35574a.mo40533or((Optional) this);
    }

    /* renamed from: l */
    public final ImmutableSet m41537l() {
        return ImmutableSet.copyOf(m41536k());
    }

    public String toString() {
        return AbstractC11598g0.m41442m(m41536k());
    }

    public AbstractC11619r(Iterable iterable) {
        this.f35574a = Optional.m40541of(iterable);
    }
}
