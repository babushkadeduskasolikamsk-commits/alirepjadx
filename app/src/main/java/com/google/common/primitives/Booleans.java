package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.AbstractC11267o;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
public abstract class Booleans {

    @GwtCompatible
    public static class BooleanArrayAsList extends AbstractList<Boolean> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final boolean[] array;
        final int end;
        final int start;

        public BooleanArrayAsList(boolean[] zArr) {
            this(zArr, 0, zArr.length);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@CheckForNull Object obj) {
            return (obj instanceof Boolean) && Booleans.m41649e(this.array, ((Boolean) obj).booleanValue(), this.start, this.end) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@CheckForNull Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BooleanArrayAsList)) {
                return super.equals(obj);
            }
            BooleanArrayAsList booleanArrayAsList = (BooleanArrayAsList) obj;
            int size = size();
            if (booleanArrayAsList.size() != size) {
                return false;
            }
            for (int i11 = 0; i11 < size; i11++) {
                if (this.array[this.start + i11] != booleanArrayAsList.array[booleanArrayAsList.start + i11]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM41648d = 1;
            for (int i11 = this.start; i11 < this.end; i11++) {
                iM41648d = (iM41648d * 31) + Booleans.m41648d(this.array[i11]);
            }
            return iM41648d;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@CheckForNull Object obj) {
            int iM41649e;
            if (!(obj instanceof Boolean) || (iM41649e = Booleans.m41649e(this.array, ((Boolean) obj).booleanValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iM41649e - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@CheckForNull Object obj) {
            int iM41650f;
            if (!(obj instanceof Boolean) || (iM41650f = Booleans.m41650f(this.array, ((Boolean) obj).booleanValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iM41650f - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.end - this.start;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Boolean> subList(int i11, int i12) {
            AbstractC11267o.m40619t(i11, i12, size());
            if (i11 == i12) {
                return Collections.EMPTY_LIST;
            }
            boolean[] zArr = this.array;
            int i13 = this.start;
            return new BooleanArrayAsList(zArr, i11 + i13, i13 + i12);
        }

        public boolean[] toBooleanArray() {
            return Arrays.copyOfRange(this.array, this.start, this.end);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb2 = new StringBuilder(size() * 7);
            sb2.append(this.array[this.start] ? "[true" : "[false");
            int i11 = this.start;
            while (true) {
                i11++;
                if (i11 >= this.end) {
                    sb2.append(']');
                    return sb2.toString();
                }
                sb2.append(this.array[i11] ? ", true" : ", false");
            }
        }

        public BooleanArrayAsList(boolean[] zArr, int i11, int i12) {
            this.array = zArr;
            this.start = i11;
            this.end = i12;
        }

        @Override // java.util.AbstractList, java.util.List
        public Boolean get(int i11) {
            AbstractC11267o.m40613n(i11, size());
            return Boolean.valueOf(this.array[this.start + i11]);
        }

        @Override // java.util.AbstractList, java.util.List
        public Boolean set(int i11, Boolean bool) {
            AbstractC11267o.m40613n(i11, size());
            boolean[] zArr = this.array;
            int i12 = this.start;
            boolean z11 = zArr[i12 + i11];
            zArr[i12 + i11] = ((Boolean) AbstractC11267o.m40615p(bool)).booleanValue();
            return Boolean.valueOf(z11);
        }
    }

    public enum BooleanComparator implements Comparator<Boolean> {
        TRUE_FIRST(1, "Booleans.trueFirst()"),
        FALSE_FIRST(-1, "Booleans.falseFirst()");

        private final String toString;
        private final int trueValue;

        BooleanComparator(int i11, String str) {
            this.trueValue = i11;
            this.toString = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.toString;
        }

        @Override // java.util.Comparator
        public int compare(Boolean bool, Boolean bool2) {
            return (bool2.booleanValue() ? this.trueValue : 0) - (bool.booleanValue() ? this.trueValue : 0);
        }
    }

    public enum LexicographicalComparator implements Comparator<boolean[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Booleans.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(boolean[] zArr, boolean[] zArr2) {
            int iMin = Math.min(zArr.length, zArr2.length);
            for (int i11 = 0; i11 < iMin; i11++) {
                int iM41647c = Booleans.m41647c(zArr[i11], zArr2[i11]);
                if (iM41647c != 0) {
                    return iM41647c;
                }
            }
            return zArr.length - zArr2.length;
        }
    }

    /* renamed from: c */
    public static int m41647c(boolean z11, boolean z12) {
        if (z11 == z12) {
            return 0;
        }
        return z11 ? 1 : -1;
    }

    /* renamed from: d */
    public static int m41648d(boolean z11) {
        return z11 ? 1231 : 1237;
    }

    /* renamed from: e */
    public static int m41649e(boolean[] zArr, boolean z11, int i11, int i12) {
        while (i11 < i12) {
            if (zArr[i11] == z11) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* renamed from: f */
    public static int m41650f(boolean[] zArr, boolean z11, int i11, int i12) {
        for (int i13 = i12 - 1; i13 >= i11; i13--) {
            if (zArr[i13] == z11) {
                return i13;
            }
        }
        return -1;
    }
}
