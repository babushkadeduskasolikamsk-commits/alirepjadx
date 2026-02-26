package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.measurement.za */
/* loaded from: classes5.dex */
public final class C9640za extends AbstractC9372j9 implements RandomAccess, InterfaceC9543ta, InterfaceC9527sb {

    /* renamed from: d */
    public static final long[] f29487d;

    /* renamed from: e */
    public static final C9640za f29488e;

    /* renamed from: b */
    public long[] f29489b;

    /* renamed from: c */
    public int f29490c;

    static {
        long[] jArr = new long[0];
        f29487d = jArr;
        f29488e = new C9640za(jArr, 0, false);
    }

    public C9640za(long[] jArr, int i11, boolean z11) {
        super(z11);
        this.f29489b = jArr;
        this.f29490c = i11;
    }

    /* renamed from: d */
    public static C9640za m36243d() {
        return f29488e;
    }

    /* renamed from: k */
    public static int m36244k(int i11) {
        return Math.max(((i11 * 3) / 2) + 1, 10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i11, Object obj) {
        int i12;
        long jLongValue = ((Long) obj).longValue();
        m35059b();
        if (i11 < 0 || i11 > (i12 = this.f29490c)) {
            throw new IndexOutOfBoundsException(m36248o(i11));
        }
        int i13 = i11 + 1;
        long[] jArr = this.f29489b;
        int length = jArr.length;
        if (i12 < length) {
            System.arraycopy(jArr, i11, jArr, i13, i12 - i11);
        } else {
            long[] jArr2 = new long[m36244k(length)];
            System.arraycopy(this.f29489b, 0, jArr2, 0, i11);
            System.arraycopy(this.f29489b, i11, jArr2, i13, this.f29490c - i11);
            this.f29489b = jArr2;
        }
        this.f29489b[i11] = jLongValue;
        this.f29490c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9372j9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m35059b();
        Charset charset = AbstractC9576va.f29355a;
        collection.getClass();
        if (!(collection instanceof C9640za)) {
            return super.addAll(collection);
        }
        C9640za c9640za = (C9640za) collection;
        int i11 = c9640za.f29490c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f29490c;
        if (Integer.MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        long[] jArr = this.f29489b;
        if (i13 > jArr.length) {
            this.f29489b = Arrays.copyOf(jArr, i13);
        }
        System.arraycopy(c9640za.f29489b, 0, this.f29489b, this.f29490c, c9640za.f29490c);
        this.f29490c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9543ta
    /* renamed from: c0 */
    public final long mo35605c0(int i11) {
        m36247l(i11);
        return this.f29489b[i11];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9372j9, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9640za)) {
            return super.equals(obj);
        }
        C9640za c9640za = (C9640za) obj;
        if (this.f29490c != c9640za.f29490c) {
            return false;
        }
        long[] jArr = c9640za.f29489b;
        for (int i11 = 0; i11 < this.f29490c; i11++) {
            if (this.f29489b[i11] != jArr[i11]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public final void m36245f(long j11) {
        m35059b();
        int i11 = this.f29490c;
        int length = this.f29489b.length;
        if (i11 == length) {
            long[] jArr = new long[m36244k(length)];
            System.arraycopy(this.f29489b, 0, jArr, 0, this.f29490c);
            this.f29489b = jArr;
        }
        long[] jArr2 = this.f29489b;
        int i12 = this.f29490c;
        this.f29490c = i12 + 1;
        jArr2[i12] = j11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i11) {
        m36247l(i11);
        return Long.valueOf(this.f29489b[i11]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9372j9, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i11 = 1;
        for (int i12 = 0; i12 < this.f29490c; i12++) {
            long j11 = this.f29489b[i12];
            Charset charset = AbstractC9576va.f29355a;
            i11 = (i11 * 31) + ((int) (j11 ^ (j11 >>> 32)));
        }
        return i11;
    }

    /* renamed from: i */
    public final void m36246i(int i11) {
        int length = this.f29489b.length;
        if (i11 <= length) {
            return;
        }
        if (length == 0) {
            this.f29489b = new long[Math.max(i11, 10)];
            return;
        }
        while (length < i11) {
            length = m36244k(length);
        }
        this.f29489b = Arrays.copyOf(this.f29489b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i11 = this.f29490c;
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f29489b[i12] == jLongValue) {
                return i12;
            }
        }
        return -1;
    }

    /* renamed from: l */
    public final void m36247l(int i11) {
        if (i11 < 0 || i11 >= this.f29490c) {
            throw new IndexOutOfBoundsException(m36248o(i11));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9560ua
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9543ta mo35401F0(int i11) {
        if (i11 >= this.f29490c) {
            return new C9640za(i11 == 0 ? f29487d : Arrays.copyOf(this.f29489b, i11), this.f29490c, true);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: o */
    public final String m36248o(int i11) {
        return C9406l9.m35146a(this.f29490c, i11, (byte) 13, "Index:", ", Size:");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9372j9, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i11) {
        m35059b();
        m36247l(i11);
        long[] jArr = this.f29489b;
        long j11 = jArr[i11];
        if (i11 < this.f29490c - 1) {
            System.arraycopy(jArr, i11 + 1, jArr, i11, (r3 - i11) - 1);
        }
        this.f29490c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i11, int i12) {
        m35059b();
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f29489b;
        System.arraycopy(jArr, i12, jArr, i11, this.f29490c - i12);
        this.f29490c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i11, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m35059b();
        m36247l(i11);
        long[] jArr = this.f29489b;
        long j11 = jArr[i11];
        jArr[i11] = jLongValue;
        return Long.valueOf(j11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29490c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m36245f(((Long) obj).longValue());
        return true;
    }
}
