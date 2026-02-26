package com.google.common.collect;

import com.google.common.base.AbstractC11267o;
import com.google.common.math.AbstractC11681c;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.common.collect.b1 */
/* loaded from: classes5.dex */
public final class C11584b1 {

    /* renamed from: a */
    public final int f35529a;

    /* renamed from: b */
    public final Comparator f35530b;

    /* renamed from: c */
    public final Object[] f35531c;

    /* renamed from: d */
    public int f35532d;

    /* renamed from: e */
    public Object f35533e;

    public C11584b1(Comparator comparator, int i11) {
        this.f35530b = (Comparator) AbstractC11267o.m40616q(comparator, "comparator");
        this.f35529a = i11;
        AbstractC11267o.m40605f(i11 >= 0, "k (%s) must be >= 0", i11);
        AbstractC11267o.m40605f(i11 <= 1073741823, "k (%s) must be <= Integer.MAX_VALUE / 2", i11);
        this.f35531c = new Object[AbstractC11681c.m41623b(i11, 2)];
        this.f35532d = 0;
        this.f35533e = null;
    }

    /* renamed from: a */
    public static C11584b1 m41418a(int i11, Comparator comparator) {
        return new C11584b1(comparator, i11);
    }

    /* renamed from: b */
    public void m41419b(Object obj) {
        int i11 = this.f35529a;
        if (i11 == 0) {
            return;
        }
        int i12 = this.f35532d;
        if (i12 == 0) {
            this.f35531c[0] = obj;
            this.f35533e = obj;
            this.f35532d = 1;
            return;
        }
        if (i12 < i11) {
            Object[] objArr = this.f35531c;
            this.f35532d = i12 + 1;
            objArr[i12] = obj;
            if (this.f35530b.compare(obj, AbstractC11606k0.m41447a(this.f35533e)) > 0) {
                this.f35533e = obj;
                return;
            }
            return;
        }
        if (this.f35530b.compare(obj, AbstractC11606k0.m41447a(this.f35533e)) < 0) {
            Object[] objArr2 = this.f35531c;
            int i13 = this.f35532d;
            int i14 = i13 + 1;
            this.f35532d = i14;
            objArr2[i13] = obj;
            if (i14 == this.f35529a * 2) {
                m41424g();
            }
        }
    }

    /* renamed from: c */
    public void m41420c(Iterator it) {
        while (it.hasNext()) {
            m41419b(it.next());
        }
    }

    /* renamed from: d */
    public final int m41421d(int i11, int i12, int i13) {
        Object objM41447a = AbstractC11606k0.m41447a(this.f35531c[i13]);
        Object[] objArr = this.f35531c;
        objArr[i13] = objArr[i12];
        int i14 = i11;
        while (i11 < i12) {
            if (this.f35530b.compare(AbstractC11606k0.m41447a(this.f35531c[i11]), objM41447a) < 0) {
                m41422e(i14, i11);
                i14++;
            }
            i11++;
        }
        Object[] objArr2 = this.f35531c;
        objArr2[i12] = objArr2[i14];
        objArr2[i14] = objM41447a;
        return i14;
    }

    /* renamed from: e */
    public final void m41422e(int i11, int i12) {
        Object[] objArr = this.f35531c;
        Object obj = objArr[i11];
        objArr[i11] = objArr[i12];
        objArr[i12] = obj;
    }

    /* renamed from: f */
    public List m41423f() {
        Arrays.sort(this.f35531c, 0, this.f35532d, this.f35530b);
        int i11 = this.f35532d;
        int i12 = this.f35529a;
        if (i11 > i12) {
            Object[] objArr = this.f35531c;
            Arrays.fill(objArr, i12, objArr.length, (Object) null);
            int i13 = this.f35529a;
            this.f35532d = i13;
            this.f35533e = this.f35531c[i13 - 1];
        }
        return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(this.f35531c, this.f35532d)));
    }

    /* renamed from: g */
    public final void m41424g() {
        int i11 = (this.f35529a * 2) - 1;
        int iM41626e = AbstractC11681c.m41626e(i11, RoundingMode.CEILING) * 3;
        int iMax = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (iMax >= i11) {
                break;
            }
            int iM41421d = m41421d(iMax, i11, ((iMax + i11) + 1) >>> 1);
            int i14 = this.f35529a;
            if (iM41421d <= i14) {
                if (iM41421d >= i14) {
                    break;
                }
                iMax = Math.max(iM41421d, iMax + 1);
                i13 = iM41421d;
            } else {
                i11 = iM41421d - 1;
            }
            i12++;
            if (i12 >= iM41626e) {
                Arrays.sort(this.f35531c, iMax, i11 + 1, this.f35530b);
                break;
            }
        }
        this.f35532d = this.f35529a;
        this.f35533e = AbstractC11606k0.m41447a(this.f35531c[i13]);
        while (true) {
            i13++;
            if (i13 >= this.f35529a) {
                return;
            }
            if (this.f35530b.compare(AbstractC11606k0.m41447a(this.f35531c[i13]), AbstractC11606k0.m41447a(this.f35533e)) > 0) {
                this.f35533e = this.f35531c[i13];
            }
        }
    }
}
