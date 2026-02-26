package org.jetbrains.kotlin.tooling.core;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.tooling.core.Extras;
import p315j$.lang.Iterable$CC;
import p315j$.util.Collection;
import p315j$.util.Spliterator;
import p315j$.util.Spliterators;
import p315j$.util.stream.Stream;

@Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010(\n\u0000\n\u0002\u0010\u000e\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0096\u0002J\u0015\u0010\u0007\u001a\u00020\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0096\u0002J\u001a\u0010\r\u001a\u00020\b2\u0010\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u000fH\u0016J\u0013\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0004H\u0016J\b\u0010\u0014\u001a\u00020\bH\u0016J\u0013\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u0016H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0019"}, m57991d2 = {"Lorg/jetbrains/kotlin/tooling/core/AbstractExtras;", "Lorg/jetbrains/kotlin/tooling/core/Extras;", "()V", "size", "", "getSize", "()I", "contains", "", "element", "Lorg/jetbrains/kotlin/tooling/core/Extras$Entry;", ExperimentGroupDO.COLUMN_KEY, "Lorg/jetbrains/kotlin/tooling/core/Extras$Key;", "containsAll", "elements", "", "equals", "other", "", "hashCode", "isEmpty", "iterator", "", "toString", "", "kotlin-tooling-core"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* renamed from: org.jetbrains.kotlin.tooling.core.AbstractExtras, reason: from toString */
/* loaded from: classes3.dex */
public abstract class Extras implements org.jetbrains.kotlin.tooling.core.Extras, Collection {
    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Extras.Entry<?> entry) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(java.util.Collection<? extends Extras.Entry<?>> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Extras.Entry) {
            return contains((Extras.Entry<?>) obj);
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull java.util.Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return getEntries().containsAll(elements);
    }

    @Override // java.util.Collection
    public boolean equals(@Nullable Object other) {
        if (other == this) {
            return true;
        }
        return (other instanceof org.jetbrains.kotlin.tooling.core.Extras) && Intrinsics.areEqual(((org.jetbrains.kotlin.tooling.core.Extras) other).getEntries(), getEntries());
    }

    @Override // java.lang.Iterable, p315j$.util.Collection
    public /* synthetic */ void forEach(Consumer consumer) {
        Iterable$CC.$default$forEach(this, consumer);
    }

    public int getSize() {
        return getKeys().size();
    }

    @Override // java.util.Collection
    public int hashCode() {
        return getEntries().hashCode() * 31;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return getKeys().isEmpty();
    }

    @Override // org.jetbrains.kotlin.tooling.core.Extras, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<Extras.Entry<?>> iterator() {
        return getEntries().iterator();
    }

    @Override // java.util.Collection
    public /* synthetic */ Stream<Extras.Entry<?>> parallelStream() {
        return Stream.Wrapper.convert(parallelStream());
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(java.util.Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, p315j$.util.Collection
    public boolean removeIf(Predicate<? super Extras.Entry<?>> predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(java.util.Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public /* synthetic */ Spliterator spliterator() {
        return Spliterator.Wrapper.convert(spliterator());
    }

    @Override // java.util.Collection
    public /* synthetic */ java.util.stream.Stream<Extras.Entry<?>> stream() {
        return Stream.Wrapper.convert(stream());
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @NotNull
    public String toString() {
        return "Extras(" + getEntries() + ')';
    }

    /* renamed from: add, reason: avoid collision after fix types in other method */
    public boolean add2(Extras.Entry<?> entry) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // org.jetbrains.kotlin.tooling.core.Extras
    public boolean contains(@NotNull Extras.Key<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getKeys().contains(key);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Collection, p315j$.util.Collection
    public /* synthetic */ p315j$.util.stream.Stream parallelStream() {
        return Collection.CC.$default$parallelStream(this);
    }

    @Override // java.util.Collection, java.lang.Iterable, p315j$.util.Collection
    public /* synthetic */ p315j$.util.Spliterator spliterator() {
        return Spliterators.spliterator(this, 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Collection, p315j$.util.Collection
    public /* synthetic */ p315j$.util.stream.Stream stream() {
        return Collection.CC.$default$stream(this);
    }

    @Override // java.util.Collection, p315j$.util.Collection
    public /* synthetic */ Object[] toArray(IntFunction intFunction) {
        return toArray((Object[]) intFunction.apply(0));
    }

    public boolean contains(@NotNull Extras.Entry<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return getEntries().contains(element);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return (T[]) CollectionToArray.toArray(this, array);
    }
}
