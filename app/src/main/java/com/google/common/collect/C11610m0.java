package com.google.common.collect;

import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.InterfaceC11604j0;
import com.google.common.collect.Multisets;
import java.util.Arrays;

/* renamed from: com.google.common.collect.m0 */
/* loaded from: classes5.dex */
public class C11610m0 {

    /* renamed from: a */
    public transient Object[] f35552a;

    /* renamed from: b */
    public transient int[] f35553b;

    /* renamed from: c */
    public transient int f35554c;

    /* renamed from: d */
    public transient int f35555d;

    /* renamed from: e */
    public transient int[] f35556e;

    /* renamed from: f */
    public transient long[] f35557f;

    /* renamed from: g */
    public transient float f35558g;

    /* renamed from: h */
    public transient int f35559h;

    /* renamed from: com.google.common.collect.m0$a */
    public class a extends Multisets.AbstractC11516b {

        /* renamed from: a */
        public final Object f35560a;

        /* renamed from: b */
        public int f35561b;

        public a(int i11) {
            this.f35560a = C11610m0.this.f35552a[i11];
            this.f35561b = i11;
        }

        /* renamed from: a */
        public void m41494a() {
            int i11 = this.f35561b;
            if (i11 == -1 || i11 >= C11610m0.this.m41473C() || !AbstractC11264l.m40589a(this.f35560a, C11610m0.this.f35552a[this.f35561b])) {
                this.f35561b = C11610m0.this.m41482m(this.f35560a);
            }
        }

        @Override // com.google.common.collect.InterfaceC11604j0.a
        public int getCount() {
            m41494a();
            int i11 = this.f35561b;
            if (i11 == -1) {
                return 0;
            }
            return C11610m0.this.f35553b[i11];
        }

        @Override // com.google.common.collect.InterfaceC11604j0.a
        public Object getElement() {
            return this.f35560a;
        }
    }

    public C11610m0() {
        mo41483n(3, 1.0f);
    }

    /* renamed from: D */
    public static long m41464D(long j11, int i11) {
        return (j11 & (-4294967296L)) | (4294967295L & i11);
    }

    /* renamed from: b */
    public static C11610m0 m41465b() {
        return new C11610m0();
    }

    /* renamed from: c */
    public static C11610m0 m41466c(int i11) {
        return new C11610m0(i11);
    }

    /* renamed from: h */
    public static int m41467h(long j11) {
        return (int) (j11 >>> 32);
    }

    /* renamed from: j */
    public static int m41468j(long j11) {
        return (int) j11;
    }

    /* renamed from: q */
    public static long[] m41469q(int i11) {
        long[] jArr = new long[i11];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    /* renamed from: r */
    public static int[] m41470r(int i11) {
        int[] iArr = new int[i11];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    /* renamed from: A */
    public final void m41471A(int i11) {
        if (this.f35556e.length >= 1073741824) {
            this.f35559h = Integer.MAX_VALUE;
            return;
        }
        int i12 = ((int) (i11 * this.f35558g)) + 1;
        int[] iArrM41470r = m41470r(i11);
        long[] jArr = this.f35557f;
        int length = iArrM41470r.length - 1;
        for (int i13 = 0; i13 < this.f35554c; i13++) {
            int iM41467h = m41467h(jArr[i13]);
            int i14 = iM41467h & length;
            int i15 = iArrM41470r[i14];
            iArrM41470r[i14] = i13;
            jArr[i13] = (iM41467h << 32) | (4294967295L & i15);
        }
        this.f35559h = i12;
        this.f35556e = iArrM41470r;
    }

    /* renamed from: B */
    public void m41472B(int i11, int i12) {
        AbstractC11267o.m40613n(i11, this.f35554c);
        this.f35553b[i11] = i12;
    }

    /* renamed from: C */
    public int m41473C() {
        return this.f35554c;
    }

    /* renamed from: a */
    public void mo41474a() {
        this.f35555d++;
        Arrays.fill(this.f35552a, 0, this.f35554c, (Object) null);
        Arrays.fill(this.f35553b, 0, this.f35554c, 0);
        Arrays.fill(this.f35556e, -1);
        Arrays.fill(this.f35557f, -1L);
        this.f35554c = 0;
    }

    /* renamed from: d */
    public void m41475d(int i11) {
        if (i11 > this.f35557f.length) {
            mo41492y(i11);
        }
        if (i11 >= this.f35559h) {
            m41471A(Math.max(2, Integer.highestOneBit(i11 - 1) << 1));
        }
    }

    /* renamed from: e */
    public int mo41476e() {
        return this.f35554c == 0 ? -1 : 0;
    }

    /* renamed from: f */
    public int m41477f(Object obj) {
        int iM41482m = m41482m(obj);
        if (iM41482m == -1) {
            return 0;
        }
        return this.f35553b[iM41482m];
    }

    /* renamed from: g */
    public InterfaceC11604j0.a m41478g(int i11) {
        AbstractC11267o.m40613n(i11, this.f35554c);
        return new a(i11);
    }

    /* renamed from: i */
    public Object m41479i(int i11) {
        AbstractC11267o.m40613n(i11, this.f35554c);
        return this.f35552a[i11];
    }

    /* renamed from: k */
    public int m41480k(int i11) {
        AbstractC11267o.m40613n(i11, this.f35554c);
        return this.f35553b[i11];
    }

    /* renamed from: l */
    public final int m41481l() {
        return this.f35556e.length - 1;
    }

    /* renamed from: m */
    public int m41482m(Object obj) {
        int iM41429d = AbstractC11595f0.m41429d(obj);
        int iM41468j = this.f35556e[m41481l() & iM41429d];
        while (iM41468j != -1) {
            long j11 = this.f35557f[iM41468j];
            if (m41467h(j11) == iM41429d && AbstractC11264l.m40589a(obj, this.f35552a[iM41468j])) {
                return iM41468j;
            }
            iM41468j = m41468j(j11);
        }
        return -1;
    }

    /* renamed from: n */
    public void mo41483n(int i11, float f11) {
        AbstractC11267o.m40604e(i11 >= 0, "Initial capacity must be non-negative");
        AbstractC11267o.m40604e(f11 > 0.0f, "Illegal load factor");
        int iM41426a = AbstractC11595f0.m41426a(i11, f11);
        this.f35556e = m41470r(iM41426a);
        this.f35558g = f11;
        this.f35552a = new Object[i11];
        this.f35553b = new int[i11];
        this.f35557f = m41469q(i11);
        this.f35559h = Math.max(1, (int) (iM41426a * f11));
    }

    /* renamed from: o */
    public void mo41484o(int i11, Object obj, int i12, int i13) {
        this.f35557f[i11] = (i13 << 32) | 4294967295L;
        this.f35552a[i11] = obj;
        this.f35553b[i11] = i12;
    }

    /* renamed from: p */
    public void mo41485p(int i11) {
        int iM41473C = m41473C() - 1;
        if (i11 >= iM41473C) {
            this.f35552a[i11] = null;
            this.f35553b[i11] = 0;
            this.f35557f[i11] = -1;
            return;
        }
        Object[] objArr = this.f35552a;
        objArr[i11] = objArr[iM41473C];
        int[] iArr = this.f35553b;
        iArr[i11] = iArr[iM41473C];
        objArr[iM41473C] = null;
        iArr[iM41473C] = 0;
        long[] jArr = this.f35557f;
        long j11 = jArr[iM41473C];
        jArr[i11] = j11;
        jArr[iM41473C] = -1;
        int iM41467h = m41467h(j11) & m41481l();
        int[] iArr2 = this.f35556e;
        int i12 = iArr2[iM41467h];
        if (i12 == iM41473C) {
            iArr2[iM41467h] = i11;
            return;
        }
        while (true) {
            long j12 = this.f35557f[i12];
            int iM41468j = m41468j(j12);
            if (iM41468j == iM41473C) {
                this.f35557f[i12] = m41464D(j12, i11);
                return;
            }
            i12 = iM41468j;
        }
    }

    /* renamed from: s */
    public int mo41486s(int i11) {
        int i12 = i11 + 1;
        if (i12 < this.f35554c) {
            return i12;
        }
        return -1;
    }

    /* renamed from: t */
    public int mo41487t(int i11, int i12) {
        return i11 - 1;
    }

    /* renamed from: u */
    public int m41488u(Object obj, int i11) {
        AbstractC11609m.m41462d(i11, "count");
        long[] jArr = this.f35557f;
        Object[] objArr = this.f35552a;
        int[] iArr = this.f35553b;
        int iM41429d = AbstractC11595f0.m41429d(obj);
        int iM41481l = m41481l() & iM41429d;
        int i12 = this.f35554c;
        int[] iArr2 = this.f35556e;
        int i13 = iArr2[iM41481l];
        if (i13 == -1) {
            iArr2[iM41481l] = i12;
        } else {
            while (true) {
                long j11 = jArr[i13];
                if (m41467h(j11) == iM41429d && AbstractC11264l.m40589a(obj, objArr[i13])) {
                    int i14 = iArr[i13];
                    iArr[i13] = i11;
                    return i14;
                }
                int iM41468j = m41468j(j11);
                if (iM41468j == -1) {
                    jArr[i13] = m41464D(j11, i12);
                    break;
                }
                i13 = iM41468j;
            }
        }
        if (i12 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i15 = i12 + 1;
        m41493z(i15);
        mo41484o(i12, obj, i11, iM41429d);
        this.f35554c = i15;
        if (i12 >= this.f35559h) {
            m41471A(this.f35556e.length * 2);
        }
        this.f35555d++;
        return 0;
    }

    /* renamed from: v */
    public int m41489v(Object obj) {
        return m41490w(obj, AbstractC11595f0.m41429d(obj));
    }

    /* renamed from: w */
    public final int m41490w(Object obj, int i11) {
        int iM41481l = m41481l() & i11;
        int i12 = this.f35556e[iM41481l];
        if (i12 == -1) {
            return 0;
        }
        int i13 = -1;
        while (true) {
            if (m41467h(this.f35557f[i12]) == i11 && AbstractC11264l.m40589a(obj, this.f35552a[i12])) {
                int i14 = this.f35553b[i12];
                if (i13 == -1) {
                    this.f35556e[iM41481l] = m41468j(this.f35557f[i12]);
                } else {
                    long[] jArr = this.f35557f;
                    jArr[i13] = m41464D(jArr[i13], m41468j(jArr[i12]));
                }
                mo41485p(i12);
                this.f35554c--;
                this.f35555d++;
                return i14;
            }
            int iM41468j = m41468j(this.f35557f[i12]);
            if (iM41468j == -1) {
                return 0;
            }
            i13 = i12;
            i12 = iM41468j;
        }
    }

    /* renamed from: x */
    public int m41491x(int i11) {
        return m41490w(this.f35552a[i11], m41467h(this.f35557f[i11]));
    }

    /* renamed from: y */
    public void mo41492y(int i11) {
        this.f35552a = Arrays.copyOf(this.f35552a, i11);
        this.f35553b = Arrays.copyOf(this.f35553b, i11);
        long[] jArr = this.f35557f;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i11);
        if (i11 > length) {
            Arrays.fill(jArrCopyOf, length, i11, -1L);
        }
        this.f35557f = jArrCopyOf;
    }

    /* renamed from: z */
    public final void m41493z(int i11) {
        int length = this.f35557f.length;
        if (i11 > length) {
            int iMax = Math.max(1, length >>> 1) + length;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            }
            if (iMax != length) {
                mo41492y(iMax);
            }
        }
    }

    public C11610m0(C11610m0 c11610m0) {
        mo41483n(c11610m0.m41473C(), 1.0f);
        int iMo41476e = c11610m0.mo41476e();
        while (iMo41476e != -1) {
            m41488u(c11610m0.m41479i(iMo41476e), c11610m0.m41480k(iMo41476e));
            iMo41476e = c11610m0.mo41486s(iMo41476e);
        }
    }

    public C11610m0(int i11) {
        this(i11, 1.0f);
    }

    public C11610m0(int i11, float f11) {
        mo41483n(i11, f11);
    }
}
