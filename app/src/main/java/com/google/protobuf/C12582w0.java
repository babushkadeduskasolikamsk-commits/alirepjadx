package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.w0 */
/* loaded from: classes.dex */
public final class C12582w0 extends AbstractC12534c implements RandomAccess {

    /* renamed from: d */
    public static final C12582w0 f37722d = new C12582w0(new Object[0], 0, false);

    /* renamed from: b */
    public Object[] f37723b;

    /* renamed from: c */
    public int f37724c;

    public C12582w0(Object[] objArr, int i11, boolean z11) {
        super(z11);
        this.f37723b = objArr;
        this.f37724c = i11;
    }

    /* renamed from: d */
    public static Object[] m45720d(int i11) {
        return new Object[i11];
    }

    /* renamed from: f */
    public static C12582w0 m45721f() {
        return f37722d;
    }

    /* renamed from: i */
    private void m45722i(int i11) {
        if (i11 < 0 || i11 >= this.f37724c) {
            throw new IndexOutOfBoundsException(m45723k(i11));
        }
    }

    /* renamed from: k */
    private String m45723k(int i11) {
        return "Index:" + i11 + ", Size:" + this.f37724c;
    }

    @Override // com.google.protobuf.AbstractC12534c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        m45296b();
        int i11 = this.f37724c;
        Object[] objArr = this.f37723b;
        if (i11 == objArr.length) {
            this.f37723b = Arrays.copyOf(objArr, ((i11 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f37723b;
        int i12 = this.f37724c;
        this.f37724c = i12 + 1;
        objArr2[i12] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i11) {
        m45722i(i11);
        return this.f37723b[i11];
    }

    @Override // com.google.protobuf.AbstractC12579v.e
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C12582w0 mo45204a(int i11) {
        if (i11 >= this.f37724c) {
            return new C12582w0(Arrays.copyOf(this.f37723b, i11), this.f37724c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC12534c, java.util.AbstractList, java.util.List
    public Object remove(int i11) {
        m45296b();
        m45722i(i11);
        Object[] objArr = this.f37723b;
        Object obj = objArr[i11];
        if (i11 < this.f37724c - 1) {
            System.arraycopy(objArr, i11 + 1, objArr, i11, (r2 - i11) - 1);
        }
        this.f37724c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i11, Object obj) {
        m45296b();
        m45722i(i11);
        Object[] objArr = this.f37723b;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f37724c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i11, Object obj) {
        int i12;
        m45296b();
        if (i11 >= 0 && i11 <= (i12 = this.f37724c)) {
            Object[] objArr = this.f37723b;
            if (i12 < objArr.length) {
                System.arraycopy(objArr, i11, objArr, i11 + 1, i12 - i11);
            } else {
                Object[] objArrM45720d = m45720d(((i12 * 3) / 2) + 1);
                System.arraycopy(this.f37723b, 0, objArrM45720d, 0, i11);
                System.arraycopy(this.f37723b, i11, objArrM45720d, i11 + 1, this.f37724c - i11);
                this.f37723b = objArrM45720d;
            }
            this.f37723b[i11] = obj;
            this.f37724c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(m45723k(i11));
    }
}
