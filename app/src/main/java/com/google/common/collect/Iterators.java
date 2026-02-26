package com.google.common.collect;

import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11259g;
import com.google.common.base.InterfaceC11268p;
import com.google.common.primitives.Ints;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Queue;
import kotlin.text.Typography;

/* loaded from: classes5.dex */
public abstract class Iterators {

    public enum EmptyModifiableIterator implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            AbstractC11609m.m41463e(false);
        }
    }

    /* renamed from: com.google.common.collect.Iterators$a */
    public class C11439a extends AbstractC11593e1 {

        /* renamed from: a */
        public final /* synthetic */ Iterator f35278a;

        public C11439a(Iterator it) {
            this.f35278a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35278a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.f35278a.next();
        }
    }

    /* renamed from: com.google.common.collect.Iterators$b */
    public class C11440b extends AbstractIterator {

        /* renamed from: c */
        public final /* synthetic */ Iterator f35279c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC11268p f35280d;

        public C11440b(Iterator it, InterfaceC11268p interfaceC11268p) {
            this.f35279c = it;
            this.f35280d = interfaceC11268p;
        }

        @Override // com.google.common.collect.AbstractIterator
        /* renamed from: a */
        public Object mo40768a() {
            while (this.f35279c.hasNext()) {
                Object next = this.f35279c.next();
                if (this.f35280d.apply(next)) {
                    return next;
                }
            }
            return m40769b();
        }
    }

    /* renamed from: com.google.common.collect.Iterators$c */
    public class C11441c extends AbstractC11587c1 {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC11259g f35281b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11441c(Iterator it, InterfaceC11259g interfaceC11259g) {
            super(it);
            this.f35281b = interfaceC11259g;
        }

        @Override // com.google.common.collect.AbstractC11587c1
        /* renamed from: a */
        public Object mo41086a(Object obj) {
            return this.f35281b.apply(obj);
        }
    }

    /* renamed from: com.google.common.collect.Iterators$d */
    public class C11442d extends AbstractC11593e1 {

        /* renamed from: a */
        public boolean f35282a;

        /* renamed from: b */
        public final /* synthetic */ Object f35283b;

        public C11442d(Object obj) {
            this.f35283b = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f35282a;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f35282a) {
                throw new NoSuchElementException();
            }
            this.f35282a = true;
            return this.f35283b;
        }
    }

    /* renamed from: com.google.common.collect.Iterators$e */
    public static final class C11443e extends AbstractC11579a {

        /* renamed from: e */
        public static final AbstractC11596f1 f35284e = new C11443e(new Object[0], 0, 0, 0);

        /* renamed from: c */
        public final Object[] f35285c;

        /* renamed from: d */
        public final int f35286d;

        public C11443e(Object[] objArr, int i11, int i12, int i13) {
            super(i12, i13);
            this.f35285c = objArr;
            this.f35286d = i11;
        }

        @Override // com.google.common.collect.AbstractC11579a
        /* renamed from: a */
        public Object mo40811a(int i11) {
            return this.f35285c[this.f35286d + i11];
        }
    }

    /* renamed from: com.google.common.collect.Iterators$f */
    public static class C11444f implements Iterator {

        /* renamed from: a */
        public Iterator f35287a;

        /* renamed from: b */
        public Iterator f35288b = Iterators.m41069h();

        /* renamed from: c */
        public Iterator f35289c;

        /* renamed from: d */
        public Deque f35290d;

        public C11444f(Iterator it) {
            this.f35289c = (Iterator) AbstractC11267o.m40615p(it);
        }

        /* renamed from: a */
        public final Iterator m41087a() {
            while (true) {
                Iterator it = this.f35289c;
                if (it != null && it.hasNext()) {
                    return this.f35289c;
                }
                Deque deque = this.f35290d;
                if (deque == null || deque.isEmpty()) {
                    return null;
                }
                this.f35289c = (Iterator) this.f35290d.removeFirst();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!((Iterator) AbstractC11267o.m40615p(this.f35288b)).hasNext()) {
                Iterator itM41087a = m41087a();
                this.f35289c = itM41087a;
                if (itM41087a == null) {
                    return false;
                }
                Iterator it = (Iterator) itM41087a.next();
                this.f35288b = it;
                if (it instanceof C11444f) {
                    C11444f c11444f = (C11444f) it;
                    this.f35288b = c11444f.f35288b;
                    if (this.f35290d == null) {
                        this.f35290d = new ArrayDeque();
                    }
                    this.f35290d.addFirst(this.f35289c);
                    if (c11444f.f35290d != null) {
                        while (!c11444f.f35290d.isEmpty()) {
                            this.f35290d.addFirst((Iterator) c11444f.f35290d.removeLast());
                        }
                    }
                    this.f35289c = c11444f.f35289c;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator it = this.f35288b;
            this.f35287a = it;
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            Iterator it = this.f35287a;
            if (it == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            it.remove();
            this.f35287a = null;
        }
    }

    /* renamed from: com.google.common.collect.Iterators$g */
    public static class C11445g extends AbstractC11593e1 {

        /* renamed from: a */
        public final Queue f35291a;

        /* renamed from: com.google.common.collect.Iterators$g$a */
        public class a implements Comparator {

            /* renamed from: a */
            public final /* synthetic */ Comparator f35292a;

            public a(C11445g c11445g, Comparator comparator) {
                this.f35292a = comparator;
            }

            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(InterfaceC11614o0 interfaceC11614o0, InterfaceC11614o0 interfaceC11614o02) {
                return this.f35292a.compare(interfaceC11614o0.peek(), interfaceC11614o02.peek());
            }
        }

        public C11445g(Iterable iterable, Comparator comparator) {
            this.f35291a = new PriorityQueue(2, new a(this, comparator));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Iterator it2 = (Iterator) it.next();
                if (it2.hasNext()) {
                    this.f35291a.add(Iterators.m41077p(it2));
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f35291a.isEmpty();
        }

        @Override // java.util.Iterator
        public Object next() {
            InterfaceC11614o0 interfaceC11614o0 = (InterfaceC11614o0) this.f35291a.remove();
            Object next = interfaceC11614o0.next();
            if (interfaceC11614o0.hasNext()) {
                this.f35291a.add(interfaceC11614o0);
            }
            return next;
        }
    }

    /* renamed from: com.google.common.collect.Iterators$h */
    public static class C11446h implements InterfaceC11614o0 {

        /* renamed from: a */
        public final Iterator f35293a;

        /* renamed from: b */
        public boolean f35294b;

        /* renamed from: c */
        public Object f35295c;

        public C11446h(Iterator it) {
            this.f35293a = (Iterator) AbstractC11267o.m40615p(it);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35294b || this.f35293a.hasNext();
        }

        @Override // com.google.common.collect.InterfaceC11614o0, java.util.Iterator
        public Object next() {
            if (!this.f35294b) {
                return this.f35293a.next();
            }
            Object objM41447a = AbstractC11606k0.m41447a(this.f35295c);
            this.f35294b = false;
            this.f35295c = null;
            return objM41447a;
        }

        @Override // com.google.common.collect.InterfaceC11614o0
        public Object peek() {
            if (!this.f35294b) {
                this.f35295c = this.f35293a.next();
                this.f35294b = true;
            }
            return AbstractC11606k0.m41447a(this.f35295c);
        }

        @Override // java.util.Iterator
        public void remove() {
            AbstractC11267o.m40621v(!this.f35294b, "Can't remove after you've peeked at next");
            this.f35293a.remove();
        }
    }

    /* renamed from: a */
    public static boolean m41062a(Collection collection, Iterator it) {
        AbstractC11267o.m40615p(collection);
        AbstractC11267o.m40615p(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    /* renamed from: b */
    public static int m41063b(Iterator it, int i11) {
        AbstractC11267o.m40615p(it);
        int i12 = 0;
        AbstractC11267o.m40604e(i11 >= 0, "numberToAdvance must be nonnegative");
        while (i12 < i11 && it.hasNext()) {
            it.next();
            i12++;
        }
        return i12;
    }

    /* renamed from: c */
    public static ListIterator m41064c(Iterator it) {
        return (ListIterator) it;
    }

    /* renamed from: d */
    public static void m41065d(Iterator it) {
        AbstractC11267o.m40615p(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    /* renamed from: e */
    public static Iterator m41066e(Iterator it) {
        return new C11444f(it);
    }

    /* renamed from: f */
    public static boolean m41067f(Iterator it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public static boolean m41068g(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !AbstractC11264l.m40589a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    /* renamed from: h */
    public static AbstractC11593e1 m41069h() {
        return m41070i();
    }

    /* renamed from: i */
    public static AbstractC11596f1 m41070i() {
        return C11443e.f35284e;
    }

    /* renamed from: j */
    public static Iterator m41071j() {
        return EmptyModifiableIterator.INSTANCE;
    }

    /* renamed from: k */
    public static AbstractC11593e1 m41072k(Iterator it, InterfaceC11268p interfaceC11268p) {
        AbstractC11267o.m40615p(it);
        AbstractC11267o.m40615p(interfaceC11268p);
        return new C11440b(it, interfaceC11268p);
    }

    /* renamed from: l */
    public static Object m41073l(Iterator it) {
        Object next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* renamed from: m */
    public static Object m41074m(Iterator it, Object obj) {
        return it.hasNext() ? it.next() : obj;
    }

    /* renamed from: n */
    public static Object m41075n(Iterator it) {
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("expected one element but was: <");
        sb2.append(next);
        for (int i11 = 0; i11 < 4 && it.hasNext(); i11++) {
            sb2.append(AVFSCacheConstants.COMMA_SEP);
            sb2.append(it.next());
        }
        if (it.hasNext()) {
            sb2.append(", ...");
        }
        sb2.append(Typography.greater);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* renamed from: o */
    public static AbstractC11593e1 m41076o(Iterable iterable, Comparator comparator) {
        AbstractC11267o.m40616q(iterable, "iterators");
        AbstractC11267o.m40616q(comparator, "comparator");
        return new C11445g(iterable, comparator);
    }

    /* renamed from: p */
    public static InterfaceC11614o0 m41077p(Iterator it) {
        return it instanceof C11446h ? (C11446h) it : new C11446h(it);
    }

    /* renamed from: q */
    public static Object m41078q(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        it.remove();
        return next;
    }

    /* renamed from: r */
    public static boolean m41079r(Iterator it, Collection collection) {
        AbstractC11267o.m40615p(collection);
        boolean z11 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    /* renamed from: s */
    public static boolean m41080s(Iterator it, Collection collection) {
        AbstractC11267o.m40615p(collection);
        boolean z11 = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    /* renamed from: t */
    public static AbstractC11593e1 m41081t(Object obj) {
        return new C11442d(obj);
    }

    /* renamed from: u */
    public static int m41082u(Iterator it) {
        long j11 = 0;
        while (it.hasNext()) {
            it.next();
            j11++;
        }
        return Ints.m41727k(j11);
    }

    /* renamed from: v */
    public static String m41083v(Iterator it) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        boolean z11 = true;
        while (it.hasNext()) {
            if (!z11) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
            sb2.append(it.next());
            z11 = false;
        }
        sb2.append(']');
        return sb2.toString();
    }

    /* renamed from: w */
    public static Iterator m41084w(Iterator it, InterfaceC11259g interfaceC11259g) {
        AbstractC11267o.m40615p(interfaceC11259g);
        return new C11441c(it, interfaceC11259g);
    }

    /* renamed from: x */
    public static AbstractC11593e1 m41085x(Iterator it) {
        AbstractC11267o.m40615p(it);
        return it instanceof AbstractC11593e1 ? (AbstractC11593e1) it : new C11439a(it);
    }
}
