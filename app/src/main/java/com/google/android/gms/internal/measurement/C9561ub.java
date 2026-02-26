package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.measurement.ub */
/* loaded from: classes5.dex */
public final class C9561ub extends AbstractC9372j9 implements RandomAccess {

    /* renamed from: d */
    public static final Object[] f29343d;

    /* renamed from: e */
    public static final C9561ub f29344e;

    /* renamed from: b */
    public Object[] f29345b;

    /* renamed from: c */
    public int f29346c;

    static {
        Object[] objArr = new Object[0];
        f29343d = objArr;
        f29344e = new C9561ub(objArr, 0, false);
    }

    public C9561ub(Object[] objArr, int i11, boolean z11) {
        super(z11);
        this.f29345b = objArr;
        this.f29346c = i11;
    }

    /* renamed from: d */
    public static C9561ub m35638d() {
        return f29344e;
    }

    /* renamed from: i */
    private static int m35639i(int i11) {
        return Math.max(((i11 * 3) / 2) + 1, 10);
    }

    /* renamed from: k */
    private final void m35640k(int i11) {
        if (i11 < 0 || i11 >= this.f29346c) {
            throw new IndexOutOfBoundsException(m35642l(i11));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9560ua
    /* renamed from: F0 */
    public final /* bridge */ /* synthetic */ InterfaceC9560ua mo35401F0(int i11) {
        if (i11 >= this.f29346c) {
            return new C9561ub(i11 == 0 ? f29343d : Arrays.copyOf(this.f29345b, i11), this.f29346c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        int i12;
        m35059b();
        if (i11 < 0 || i11 > (i12 = this.f29346c)) {
            throw new IndexOutOfBoundsException(m35642l(i11));
        }
        int i13 = i11 + 1;
        Object[] objArr = this.f29345b;
        int length = objArr.length;
        if (i12 < length) {
            System.arraycopy(objArr, i11, objArr, i13, i12 - i11);
        } else {
            Object[] objArr2 = new Object[m35639i(length)];
            System.arraycopy(this.f29345b, 0, objArr2, 0, i11);
            System.arraycopy(this.f29345b, i11, objArr2, i13, this.f29346c - i11);
            this.f29345b = objArr2;
        }
        this.f29345b[i11] = obj;
        this.f29346c++;
        ((AbstractList) this).modCount++;
    }

    /* renamed from: f */
    public final void m35641f(int i11) {
        int length = this.f29345b.length;
        if (i11 <= length) {
            return;
        }
        if (length == 0) {
            this.f29345b = new Object[Math.max(i11, 10)];
            return;
        }
        while (length < i11) {
            length = m35639i(length);
        }
        this.f29345b = Arrays.copyOf(this.f29345b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        m35640k(i11);
        return this.f29345b[i11];
    }

    /* renamed from: l */
    public final String m35642l(int i11) {
        return C9406l9.m35146a(this.f29346c, i11, (byte) 13, "Index:", ", Size:");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9372j9, java.util.AbstractList, java.util.List
    public final Object remove(int i11) {
        m35059b();
        m35640k(i11);
        Object[] objArr = this.f29345b;
        Object obj = objArr[i11];
        if (i11 < this.f29346c - 1) {
            System.arraycopy(objArr, i11 + 1, objArr, i11, (r2 - i11) - 1);
        }
        this.f29346c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        m35059b();
        m35640k(i11);
        Object[] objArr = this.f29345b;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29346c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m35059b();
        int i11 = this.f29346c;
        int length = this.f29345b.length;
        if (i11 == length) {
            this.f29345b = Arrays.copyOf(this.f29345b, m35639i(length));
        }
        Object[] objArr = this.f29345b;
        int i12 = this.f29346c;
        this.f29346c = i12 + 1;
        objArr[i12] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
