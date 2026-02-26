package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* renamed from: androidx.datastore.preferences.protobuf.x0 */
/* loaded from: classes3.dex */
public final class C1936x0 extends AbstractC1885c implements RandomAccess {

    /* renamed from: d */
    public static final C1936x0 f6901d = new C1936x0(new Object[0], 0, false);

    /* renamed from: b */
    public Object[] f6902b;

    /* renamed from: c */
    public int f6903c;

    public C1936x0(Object[] objArr, int i11, boolean z11) {
        super(z11);
        this.f6902b = objArr;
        this.f6903c = i11;
    }

    /* renamed from: d */
    public static Object[] m9090d(int i11) {
        return new Object[i11];
    }

    /* renamed from: f */
    public static C1936x0 m9091f() {
        return f6901d;
    }

    /* renamed from: i */
    private void m9092i(int i11) {
        if (i11 < 0 || i11 >= this.f6903c) {
            throw new IndexOutOfBoundsException(m9093k(i11));
        }
    }

    /* renamed from: k */
    private String m9093k(int i11) {
        return "Index:" + i11 + ", Size:" + this.f6903c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        m8455b();
        int i11 = this.f6903c;
        Object[] objArr = this.f6902b;
        if (i11 == objArr.length) {
            this.f6902b = Arrays.copyOf(objArr, ((i11 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f6902b;
        int i12 = this.f6903c;
        this.f6903c = i12 + 1;
        objArr2[i12] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i11) {
        m9092i(i11);
        return this.f6902b[i11];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.d
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C1936x0 mo9083a(int i11) {
        if (i11 >= this.f6903c) {
            return new C1936x0(Arrays.copyOf(this.f6902b, i11), this.f6903c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    public Object remove(int i11) {
        m8455b();
        m9092i(i11);
        Object[] objArr = this.f6902b;
        Object obj = objArr[i11];
        if (i11 < this.f6903c - 1) {
            System.arraycopy(objArr, i11 + 1, objArr, i11, (r2 - i11) - 1);
        }
        this.f6903c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i11, Object obj) {
        m8455b();
        m9092i(i11);
        Object[] objArr = this.f6902b;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f6903c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i11, Object obj) {
        int i12;
        m8455b();
        if (i11 >= 0 && i11 <= (i12 = this.f6903c)) {
            Object[] objArr = this.f6902b;
            if (i12 < objArr.length) {
                System.arraycopy(objArr, i11, objArr, i11 + 1, i12 - i11);
            } else {
                Object[] objArrM9090d = m9090d(((i12 * 3) / 2) + 1);
                System.arraycopy(this.f6902b, 0, objArrM9090d, 0, i11);
                System.arraycopy(this.f6902b, i11, objArrM9090d, i11 + 1, this.f6903c - i11);
                this.f6902b = objArrM9090d;
            }
            this.f6902b[i11] = obj;
            this.f6903c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(m9093k(i11));
    }
}
