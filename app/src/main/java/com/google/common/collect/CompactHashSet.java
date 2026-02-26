package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;
import p315j$.util.Objects;

@GwtIncompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
class CompactHashSet<E> extends AbstractSet<E> implements Serializable {

    @VisibleForTesting
    static final double HASH_FLOODING_FPP = 0.001d;
    private static final int MAX_HASH_BUCKET_LENGTH = 9;

    @VisibleForTesting
    @CheckForNull
    transient Object[] elements;

    @CheckForNull
    private transient int[] entries;
    private transient int metadata;
    private transient int size;

    @CheckForNull
    private transient Object table;

    /* renamed from: com.google.common.collect.CompactHashSet$a */
    public class C11380a implements Iterator {

        /* renamed from: a */
        public int f35184a;

        /* renamed from: b */
        public int f35185b;

        /* renamed from: c */
        public int f35186c = -1;

        public C11380a() {
            this.f35184a = CompactHashSet.this.metadata;
            this.f35185b = CompactHashSet.this.firstEntryIndex();
        }

        /* renamed from: a */
        public final void m40831a() {
            if (CompactHashSet.this.metadata != this.f35184a) {
                throw new ConcurrentModificationException();
            }
        }

        /* renamed from: b */
        public void m40832b() {
            this.f35184a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35185b >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            m40831a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i11 = this.f35185b;
            this.f35186c = i11;
            Object objElement = CompactHashSet.this.element(i11);
            this.f35185b = CompactHashSet.this.getSuccessor(this.f35185b);
            return objElement;
        }

        @Override // java.util.Iterator
        public void remove() {
            m40831a();
            AbstractC11609m.m41463e(this.f35186c >= 0);
            m40832b();
            CompactHashSet compactHashSet = CompactHashSet.this;
            compactHashSet.remove(compactHashSet.element(this.f35186c));
            this.f35185b = CompactHashSet.this.adjustAfterRemove(this.f35185b, this.f35186c);
            this.f35186c = -1;
        }
    }

    public CompactHashSet() {
        init(3);
    }

    public static <E> CompactHashSet<E> create() {
        return new CompactHashSet<>();
    }

    private Set<E> createHashFloodingResistantDelegate(int i11) {
        return new LinkedHashSet(i11, 1.0f);
    }

    public static <E> CompactHashSet<E> createWithExpectedSize(int i11) {
        return new CompactHashSet<>(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public E element(int i11) {
        return (E) requireElements()[i11];
    }

    private int entry(int i11) {
        return requireEntries()[i11];
    }

    private int hashTableMask() {
        return (1 << (this.metadata & 31)) - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i11 = objectInputStream.readInt();
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(25);
            sb2.append("Invalid size: ");
            sb2.append(i11);
            throw new InvalidObjectException(sb2.toString());
        }
        init(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            add(objectInputStream.readObject());
        }
    }

    private Object[] requireElements() {
        Object[] objArr = this.elements;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private int[] requireEntries() {
        int[] iArr = this.entries;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private Object requireTable() {
        Object obj = this.table;
        Objects.requireNonNull(obj);
        return obj;
    }

    private void resizeMeMaybe(int i11) {
        int iMin;
        int length = requireEntries().length;
        if (i11 <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        resizeEntries(iMin);
    }

    @CanIgnoreReturnValue
    private int resizeTable(int i11, int i12, int i13, int i14) {
        Object objM41505a = AbstractC11613o.m41505a(i12);
        int i15 = i12 - 1;
        if (i14 != 0) {
            AbstractC11613o.m41513i(objM41505a, i13 & i15, i14 + 1);
        }
        Object objRequireTable = requireTable();
        int[] iArrRequireEntries = requireEntries();
        for (int i16 = 0; i16 <= i11; i16++) {
            int iM41512h = AbstractC11613o.m41512h(objRequireTable, i16);
            while (iM41512h != 0) {
                int i17 = iM41512h - 1;
                int i18 = iArrRequireEntries[i17];
                int iM41506b = AbstractC11613o.m41506b(i18, i11) | i16;
                int i19 = iM41506b & i15;
                int iM41512h2 = AbstractC11613o.m41512h(objM41505a, i19);
                AbstractC11613o.m41513i(objM41505a, i19, iM41512h);
                iArrRequireEntries[i17] = AbstractC11613o.m41508d(iM41506b, iM41512h2, i15);
                iM41512h = AbstractC11613o.m41507c(i18, i11);
            }
        }
        this.table = objM41505a;
        setHashTableMask(i15);
        return i15;
    }

    private void setElement(int i11, E e11) {
        requireElements()[i11] = e11;
    }

    private void setEntry(int i11, int i12) {
        requireEntries()[i11] = i12;
    }

    private void setHashTableMask(int i11) {
        this.metadata = AbstractC11613o.m41508d(this.metadata, 32 - Integer.numberOfLeadingZeros(i11), 31);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @CanIgnoreReturnValue
    public boolean add(@ParametricNullness E e11) {
        if (needsAllocArrays()) {
            allocArrays();
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.add(e11);
        }
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireElements = requireElements();
        int i11 = this.size;
        int i12 = i11 + 1;
        int iM41429d = AbstractC11595f0.m41429d(e11);
        int iHashTableMask = hashTableMask();
        int i13 = iM41429d & iHashTableMask;
        int iM41512h = AbstractC11613o.m41512h(requireTable(), i13);
        if (iM41512h != 0) {
            int iM41506b = AbstractC11613o.m41506b(iM41429d, iHashTableMask);
            int i14 = 0;
            while (true) {
                int i15 = iM41512h - 1;
                int i16 = iArrRequireEntries[i15];
                if (AbstractC11613o.m41506b(i16, iHashTableMask) == iM41506b && AbstractC11264l.m40589a(e11, objArrRequireElements[i15])) {
                    return false;
                }
                int iM41507c = AbstractC11613o.m41507c(i16, iHashTableMask);
                i14++;
                if (iM41507c != 0) {
                    iM41512h = iM41507c;
                } else {
                    if (i14 >= 9) {
                        return convertToHashFloodingResistantImplementation().add(e11);
                    }
                    if (i12 > iHashTableMask) {
                        iHashTableMask = resizeTable(iHashTableMask, AbstractC11613o.m41509e(iHashTableMask), iM41429d, i11);
                    } else {
                        iArrRequireEntries[i15] = AbstractC11613o.m41508d(i16, i12, iHashTableMask);
                    }
                }
            }
        } else if (i12 > iHashTableMask) {
            iHashTableMask = resizeTable(iHashTableMask, AbstractC11613o.m41509e(iHashTableMask), iM41429d, i11);
        } else {
            AbstractC11613o.m41513i(requireTable(), i13, i12);
        }
        resizeMeMaybe(i12);
        insertEntry(i11, e11, iM41429d, iHashTableMask);
        this.size = i12;
        incrementModCount();
        return true;
    }

    public int adjustAfterRemove(int i11, int i12) {
        return i11 - 1;
    }

    @CanIgnoreReturnValue
    public int allocArrays() {
        AbstractC11267o.m40621v(needsAllocArrays(), "Arrays already allocated");
        int i11 = this.metadata;
        int iM41514j = AbstractC11613o.m41514j(i11);
        this.table = AbstractC11613o.m41505a(iM41514j);
        setHashTableMask(iM41514j - 1);
        this.entries = new int[i11];
        this.elements = new Object[i11];
        return i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            this.metadata = Ints.m41721e(size(), 3, 1073741823);
            setDelegateOrNull.clear();
            this.table = null;
            this.size = 0;
            return;
        }
        Arrays.fill(requireElements(), 0, this.size, (Object) null);
        AbstractC11613o.m41511g(requireTable());
        Arrays.fill(requireEntries(), 0, this.size, 0);
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.contains(obj);
        }
        int iM41429d = AbstractC11595f0.m41429d(obj);
        int iHashTableMask = hashTableMask();
        int iM41512h = AbstractC11613o.m41512h(requireTable(), iM41429d & iHashTableMask);
        if (iM41512h == 0) {
            return false;
        }
        int iM41506b = AbstractC11613o.m41506b(iM41429d, iHashTableMask);
        do {
            int i11 = iM41512h - 1;
            int iEntry = entry(i11);
            if (AbstractC11613o.m41506b(iEntry, iHashTableMask) == iM41506b && AbstractC11264l.m40589a(obj, element(i11))) {
                return true;
            }
            iM41512h = AbstractC11613o.m41507c(iEntry, iHashTableMask);
        } while (iM41512h != 0);
        return false;
    }

    @VisibleForTesting
    @CanIgnoreReturnValue
    public Set<E> convertToHashFloodingResistantImplementation() {
        Set<E> setCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(hashTableMask() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            setCreateHashFloodingResistantDelegate.add(element(iFirstEntryIndex));
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.table = setCreateHashFloodingResistantDelegate;
        this.entries = null;
        this.elements = null;
        incrementModCount();
        return setCreateHashFloodingResistantDelegate;
    }

    @VisibleForTesting
    @CheckForNull
    public Set<E> delegateOrNull() {
        Object obj = this.table;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    public int getSuccessor(int i11) {
        int i12 = i11 + 1;
        if (i12 < this.size) {
            return i12;
        }
        return -1;
    }

    public void incrementModCount() {
        this.metadata += 32;
    }

    public void init(int i11) {
        AbstractC11267o.m40604e(i11 >= 0, "Expected size must be >= 0");
        this.metadata = Ints.m41721e(i11, 1, 1073741823);
    }

    public void insertEntry(int i11, @ParametricNullness E e11, int i12, int i13) {
        setEntry(i11, AbstractC11613o.m41508d(i12, 0, i13));
        setElement(i11, e11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    @VisibleForTesting
    public boolean isUsingHashFloodingResistance() {
        return delegateOrNull() != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.iterator() : new C11380a();
    }

    public void moveLastEntry(int i11, int i12) {
        Object objRequireTable = requireTable();
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireElements = requireElements();
        int size = size();
        int i13 = size - 1;
        if (i11 >= i13) {
            objArrRequireElements[i11] = null;
            iArrRequireEntries[i11] = 0;
            return;
        }
        Object obj = objArrRequireElements[i13];
        objArrRequireElements[i11] = obj;
        objArrRequireElements[i13] = null;
        iArrRequireEntries[i11] = iArrRequireEntries[i13];
        iArrRequireEntries[i13] = 0;
        int iM41429d = AbstractC11595f0.m41429d(obj) & i12;
        int iM41512h = AbstractC11613o.m41512h(objRequireTable, iM41429d);
        if (iM41512h == size) {
            AbstractC11613o.m41513i(objRequireTable, iM41429d, i11 + 1);
            return;
        }
        while (true) {
            int i14 = iM41512h - 1;
            int i15 = iArrRequireEntries[i14];
            int iM41507c = AbstractC11613o.m41507c(i15, i12);
            if (iM41507c == size) {
                iArrRequireEntries[i14] = AbstractC11613o.m41508d(i15, i11 + 1, i12);
                return;
            }
            iM41512h = iM41507c;
        }
    }

    @VisibleForTesting
    public boolean needsAllocArrays() {
        return this.table == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @CanIgnoreReturnValue
    public boolean remove(@CheckForNull Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.remove(obj);
        }
        int iHashTableMask = hashTableMask();
        int iM41510f = AbstractC11613o.m41510f(obj, null, iHashTableMask, requireTable(), requireEntries(), requireElements(), null);
        if (iM41510f == -1) {
            return false;
        }
        moveLastEntry(iM41510f, iHashTableMask);
        this.size--;
        incrementModCount();
        return true;
    }

    public void resizeEntries(int i11) {
        this.entries = Arrays.copyOf(requireEntries(), i11);
        this.elements = Arrays.copyOf(requireElements(), i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.size() : this.size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (needsAllocArrays()) {
            return new Object[0];
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.toArray() : Arrays.copyOf(requireElements(), this.size);
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            Set<E> setCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(size());
            setCreateHashFloodingResistantDelegate.addAll(setDelegateOrNull);
            this.table = setCreateHashFloodingResistantDelegate;
            return;
        }
        int i11 = this.size;
        if (i11 < requireEntries().length) {
            resizeEntries(i11);
        }
        int iM41514j = AbstractC11613o.m41514j(i11);
        int iHashTableMask = hashTableMask();
        if (iM41514j < iHashTableMask) {
            resizeTable(iHashTableMask, iM41514j, 0, 0);
        }
    }

    public static <E> CompactHashSet<E> create(Collection<? extends E> collection) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(collection.size());
        compactHashSetCreateWithExpectedSize.addAll(collection);
        return compactHashSetCreateWithExpectedSize;
    }

    public CompactHashSet(int i11) {
        init(i11);
    }

    @SafeVarargs
    public static <E> CompactHashSet<E> create(E... eArr) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(compactHashSetCreateWithExpectedSize, eArr);
        return compactHashSetCreateWithExpectedSize;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @CanIgnoreReturnValue
    public <T> T[] toArray(T[] tArr) {
        if (needsAllocArrays()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return (T[]) setDelegateOrNull.toArray(tArr);
        }
        return (T[]) AbstractC11608l0.m41458h(requireElements(), 0, this.size, tArr);
    }
}
