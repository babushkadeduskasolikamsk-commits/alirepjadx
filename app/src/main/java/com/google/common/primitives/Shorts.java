package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.Converter;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
public abstract class Shorts extends AbstractC11697e {

    public enum LexicographicalComparator implements Comparator<short[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Shorts.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(short[] sArr, short[] sArr2) {
            int iMin = Math.min(sArr.length, sArr2.length);
            for (int i11 = 0; i11 < iMin; i11++) {
                int iM41739c = Shorts.m41739c(sArr[i11], sArr2[i11]);
                if (iM41739c != 0) {
                    return iM41739c;
                }
            }
            return sArr.length - sArr2.length;
        }
    }

    @GwtCompatible
    public static class ShortArrayAsList extends AbstractList<Short> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final short[] array;
        final int end;
        final int start;

        public ShortArrayAsList(short[] sArr) {
            this(sArr, 0, sArr.length);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@CheckForNull Object obj) {
            return (obj instanceof Short) && Shorts.m41741e(this.array, ((Short) obj).shortValue(), this.start, this.end) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@CheckForNull Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ShortArrayAsList)) {
                return super.equals(obj);
            }
            ShortArrayAsList shortArrayAsList = (ShortArrayAsList) obj;
            int size = size();
            if (shortArrayAsList.size() != size) {
                return false;
            }
            for (int i11 = 0; i11 < size; i11++) {
                if (this.array[this.start + i11] != shortArrayAsList.array[shortArrayAsList.start + i11]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM41740d = 1;
            for (int i11 = this.start; i11 < this.end; i11++) {
                iM41740d = (iM41740d * 31) + Shorts.m41740d(this.array[i11]);
            }
            return iM41740d;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@CheckForNull Object obj) {
            int iM41741e;
            if (!(obj instanceof Short) || (iM41741e = Shorts.m41741e(this.array, ((Short) obj).shortValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iM41741e - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@CheckForNull Object obj) {
            int iM41742f;
            if (!(obj instanceof Short) || (iM41742f = Shorts.m41742f(this.array, ((Short) obj).shortValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iM41742f - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.end - this.start;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Short> subList(int i11, int i12) {
            AbstractC11267o.m40619t(i11, i12, size());
            if (i11 == i12) {
                return Collections.EMPTY_LIST;
            }
            short[] sArr = this.array;
            int i13 = this.start;
            return new ShortArrayAsList(sArr, i11 + i13, i13 + i12);
        }

        public short[] toShortArray() {
            return Arrays.copyOfRange(this.array, this.start, this.end);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb2 = new StringBuilder(size() * 6);
            sb2.append('[');
            sb2.append((int) this.array[this.start]);
            int i11 = this.start;
            while (true) {
                i11++;
                if (i11 >= this.end) {
                    sb2.append(']');
                    return sb2.toString();
                }
                sb2.append(AVFSCacheConstants.COMMA_SEP);
                sb2.append((int) this.array[i11]);
            }
        }

        public ShortArrayAsList(short[] sArr, int i11, int i12) {
            this.array = sArr;
            this.start = i11;
            this.end = i12;
        }

        @Override // java.util.AbstractList, java.util.List
        public Short get(int i11) {
            AbstractC11267o.m40613n(i11, size());
            return Short.valueOf(this.array[this.start + i11]);
        }

        @Override // java.util.AbstractList, java.util.List
        public Short set(int i11, Short sh2) {
            AbstractC11267o.m40613n(i11, size());
            short[] sArr = this.array;
            int i12 = this.start;
            short s11 = sArr[i12 + i11];
            sArr[i12 + i11] = ((Short) AbstractC11267o.m40615p(sh2)).shortValue();
            return Short.valueOf(s11);
        }
    }

    public static final class ShortConverter extends Converter implements Serializable {
        static final ShortConverter INSTANCE = new ShortConverter();
        private static final long serialVersionUID = 1;

        private ShortConverter() {
        }

        private Object readResolve() {
            return INSTANCE;
        }

        public String toString() {
            return "Shorts.stringConverter()";
        }

        @Override // com.google.common.base.Converter
        public String doBackward(Short sh2) {
            return sh2.toString();
        }

        @Override // com.google.common.base.Converter
        public Short doForward(String str) {
            return Short.decode(str);
        }
    }

    /* renamed from: c */
    public static int m41739c(short s11, short s12) {
        return s11 - s12;
    }

    /* renamed from: d */
    public static int m41740d(short s11) {
        return s11;
    }

    /* renamed from: e */
    public static int m41741e(short[] sArr, short s11, int i11, int i12) {
        while (i11 < i12) {
            if (sArr[i11] == s11) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* renamed from: f */
    public static int m41742f(short[] sArr, short s11, int i11, int i12) {
        for (int i13 = i12 - 1; i13 >= i11; i13--) {
            if (sArr[i13] == s11) {
                return i13;
            }
        }
        return -1;
    }
}
