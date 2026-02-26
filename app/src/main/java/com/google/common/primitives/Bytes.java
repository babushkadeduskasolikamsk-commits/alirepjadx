package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.AbstractC11267o;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
public abstract class Bytes {

    @GwtCompatible
    public static class ByteArrayAsList extends AbstractList<Byte> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final byte[] array;
        final int end;
        final int start;

        public ByteArrayAsList(byte[] bArr) {
            this(bArr, 0, bArr.length);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@CheckForNull Object obj) {
            return (obj instanceof Byte) && Bytes.m41654d(this.array, ((Byte) obj).byteValue(), this.start, this.end) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@CheckForNull Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ByteArrayAsList)) {
                return super.equals(obj);
            }
            ByteArrayAsList byteArrayAsList = (ByteArrayAsList) obj;
            int size = size();
            if (byteArrayAsList.size() != size) {
                return false;
            }
            for (int i11 = 0; i11 < size; i11++) {
                if (this.array[this.start + i11] != byteArrayAsList.array[byteArrayAsList.start + i11]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM41653c = 1;
            for (int i11 = this.start; i11 < this.end; i11++) {
                iM41653c = (iM41653c * 31) + Bytes.m41653c(this.array[i11]);
            }
            return iM41653c;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@CheckForNull Object obj) {
            int iM41654d;
            if (!(obj instanceof Byte) || (iM41654d = Bytes.m41654d(this.array, ((Byte) obj).byteValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iM41654d - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@CheckForNull Object obj) {
            int iM41655e;
            if (!(obj instanceof Byte) || (iM41655e = Bytes.m41655e(this.array, ((Byte) obj).byteValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iM41655e - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.end - this.start;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Byte> subList(int i11, int i12) {
            AbstractC11267o.m40619t(i11, i12, size());
            if (i11 == i12) {
                return Collections.EMPTY_LIST;
            }
            byte[] bArr = this.array;
            int i13 = this.start;
            return new ByteArrayAsList(bArr, i11 + i13, i13 + i12);
        }

        public byte[] toByteArray() {
            return Arrays.copyOfRange(this.array, this.start, this.end);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb2 = new StringBuilder(size() * 5);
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

        public ByteArrayAsList(byte[] bArr, int i11, int i12) {
            this.array = bArr;
            this.start = i11;
            this.end = i12;
        }

        @Override // java.util.AbstractList, java.util.List
        public Byte get(int i11) {
            AbstractC11267o.m40613n(i11, size());
            return Byte.valueOf(this.array[this.start + i11]);
        }

        @Override // java.util.AbstractList, java.util.List
        public Byte set(int i11, Byte b11) {
            AbstractC11267o.m40613n(i11, size());
            byte[] bArr = this.array;
            int i12 = this.start;
            byte b12 = bArr[i12 + i11];
            bArr[i12 + i11] = ((Byte) AbstractC11267o.m40615p(b11)).byteValue();
            return Byte.valueOf(b12);
        }
    }

    /* renamed from: c */
    public static int m41653c(byte b11) {
        return b11;
    }

    /* renamed from: d */
    public static int m41654d(byte[] bArr, byte b11, int i11, int i12) {
        while (i11 < i12) {
            if (bArr[i11] == b11) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* renamed from: e */
    public static int m41655e(byte[] bArr, byte b11, int i11, int i12) {
        for (int i13 = i12 - 1; i13 >= i11; i13--) {
            if (bArr[i13] == b11) {
                return i13;
            }
        }
        return -1;
    }
}
