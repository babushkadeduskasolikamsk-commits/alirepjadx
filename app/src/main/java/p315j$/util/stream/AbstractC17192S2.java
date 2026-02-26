package p315j$.util.stream;

import java.util.Arrays;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.S2 */
/* loaded from: classes2.dex */
public abstract class AbstractC17192S2 extends AbstractC17240c implements Iterable {

    /* renamed from: e */
    public Object f50038e;

    /* renamed from: f */
    public Object[] f50039f;

    public abstract Object newArray(int i11);

    /* renamed from: p */
    public abstract void mo56408p(Object obj, int i11, int i12, Object obj2);

    /* renamed from: q */
    public abstract int mo56409q(Object obj);

    public abstract Spliterator spliterator();

    @Override // java.lang.Iterable
    public final /* synthetic */ java.util.Spliterator spliterator() {
        return Spliterator.Wrapper.convert(spliterator());
    }

    /* renamed from: t */
    public abstract Object[] mo56410t();

    public AbstractC17192S2(int i11) {
        super(i11);
        this.f50038e = newArray(1 << this.f50139a);
    }

    public AbstractC17192S2() {
        this.f50038e = newArray(16);
    }

    /* renamed from: s */
    public final void m56416s(long j11) {
        long jMo56409q;
        int i11 = this.f50141c;
        if (i11 == 0) {
            jMo56409q = mo56409q(this.f50038e);
        } else {
            jMo56409q = mo56409q(this.f50039f[i11]) + this.f50142d[i11];
        }
        if (j11 > jMo56409q) {
            if (this.f50039f == null) {
                Object[] objArrMo56410t = mo56410t();
                this.f50039f = objArrMo56410t;
                this.f50142d = new long[8];
                objArrMo56410t[0] = this.f50038e;
            }
            int i12 = this.f50141c + 1;
            while (j11 > jMo56409q) {
                Object[] objArr = this.f50039f;
                if (i12 >= objArr.length) {
                    int length = objArr.length * 2;
                    this.f50039f = Arrays.copyOf(objArr, length);
                    this.f50142d = Arrays.copyOf(this.f50142d, length);
                }
                int iMin = this.f50139a;
                if (i12 != 0 && i12 != 1) {
                    iMin = Math.min((iMin + i12) - 1, 30);
                }
                int i13 = 1 << iMin;
                this.f50039f[i12] = newArray(i13);
                long[] jArr = this.f50142d;
                jArr[i12] = jArr[i12 - 1] + mo56409q(this.f50039f[r6]);
                jMo56409q += i13;
                i12++;
            }
        }
    }

    /* renamed from: r */
    public final int m56415r(long j11) {
        if (this.f50141c == 0) {
            if (j11 < this.f50140b) {
                return 0;
            }
            throw new IndexOutOfBoundsException(Long.toString(j11));
        }
        if (j11 >= count()) {
            throw new IndexOutOfBoundsException(Long.toString(j11));
        }
        for (int i11 = 0; i11 <= this.f50141c; i11++) {
            if (j11 < this.f50142d[i11] + mo56409q(this.f50039f[i11])) {
                return i11;
            }
        }
        throw new IndexOutOfBoundsException(Long.toString(j11));
    }

    /* renamed from: f */
    public void mo56362f(Object obj, int i11) {
        long j11 = i11;
        long jCount = count() + j11;
        if (jCount > mo56409q(obj) || jCount < j11) {
            throw new IndexOutOfBoundsException("does not fit");
        }
        if (this.f50141c == 0) {
            System.arraycopy(this.f50038e, 0, obj, i11, this.f50140b);
            return;
        }
        for (int i12 = 0; i12 < this.f50141c; i12++) {
            Object obj2 = this.f50039f[i12];
            System.arraycopy(obj2, 0, obj, i11, mo56409q(obj2));
            i11 += mo56409q(this.f50039f[i12]);
        }
        int i13 = this.f50140b;
        if (i13 > 0) {
            System.arraycopy(this.f50038e, 0, obj, i11, i13);
        }
    }

    /* renamed from: b */
    public Object mo56361b() {
        long jCount = count();
        if (jCount >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object objNewArray = newArray((int) jCount);
        mo56362f(objNewArray, 0);
        return objNewArray;
    }

    /* renamed from: u */
    public final void m56417u() {
        long jMo56409q;
        if (this.f50140b == mo56409q(this.f50038e)) {
            if (this.f50039f == null) {
                Object[] objArrMo56410t = mo56410t();
                this.f50039f = objArrMo56410t;
                this.f50142d = new long[8];
                objArrMo56410t[0] = this.f50038e;
            }
            int i11 = this.f50141c;
            int i12 = i11 + 1;
            Object[] objArr = this.f50039f;
            if (i12 >= objArr.length || objArr[i12] == null) {
                if (i11 == 0) {
                    jMo56409q = mo56409q(this.f50038e);
                } else {
                    jMo56409q = mo56409q(objArr[i11]) + this.f50142d[i11];
                }
                m56416s(jMo56409q + 1);
            }
            this.f50140b = 0;
            int i13 = this.f50141c + 1;
            this.f50141c = i13;
            this.f50038e = this.f50039f[i13];
        }
    }

    @Override // p315j$.util.stream.AbstractC17240c
    public final void clear() {
        Object[] objArr = this.f50039f;
        if (objArr != null) {
            this.f50038e = objArr[0];
            this.f50039f = null;
            this.f50142d = null;
        }
        this.f50140b = 0;
        this.f50141c = 0;
    }

    /* renamed from: g */
    public void mo56363g(Object obj) {
        for (int i11 = 0; i11 < this.f50141c; i11++) {
            Object obj2 = this.f50039f[i11];
            mo56408p(obj2, 0, mo56409q(obj2), obj);
        }
        mo56408p(this.f50038e, 0, this.f50140b, obj);
    }
}
