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
public final class ImmutableLongArray implements Serializable {
    private static final ImmutableLongArray EMPTY = new ImmutableLongArray(new long[0]);
    private final long[] array;
    private final int end;
    private final transient int start;

    public static class AsList extends AbstractList<Long> implements RandomAccess, Serializable {
        private final ImmutableLongArray parent;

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
                if (obj2 instanceof Long) {
                    int i12 = i11 + 1;
                    if (this.parent.array[i11] == ((Long) obj2).longValue()) {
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
            if (obj instanceof Long) {
                return this.parent.indexOf(((Long) obj).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@CheckForNull Object obj) {
            if (obj instanceof Long) {
                return this.parent.lastIndexOf(((Long) obj).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.parent.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Long> subList(int i11, int i12) {
            return this.parent.subArray(i11, i12).asList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.parent.toString();
        }

        private AsList(ImmutableLongArray immutableLongArray) {
            this.parent = immutableLongArray;
        }

        @Override // java.util.AbstractList, java.util.List
        public Long get(int i11) {
            return Long.valueOf(this.parent.get(i11));
        }
    }

    /* renamed from: com.google.common.primitives.ImmutableLongArray$b */
    public static final class C11690b {

        /* renamed from: a */
        public long[] f35653a;

        /* renamed from: b */
        public int f35654b = 0;

        public C11690b(int i11) {
            this.f35653a = new long[i11];
        }

        /* renamed from: f */
        public static int m41711f(int i11, int i12) {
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
        public C11690b m41712a(long j11) {
            m41716e(1);
            long[] jArr = this.f35653a;
            int i11 = this.f35654b;
            jArr[i11] = j11;
            this.f35654b = i11 + 1;
            return this;
        }

        /* renamed from: b */
        public C11690b m41713b(Iterable iterable) {
            if (iterable instanceof Collection) {
                return m41714c((Collection) iterable);
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                m41712a(((Long) it.next()).longValue());
            }
            return this;
        }

        /* renamed from: c */
        public C11690b m41714c(Collection collection) {
            m41716e(collection.size());
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                Long l11 = (Long) it.next();
                long[] jArr = this.f35653a;
                int i11 = this.f35654b;
                this.f35654b = i11 + 1;
                jArr[i11] = l11.longValue();
            }
            return this;
        }

        /* renamed from: d */
        public ImmutableLongArray m41715d() {
            if (this.f35654b == 0) {
                return ImmutableLongArray.EMPTY;
            }
            return new ImmutableLongArray(this.f35653a, 0, this.f35654b);
        }

        /* renamed from: e */
        public final void m41716e(int i11) {
            int i12 = this.f35654b + i11;
            long[] jArr = this.f35653a;
            if (i12 > jArr.length) {
                this.f35653a = Arrays.copyOf(jArr, m41711f(jArr.length, i12));
            }
        }
    }

    public static C11690b builder(int i11) {
        AbstractC11267o.m40605f(i11 >= 0, "Invalid initialCapacity: %s", i11);
        return new C11690b(i11);
    }

    public static ImmutableLongArray copyOf(long[] jArr) {
        return jArr.length == 0 ? EMPTY : new ImmutableLongArray(Arrays.copyOf(jArr, jArr.length));
    }

    private boolean isPartialView() {
        return this.start > 0 || this.end < this.array.length;
    }

    /* renamed from: of */
    public static ImmutableLongArray m41703of() {
        return EMPTY;
    }

    public List<Long> asList() {
        return new AsList();
    }

    public boolean contains(long j11) {
        return indexOf(j11) >= 0;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableLongArray)) {
            return false;
        }
        ImmutableLongArray immutableLongArray = (ImmutableLongArray) obj;
        if (length() != immutableLongArray.length()) {
            return false;
        }
        for (int i11 = 0; i11 < length(); i11++) {
            if (get(i11) != immutableLongArray.get(i11)) {
                return false;
            }
        }
        return true;
    }

    public long get(int i11) {
        AbstractC11267o.m40613n(i11, length());
        return this.array[this.start + i11];
    }

    public int hashCode() {
        int iM41733e = 1;
        for (int i11 = this.start; i11 < this.end; i11++) {
            iM41733e = (iM41733e * 31) + Longs.m41733e(this.array[i11]);
        }
        return iM41733e;
    }

    public int indexOf(long j11) {
        for (int i11 = this.start; i11 < this.end; i11++) {
            if (this.array[i11] == j11) {
                return i11 - this.start;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.end == this.start;
    }

    public int lastIndexOf(long j11) {
        int i11;
        int i12 = this.end;
        do {
            i12--;
            i11 = this.start;
            if (i12 < i11) {
                return -1;
            }
        } while (this.array[i12] != j11);
        return i12 - i11;
    }

    public int length() {
        return this.end - this.start;
    }

    public Object readResolve() {
        return isEmpty() ? EMPTY : this;
    }

    public ImmutableLongArray subArray(int i11, int i12) {
        AbstractC11267o.m40619t(i11, i12, length());
        if (i11 == i12) {
            return EMPTY;
        }
        long[] jArr = this.array;
        int i13 = this.start;
        return new ImmutableLongArray(jArr, i11 + i13, i13 + i12);
    }

    public long[] toArray() {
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

    public ImmutableLongArray trimmed() {
        return isPartialView() ? new ImmutableLongArray(toArray()) : this;
    }

    public Object writeReplace() {
        return trimmed();
    }

    private ImmutableLongArray(long[] jArr) {
        this(jArr, 0, jArr.length);
    }

    /* renamed from: of */
    public static ImmutableLongArray m41704of(long j11) {
        return new ImmutableLongArray(new long[]{j11});
    }

    private ImmutableLongArray(long[] jArr, int i11, int i12) {
        this.array = jArr;
        this.start = i11;
        this.end = i12;
    }

    public static C11690b builder() {
        return new C11690b(10);
    }

    /* renamed from: of */
    public static ImmutableLongArray m41705of(long j11, long j12) {
        return new ImmutableLongArray(new long[]{j11, j12});
    }

    public static ImmutableLongArray copyOf(Collection<Long> collection) {
        return collection.isEmpty() ? EMPTY : new ImmutableLongArray(Longs.m41736h(collection));
    }

    /* renamed from: of */
    public static ImmutableLongArray m41706of(long j11, long j12, long j13) {
        return new ImmutableLongArray(new long[]{j11, j12, j13});
    }

    public static ImmutableLongArray copyOf(Iterable<Long> iterable) {
        if (iterable instanceof Collection) {
            return copyOf((Collection<Long>) iterable);
        }
        return builder().m41713b(iterable).m41715d();
    }

    /* renamed from: of */
    public static ImmutableLongArray m41707of(long j11, long j12, long j13, long j14) {
        return new ImmutableLongArray(new long[]{j11, j12, j13, j14});
    }

    /* renamed from: of */
    public static ImmutableLongArray m41708of(long j11, long j12, long j13, long j14, long j15) {
        return new ImmutableLongArray(new long[]{j11, j12, j13, j14, j15});
    }

    /* renamed from: of */
    public static ImmutableLongArray m41709of(long j11, long j12, long j13, long j14, long j15, long j16) {
        return new ImmutableLongArray(new long[]{j11, j12, j13, j14, j15, j16});
    }

    /* renamed from: of */
    public static ImmutableLongArray m41710of(long j11, long... jArr) {
        AbstractC11267o.m40604e(jArr.length <= 2147483646, "the total number of elements must fit in an int");
        long[] jArr2 = new long[jArr.length + 1];
        jArr2[0] = j11;
        System.arraycopy(jArr, 0, jArr2, 1, jArr.length);
        return new ImmutableLongArray(jArr2);
    }
}
