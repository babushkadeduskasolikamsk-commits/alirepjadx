package kw;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kw.InterfaceC18805o;
import p315j$.lang.Iterable$CC;
import p315j$.util.Collection;
import p315j$.util.List;
import p315j$.util.Spliterator;
import p315j$.util.stream.Stream;

/* renamed from: kw.n */
/* loaded from: classes.dex */
public final class C18804n implements List, InterfaceC18805o, KMappedMarker, p315j$.util.List {

    /* renamed from: a */
    public final InterfaceC18805o f54434a;

    /* renamed from: b */
    public final /* synthetic */ List f54435b;

    public C18804n(InterfaceC18805o source, List result) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(result, "result");
        this.f54434a = source;
        this.f54435b = result;
    }

    @Override // java.util.List
    public void add(int i11, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i11, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kw.InterfaceC18805o
    /* renamed from: b */
    public boolean mo60502b(InterfaceC18805o other) {
        Intrinsics.checkNotNullParameter(other, "other");
        InterfaceC18805o interfaceC18805o = this.f54434a;
        if (interfaceC18805o == other) {
            return true;
        }
        return (other instanceof C18804n) && interfaceC18805o == ((C18804n) other).f54434a;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.f54435b.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.f54435b.containsAll(elements);
    }

    @Override // kw.InterfaceC18805o
    /* renamed from: d */
    public void mo60503d(InterfaceC18805o.a observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.f54434a.mo60503d(observer);
    }

    @Override // kw.InterfaceC18805o
    /* renamed from: f */
    public void mo60504f(InterfaceC18805o.a observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.f54434a.mo60504f(observer);
    }

    @Override // java.lang.Iterable, p315j$.util.Collection
    public /* synthetic */ void forEach(Consumer consumer) {
        Iterable$CC.$default$forEach(this, consumer);
    }

    @Override // java.util.List
    public Object get(int i11) {
        return this.f54435b.get(i11);
    }

    /* renamed from: i */
    public int m60505i() {
        return this.f54435b.size();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.f54435b.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f54435b.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f54435b.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.f54435b.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return this.f54435b.listIterator();
    }

    @Override // java.util.Collection
    public /* synthetic */ Stream parallelStream() {
        return Stream.Wrapper.convert(parallelStream());
    }

    @Override // java.util.List
    public Object remove(int i11) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, p315j$.util.Collection
    public /* synthetic */ boolean removeIf(Predicate predicate) {
        return Collection.CC.$default$removeIf(this, predicate);
    }

    @Override // java.util.List, p315j$.util.List
    public void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(java.util.Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public Object set(int i11, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return m60505i();
    }

    @Override // java.util.List, p315j$.util.List
    public void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public /* synthetic */ Spliterator spliterator() {
        return Spliterator.Wrapper.convert(spliterator());
    }

    @Override // java.util.Collection
    public /* synthetic */ java.util.stream.Stream stream() {
        return Stream.Wrapper.convert(stream());
    }

    @Override // java.util.List
    public List subList(int i11, int i12) {
        return this.f54435b.subList(i11, i12);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(java.util.Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public ListIterator listIterator(int i11) {
        return this.f54435b.listIterator(i11);
    }

    @Override // java.util.Collection, p315j$.util.Collection
    public /* synthetic */ p315j$.util.stream.Stream parallelStream() {
        return Collection.CC.$default$parallelStream(this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable, p315j$.util.List, p315j$.util.Collection
    public /* synthetic */ p315j$.util.Spliterator spliterator() {
        return List.CC.$default$spliterator(this);
    }

    @Override // java.util.Collection, p315j$.util.Collection
    public /* synthetic */ p315j$.util.stream.Stream stream() {
        return Collection.CC.$default$stream(this);
    }

    @Override // java.util.Collection, p315j$.util.Collection
    public /* synthetic */ Object[] toArray(IntFunction intFunction) {
        return toArray((Object[]) intFunction.apply(0));
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return CollectionToArray.toArray(this, array);
    }
}
