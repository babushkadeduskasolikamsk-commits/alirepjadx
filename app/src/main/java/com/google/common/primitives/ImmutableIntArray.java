package com.google.common.primitives;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.AbstractC11267o;
import com.google.errorprone.annotations.Immutable;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

@Immutable
@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public final class ImmutableIntArray implements Serializable {
    private static final ImmutableIntArray EMPTY = new ImmutableIntArray(new int[0]);
    private final int[] array;
    private final int end;
    private final transient int start;

    public static class AsList extends AbstractList<Integer> implements RandomAccess, Serializable {
        private final ImmutableIntArray parent;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@CheckForNull Object obj) {
            return indexOf(obj) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof AsList) {
                return this.parent.equals(((AsList) obj).parent);
            }
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (size() != list.size()) {
                return false;
            }
            int i11 = this.parent.start;
            for (Object obj2 : list) {
                if (obj2 instanceof Integer) {
                    int i12 = i11 + 1;
                    if (this.parent.array[i11] == ((Integer) obj2).intValue()) {
                        i11 = i12;
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.parent.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@CheckForNull Object obj) {
            if (obj instanceof Integer) {
                return this.parent.indexOf(((Integer) obj).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@CheckForNull Object obj) {
            if (obj instanceof Integer) {
                return this.parent.lastIndexOf(((Integer) obj).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.parent.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int i11, int i12) {
            return this.parent.subArray(i11, i12).asList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.parent.toString();
        }

        private AsList(ImmutableIntArray immutableIntArray) {
            this.parent = immutableIntArray;
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer get(int i11) {
            return Integer.valueOf(this.parent.get(i11));
        }
    }

    /* renamed from: com.google.common.primitives.ImmutableIntArray$b */
    public static final class C11688b {

        /* renamed from: a */
        public int[] f35651a;

        /* renamed from: b */
        public int f35652b = 0;

        public C11688b(int i11) {
            this.f35651a = new int[i11];
        }

        /* renamed from: f */
        public static int m41697f(int i11, int i12) {
            if (i12 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i11 + (i11 >> 1) + 1;
            if (iHighestOneBit < i12) {
                iHighestOneBit = Integer.highestOneBit(i12 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        /* renamed from: a */
        public C11688b m41698a(int i11) {
            m41702e(1);
            int[] iArr = this.f35651a;
            int i12 = this.f35652b;
            iArr[i12] = i11;
            this.f35652b = i12 + 1;
            return this;
        }

        /* renamed from: b */
        public C11688b m41699b(Iterable iterable) {
            if (iterable instanceof Collection) {
                return m41700c((Collection) iterable);
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                m41698a(((Integer) it.next()).intValue());
            }
            return this;
        }

        /* renamed from: c */
        public C11688b m41700c(Collection collection) {
            m41702e(collection.size());
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int[] iArr = this.f35651a;
                int i11 = this.f35652b;
                this.f35652b = i11 + 1;
                iArr[i11] = num.intValue();
            }
            return this;
        }

        /* renamed from: d */
        public ImmutableIntArray m41701d() {
            if (this.f35652b == 0) {
                return ImmutableIntArray.EMPTY;
            }
            return new ImmutableIntArray(this.f35651a, 0, this.f35652b);
        }

        /* renamed from: e */
        public final void m41702e(int i11) {
            int i12 = this.f35652b + i11;
            int[] iArr = this.f35651a;
            if (i12 > iArr.length) {
                this.f35651a = Arrays.copyOf(iArr, m41697f(iArr.length, i12));
            }
        }
    }

    public static C11688b builder(int i11) {
        AbstractC11267o.m40605f(i11 >= 0, "Invalid initialCapacity: %s", i11);
        return new C11688b(i11);
    }

    public static ImmutableIntArray copyOf(int[] iArr) {
        return iArr.length == 0 ? EMPTY : new ImmutableIntArray(Arrays.copyOf(iArr, iArr.length));
    }

    private boolean isPartialView() {
        return this.start > 0 || this.end < this.array.length;
    }

    /* renamed from: of */
    public static ImmutableIntArray m41689of() {
        return EMPTY;
    }

    public List<Integer> asList() {
        return new AsList();
    }

    public boolean contains(int i11) {
        return indexOf(i11) >= 0;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableIntArray)) {
            return false;
        }
        ImmutableIntArray immutableIntArray = (ImmutableIntArray) obj;
        if (length() != immutableIntArray.length()) {
            return false;
        }
        for (int i11 = 0; i11 < length(); i11++) {
            if (get(i11) != immutableIntArray.get(i11)) {
                return false;
            }
        }
        return true;
    }

    public int get(int i11) {
        AbstractC11267o.m40613n(i11, length());
        return this.array[this.start + i11];
    }

    public int hashCode() {
        int iM41723g = 1;
        for (int i11 = this.start; i11 < this.end; i11++) {
            iM41723g = (iM41723g * 31) + Ints.m41723g(this.array[i11]);
        }
        return iM41723g;
    }

    public int indexOf(int i11) {
        for (int i12 = this.start; i12 < this.end; i12++) {
            if (this.array[i12] == i11) {
                return i12 - this.start;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.end == this.start;
    }

    public int lastIndexOf(int i11) {
        int i12;
        int i13 = this.end;
        do {
            i13--;
            i12 = this.start;
            if (i13 < i12) {
                return -1;
            }
        } while (this.array[i13] != i11);
        return i13 - i12;
    }

    public int length() {
        return this.end - this.start;
    }

    public Object readResolve() {
        return isEmpty() ? EMPTY : this;
    }

    public ImmutableIntArray subArray(int i11, int i12) {
        AbstractC11267o.m40619t(i11, i12, length());
        if (i11 == i12) {
            return EMPTY;
        }
        int[] iArr = this.array;
        int i13 = this.start;
        return new ImmutableIntArray(iArr, i11 + i13, i13 + i12);
    }

    public int[] toArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(length() * 5);
        sb2.append('[');
        sb2.append(this.array[this.start]);
        int i11 = this.start;
        while (true) {
            i11++;
            if (i11 >= this.end) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(AVFSCacheConstants.COMMA_SEP);
            sb2.append(this.array[i11]);
        }
    }

    public ImmutableIntArray trimmed() {
        return isPartialView() ? new ImmutableIntArray(toArray()) : this;
    }

    public Object writeReplace() {
        return trimmed();
    }

    private ImmutableIntArray(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    public static ImmutableIntArray copyOf(Collection<Integer> collection) {
        return collection.isEmpty() ? EMPTY : new ImmutableIntArray(Ints.m41728l(collection));
    }

    /* renamed from: of */
    public static ImmutableIntArray m41690of(int i11) {
        return new ImmutableIntArray(new int[]{i11});
    }

    private ImmutableIntArray(int[] iArr, int i11, int i12) {
        this.array = iArr;
        this.start = i11;
        this.end = i12;
    }

    public static C11688b builder() {
        return new C11688b(10);
    }

    public static ImmutableIntArray copyOf(Iterable<Integer> iterable) {
        if (iterable instanceof Collection) {
            return copyOf((Collection<Integer>) iterable);
        }
        return builder().m41699b(iterable).m41701d();
    }

    /* renamed from: of */
    public static ImmutableIntArray m41691of(int i11, int i12) {
        return new ImmutableIntArray(new int[]{i11, i12});
    }

    /* renamed from: of */
    public static ImmutableIntArray m41692of(int i11, int i12, int i13) {
        return new ImmutableIntArray(new int[]{i11, i12, i13});
    }

    /* renamed from: of */
    public static ImmutableIntArray m41693of(int i11, int i12, int i13, int i14) {
        return new ImmutableIntArray(new int[]{i11, i12, i13, i14});
    }

    /* renamed from: of */
    public static ImmutableIntArray m41694of(int i11, int i12, int i13, int i14, int i15) {
        return new ImmutableIntArray(new int[]{i11, i12, i13, i14, i15});
    }

    /* renamed from: of */
    public static ImmutableIntArray m41695of(int i11, int i12, int i13, int i14, int i15, int i16) {
        return new ImmutableIntArray(new int[]{i11, i12, i13, i14, i15, i16});
    }

    /* renamed from: of */
    public static ImmutableIntArray m41696of(int i11, int... iArr) {
        AbstractC11267o.m40604e(iArr.length <= 2147483646, "the total number of elements must fit in an int");
        int[] iArr2 = new int[iArr.length + 1];
        iArr2[0] = i11;
        System.arraycopy(iArr, 0, iArr2, 1, iArr.length);
        return new ImmutableIntArray(iArr2);
    }
}
