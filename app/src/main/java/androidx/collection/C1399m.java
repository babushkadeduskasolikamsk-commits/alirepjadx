package androidx.collection;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p237g2.AbstractC14688a;
import p237g2.AbstractC14691d;

/* renamed from: androidx.collection.m */
/* loaded from: classes.dex */
public class C1399m implements Cloneable {

    /* renamed from: a */
    public /* synthetic */ boolean f4833a;

    /* renamed from: b */
    public /* synthetic */ long[] f4834b;

    /* renamed from: c */
    public /* synthetic */ Object[] f4835c;

    /* renamed from: d */
    public /* synthetic */ int f4836d;

    public C1399m() {
        this(0, 1, null);
    }

    /* renamed from: a */
    public void m5558a(long j11, Object obj) {
        int i11 = this.f4836d;
        if (i11 != 0 && j11 <= this.f4834b[i11 - 1]) {
            mo5566m(j11, obj);
            return;
        }
        if (this.f4833a) {
            long[] jArr = this.f4834b;
            if (i11 >= jArr.length) {
                Object[] objArr = this.f4835c;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj2 = objArr[i13];
                    if (obj2 != AbstractC1400n.f4837a) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr[i12] = obj2;
                            objArr[i13] = null;
                        }
                        i12++;
                    }
                }
                this.f4833a = false;
                this.f4836d = i12;
            }
        }
        int i14 = this.f4836d;
        if (i14 >= this.f4834b.length) {
            int iM51781f = AbstractC14688a.m51781f(i14 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.f4834b, iM51781f);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.f4834b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f4835c, iM51781f);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f4835c = objArrCopyOf;
        }
        this.f4834b[i14] = j11;
        this.f4835c[i14] = obj;
        this.f4836d = i14 + 1;
    }

    /* renamed from: c */
    public void m5559c() {
        int i11 = this.f4836d;
        Object[] objArr = this.f4835c;
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = null;
        }
        this.f4836d = 0;
        this.f4833a = false;
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C1399m clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C1399m c1399m = (C1399m) objClone;
        c1399m.f4834b = (long[]) this.f4834b.clone();
        c1399m.f4835c = (Object[]) this.f4835c.clone();
        return c1399m;
    }

    /* renamed from: e */
    public boolean m5561e(long j11) {
        return m5564j(j11) >= 0;
    }

    /* renamed from: f */
    public Object m5562f(long j11) {
        int iM51777b = AbstractC14688a.m51777b(this.f4834b, this.f4836d, j11);
        if (iM51777b < 0 || this.f4835c[iM51777b] == AbstractC1400n.f4837a) {
            return null;
        }
        return this.f4835c[iM51777b];
    }

    /* renamed from: h */
    public Object m5563h(long j11, Object obj) {
        int iM51777b = AbstractC14688a.m51777b(this.f4834b, this.f4836d, j11);
        return (iM51777b < 0 || this.f4835c[iM51777b] == AbstractC1400n.f4837a) ? obj : this.f4835c[iM51777b];
    }

    /* renamed from: j */
    public int m5564j(long j11) {
        if (this.f4833a) {
            int i11 = this.f4836d;
            long[] jArr = this.f4834b;
            Object[] objArr = this.f4835c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != AbstractC1400n.f4837a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f4833a = false;
            this.f4836d = i12;
        }
        return AbstractC14688a.m51777b(this.f4834b, this.f4836d, j11);
    }

    /* renamed from: l */
    public long m5565l(int i11) {
        if (!(i11 >= 0 && i11 < this.f4836d)) {
            AbstractC14691d.m51787a("Expected index to be within 0..size()-1, but was " + i11);
        }
        if (this.f4833a) {
            int i12 = this.f4836d;
            long[] jArr = this.f4834b;
            Object[] objArr = this.f4835c;
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                Object obj = objArr[i14];
                if (obj != AbstractC1400n.f4837a) {
                    if (i14 != i13) {
                        jArr[i13] = jArr[i14];
                        objArr[i13] = obj;
                        objArr[i14] = null;
                    }
                    i13++;
                }
            }
            this.f4833a = false;
            this.f4836d = i13;
        }
        return this.f4834b[i11];
    }

    /* renamed from: m */
    public void mo5566m(long j11, Object obj) {
        int iM51777b = AbstractC14688a.m51777b(this.f4834b, this.f4836d, j11);
        if (iM51777b >= 0) {
            this.f4835c[iM51777b] = obj;
            return;
        }
        int i11 = ~iM51777b;
        if (i11 < this.f4836d && this.f4835c[i11] == AbstractC1400n.f4837a) {
            this.f4834b[i11] = j11;
            this.f4835c[i11] = obj;
            return;
        }
        if (this.f4833a) {
            int i12 = this.f4836d;
            long[] jArr = this.f4834b;
            if (i12 >= jArr.length) {
                Object[] objArr = this.f4835c;
                int i13 = 0;
                for (int i14 = 0; i14 < i12; i14++) {
                    Object obj2 = objArr[i14];
                    if (obj2 != AbstractC1400n.f4837a) {
                        if (i14 != i13) {
                            jArr[i13] = jArr[i14];
                            objArr[i13] = obj2;
                            objArr[i14] = null;
                        }
                        i13++;
                    }
                }
                this.f4833a = false;
                this.f4836d = i13;
                i11 = ~AbstractC14688a.m51777b(this.f4834b, i13, j11);
            }
        }
        int i15 = this.f4836d;
        if (i15 >= this.f4834b.length) {
            int iM51781f = AbstractC14688a.m51781f(i15 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.f4834b, iM51781f);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.f4834b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f4835c, iM51781f);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f4835c = objArrCopyOf;
        }
        int i16 = this.f4836d;
        if (i16 - i11 != 0) {
            long[] jArr2 = this.f4834b;
            int i17 = i11 + 1;
            ArraysKt.copyInto(jArr2, jArr2, i17, i11, i16);
            Object[] objArr2 = this.f4835c;
            ArraysKt.copyInto(objArr2, objArr2, i17, i11, this.f4836d);
        }
        this.f4834b[i11] = j11;
        this.f4835c[i11] = obj;
        this.f4836d++;
    }

    /* renamed from: n */
    public void m5567n(long j11) {
        int iM51777b = AbstractC14688a.m51777b(this.f4834b, this.f4836d, j11);
        if (iM51777b < 0 || this.f4835c[iM51777b] == AbstractC1400n.f4837a) {
            return;
        }
        this.f4835c[iM51777b] = AbstractC1400n.f4837a;
        this.f4833a = true;
    }

    /* renamed from: o */
    public void m5568o(int i11) {
        if (this.f4835c[i11] != AbstractC1400n.f4837a) {
            this.f4835c[i11] = AbstractC1400n.f4837a;
            this.f4833a = true;
        }
    }

    /* renamed from: p */
    public int m5569p() {
        if (this.f4833a) {
            int i11 = this.f4836d;
            long[] jArr = this.f4834b;
            Object[] objArr = this.f4835c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != AbstractC1400n.f4837a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f4833a = false;
            this.f4836d = i12;
        }
        return this.f4836d;
    }

    /* renamed from: q */
    public Object m5570q(int i11) {
        if (!(i11 >= 0 && i11 < this.f4836d)) {
            AbstractC14691d.m51787a("Expected index to be within 0..size()-1, but was " + i11);
        }
        if (this.f4833a) {
            int i12 = this.f4836d;
            long[] jArr = this.f4834b;
            Object[] objArr = this.f4835c;
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                Object obj = objArr[i14];
                if (obj != AbstractC1400n.f4837a) {
                    if (i14 != i13) {
                        jArr[i13] = jArr[i14];
                        objArr[i13] = obj;
                        objArr[i14] = null;
                    }
                    i13++;
                }
            }
            this.f4833a = false;
            this.f4836d = i13;
        }
        return this.f4835c[i11];
    }

    public String toString() {
        if (m5569p() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f4836d * 28);
        sb2.append('{');
        int i11 = this.f4836d;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
            sb2.append(m5565l(i12));
            sb2.append('=');
            Object objM5570q = m5570q(i12);
            if (objM5570q != sb2) {
                sb2.append(objM5570q);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public C1399m(int i11) {
        if (i11 == 0) {
            this.f4834b = AbstractC14688a.f43561b;
            this.f4835c = AbstractC14688a.f43562c;
        } else {
            int iM51781f = AbstractC14688a.m51781f(i11);
            this.f4834b = new long[iM51781f];
            this.f4835c = new Object[iM51781f];
        }
    }

    public /* synthetic */ C1399m(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 10 : i11);
    }
}
