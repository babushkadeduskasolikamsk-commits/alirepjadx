package p315j$.util.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import p315j$.util.C17035M;
import p315j$.util.Objects;
import p315j$.util.Spliterator;
import p315j$.util.function.C17086g;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.T2 */
/* loaded from: classes2.dex */
public class C17197T2 extends AbstractC17240c implements Consumer, Iterable {

    /* renamed from: e */
    public Object[] f50044e = new Object[1 << 4];

    /* renamed from: f */
    public Object[][] f50045f;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return Spliterator.Wrapper.convert(spliterator());
    }

    /* renamed from: p */
    public final void m56422p(long j11) {
        long length;
        int i11 = this.f50141c;
        if (i11 == 0) {
            length = this.f50044e.length;
        } else {
            length = this.f50142d[i11] + this.f50045f[i11].length;
        }
        if (j11 > length) {
            if (this.f50045f == null) {
                Object[][] objArr = new Object[8][];
                this.f50045f = objArr;
                this.f50142d = new long[8];
                objArr[0] = this.f50044e;
            }
            int i12 = i11 + 1;
            while (j11 > length) {
                Object[][] objArr2 = this.f50045f;
                if (i12 >= objArr2.length) {
                    int length2 = objArr2.length * 2;
                    this.f50045f = (Object[][]) Arrays.copyOf(objArr2, length2);
                    this.f50142d = Arrays.copyOf(this.f50142d, length2);
                }
                int iMin = this.f50139a;
                if (i12 != 0 && i12 != 1) {
                    iMin = Math.min((iMin + i12) - 1, 30);
                }
                int i13 = 1 << iMin;
                this.f50045f[i12] = new Object[i13];
                long[] jArr = this.f50142d;
                jArr[i12] = jArr[i12 - 1] + r5[r7].length;
                length += i13;
                i12++;
            }
        }
    }

    @Override // p315j$.util.stream.AbstractC17240c
    public final void clear() {
        Object[][] objArr = this.f50045f;
        if (objArr != null) {
            this.f50044e = objArr[0];
            int i11 = 0;
            while (true) {
                Object[] objArr2 = this.f50044e;
                if (i11 >= objArr2.length) {
                    break;
                }
                objArr2[i11] = null;
                i11++;
            }
            this.f50045f = null;
            this.f50142d = null;
        } else {
            for (int i12 = 0; i12 < this.f50140b; i12++) {
                this.f50044e[i12] = null;
            }
        }
        this.f50140b = 0;
        this.f50141c = 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        p315j$.util.Spliterator spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new C17035M(spliterator);
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer consumer) {
        for (int i11 = 0; i11 < this.f50141c; i11++) {
            for (Object obj : this.f50045f[i11]) {
                consumer.m56376n(obj);
            }
        }
        for (int i12 = 0; i12 < this.f50140b; i12++) {
            consumer.m56376n(this.f50044e[i12]);
        }
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public void m56376n(Object obj) {
        long length;
        int i11 = this.f50140b;
        Object[] objArr = this.f50044e;
        if (i11 == objArr.length) {
            if (this.f50045f == null) {
                Object[][] objArr2 = new Object[8][];
                this.f50045f = objArr2;
                this.f50142d = new long[8];
                objArr2[0] = objArr;
            }
            int i12 = this.f50141c;
            int i13 = i12 + 1;
            Object[][] objArr3 = this.f50045f;
            if (i13 >= objArr3.length || objArr3[i13] == null) {
                if (i12 == 0) {
                    length = objArr.length;
                } else {
                    length = objArr3[i12].length + this.f50142d[i12];
                }
                m56422p(length + 1);
            }
            this.f50140b = 0;
            int i14 = this.f50141c + 1;
            this.f50141c = i14;
            this.f50044e = this.f50045f[i14];
        }
        Object[] objArr4 = this.f50044e;
        int i15 = this.f50140b;
        this.f50140b = i15 + 1;
        objArr4[i15] = obj;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Objects.requireNonNull(arrayList);
        forEach(new C17086g(arrayList, 7));
        return "SpinedBuffer:" + arrayList.toString();
    }

    @Override // java.lang.Iterable
    public p315j$.util.Spliterator spliterator() {
        return new C17153K2(this, 0, this.f50141c, 0, this.f50140b);
    }
}
