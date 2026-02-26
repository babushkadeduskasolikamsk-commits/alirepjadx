package androidx.collection;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import p237g2.AbstractC14691d;

/* renamed from: androidx.collection.e */
/* loaded from: classes3.dex */
public final class C1385e {

    /* renamed from: a */
    public Object[] f4797a;

    /* renamed from: b */
    public int f4798b;

    /* renamed from: c */
    public int f4799c;

    /* renamed from: d */
    public int f4800d;

    public C1385e(int i11) {
        if (!(i11 >= 1)) {
            AbstractC14691d.m51787a("capacity must be >= 1");
        }
        if (!(i11 <= 1073741824)) {
            AbstractC14691d.m51787a("capacity must be <= 2^30");
        }
        i11 = Integer.bitCount(i11) != 1 ? Integer.highestOneBit(i11 - 1) << 1 : i11;
        this.f4800d = i11 - 1;
        this.f4797a = new Object[i11];
    }

    /* renamed from: a */
    public final void m5501a(Object obj) {
        Object[] objArr = this.f4797a;
        int i11 = this.f4799c;
        objArr[i11] = obj;
        int i12 = this.f4800d & (i11 + 1);
        this.f4799c = i12;
        if (i12 == this.f4798b) {
            m5502b();
        }
    }

    /* renamed from: b */
    public final void m5502b() {
        Object[] objArr = this.f4797a;
        int length = objArr.length;
        int i11 = this.f4798b;
        int i12 = length - i11;
        int i13 = length << 1;
        if (i13 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        Object[] objArr2 = new Object[i13];
        ArraysKt.copyInto(objArr, objArr2, 0, i11, length);
        ArraysKt.copyInto(this.f4797a, objArr2, i12, 0, this.f4798b);
        this.f4797a = objArr2;
        this.f4798b = 0;
        this.f4799c = length;
        this.f4800d = i13 - 1;
    }

    /* renamed from: c */
    public final Object m5503c(int i11) {
        if (i11 < 0 || i11 >= m5506f()) {
            C1387f c1387f = C1387f.f4803a;
            throw new ArrayIndexOutOfBoundsException();
        }
        Object obj = this.f4797a[this.f4800d & (this.f4798b + i11)];
        Intrinsics.checkNotNull(obj);
        return obj;
    }

    /* renamed from: d */
    public final boolean m5504d() {
        return this.f4798b == this.f4799c;
    }

    /* renamed from: e */
    public final Object m5505e() {
        int i11 = this.f4798b;
        if (i11 == this.f4799c) {
            C1387f c1387f = C1387f.f4803a;
            throw new ArrayIndexOutOfBoundsException();
        }
        Object[] objArr = this.f4797a;
        Object obj = objArr[i11];
        objArr[i11] = null;
        this.f4798b = (i11 + 1) & this.f4800d;
        return obj;
    }

    /* renamed from: f */
    public final int m5506f() {
        return (this.f4799c - this.f4798b) & this.f4800d;
    }
}
