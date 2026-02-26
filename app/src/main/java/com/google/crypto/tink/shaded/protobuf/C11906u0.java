package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* renamed from: com.google.crypto.tink.shaded.protobuf.u0 */
/* loaded from: classes.dex */
public final class C11906u0 extends AbstractC11864c implements RandomAccess {

    /* renamed from: d */
    public static final C11906u0 f36007d;

    /* renamed from: b */
    public Object[] f36008b;

    /* renamed from: c */
    public int f36009c;

    static {
        C11906u0 c11906u0 = new C11906u0(new Object[0], 0);
        f36007d = c11906u0;
        c11906u0.mo42336h();
    }

    public C11906u0(Object[] objArr, int i11) {
        this.f36008b = objArr;
        this.f36009c = i11;
    }

    /* renamed from: d */
    public static Object[] m42823d(int i11) {
        return new Object[i11];
    }

    /* renamed from: f */
    public static C11906u0 m42824f() {
        return f36007d;
    }

    /* renamed from: i */
    private void m42825i(int i11) {
        if (i11 < 0 || i11 >= this.f36009c) {
            throw new IndexOutOfBoundsException(m42826k(i11));
        }
    }

    /* renamed from: k */
    private String m42826k(int i11) {
        return "Index:" + i11 + ", Size:" + this.f36009c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11864c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        m42335b();
        int i11 = this.f36009c;
        Object[] objArr = this.f36008b;
        if (i11 == objArr.length) {
            this.f36008b = Arrays.copyOf(objArr, ((i11 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f36008b;
        int i12 = this.f36009c;
        this.f36009c = i12 + 1;
        objArr2[i12] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i11) {
        m42825i(i11);
        return this.f36008b[i11];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11909w.d
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C11906u0 mo42827a(int i11) {
        if (i11 >= this.f36009c) {
            return new C11906u0(Arrays.copyOf(this.f36008b, i11), this.f36009c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11864c, java.util.AbstractList, java.util.List
    public Object remove(int i11) {
        m42335b();
        m42825i(i11);
        Object[] objArr = this.f36008b;
        Object obj = objArr[i11];
        if (i11 < this.f36009c - 1) {
            System.arraycopy(objArr, i11 + 1, objArr, i11, (r2 - i11) - 1);
        }
        this.f36009c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i11, Object obj) {
        m42335b();
        m42825i(i11);
        Object[] objArr = this.f36008b;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f36009c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i11, Object obj) {
        int i12;
        m42335b();
        if (i11 >= 0 && i11 <= (i12 = this.f36009c)) {
            Object[] objArr = this.f36008b;
            if (i12 < objArr.length) {
                System.arraycopy(objArr, i11, objArr, i11 + 1, i12 - i11);
            } else {
                Object[] objArrM42823d = m42823d(((i12 * 3) / 2) + 1);
                System.arraycopy(this.f36008b, 0, objArrM42823d, 0, i11);
                System.arraycopy(this.f36008b, i11, objArrM42823d, i11 + 1, this.f36009c - i11);
                this.f36008b = objArrM42823d;
            }
            this.f36008b[i11] = obj;
            this.f36009c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(m42826k(i11));
    }
}
