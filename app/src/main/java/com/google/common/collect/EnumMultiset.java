package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.InterfaceC11604j0;
import com.google.common.collect.Multisets;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public final class EnumMultiset<E extends Enum<E>> extends AbstractC11588d implements Serializable {

    @GwtIncompatible
    private static final long serialVersionUID = 0;
    private transient int[] counts;
    private transient int distinctElements;
    private transient E[] enumConstants;
    private transient long size;
    private transient Class<E> type;

    /* renamed from: com.google.common.collect.EnumMultiset$a */
    public class C11391a extends AbstractC11393c {
        public C11391a() {
            super();
        }

        @Override // com.google.common.collect.EnumMultiset.AbstractC11393c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Enum mo40840a(int i11) {
            return EnumMultiset.this.enumConstants[i11];
        }
    }

    /* renamed from: com.google.common.collect.EnumMultiset$b */
    public class C11392b extends AbstractC11393c {

        /* renamed from: com.google.common.collect.EnumMultiset$b$a */
        public class a extends Multisets.AbstractC11516b {

            /* renamed from: a */
            public final /* synthetic */ int f35202a;

            public a(int i11) {
                this.f35202a = i11;
            }

            @Override // com.google.common.collect.InterfaceC11604j0.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Enum getElement() {
                return EnumMultiset.this.enumConstants[this.f35202a];
            }

            @Override // com.google.common.collect.InterfaceC11604j0.a
            public int getCount() {
                return EnumMultiset.this.counts[this.f35202a];
            }
        }

        public C11392b() {
            super();
        }

        @Override // com.google.common.collect.EnumMultiset.AbstractC11393c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC11604j0.a mo40840a(int i11) {
            return new a(i11);
        }
    }

    /* renamed from: com.google.common.collect.EnumMultiset$c */
    public abstract class AbstractC11393c implements Iterator {

        /* renamed from: a */
        public int f35204a = 0;

        /* renamed from: b */
        public int f35205b = -1;

        public AbstractC11393c() {
        }

        /* renamed from: a */
        public abstract Object mo40840a(int i11);

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.f35204a < EnumMultiset.this.enumConstants.length) {
                int[] iArr = EnumMultiset.this.counts;
                int i11 = this.f35204a;
                if (iArr[i11] > 0) {
                    return true;
                }
                this.f35204a = i11 + 1;
            }
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object objMo40840a = mo40840a(this.f35204a);
            int i11 = this.f35204a;
            this.f35205b = i11;
            this.f35204a = i11 + 1;
            return objMo40840a;
        }

        @Override // java.util.Iterator
        public void remove() {
            AbstractC11609m.m41463e(this.f35205b >= 0);
            if (EnumMultiset.this.counts[this.f35205b] > 0) {
                EnumMultiset.access$210(EnumMultiset.this);
                EnumMultiset.access$322(EnumMultiset.this, r0.counts[this.f35205b]);
                EnumMultiset.this.counts[this.f35205b] = 0;
            }
            this.f35205b = -1;
        }
    }

    private EnumMultiset(Class<E> cls) {
        this.type = cls;
        AbstractC11267o.m40603d(cls.isEnum());
        E[] enumConstants = cls.getEnumConstants();
        this.enumConstants = enumConstants;
        this.counts = new int[enumConstants.length];
    }

    public static /* synthetic */ int access$210(EnumMultiset enumMultiset) {
        int i11 = enumMultiset.distinctElements;
        enumMultiset.distinctElements = i11 - 1;
        return i11;
    }

    public static /* synthetic */ long access$322(EnumMultiset enumMultiset, long j11) {
        long j12 = enumMultiset.size - j11;
        enumMultiset.size = j12;
        return j12;
    }

    private void checkIsE(Object obj) {
        AbstractC11267o.m40615p(obj);
        if (isActuallyE(obj)) {
            return;
        }
        String strValueOf = String.valueOf(this.type);
        String strValueOf2 = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 21 + strValueOf2.length());
        sb2.append("Expected an ");
        sb2.append(strValueOf);
        sb2.append(" but got ");
        sb2.append(strValueOf2);
        throw new ClassCastException(sb2.toString());
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Class<E> cls) {
        return new EnumMultiset<>(cls);
    }

    private boolean isActuallyE(@CheckForNull Object obj) {
        if (obj instanceof Enum) {
            Enum r52 = (Enum) obj;
            int iOrdinal = r52.ordinal();
            E[] eArr = this.enumConstants;
            if (iOrdinal < eArr.length && eArr[iOrdinal] == r52) {
                return true;
            }
        }
        return false;
    }

    @GwtIncompatible
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Class<E> cls = (Class) objectInputStream.readObject();
        this.type = cls;
        E[] enumConstants = cls.getEnumConstants();
        this.enumConstants = enumConstants;
        this.counts = new int[enumConstants.length];
        AbstractC11624t0.m41544f(this, objectInputStream);
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.type);
        AbstractC11624t0.m41549k(this, objectOutputStream);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        Arrays.fill(this.counts, 0);
        this.size = 0L;
        this.distinctElements = 0;
    }

    @Override // com.google.common.collect.AbstractC11588d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.InterfaceC11604j0
    public /* bridge */ /* synthetic */ boolean contains(@CheckForNull Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.InterfaceC11604j0
    public int count(@CheckForNull Object obj) {
        if (obj == null || !isActuallyE(obj)) {
            return 0;
        }
        return this.counts[((Enum) obj).ordinal()];
    }

    @Override // com.google.common.collect.AbstractC11588d
    public int distinctElements() {
        return this.distinctElements;
    }

    @Override // com.google.common.collect.AbstractC11588d
    public Iterator<E> elementIterator() {
        return new C11391a();
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.AbstractC11588d
    public Iterator<InterfaceC11604j0.a> entryIterator() {
        return new C11392b();
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.AbstractC11588d, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.InterfaceC11604j0
    public Iterator<E> iterator() {
        return Multisets.m41267i(this);
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    public int remove(@CheckForNull Object obj, int i11) {
        if (obj == null || !isActuallyE(obj)) {
            return 0;
        }
        Enum r12 = (Enum) obj;
        AbstractC11609m.m41460b(i11, "occurrences");
        if (i11 == 0) {
            return count(obj);
        }
        int iOrdinal = r12.ordinal();
        int[] iArr = this.counts;
        int i12 = iArr[iOrdinal];
        if (i12 == 0) {
            return 0;
        }
        if (i12 > i11) {
            iArr[iOrdinal] = i12 - i11;
            this.size -= i11;
            return i12;
        }
        iArr[iOrdinal] = 0;
        this.distinctElements--;
        this.size -= i12;
        return i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.InterfaceC11604j0
    public int size() {
        return Ints.m41727k(this.size);
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Iterable<E> iterable) {
        Iterator<E> it = iterable.iterator();
        AbstractC11267o.m40604e(it.hasNext(), "EnumMultiset constructor passed empty Iterable");
        EnumMultiset<E> enumMultiset = new EnumMultiset<>(it.next().getDeclaringClass());
        AbstractC11598g0.m41430a(enumMultiset, iterable);
        return enumMultiset;
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    public int add(E e11, int i11) {
        checkIsE(e11);
        AbstractC11609m.m41460b(i11, "occurrences");
        if (i11 == 0) {
            return count(e11);
        }
        int iOrdinal = e11.ordinal();
        int i12 = this.counts[iOrdinal];
        long j11 = i11;
        long j12 = i12 + j11;
        AbstractC11267o.m40607h(j12 <= 2147483647L, "too many occurrences: %s", j12);
        this.counts[iOrdinal] = (int) j12;
        if (i12 == 0) {
            this.distinctElements++;
        }
        this.size += j11;
        return i12;
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean setCount(@ParametricNullness Object obj, int i11, int i12) {
        return super.setCount(obj, i11, i12);
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    public int setCount(E e11, int i11) {
        checkIsE(e11);
        AbstractC11609m.m41460b(i11, "count");
        int iOrdinal = e11.ordinal();
        int[] iArr = this.counts;
        int i12 = iArr[iOrdinal];
        iArr[iOrdinal] = i11;
        this.size += i11 - i12;
        if (i12 == 0 && i11 > 0) {
            this.distinctElements++;
            return i12;
        }
        if (i12 > 0 && i11 == 0) {
            this.distinctElements--;
        }
        return i12;
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Iterable<E> iterable, Class<E> cls) {
        EnumMultiset<E> enumMultisetCreate = create(cls);
        AbstractC11598g0.m41430a(enumMultisetCreate, iterable);
        return enumMultisetCreate;
    }
}
