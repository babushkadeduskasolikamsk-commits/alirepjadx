package com.google.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.h1 */
/* loaded from: classes5.dex */
public class C12551h1 extends AbstractList implements InterfaceC12532b0, RandomAccess {

    /* renamed from: a */
    public final InterfaceC12532b0 f37593a;

    /* renamed from: com.google.protobuf.h1$a */
    public class a implements ListIterator {

        /* renamed from: a */
        public ListIterator f37594a;

        /* renamed from: b */
        public final /* synthetic */ int f37595b;

        public a(int i11) {
            this.f37595b = i11;
            this.f37594a = C12551h1.this.f37593a.listIterator(i11);
        }

        @Override // java.util.ListIterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return (String) this.f37594a.next();
        }

        @Override // java.util.ListIterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return (String) this.f37594a.previous();
        }

        @Override // java.util.ListIterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f37594a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f37594a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f37594a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f37594a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: com.google.protobuf.h1$b */
    public class b implements Iterator {

        /* renamed from: a */
        public Iterator f37597a;

        public b() {
            this.f37597a = C12551h1.this.f37593a.iterator();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return (String) this.f37597a.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f37597a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public C12551h1(InterfaceC12532b0 interfaceC12532b0) {
        this.f37593a = interfaceC12532b0;
    }

    @Override // com.google.protobuf.InterfaceC12532b0
    /* renamed from: G */
    public void mo45203G(ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public String get(int i11) {
        return (String) this.f37593a.get(i11);
    }

    @Override // com.google.protobuf.InterfaceC12532b0
    public List getUnderlyingElements() {
        return this.f37593a.getUnderlyingElements();
    }

    @Override // com.google.protobuf.InterfaceC12532b0
    public InterfaceC12532b0 getUnmodifiableView() {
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

    @Override // com.google.protobuf.InterfaceC12532b0
    /* renamed from: m */
    public Object mo45210m(int i11) {
        return this.f37593a.mo45210m(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f37593a.size();
    }
}
