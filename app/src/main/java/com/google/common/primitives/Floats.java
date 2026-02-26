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
public abstract class Floats extends AbstractC11694b {

    @GwtCompatible
    public static class FloatArrayAsList extends AbstractList<Float> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final float[] array;
        final int end;
        final int start;

        public FloatArrayAsList(float[] fArr) {
            this(fArr, 0, fArr.length);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@CheckForNull Object obj) {
            return (obj instanceof Float) && Floats.m41673d(this.array, ((Float) obj).floatValue(), this.start, this.end) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@CheckForNull Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FloatArrayAsList)) {
                return super.equals(obj);
            }
            FloatArrayAsList floatArrayAsList = (FloatArrayAsList) obj;
            int size = size();
            if (floatArrayAsList.size() != size) {
                return false;
            }
            for (int i11 = 0; i11 < size; i11++) {
                if (this.array[this.start + i11] != floatArrayAsList.array[floatArrayAsList.start + i11]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM41672c = 1;
            for (int i11 = this.start; i11 < this.end; i11++) {
                iM41672c = (iM41672c * 31) + Floats.m41672c(this.array[i11]);
            }
            return iM41672c;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@CheckForNull Object obj) {
            int iM41673d;
            if (!(obj instanceof Float) || (iM41673d = Floats.m41673d(this.array, ((Float) obj).floatValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iM41673d - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@CheckForNull Object obj) {
            int iM41674e;
            if (!(obj instanceof Float) || (iM41674e = Floats.m41674e(this.array, ((Float) obj).floatValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iM41674e - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.end - this.start;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Float> subList(int i11, int i12) {
            AbstractC11267o.m40619t(i11, i12, size());
            if (i11 == i12) {
                return Collections.EMPTY_LIST;
            }
            float[] fArr = this.array;
            int i13 = this.start;
            return new FloatArrayAsList(fArr, i11 + i13, i13 + i12);
        }

        public float[] toFloatArray() {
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

        public FloatArrayAsList(float[] fArr, int i11, int i12) {
            this.array = fArr;
            this.start = i11;
            this.end = i12;
        }

        @Override // java.util.AbstractList, java.util.List
        public Float get(int i11) {
            AbstractC11267o.m40613n(i11, size());
            return Float.valueOf(this.array[this.start + i11]);
        }

        @Override // java.util.AbstractList, java.util.List
        public Float set(int i11, Float f11) {
            AbstractC11267o.m40613n(i11, size());
            float[] fArr = this.array;
            int i12 = this.start;
            float f12 = fArr[i12 + i11];
            fArr[i12 + i11] = ((Float) AbstractC11267o.m40615p(f11)).floatValue();
            return Float.valueOf(f12);
        }
    }

    public static final class FloatConverter extends Converter implements Serializable {
        static final FloatConverter INSTANCE = new FloatConverter();
        private static final long serialVersionUID = 1;

        private FloatConverter() {
        }

        private Object readResolve() {
            return INSTANCE;
        }

        public String toString() {
            return "Floats.stringConverter()";
        }

        @Override // com.google.common.base.Converter
        public String doBackward(Float f11) {
            return f11.toString();
        }

        @Override // com.google.common.base.Converter
        public Float doForward(String str) {
            return Float.valueOf(str);
        }
    }

    public enum LexicographicalComparator implements Comparator<float[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Floats.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(float[] fArr, float[] fArr2) {
            int iMin = Math.min(fArr.length, fArr2.length);
            for (int i11 = 0; i11 < iMin; i11++) {
                int iCompare = Float.compare(fArr[i11], fArr2[i11]);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return fArr.length - fArr2.length;
        }
    }

    /* renamed from: c */
    public static int m41672c(float f11) {
        return Float.valueOf(f11).hashCode();
    }

    /* renamed from: d */
    public static int m41673d(float[] fArr, float f11, int i11, int i12) {
        while (i11 < i12) {
            if (fArr[i11] == f11) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* renamed from: e */
    public static int m41674e(float[] fArr, float f11, int i11, int i12) {
        for (int i13 = i12 - 1; i13 >= i11; i13--) {
            if (fArr[i13] == f11) {
                return i13;
            }
        }
        return -1;
    }
}
