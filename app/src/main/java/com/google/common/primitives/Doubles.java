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
import java.util.regex.Pattern;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
public abstract class Doubles extends AbstractC11693a {

    /* renamed from: a */
    public static final Pattern f35648a = m41664c();

    @GwtCompatible
    public static class DoubleArrayAsList extends AbstractList<Double> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final double[] array;
        final int end;
        final int start;

        public DoubleArrayAsList(double[] dArr) {
            this(dArr, 0, dArr.length);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@CheckForNull Object obj) {
            return (obj instanceof Double) && Doubles.m41666e(this.array, ((Double) obj).doubleValue(), this.start, this.end) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@CheckForNull Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DoubleArrayAsList)) {
                return super.equals(obj);
            }
            DoubleArrayAsList doubleArrayAsList = (DoubleArrayAsList) obj;
            int size = size();
            if (doubleArrayAsList.size() != size) {
                return false;
            }
            for (int i11 = 0; i11 < size; i11++) {
                if (this.array[this.start + i11] != doubleArrayAsList.array[doubleArrayAsList.start + i11]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM41665d = 1;
            for (int i11 = this.start; i11 < this.end; i11++) {
                iM41665d = (iM41665d * 31) + Doubles.m41665d(this.array[i11]);
            }
            return iM41665d;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@CheckForNull Object obj) {
            int iM41666e;
            if (!(obj instanceof Double) || (iM41666e = Doubles.m41666e(this.array, ((Double) obj).doubleValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iM41666e - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@CheckForNull Object obj) {
            int iM41668g;
            if (!(obj instanceof Double) || (iM41668g = Doubles.m41668g(this.array, ((Double) obj).doubleValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iM41668g - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.end - this.start;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Double> subList(int i11, int i12) {
            AbstractC11267o.m40619t(i11, i12, size());
            if (i11 == i12) {
                return Collections.EMPTY_LIST;
            }
            double[] dArr = this.array;
            int i13 = this.start;
            return new DoubleArrayAsList(dArr, i11 + i13, i13 + i12);
        }

        public double[] toDoubleArray() {
            return Arrays.copyOfRange(this.array, this.start, this.end);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb2 = new StringBuilder(size() * 12);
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

        public DoubleArrayAsList(double[] dArr, int i11, int i12) {
            this.array = dArr;
            this.start = i11;
            this.end = i12;
        }

        @Override // java.util.AbstractList, java.util.List
        public Double get(int i11) {
            AbstractC11267o.m40613n(i11, size());
            return Double.valueOf(this.array[this.start + i11]);
        }

        @Override // java.util.AbstractList, java.util.List
        public Double set(int i11, Double d11) {
            AbstractC11267o.m40613n(i11, size());
            double[] dArr = this.array;
            int i12 = this.start;
            double d12 = dArr[i12 + i11];
            dArr[i12 + i11] = ((Double) AbstractC11267o.m40615p(d11)).doubleValue();
            return Double.valueOf(d12);
        }
    }

    public static final class DoubleConverter extends Converter implements Serializable {
        static final DoubleConverter INSTANCE = new DoubleConverter();
        private static final long serialVersionUID = 1;

        private DoubleConverter() {
        }

        private Object readResolve() {
            return INSTANCE;
        }

        public String toString() {
            return "Doubles.stringConverter()";
        }

        @Override // com.google.common.base.Converter
        public String doBackward(Double d11) {
            return d11.toString();
        }

        @Override // com.google.common.base.Converter
        public Double doForward(String str) {
            return Double.valueOf(str);
        }
    }

    public enum LexicographicalComparator implements Comparator<double[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Doubles.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(double[] dArr, double[] dArr2) {
            int iMin = Math.min(dArr.length, dArr2.length);
            for (int i11 = 0; i11 < iMin; i11++) {
                int iCompare = Double.compare(dArr[i11], dArr2[i11]);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return dArr.length - dArr2.length;
        }
    }

    /* renamed from: c */
    public static Pattern m41664c() {
        String strConcat = "(?:\\d+#(?:\\.\\d*#)?|\\.\\d+#)".concat("(?:[eE][+-]?\\d+#)?[fFdD]?");
        StringBuilder sb2 = new StringBuilder("(?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)".length() + 25);
        sb2.append("0[xX]");
        sb2.append("(?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)");
        sb2.append("[pP][+-]?\\d+#[fFdD]?");
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder(String.valueOf(strConcat).length() + 23 + String.valueOf(string).length());
        sb3.append("[+-]?(?:NaN|Infinity|");
        sb3.append(strConcat);
        sb3.append("|");
        sb3.append(string);
        sb3.append(")");
        return Pattern.compile(sb3.toString().replace("#", "+"));
    }

    /* renamed from: d */
    public static int m41665d(double d11) {
        return Double.valueOf(d11).hashCode();
    }

    /* renamed from: e */
    public static int m41666e(double[] dArr, double d11, int i11, int i12) {
        while (i11 < i12) {
            if (dArr[i11] == d11) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* renamed from: f */
    public static boolean m41667f(double d11) {
        return Double.NEGATIVE_INFINITY < d11 && d11 < Double.POSITIVE_INFINITY;
    }

    /* renamed from: g */
    public static int m41668g(double[] dArr, double d11, int i11, int i12) {
        for (int i13 = i12 - 1; i13 >= i11; i13--) {
            if (dArr[i13] == d11) {
                return i13;
            }
        }
        return -1;
    }

    /* renamed from: h */
    public static double[] m41669h(Collection collection) {
        if (collection instanceof DoubleArrayAsList) {
            return ((DoubleArrayAsList) collection).toDoubleArray();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        double[] dArr = new double[length];
        for (int i11 = 0; i11 < length; i11++) {
            dArr[i11] = ((Number) AbstractC11267o.m40615p(array[i11])).doubleValue();
        }
        return dArr;
    }
}
