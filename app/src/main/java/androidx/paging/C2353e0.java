package androidx.paging;

import androidx.paging.AbstractC2345b1;
import androidx.paging.PagedList;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.paging.e0 */
/* loaded from: classes3.dex */
public final class C2353e0 extends AbstractList implements InterfaceC2410v {

    /* renamed from: b */
    public int f8494b;

    /* renamed from: c */
    public int f8495c;

    /* renamed from: e */
    public int f8497e;

    /* renamed from: f */
    public int f8498f;

    /* renamed from: a */
    public final List f8493a = new ArrayList();

    /* renamed from: d */
    public boolean f8496d = true;

    @Override // androidx.paging.InterfaceC2410v
    /* renamed from: b */
    public int mo11086b() {
        return this.f8497e;
    }

    @Override // androidx.paging.InterfaceC2410v
    /* renamed from: d */
    public int mo11088d() {
        return this.f8494b;
    }

    @Override // androidx.paging.InterfaceC2410v
    /* renamed from: f */
    public int mo11090f() {
        return this.f8495c;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i11) {
        int iMo11088d = i11 - mo11088d();
        if (i11 >= 0 && i11 < size()) {
            if (iMo11088d < 0 || iMo11088d >= mo11086b()) {
                return null;
            }
            return mo11093i(iMo11088d);
        }
        throw new IndexOutOfBoundsException("Index: " + i11 + ", Size: " + size());
    }

    @Override // androidx.paging.InterfaceC2410v
    public int getSize() {
        return mo11088d() + mo11086b() + mo11090f();
    }

    @Override // androidx.paging.InterfaceC2410v
    /* renamed from: i */
    public Object mo11093i(int i11) {
        int size = this.f8493a.size();
        int i12 = 0;
        while (i12 < size) {
            int size2 = ((AbstractC2345b1.b.C23503b) this.f8493a.get(i12)).m11174a().size();
            if (size2 > i11) {
                break;
            }
            i11 -= size2;
            i12++;
        }
        return ((AbstractC2345b1.b.C23503b) this.f8493a.get(i12)).m11174a().get(i11);
    }

    /* renamed from: l */
    public final Object m11187l() {
        return CollectionsKt.first(((AbstractC2345b1.b.C23503b) CollectionsKt.first(this.f8493a)).m11174a());
    }

    /* renamed from: o */
    public final int m11188o() {
        return mo11088d() + this.f8498f;
    }

    /* renamed from: p */
    public final Object m11189p() {
        return CollectionsKt.last(((AbstractC2345b1.b.C23503b) CollectionsKt.last(this.f8493a)).m11174a());
    }

    /* renamed from: q */
    public final C2354e1 m11190q(PagedList.C2321c config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.f8493a.isEmpty()) {
            return null;
        }
        if (CollectionsKt.toList(this.f8493a) == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<androidx.paging.PagingSource.LoadResult.Page<kotlin.Any, T>>");
        }
        m11188o();
        throw null;
    }

    /* renamed from: r */
    public /* bridge */ Object m11191r(int i11) {
        return super.remove(i11);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i11) {
        return m11191r(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return "leading " + mo11088d() + ", storage " + mo11086b() + ", trailing " + mo11090f() + ' ' + CollectionsKt.joinToString$default(this.f8493a, " ", null, null, 0, null, null, 62, null);
    }
}
