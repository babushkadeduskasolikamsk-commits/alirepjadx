package com.google.common.collect;

import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11259g;
import com.google.common.base.InterfaceC11268p;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: com.google.common.collect.g0 */
/* loaded from: classes5.dex */
public abstract class AbstractC11598g0 {

    /* renamed from: com.google.common.collect.g0$a */
    public class a extends AbstractC11619r {

        /* renamed from: b */
        public final /* synthetic */ Iterable f35541b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC11268p f35542c;

        public a(Iterable iterable, InterfaceC11268p interfaceC11268p) {
            this.f35541b = iterable;
            this.f35542c = interfaceC11268p;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return Iterators.m41072k(this.f35541b.iterator(), this.f35542c);
        }
    }

    /* renamed from: com.google.common.collect.g0$b */
    public class b extends AbstractC11619r {

        /* renamed from: b */
        public final /* synthetic */ Iterable f35543b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC11259g f35544c;

        public b(Iterable iterable, InterfaceC11259g interfaceC11259g) {
            this.f35543b = iterable;
            this.f35544c = interfaceC11259g;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return Iterators.m41084w(this.f35543b.iterator(), this.f35544c);
        }
    }

    /* renamed from: com.google.common.collect.g0$c */
    public class c extends AbstractC11619r {

        /* renamed from: b */
        public final /* synthetic */ Iterable f35545b;

        /* renamed from: c */
        public final /* synthetic */ int f35546c;

        /* renamed from: com.google.common.collect.g0$c$a */
        public class a implements Iterator {

            /* renamed from: a */
            public boolean f35547a = true;

            /* renamed from: b */
            public final /* synthetic */ Iterator f35548b;

            public a(c cVar, Iterator it) {
                this.f35548b = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f35548b.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                Object next = this.f35548b.next();
                this.f35547a = false;
                return next;
            }

            @Override // java.util.Iterator
            public void remove() {
                AbstractC11609m.m41463e(!this.f35547a);
                this.f35548b.remove();
            }
        }

        public c(Iterable iterable, int i11) {
            this.f35545b = iterable;
            this.f35546c = i11;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            Iterable iterable = this.f35545b;
            if (iterable instanceof List) {
                List list = (List) iterable;
                return list.subList(Math.min(list.size(), this.f35546c), list.size()).iterator();
            }
            Iterator it = iterable.iterator();
            Iterators.m41063b(it, this.f35546c);
            return new a(this, it);
        }
    }

    /* renamed from: a */
    public static boolean m41430a(Collection collection, Iterable iterable) {
        return iterable instanceof Collection ? collection.addAll((Collection) iterable) : Iterators.m41062a(collection, ((Iterable) AbstractC11267o.m40615p(iterable)).iterator());
    }

    /* renamed from: b */
    public static Collection m41431b(Iterable iterable) {
        return iterable instanceof Collection ? (Collection) iterable : Lists.m41113k(iterable.iterator());
    }

    /* renamed from: c */
    public static Iterable m41432c(Iterable iterable, Iterable iterable2) {
        return AbstractC11619r.m41532b(iterable, iterable2);
    }

    /* renamed from: d */
    public static Iterable m41433d(Iterable iterable, InterfaceC11268p interfaceC11268p) {
        AbstractC11267o.m40615p(iterable);
        AbstractC11267o.m40615p(interfaceC11268p);
        return new a(iterable, interfaceC11268p);
    }

    /* renamed from: e */
    public static Object m41434e(Iterable iterable, Object obj) {
        return Iterators.m41074m(iterable.iterator(), obj);
    }

    /* renamed from: f */
    public static Object m41435f(Iterable iterable) {
        if (!(iterable instanceof List)) {
            return Iterators.m41073l(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return m41436g(list);
    }

    /* renamed from: g */
    public static Object m41436g(List list) {
        return list.get(list.size() - 1);
    }

    /* renamed from: h */
    public static Object m41437h(Iterable iterable) {
        return Iterators.m41075n(iterable.iterator());
    }

    /* renamed from: i */
    public static boolean m41438i(Iterable iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).isEmpty() : !iterable.iterator().hasNext();
    }

    /* renamed from: j */
    public static Iterable m41439j(Iterable iterable, int i11) {
        AbstractC11267o.m40615p(iterable);
        AbstractC11267o.m40604e(i11 >= 0, "number to skip cannot be negative");
        return new c(iterable, i11);
    }

    /* renamed from: k */
    public static Object[] m41440k(Iterable iterable) {
        return m41431b(iterable).toArray();
    }

    /* renamed from: l */
    public static Object[] m41441l(Iterable iterable, Object[] objArr) {
        return m41431b(iterable).toArray(objArr);
    }

    /* renamed from: m */
    public static String m41442m(Iterable iterable) {
        return Iterators.m41083v(iterable.iterator());
    }

    /* renamed from: n */
    public static Iterable m41443n(Iterable iterable, InterfaceC11259g interfaceC11259g) {
        AbstractC11267o.m40615p(iterable);
        AbstractC11267o.m40615p(interfaceC11259g);
        return new b(iterable, interfaceC11259g);
    }
}
