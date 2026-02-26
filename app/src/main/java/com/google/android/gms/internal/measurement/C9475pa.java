package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.measurement.pa */
/* loaded from: classes5.dex */
public final class C9475pa extends AbstractC9372j9 implements RandomAccess, InterfaceC9526sa, InterfaceC9527sb {

    /* renamed from: d */
    public static final int[] f29252d;

    /* renamed from: e */
    public static final C9475pa f29253e;

    /* renamed from: b */
    public int[] f29254b;

    /* renamed from: c */
    public int f29255c;

    static {
        int[] iArr = new int[0];
        f29252d = iArr;
        f29253e = new C9475pa(iArr, 0, false);
    }

    public C9475pa(int[] iArr, int i11, boolean z11) {
        super(z11);
        this.f29254b = iArr;
        this.f29255c = i11;
    }

    /* renamed from: d */
    public static C9475pa m35398d() {
        return f29253e;
    }

    /* renamed from: l */
    public static int m35399l(int i11) {
        return Math.max(((i11 * 3) / 2) + 1, 10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9560ua
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9526sa mo35401F0(int i11) {
        if (i11 >= this.f29255c) {
            return new C9475pa(i11 == 0 ? f29252d : Arrays.copyOf(this.f29254b, i11), this.f29255c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i11, Object obj) {
        int i12;
        int iIntValue = ((Integer) obj).intValue();
        m35059b();
        if (i11 < 0 || i11 > (i12 = this.f29255c)) {
            throw new IndexOutOfBoundsException(m35406p(i11));
        }
        int i13 = i11 + 1;
        int[] iArr = this.f29254b;
        int length = iArr.length;
        if (i12 < length) {
            System.arraycopy(iArr, i11, iArr, i13, i12 - i11);
        } else {
            int[] iArr2 = new int[m35399l(length)];
            System.arraycopy(this.f29254b, 0, iArr2, 0, i11);
            System.arraycopy(this.f29254b, i11, iArr2, i13, this.f29255c - i11);
            this.f29254b = iArr2;
        }
        this.f29254b[i11] = iIntValue;
        this.f29255c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9372j9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m35059b();
        Charset charset = AbstractC9576va.f29355a;
        collection.getClass();
        if (!(collection instanceof C9475pa)) {
            return super.addAll(collection);
        }
        C9475pa c9475pa = (C9475pa) collection;
        int i11 = c9475pa.f29255c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f29255c;
        if (Integer.MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        int[] iArr = this.f29254b;
        if (i13 > iArr.length) {
            this.f29254b = Arrays.copyOf(iArr, i13);
        }
        System.arraycopy(c9475pa.f29254b, 0, this.f29254b, this.f29255c, c9475pa.f29255c);
        this.f29255c = i13;
        ((AbstractList) this).modCount++;
        return true;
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
        if (!(obj instanceof C9475pa)) {
            return super.equals(obj);
        }
        C9475pa c9475pa = (C9475pa) obj;
        if (this.f29255c != c9475pa.f29255c) {
            return false;
        }
        int[] iArr = c9475pa.f29254b;
        for (int i11 = 0; i11 < this.f29255c; i11++) {
            if (this.f29254b[i11] != iArr[i11]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public final int m35402f(int i11) {
        m35405o(i11);
        return this.f29254b[i11];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i11) {
        m35405o(i11);
        return Integer.valueOf(this.f29254b[i11]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9372j9, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i11 = 1;
        for (int i12 = 0; i12 < this.f29255c; i12++) {
            i11 = (i11 * 31) + this.f29254b[i12];
        }
        return i11;
    }

    /* renamed from: i */
    public final void m35403i(int i11) {
        m35059b();
        int i12 = this.f29255c;
        int length = this.f29254b.length;
        if (i12 == length) {
            int[] iArr = new int[m35399l(length)];
            System.arraycopy(this.f29254b, 0, iArr, 0, this.f29255c);
            this.f29254b = iArr;
        }
        int[] iArr2 = this.f29254b;
        int i13 = this.f29255c;
        this.f29255c = i13 + 1;
        iArr2[i13] = i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i11 = this.f29255c;
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f29254b[i12] == iIntValue) {
                return i12;
            }
        }
        return -1;
    }

    /* renamed from: k */
    public final void m35404k(int i11) {
        int length = this.f29254b.length;
        if (i11 <= length) {
            return;
        }
        if (length == 0) {
            this.f29254b = new int[Math.max(i11, 10)];
            return;
        }
        while (length < i11) {
            length = m35399l(length);
        }
        this.f29254b = Arrays.copyOf(this.f29254b, length);
    }

    /* renamed from: o */
    public final void m35405o(int i11) {
        if (i11 < 0 || i11 >= this.f29255c) {
            throw new IndexOutOfBoundsException(m35406p(i11));
        }
    }

    /* renamed from: p */
    public final String m35406p(int i11) {
        return C9406l9.m35146a(this.f29255c, i11, (byte) 13, "Index:", ", Size:");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9372j9, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i11) {
        m35059b();
        m35405o(i11);
        int[] iArr = this.f29254b;
        int i12 = iArr[i11];
        if (i11 < this.f29255c - 1) {
            System.arraycopy(iArr, i11 + 1, iArr, i11, (r2 - i11) - 1);
        }
        this.f29255c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i12);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i11, int i12) {
        m35059b();
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f29254b;
        System.arraycopy(iArr, i12, iArr, i11, this.f29255c - i12);
        this.f29255c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i11, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m35059b();
        m35405o(i11);
        int[] iArr = this.f29254b;
        int i12 = iArr[i11];
        iArr[i11] = iIntValue;
        return Integer.valueOf(i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29255c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m35403i(((Integer) obj).intValue());
        return true;
    }
}
