package androidx.collection;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p237g2.AbstractC14688a;

/* renamed from: androidx.collection.h0 */
/* loaded from: classes.dex */
public class C1392h0 implements Cloneable {

    /* renamed from: a */
    public /* synthetic */ boolean f4812a;

    /* renamed from: b */
    public /* synthetic */ int[] f4813b;

    /* renamed from: c */
    public /* synthetic */ Object[] f4814c;

    /* renamed from: d */
    public /* synthetic */ int f4815d;

    public C1392h0() {
        this(0, 1, null);
    }

    /* renamed from: a */
    public void m5527a(int i11, Object obj) {
        int i12 = this.f4815d;
        if (i12 != 0 && i11 <= this.f4813b[i12 - 1]) {
            m5535m(i11, obj);
            return;
        }
        if (this.f4812a && i12 >= this.f4813b.length) {
            AbstractC1394i0.m5549e(this);
        }
        int i13 = this.f4815d;
        if (i13 >= this.f4813b.length) {
            int iM51780e = AbstractC14688a.m51780e(i13 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f4813b, iM51780e);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f4813b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f4814c, iM51780e);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f4814c = objArrCopyOf;
        }
        this.f4813b[i13] = i11;
        this.f4814c[i13] = obj;
        this.f4815d = i13 + 1;
    }

    /* renamed from: c */
    public void m5528c() {
        int i11 = this.f4815d;
        Object[] objArr = this.f4814c;
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = null;
        }
        this.f4815d = 0;
        this.f4812a = false;
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C1392h0 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C1392h0 c1392h0 = (C1392h0) objClone;
        c1392h0.f4813b = (int[]) this.f4813b.clone();
        c1392h0.f4814c = (Object[]) this.f4814c.clone();
        return c1392h0;
    }

    /* renamed from: e */
    public Object m5530e(int i11) {
        return AbstractC1394i0.m5547c(this, i11);
    }

    /* renamed from: f */
    public Object m5531f(int i11, Object obj) {
        return AbstractC1394i0.m5548d(this, i11, obj);
    }

    /* renamed from: h */
    public int m5532h(int i11) {
        if (this.f4812a) {
            AbstractC1394i0.m5549e(this);
        }
        return AbstractC14688a.m51776a(this.f4813b, this.f4815d, i11);
    }

    /* renamed from: j */
    public int m5533j(Object obj) {
        if (this.f4812a) {
            AbstractC1394i0.m5549e(this);
        }
        int i11 = this.f4815d;
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f4814c[i12] == obj) {
                return i12;
            }
        }
        return -1;
    }

    /* renamed from: l */
    public int m5534l(int i11) {
        if (this.f4812a) {
            AbstractC1394i0.m5549e(this);
        }
        return this.f4813b[i11];
    }

    /* renamed from: m */
    public void m5535m(int i11, Object obj) {
        int iM51776a = AbstractC14688a.m51776a(this.f4813b, this.f4815d, i11);
        if (iM51776a >= 0) {
            this.f4814c[iM51776a] = obj;
            return;
        }
        int i12 = ~iM51776a;
        if (i12 < this.f4815d && this.f4814c[i12] == AbstractC1394i0.f4821a) {
            this.f4813b[i12] = i11;
            this.f4814c[i12] = obj;
            return;
        }
        if (this.f4812a && this.f4815d >= this.f4813b.length) {
            AbstractC1394i0.m5549e(this);
            i12 = ~AbstractC14688a.m51776a(this.f4813b, this.f4815d, i11);
        }
        int i13 = this.f4815d;
        if (i13 >= this.f4813b.length) {
            int iM51780e = AbstractC14688a.m51780e(i13 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f4813b, iM51780e);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f4813b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f4814c, iM51780e);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f4814c = objArrCopyOf;
        }
        int i14 = this.f4815d;
        if (i14 - i12 != 0) {
            int[] iArr = this.f4813b;
            int i15 = i12 + 1;
            ArraysKt.copyInto(iArr, iArr, i15, i12, i14);
            Object[] objArr = this.f4814c;
            ArraysKt.copyInto(objArr, objArr, i15, i12, this.f4815d);
        }
        this.f4813b[i12] = i11;
        this.f4814c[i12] = obj;
        this.f4815d++;
    }

    /* renamed from: n */
    public void m5536n(int i11) {
        if (this.f4814c[i11] != AbstractC1394i0.f4821a) {
            this.f4814c[i11] = AbstractC1394i0.f4821a;
            this.f4812a = true;
        }
    }

    /* renamed from: o */
    public Object m5537o(int i11, Object obj) {
        int iM5532h = m5532h(i11);
        if (iM5532h < 0) {
            return null;
        }
        Object[] objArr = this.f4814c;
        Object obj2 = objArr[iM5532h];
        objArr[iM5532h] = obj;
        return obj2;
    }

    /* renamed from: p */
    public int m5538p() {
        if (this.f4812a) {
            AbstractC1394i0.m5549e(this);
        }
        return this.f4815d;
    }

    /* renamed from: q */
    public Object m5539q(int i11) {
        if (this.f4812a) {
            AbstractC1394i0.m5549e(this);
        }
        return this.f4814c[i11];
    }

    public String toString() {
        if (m5538p() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f4815d * 28);
        sb2.append('{');
        int i11 = this.f4815d;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
            sb2.append(m5534l(i12));
            sb2.append('=');
            Object objM5539q = m5539q(i12);
            if (objM5539q != this) {
                sb2.append(objM5539q);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
        return string;
    }

    public C1392h0(int i11) {
        if (i11 == 0) {
            this.f4813b = AbstractC14688a.f43560a;
            this.f4814c = AbstractC14688a.f43562c;
        } else {
            int iM51780e = AbstractC14688a.m51780e(i11);
            this.f4813b = new int[iM51780e];
            this.f4814c = new Object[iM51780e];
        }
    }

    public /* synthetic */ C1392h0(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 10 : i11);
    }
}
