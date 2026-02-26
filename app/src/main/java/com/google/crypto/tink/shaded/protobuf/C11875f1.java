package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: com.google.crypto.tink.shaded.protobuf.f1 */
/* loaded from: classes5.dex */
public class C11875f1 extends AbstractList implements InterfaceC11915z, RandomAccess {

    /* renamed from: a */
    public final InterfaceC11915z f35880a;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.f1$a */
    public class a implements ListIterator {

        /* renamed from: a */
        public ListIterator f35881a;

        /* renamed from: b */
        public final /* synthetic */ int f35882b;

        public a(int i11) {
            this.f35882b = i11;
            this.f35881a = C11875f1.this.f35880a.listIterator(i11);
        }

        @Override // java.util.ListIterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return (String) this.f35881a.next();
        }

        @Override // java.util.ListIterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return (String) this.f35881a.previous();
        }

        @Override // java.util.ListIterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f35881a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f35881a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f35881a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f35881a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.f1$b */
    public class b implements Iterator {

        /* renamed from: a */
        public Iterator f35884a;

        public b() {
            this.f35884a = C11875f1.this.f35880a.iterator();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return (String) this.f35884a.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35884a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public C11875f1(InterfaceC11915z interfaceC11915z) {
        this.f35880a = interfaceC11915z;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11915z
    /* renamed from: I1 */
    public void mo42453I1(ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public String get(int i11) {
        return (String) this.f35880a.get(i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11915z
    public List getUnderlyingElements() {
        return this.f35880a.getUnderlyingElements();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11915z
    public InterfaceC11915z getUnmodifiableView() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i11) {
        return new a(i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11915z
    /* renamed from: m */
    public Object mo42455m(int i11) {
        return this.f35880a.mo42455m(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f35880a.size();
    }
}
