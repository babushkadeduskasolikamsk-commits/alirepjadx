package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.Converter;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
public abstract class Longs {

    public enum LexicographicalComparator implements Comparator<long[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Longs.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(long[] jArr, long[] jArr2) {
            int iMin = Math.min(jArr.length, jArr2.length);
            for (int i11 = 0; i11 < iMin; i11++) {
                int iM41731c = Longs.m41731c(jArr[i11], jArr2[i11]);
                if (iM41731c != 0) {
                    return iM41731c;
                }
            }
            return jArr.length - jArr2.length;
        }
    }

    @GwtCompatible
    public static class LongArrayAsList extends AbstractList<Long> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final long[] array;
        final int end;
        final int start;

        public LongArrayAsList(long[] jArr) {
            this(jArr, 0, jArr.length);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@CheckForNull Object obj) {
            return (obj instanceof Long) && Longs.m41734f(this.array, ((Long) obj).longValue(), this.start, this.end) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@CheckForNull Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LongArrayAsList)) {
                return super.equals(obj);
            }
            LongArrayAsList longArrayAsList = (LongArrayAsList) obj;
            int size = size();
            if (longArrayAsList.size() != size) {
                return false;
            }
            for (int i11 = 0; i11 < size; i11++) {
                if (this.array[this.start + i11] != longArrayAsList.array[longArrayAsList.start + i11]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM41733e = 1;
            for (int i11 = this.start; i11 < this.end; i11++) {
                iM41733e = (iM41733e * 31) + Longs.m41733e(this.array[i11]);
            }
            return iM41733e;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@CheckForNull Object obj) {
            int iM41734f;
            if (!(obj instanceof Long) || (iM41734f = Longs.m41734f(this.array, ((Long) obj).longValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iM41734f - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@CheckForNull Object obj) {
            int iM41735g;
            if (!(obj instanceof Long) || (iM41735g = Longs.m41735g(this.array, ((Long) obj).longValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iM41735g - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.end - this.start;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Long> subList(int i11, int i12) {
            AbstractC11267o.m40619t(i11, i12, size());
            if (i11 == i12) {
                return Collections.EMPTY_LIST;
            }
            long[] jArr = this.array;
            int i13 = this.start;
            return new LongArrayAsList(jArr, i11 + i13, i13 + i12);
        }

        public long[] toLongArray() {
            return Arrays.copyOfRange(this.array, this.start, this.end);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb2 = new StringBuilder(size() * 10);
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

        public LongArrayAsList(long[] jArr, int i11, int i12) {
            this.array = jArr;
            this.start = i11;
            this.end = i12;
        }

        @Override // java.util.AbstractList, java.util.List
        public Long get(int i11) {
            AbstractC11267o.m40613n(i11, size());
            return Long.valueOf(this.array[this.start + i11]);
        }

        @Override // java.util.AbstractList, java.util.List
        public Long set(int i11, Long l11) {
            AbstractC11267o.m40613n(i11, size());
            long[] jArr = this.array;
            int i12 = this.start;
            long j11 = jArr[i12 + i11];
            jArr[i12 + i11] = ((Long) AbstractC11267o.m40615p(l11)).longValue();
            return Long.valueOf(j11);
        }
    }

    public static final class LongConverter extends Converter implements Serializable {
        static final LongConverter INSTANCE = new LongConverter();
        private static final long serialVersionUID = 1;

        private LongConverter() {
        }

        private Object readResolve() {
            return INSTANCE;
        }

        public String toString() {
            return "Longs.stringConverter()";
        }

        @Override // com.google.common.base.Converter
        public String doBackward(Long l11) {
            return l11.toString();
        }

        @Override // com.google.common.base.Converter
        public Long doForward(String str) {
            return Long.decode(str);
        }
    }

    /* renamed from: c */
    public static int m41731c(long j11, long j12) {
        if (j11 < j12) {
            return -1;
        }
        return j11 > j12 ? 1 : 0;
    }

    /* renamed from: d */
    public static long m41732d(byte b11, byte b12, byte b13, byte b14, byte b15, byte b16, byte b17, byte b18) {
        return ((b12 & 255) << 48) | ((b11 & 255) << 56) | ((b13 & 255) << 40) | ((b14 & 255) << 32) | ((b15 & 255) << 24) | ((b16 & 255) << 16) | ((b17 & 255) << 8) | (b18 & 255);
    }

    /* renamed from: e */
    public static int m41733e(long j11) {
        return (int) (j11 ^ (j11 >>> 32));
    }

    /* renamed from: f */
    public static int m41734f(long[] jArr, long j11, int i11, int i12) {
        while (i11 < i12) {
            if (jArr[i11] == j11) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* renamed from: g */
    public static int m41735g(long[] jArr, long j11, int i11, int i12) {
        for (int i13 = i12 - 1; i13 >= i11; i13--) {
            if (jArr[i13] == j11) {
                return i13;
            }
        }
        return -1;
    }

    /* renamed from: h */
    public static long[] m41736h(Collection collection) {
        if (collection instanceof LongArrayAsList) {
            return ((LongArrayAsList) collection).toLongArray();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        long[] jArr = new long[length];
        for (int i11 = 0; i11 < length; i11++) {
            jArr[i11] = ((Number) AbstractC11267o.m40615p(array[i11])).longValue();
        }
        return jArr;
    }
}
