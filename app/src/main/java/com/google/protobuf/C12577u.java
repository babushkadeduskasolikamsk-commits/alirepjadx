package com.google.protobuf;

import com.google.protobuf.AbstractC12579v;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.u */
/* loaded from: classes.dex */
public final class C12577u extends AbstractC12534c implements AbstractC12579v.d, RandomAccess, InterfaceC12578u0 {

    /* renamed from: d */
    public static final C12577u f37710d = new C12577u(new int[0], 0, false);

    /* renamed from: b */
    public int[] f37711b;

    /* renamed from: c */
    public int f37712c;

    public C12577u(int[] iArr, int i11, boolean z11) {
        super(z11);
        this.f37711b = iArr;
        this.f37712c = i11;
    }

    /* renamed from: k */
    public static C12577u m45696k() {
        return f37710d;
    }

    /* renamed from: l */
    private void m45697l(int i11) {
        if (i11 < 0 || i11 >= this.f37712c) {
            throw new IndexOutOfBoundsException(m45698p(i11));
        }
    }

    /* renamed from: p */
    private String m45698p(int i11) {
        return "Index:" + i11 + ", Size:" + this.f37712c;
    }

    @Override // com.google.protobuf.AbstractC12579v.d
    /* renamed from: Z0 */
    public void mo45699Z0(int i11) {
        m45296b();
        int i12 = this.f37712c;
        int[] iArr = this.f37711b;
        if (i12 == iArr.length) {
            int[] iArr2 = new int[((i12 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i12);
            this.f37711b = iArr2;
        }
        int[] iArr3 = this.f37711b;
        int i13 = this.f37712c;
        this.f37712c = i13 + 1;
        iArr3[i13] = i11;
    }

    @Override // com.google.protobuf.AbstractC12534c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        m45296b();
        AbstractC12579v.m45707a(collection);
        if (!(collection instanceof C12577u)) {
            return super.addAll(collection);
        }
        C12577u c12577u = (C12577u) collection;
        int i11 = c12577u.f37712c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f37712c;
        if (Integer.MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        int[] iArr = this.f37711b;
        if (i13 > iArr.length) {
            this.f37711b = Arrays.copyOf(iArr, i13);
        }
        System.arraycopy(c12577u.f37711b, 0, this.f37711b, this.f37712c, c12577u.f37712c);
        this.f37712c = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i11, Integer num) {
        m45702i(i11, num.intValue());
    }

    @Override // com.google.protobuf.AbstractC12534c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12577u)) {
            return super.equals(obj);
        }
        C12577u c12577u = (C12577u) obj;
        if (this.f37712c != c12577u.f37712c) {
            return false;
        }
        int[] iArr = c12577u.f37711b;
        for (int i11 = 0; i11 < this.f37712c; i11++) {
            if (this.f37711b[i11] != iArr[i11]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC12534c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        mo45699Z0(num.intValue());
        return true;
    }

    @Override // com.google.protobuf.AbstractC12579v.d
    public int getInt(int i11) {
        m45697l(i11);
        return this.f37711b[i11];
    }

    @Override // com.google.protobuf.AbstractC12534c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i11 = 1;
        for (int i12 = 0; i12 < this.f37712c; i12++) {
            i11 = (i11 * 31) + this.f37711b[i12];
        }
        return i11;
    }

    /* renamed from: i */
    public final void m45702i(int i11, int i12) {
        int i13;
        m45296b();
        if (i11 < 0 || i11 > (i13 = this.f37712c)) {
            throw new IndexOutOfBoundsException(m45698p(i11));
        }
        int[] iArr = this.f37711b;
        if (i13 < iArr.length) {
            System.arraycopy(iArr, i11, iArr, i11 + 1, i13 - i11);
        } else {
            int[] iArr2 = new int[((i13 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            System.arraycopy(this.f37711b, i11, iArr2, i11 + 1, this.f37712c - i11);
            this.f37711b = iArr2;
        }
        this.f37711b[i11] = i12;
        this.f37712c++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f37711b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public Integer get(int i11) {
        return Integer.valueOf(getInt(i11));
    }

    @Override // com.google.protobuf.AbstractC12534c, java.util.AbstractList, java.util.List
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i11) {
        m45296b();
        m45697l(i11);
        int[] iArr = this.f37711b;
        int i12 = iArr[i11];
        if (i11 < this.f37712c - 1) {
            System.arraycopy(iArr, i11 + 1, iArr, i11, (r2 - i11) - 1);
        }
        this.f37712c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i12);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer set(int i11, Integer num) {
        return Integer.valueOf(m45706s(i11, num.intValue()));
    }

    @Override // java.util.AbstractList
    public void removeRange(int i11, int i12) {
        m45296b();
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f37711b;
        System.arraycopy(iArr, i12, iArr, i11, this.f37712c - i12);
        this.f37712c -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    /* renamed from: s */
    public int m45706s(int i11, int i12) {
        m45296b();
        m45697l(i11);
        int[] iArr = this.f37711b;
        int i13 = iArr[i11];
        iArr[i11] = i12;
        return i13;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f37712c;
    }

    @Override // com.google.protobuf.AbstractC12579v.e
    /* renamed from: a */
    public AbstractC12579v.d mo45204a(int i11) {
        if (i11 >= this.f37712c) {
            return new C12577u(Arrays.copyOf(this.f37711b, i11), this.f37712c, true);
        }
        throw new IllegalArgumentException();
    }
}
