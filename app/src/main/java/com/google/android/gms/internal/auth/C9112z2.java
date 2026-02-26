package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.auth.z2 */
/* loaded from: classes5.dex */
public final class C9112z2 extends AbstractC9105y0 implements RandomAccess {

    /* renamed from: d */
    public static final C9112z2 f28772d;

    /* renamed from: b */
    public Object[] f28773b;

    /* renamed from: c */
    public int f28774c;

    static {
        C9112z2 c9112z2 = new C9112z2(new Object[0], 0);
        f28772d = c9112z2;
        c9112z2.zzb();
    }

    public C9112z2(Object[] objArr, int i11) {
        this.f28773b = objArr;
        this.f28774c = i11;
    }

    /* renamed from: d */
    public static C9112z2 m34613d() {
        return f28772d;
    }

    /* renamed from: f */
    private final String m34614f(int i11) {
        return "Index:" + i11 + ", Size:" + this.f28774c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        int i12;
        m34604b();
        if (i11 < 0 || i11 > (i12 = this.f28774c)) {
            throw new IndexOutOfBoundsException(m34614f(i11));
        }
        Object[] objArr = this.f28773b;
        if (i12 < objArr.length) {
            System.arraycopy(objArr, i11, objArr, i11 + 1, i12 - i11);
        } else {
            Object[] objArr2 = new Object[((i12 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i11);
            System.arraycopy(this.f28773b, i11, objArr2, i11 + 1, this.f28774c - i11);
            this.f28773b = objArr2;
        }
        this.f28773b[i11] = obj;
        this.f28774c++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        m34615i(i11);
        return this.f28773b[i11];
    }

    /* renamed from: i */
    public final void m34615i(int i11) {
        if (i11 < 0 || i11 >= this.f28774c) {
            throw new IndexOutOfBoundsException(m34614f(i11));
        }
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9096w1
    /* renamed from: n */
    public final /* bridge */ /* synthetic */ InterfaceC9096w1 mo34589n(int i11) {
        if (i11 >= this.f28774c) {
            return new C9112z2(Arrays.copyOf(this.f28773b, i11), this.f28774c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9105y0, java.util.AbstractList, java.util.List
    public final Object remove(int i11) {
        m34604b();
        m34615i(i11);
        Object[] objArr = this.f28773b;
        Object obj = objArr[i11];
        if (i11 < this.f28774c - 1) {
            System.arraycopy(objArr, i11 + 1, objArr, i11, (r2 - i11) - 1);
        }
        this.f28774c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        m34604b();
        m34615i(i11);
        Object[] objArr = this.f28773b;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f28774c;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9105y0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m34604b();
        int i11 = this.f28774c;
        Object[] objArr = this.f28773b;
        if (i11 == objArr.length) {
            this.f28773b = Arrays.copyOf(objArr, ((i11 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f28773b;
        int i12 = this.f28774c;
        this.f28774c = i12 + 1;
        objArr2[i12] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
