package androidx.collection;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableSet;
import p237g2.AbstractC14688a;

/* renamed from: androidx.collection.b */
/* loaded from: classes.dex */
public final class C1379b implements Collection, Set, KMutableCollection, KMutableSet {

    /* renamed from: a */
    public int[] f4785a;

    /* renamed from: b */
    public Object[] f4786b;

    /* renamed from: c */
    public int f4787c;

    /* renamed from: androidx.collection.b$a */
    public final class a extends AbstractC1389g {
        public a() {
            super(C1379b.this.m5483k());
        }

        @Override // androidx.collection.AbstractC1389g
        /* renamed from: a */
        public Object mo5471a(int i11) {
            return C1379b.this.m5488r(i11);
        }

        @Override // androidx.collection.AbstractC1389g
        /* renamed from: b */
        public void mo5472b(int i11) {
            C1379b.this.m5484l(i11);
        }
    }

    public C1379b() {
        this(0, 1, null);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i11;
        int iM5494c;
        int iM5483k = m5483k();
        if (obj == null) {
            iM5494c = AbstractC1383d.m5495d(this);
            i11 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i11 = iHashCode;
            iM5494c = AbstractC1383d.m5494c(this, obj, iHashCode);
        }
        if (iM5494c >= 0) {
            return false;
        }
        int i12 = ~iM5494c;
        if (iM5483k >= m5481f().length) {
            int i13 = 8;
            if (iM5483k >= 8) {
                i13 = (iM5483k >> 1) + iM5483k;
            } else if (iM5483k < 4) {
                i13 = 4;
            }
            int[] iArrM5481f = m5481f();
            Object[] objArrM5480d = m5480d();
            AbstractC1383d.m5492a(this, i13);
            if (iM5483k != m5483k()) {
                throw new ConcurrentModificationException();
            }
            if (!(m5481f().length == 0)) {
                ArraysKt.copyInto$default(iArrM5481f, m5481f(), 0, 0, iArrM5481f.length, 6, (Object) null);
                ArraysKt.copyInto$default(objArrM5480d, m5480d(), 0, 0, objArrM5480d.length, 6, (Object) null);
            }
        }
        if (i12 < iM5483k) {
            int i14 = i12 + 1;
            ArraysKt.copyInto(m5481f(), m5481f(), i14, i12, iM5483k);
            ArraysKt.copyInto(m5480d(), m5480d(), i14, i12, iM5483k);
        }
        if (iM5483k != m5483k() || i12 >= m5481f().length) {
            throw new ConcurrentModificationException();
        }
        m5481f()[i12] = i11;
        m5480d()[i12] = obj;
        m5487q(m5483k() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        m5479b(m5483k() + elements.size());
        Iterator it = elements.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    /* renamed from: b */
    public final void m5479b(int i11) {
        int iM5483k = m5483k();
        if (m5481f().length < i11) {
            int[] iArrM5481f = m5481f();
            Object[] objArrM5480d = m5480d();
            AbstractC1383d.m5492a(this, i11);
            if (m5483k() > 0) {
                ArraysKt.copyInto$default(iArrM5481f, m5481f(), 0, 0, m5483k(), 6, (Object) null);
                ArraysKt.copyInto$default(objArrM5480d, m5480d(), 0, 0, m5483k(), 6, (Object) null);
            }
        }
        if (m5483k() != iM5483k) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (m5483k() != 0) {
            m5486p(AbstractC14688a.f43560a);
            m5485o(AbstractC14688a.f43562c);
            m5487q(0);
        }
        if (m5483k() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public final Object[] m5480d() {
        return this.f4786b;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int iM5483k = m5483k();
            for (int i11 = 0; i11 < iM5483k; i11++) {
                if (!((Set) obj).contains(m5488r(i11))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* renamed from: f */
    public final int[] m5481f() {
        return this.f4785a;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArrM5481f = m5481f();
        int iM5483k = m5483k();
        int i11 = 0;
        for (int i12 = 0; i12 < iM5483k; i12++) {
            i11 += iArrM5481f[i12];
        }
        return i11;
    }

    /* renamed from: i */
    public int m5482i() {
        return this.f4787c;
    }

    public final int indexOf(Object obj) {
        return obj == null ? AbstractC1383d.m5495d(this) : AbstractC1383d.m5494c(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return m5483k() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new a();
    }

    /* renamed from: k */
    public final int m5483k() {
        return this.f4787c;
    }

    /* renamed from: l */
    public final Object m5484l(int i11) {
        int i12;
        Object[] objArr;
        int iM5483k = m5483k();
        Object obj = m5480d()[i11];
        if (iM5483k <= 1) {
            clear();
            return obj;
        }
        int i13 = iM5483k - 1;
        if (m5481f().length <= 8 || m5483k() >= m5481f().length / 3) {
            if (i11 < i13) {
                int i14 = i11 + 1;
                ArraysKt.copyInto(m5481f(), m5481f(), i11, i14, iM5483k);
                ArraysKt.copyInto(m5480d(), m5480d(), i11, i14, iM5483k);
            }
            m5480d()[i13] = null;
        } else {
            int iM5483k2 = m5483k() > 8 ? m5483k() + (m5483k() >> 1) : 8;
            int[] iArrM5481f = m5481f();
            Object[] objArrM5480d = m5480d();
            AbstractC1383d.m5492a(this, iM5483k2);
            if (i11 > 0) {
                ArraysKt.copyInto$default(iArrM5481f, m5481f(), 0, 0, i11, 6, (Object) null);
                objArr = objArrM5480d;
                ArraysKt.copyInto$default(objArr, m5480d(), 0, 0, i11, 6, (Object) null);
                i12 = i11;
            } else {
                i12 = i11;
                objArr = objArrM5480d;
            }
            if (i12 < i13) {
                int i15 = i12 + 1;
                ArraysKt.copyInto(iArrM5481f, m5481f(), i12, i15, iM5483k);
                ArraysKt.copyInto(objArr, m5480d(), i12, i15, iM5483k);
            }
        }
        if (iM5483k != m5483k()) {
            throw new ConcurrentModificationException();
        }
        m5487q(i13);
        return obj;
    }

    /* renamed from: o */
    public final void m5485o(Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<set-?>");
        this.f4786b = objArr;
    }

    /* renamed from: p */
    public final void m5486p(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.f4785a = iArr;
    }

    /* renamed from: q */
    public final void m5487q(int i11) {
        this.f4787c = i11;
    }

    /* renamed from: r */
    public final Object m5488r(int i11) {
        return m5480d()[i11];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        m5484l(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z11 = false;
        for (int iM5483k = m5483k() - 1; -1 < iM5483k; iM5483k--) {
            if (!CollectionsKt.contains(elements, m5480d()[iM5483k])) {
                m5484l(iM5483k);
                z11 = true;
            }
        }
        return z11;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return m5482i();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return ArraysKt.copyOfRange(this.f4786b, 0, this.f4787c);
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(m5483k() * 14);
        sb2.append('{');
        int iM5483k = m5483k();
        for (int i11 = 0; i11 < iM5483k; i11++) {
            if (i11 > 0) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
            Object objM5488r = m5488r(i11);
            if (objM5488r != this) {
                sb2.append(objM5488r);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public C1379b(int i11) {
        this.f4785a = AbstractC14688a.f43560a;
        this.f4786b = AbstractC14688a.f43562c;
        if (i11 > 0) {
            AbstractC1383d.m5492a(this, i11);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        Object[] result = AbstractC1381c.m5490a(array, this.f4787c);
        ArraysKt.copyInto(this.f4786b, result, 0, 0, this.f4787c);
        Intrinsics.checkNotNullExpressionValue(result, "result");
        return result;
    }

    public /* synthetic */ C1379b(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11);
    }
}
