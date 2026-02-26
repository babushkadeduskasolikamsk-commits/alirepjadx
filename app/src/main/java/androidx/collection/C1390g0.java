package androidx.collection;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p237g2.AbstractC14688a;
import p237g2.AbstractC14691d;

/* renamed from: androidx.collection.g0 */
/* loaded from: classes.dex */
public class C1390g0 {

    /* renamed from: a */
    public int[] f4807a;

    /* renamed from: b */
    public Object[] f4808b;

    /* renamed from: c */
    public int f4809c;

    public C1390g0() {
        this(0, 1, null);
    }

    /* renamed from: a */
    public final int m5513a(Object obj) {
        int i11 = this.f4809c * 2;
        Object[] objArr = this.f4808b;
        if (obj == null) {
            for (int i12 = 1; i12 < i11; i12 += 2) {
                if (objArr[i12] == null) {
                    return i12 >> 1;
                }
            }
            return -1;
        }
        for (int i13 = 1; i13 < i11; i13 += 2) {
            if (Intrinsics.areEqual(obj, objArr[i13])) {
                return i13 >> 1;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public void m5514b(int i11) {
        int i12 = this.f4809c;
        int[] iArr = this.f4807a;
        if (iArr.length < i11) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i11);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f4807a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f4808b, i11 * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f4808b = objArrCopyOf;
        }
        if (this.f4809c != i12) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: c */
    public final int m5515c(Object obj, int i11) {
        int i12 = this.f4809c;
        if (i12 == 0) {
            return -1;
        }
        int iM51776a = AbstractC14688a.m51776a(this.f4807a, i12, i11);
        if (iM51776a < 0 || Intrinsics.areEqual(obj, this.f4808b[iM51776a << 1])) {
            return iM51776a;
        }
        int i13 = iM51776a + 1;
        while (i13 < i12 && this.f4807a[i13] == i11) {
            if (Intrinsics.areEqual(obj, this.f4808b[i13 << 1])) {
                return i13;
            }
            i13++;
        }
        for (int i14 = iM51776a - 1; i14 >= 0 && this.f4807a[i14] == i11; i14--) {
            if (Intrinsics.areEqual(obj, this.f4808b[i14 << 1])) {
                return i14;
            }
        }
        return ~i13;
    }

    public void clear() {
        if (this.f4809c > 0) {
            this.f4807a = AbstractC14688a.f43560a;
            this.f4808b = AbstractC14688a.f43562c;
            this.f4809c = 0;
        }
        if (this.f4809c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m5516d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m5513a(obj) >= 0;
    }

    /* renamed from: d */
    public int m5516d(Object obj) {
        return obj == null ? m5517e() : m5515c(obj, obj.hashCode());
    }

    /* renamed from: e */
    public final int m5517e() {
        int i11 = this.f4809c;
        if (i11 == 0) {
            return -1;
        }
        int iM51776a = AbstractC14688a.m51776a(this.f4807a, i11, 0);
        if (iM51776a < 0 || this.f4808b[iM51776a << 1] == null) {
            return iM51776a;
        }
        int i12 = iM51776a + 1;
        while (i12 < i11 && this.f4807a[i12] == 0) {
            if (this.f4808b[i12 << 1] == null) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iM51776a - 1; i13 >= 0 && this.f4807a[i13] == 0; i13--) {
            if (this.f4808b[i13 << 1] == null) {
                return i13;
            }
        }
        return ~i12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C1390g0) {
                if (size() != ((C1390g0) obj).size()) {
                    return false;
                }
                C1390g0 c1390g0 = (C1390g0) obj;
                int i11 = this.f4809c;
                for (int i12 = 0; i12 < i11; i12++) {
                    Object objM5518f = m5518f(i12);
                    Object objM5522j = m5522j(i12);
                    Object obj2 = c1390g0.get(objM5518f);
                    if (objM5522j == null) {
                        if (obj2 != null || !c1390g0.containsKey(objM5518f)) {
                            return false;
                        }
                    } else if (!Intrinsics.areEqual(objM5522j, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || size() != ((Map) obj).size()) {
                return false;
            }
            int i13 = this.f4809c;
            for (int i14 = 0; i14 < i13; i14++) {
                Object objM5518f2 = m5518f(i14);
                Object objM5522j2 = m5522j(i14);
                Object obj3 = ((Map) obj).get(objM5518f2);
                if (objM5522j2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objM5518f2)) {
                        return false;
                    }
                } else if (!Intrinsics.areEqual(objM5522j2, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    /* renamed from: f */
    public Object m5518f(int i11) {
        boolean z11 = false;
        if (i11 >= 0 && i11 < this.f4809c) {
            z11 = true;
        }
        if (!z11) {
            AbstractC14691d.m51787a("Expected index to be within 0..size()-1, but was " + i11);
        }
        return this.f4808b[i11 << 1];
    }

    /* renamed from: g */
    public void mo5519g(C1390g0 map) {
        Intrinsics.checkNotNullParameter(map, "map");
        int i11 = map.f4809c;
        m5514b(this.f4809c + i11);
        if (this.f4809c != 0) {
            for (int i12 = 0; i12 < i11; i12++) {
                put(map.m5518f(i12), map.m5522j(i12));
            }
        } else if (i11 > 0) {
            ArraysKt.copyInto(map.f4807a, this.f4807a, 0, 0, i11);
            ArraysKt.copyInto(map.f4808b, this.f4808b, 0, 0, i11 << 1);
            this.f4809c = i11;
        }
    }

    public Object get(Object obj) {
        int iM5516d = m5516d(obj);
        if (iM5516d >= 0) {
            return this.f4808b[(iM5516d << 1) + 1];
        }
        return null;
    }

    public Object getOrDefault(Object obj, Object obj2) {
        int iM5516d = m5516d(obj);
        return iM5516d >= 0 ? this.f4808b[(iM5516d << 1) + 1] : obj2;
    }

    /* renamed from: h */
    public Object mo5520h(int i11) {
        if (!(i11 >= 0 && i11 < this.f4809c)) {
            AbstractC14691d.m51787a("Expected index to be within 0..size()-1, but was " + i11);
        }
        Object[] objArr = this.f4808b;
        int i12 = i11 << 1;
        Object obj = objArr[i12 + 1];
        int i13 = this.f4809c;
        if (i13 <= 1) {
            clear();
            return obj;
        }
        int i14 = i13 - 1;
        int[] iArr = this.f4807a;
        if (iArr.length <= 8 || i13 >= iArr.length / 3) {
            if (i11 < i14) {
                int i15 = i11 + 1;
                ArraysKt.copyInto(iArr, iArr, i11, i15, i13);
                Object[] objArr2 = this.f4808b;
                ArraysKt.copyInto(objArr2, objArr2, i12, i15 << 1, i13 << 1);
            }
            Object[] objArr3 = this.f4808b;
            int i16 = i14 << 1;
            objArr3[i16] = null;
            objArr3[i16 + 1] = null;
        } else {
            int i17 = i13 > 8 ? i13 + (i13 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i17);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f4807a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f4808b, i17 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f4808b = objArrCopyOf;
            if (i13 != this.f4809c) {
                throw new ConcurrentModificationException();
            }
            if (i11 > 0) {
                ArraysKt.copyInto(iArr, this.f4807a, 0, 0, i11);
                ArraysKt.copyInto(objArr, this.f4808b, 0, 0, i12);
            }
            if (i11 < i14) {
                int i18 = i11 + 1;
                ArraysKt.copyInto(iArr, this.f4807a, i11, i18, i13);
                ArraysKt.copyInto(objArr, this.f4808b, i12, i18 << 1, i13 << 1);
            }
        }
        if (i13 != this.f4809c) {
            throw new ConcurrentModificationException();
        }
        this.f4809c = i14;
        return obj;
    }

    public int hashCode() {
        int[] iArr = this.f4807a;
        Object[] objArr = this.f4808b;
        int i11 = this.f4809c;
        int i12 = 1;
        int i13 = 0;
        int iHashCode = 0;
        while (i13 < i11) {
            Object obj = objArr[i12];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i13];
            i13++;
            i12 += 2;
        }
        return iHashCode;
    }

    /* renamed from: i */
    public Object mo5521i(int i11, Object obj) {
        boolean z11 = false;
        if (i11 >= 0 && i11 < this.f4809c) {
            z11 = true;
        }
        if (!z11) {
            AbstractC14691d.m51787a("Expected index to be within 0..size()-1, but was " + i11);
        }
        int i12 = (i11 << 1) + 1;
        Object[] objArr = this.f4808b;
        Object obj2 = objArr[i12];
        objArr[i12] = obj;
        return obj2;
    }

    public boolean isEmpty() {
        return this.f4809c <= 0;
    }

    /* renamed from: j */
    public Object m5522j(int i11) {
        boolean z11 = false;
        if (i11 >= 0 && i11 < this.f4809c) {
            z11 = true;
        }
        if (!z11) {
            AbstractC14691d.m51787a("Expected index to be within 0..size()-1, but was " + i11);
        }
        return this.f4808b[(i11 << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i11 = this.f4809c;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iM5515c = obj != null ? m5515c(obj, iHashCode) : m5517e();
        if (iM5515c >= 0) {
            int i12 = (iM5515c << 1) + 1;
            Object[] objArr = this.f4808b;
            Object obj3 = objArr[i12];
            objArr[i12] = obj2;
            return obj3;
        }
        int i13 = ~iM5515c;
        int[] iArr = this.f4807a;
        if (i11 >= iArr.length) {
            int i14 = 8;
            if (i11 >= 8) {
                i14 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i14 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i14);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f4807a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f4808b, i14 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f4808b = objArrCopyOf;
            if (i11 != this.f4809c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i13 < i11) {
            int[] iArr2 = this.f4807a;
            int i15 = i13 + 1;
            ArraysKt.copyInto(iArr2, iArr2, i15, i13, i11);
            Object[] objArr2 = this.f4808b;
            ArraysKt.copyInto(objArr2, objArr2, i15 << 1, i13 << 1, this.f4809c << 1);
        }
        int i16 = this.f4809c;
        if (i11 == i16) {
            int[] iArr3 = this.f4807a;
            if (i13 < iArr3.length) {
                iArr3[i13] = iHashCode;
                Object[] objArr3 = this.f4808b;
                int i17 = i13 << 1;
                objArr3[i17] = obj;
                objArr3[i17 + 1] = obj2;
                this.f4809c = i16 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iM5516d = m5516d(obj);
        if (iM5516d >= 0) {
            return mo5520h(iM5516d);
        }
        return null;
    }

    public Object replace(Object obj, Object obj2) {
        int iM5516d = m5516d(obj);
        if (iM5516d >= 0) {
            return mo5521i(iM5516d, obj2);
        }
        return null;
    }

    public int size() {
        return this.f4809c;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f4809c * 28);
        sb2.append('{');
        int i11 = this.f4809c;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
            Object objM5518f = m5518f(i12);
            if (objM5518f != sb2) {
                sb2.append(objM5518f);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object objM5522j = m5522j(i12);
            if (objM5522j != sb2) {
                sb2.append(objM5522j);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public C1390g0(int i11) {
        this.f4807a = i11 == 0 ? AbstractC14688a.f43560a : new int[i11];
        this.f4808b = i11 == 0 ? AbstractC14688a.f43562c : new Object[i11 << 1];
    }

    public boolean remove(Object obj, Object obj2) {
        int iM5516d = m5516d(obj);
        if (iM5516d < 0 || !Intrinsics.areEqual(obj2, m5522j(iM5516d))) {
            return false;
        }
        mo5520h(iM5516d);
        return true;
    }

    public boolean replace(Object obj, Object obj2, Object obj3) {
        int iM5516d = m5516d(obj);
        if (iM5516d < 0 || !Intrinsics.areEqual(obj2, m5522j(iM5516d))) {
            return false;
        }
        mo5521i(iM5516d, obj3);
        return true;
    }

    public /* synthetic */ C1390g0(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11);
    }

    public C1390g0(C1390g0 c1390g0) {
        this(0, 1, null);
        if (c1390g0 != null) {
            mo5519g(c1390g0);
        }
    }
}
