package androidx.paging;

import androidx.paging.AbstractC2396o1;
import androidx.paging.AbstractC2397p;
import androidx.paging.PageEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes3.dex */
public final class PagePresenter implements InterfaceC2410v {

    /* renamed from: a */
    public final List f8416a;

    /* renamed from: b */
    public int f8417b;

    /* renamed from: c */
    public int f8418c;

    /* renamed from: d */
    public int f8419d;

    /* renamed from: f */
    public static final C2317a f8415f = new C2317a(null);

    /* renamed from: e */
    public static final PagePresenter f8414e = new PagePresenter(PageEvent.Insert.f8339g.m11009d());

    /* renamed from: androidx.paging.PagePresenter$a */
    public static final class C2317a {
        public C2317a() {
        }

        /* renamed from: a */
        public final PagePresenter m11101a() {
            PagePresenter pagePresenter = PagePresenter.f8414e;
            if (pagePresenter != null) {
                return pagePresenter;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.paging.PagePresenter<T>");
        }

        public /* synthetic */ C2317a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: androidx.paging.PagePresenter$b */
    public interface InterfaceC2318b {
        /* renamed from: a */
        void mo11102a(int i11, int i12);

        /* renamed from: b */
        void mo11103b(int i11, int i12);

        /* renamed from: c */
        void mo11104c(int i11, int i12);

        /* renamed from: d */
        void mo11105d(LoadType loadType, boolean z11, AbstractC2397p abstractC2397p);
    }

    public PagePresenter(PageEvent.Insert insertEvent) {
        Intrinsics.checkNotNullParameter(insertEvent, "insertEvent");
        this.f8416a = CollectionsKt.toMutableList((Collection) insertEvent.m11003l());
        this.f8417b = m11094j(insertEvent.m11003l());
        this.f8418c = insertEvent.m11005n();
        this.f8419d = insertEvent.m11004m();
    }

    @Override // androidx.paging.InterfaceC2410v
    /* renamed from: b */
    public int mo11086b() {
        return this.f8417b;
    }

    /* renamed from: c */
    public final AbstractC2396o1.a m11087c(int i11) {
        int i12 = 0;
        int iMo11088d = i11 - mo11088d();
        while (iMo11088d >= ((C2378m1) this.f8416a.get(i12)).m11222b().size() && i12 < CollectionsKt.getLastIndex(this.f8416a)) {
            iMo11088d -= ((C2378m1) this.f8416a.get(i12)).m11222b().size();
            i12++;
        }
        return ((C2378m1) this.f8416a.get(i12)).m11226f(iMo11088d, i11 - mo11088d(), ((getSize() - i11) - mo11090f()) - 1, m11096l(), m11097m());
    }

    @Override // androidx.paging.InterfaceC2410v
    /* renamed from: d */
    public int mo11088d() {
        return this.f8418c;
    }

    /* renamed from: e */
    public final void m11089e(int i11) {
        if (i11 < 0 || i11 >= getSize()) {
            throw new IndexOutOfBoundsException("Index: " + i11 + ", Size: " + getSize());
        }
    }

    @Override // androidx.paging.InterfaceC2410v
    /* renamed from: f */
    public int mo11090f() {
        return this.f8419d;
    }

    /* renamed from: g */
    public final void m11091g(PageEvent.C2295a c2295a, InterfaceC2318b interfaceC2318b) {
        int size = getSize();
        LoadType loadTypeM11010g = c2295a.m11010g();
        LoadType loadType = LoadType.PREPEND;
        if (loadTypeM11010g != loadType) {
            int iMo11090f = mo11090f();
            this.f8417b = mo11086b() - m11092h(new IntRange(c2295a.m11012i(), c2295a.m11011h()));
            this.f8419d = c2295a.m11014k();
            int size2 = getSize() - size;
            if (size2 > 0) {
                interfaceC2318b.mo11102a(size, size2);
            } else if (size2 < 0) {
                interfaceC2318b.mo11103b(size + size2, -size2);
            }
            int iM11014k = c2295a.m11014k() - (iMo11090f - (size2 < 0 ? Math.min(iMo11090f, -size2) : 0));
            if (iM11014k > 0) {
                interfaceC2318b.mo11104c(getSize() - c2295a.m11014k(), iM11014k);
            }
            interfaceC2318b.mo11105d(LoadType.APPEND, false, AbstractC2397p.c.f8588d.m11310b());
            return;
        }
        int iMo11088d = mo11088d();
        this.f8417b = mo11086b() - m11092h(new IntRange(c2295a.m11012i(), c2295a.m11011h()));
        this.f8418c = c2295a.m11014k();
        int size3 = getSize() - size;
        if (size3 > 0) {
            interfaceC2318b.mo11102a(0, size3);
        } else if (size3 < 0) {
            interfaceC2318b.mo11103b(0, -size3);
        }
        int iMax = Math.max(0, iMo11088d + size3);
        int iM11014k2 = c2295a.m11014k() - iMax;
        if (iM11014k2 > 0) {
            interfaceC2318b.mo11104c(iMax, iM11014k2);
        }
        interfaceC2318b.mo11105d(loadType, false, AbstractC2397p.c.f8588d.m11310b());
    }

    @Override // androidx.paging.InterfaceC2410v
    public int getSize() {
        return mo11088d() + mo11086b() + mo11090f();
    }

    /* renamed from: h */
    public final int m11092h(IntRange intRange) {
        Iterator it = this.f8416a.iterator();
        int size = 0;
        while (it.hasNext()) {
            C2378m1 c2378m1 = (C2378m1) it.next();
            int[] iArrM11225e = c2378m1.m11225e();
            int length = iArrM11225e.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                if (intRange.contains(iArrM11225e[i11])) {
                    size += c2378m1.m11222b().size();
                    it.remove();
                    break;
                }
                i11++;
            }
        }
        return size;
    }

    @Override // androidx.paging.InterfaceC2410v
    /* renamed from: i */
    public Object mo11093i(int i11) {
        int size = this.f8416a.size();
        int i12 = 0;
        while (i12 < size) {
            int size2 = ((C2378m1) this.f8416a.get(i12)).m11222b().size();
            if (size2 > i11) {
                break;
            }
            i11 -= size2;
            i12++;
        }
        return ((C2378m1) this.f8416a.get(i12)).m11222b().get(i11);
    }

    /* renamed from: j */
    public final int m11094j(List list) {
        Iterator it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((C2378m1) it.next()).m11222b().size();
        }
        return size;
    }

    /* renamed from: k */
    public final Object m11095k(int i11) {
        m11089e(i11);
        int iMo11088d = i11 - mo11088d();
        if (iMo11088d < 0 || iMo11088d >= mo11086b()) {
            return null;
        }
        return mo11093i(iMo11088d);
    }

    /* renamed from: l */
    public final int m11096l() {
        Integer numMinOrNull = ArraysKt.minOrNull(((C2378m1) CollectionsKt.first(this.f8416a)).m11225e());
        Intrinsics.checkNotNull(numMinOrNull);
        return numMinOrNull.intValue();
    }

    /* renamed from: m */
    public final int m11097m() {
        Integer numMaxOrNull = ArraysKt.maxOrNull(((C2378m1) CollectionsKt.last(this.f8416a)).m11225e());
        Intrinsics.checkNotNull(numMaxOrNull);
        return numMaxOrNull.intValue();
    }

    /* renamed from: n */
    public final AbstractC2396o1.b m11098n() {
        int iMo11086b = mo11086b() / 2;
        return new AbstractC2396o1.b(iMo11086b, iMo11086b, m11096l(), m11097m());
    }

    /* renamed from: o */
    public final void m11099o(PageEvent.Insert insert, final InterfaceC2318b interfaceC2318b) {
        int iM11094j = m11094j(insert.m11003l());
        int size = getSize();
        int i11 = AbstractC2347c0.f8484a[insert.m11002k().ordinal()];
        if (i11 == 1) {
            throw new IllegalArgumentException();
        }
        if (i11 == 2) {
            int iMin = Math.min(mo11088d(), iM11094j);
            int iMo11088d = mo11088d() - iMin;
            int i12 = iM11094j - iMin;
            this.f8416a.addAll(0, insert.m11003l());
            this.f8417b = mo11086b() + iM11094j;
            this.f8418c = insert.m11005n();
            interfaceC2318b.mo11104c(iMo11088d, iMin);
            interfaceC2318b.mo11102a(0, i12);
            int size2 = (getSize() - size) - i12;
            if (size2 > 0) {
                interfaceC2318b.mo11102a(0, size2);
            } else if (size2 < 0) {
                interfaceC2318b.mo11103b(0, -size2);
            }
        } else if (i11 == 3) {
            int iMin2 = Math.min(mo11090f(), iM11094j);
            int iMo11088d2 = mo11088d() + mo11086b();
            int i13 = iM11094j - iMin2;
            List list = this.f8416a;
            list.addAll(list.size(), insert.m11003l());
            this.f8417b = mo11086b() + iM11094j;
            this.f8419d = insert.m11004m();
            interfaceC2318b.mo11104c(iMo11088d2, iMin2);
            interfaceC2318b.mo11102a(iMo11088d2 + iMin2, i13);
            int size3 = (getSize() - size) - i13;
            if (size3 > 0) {
                interfaceC2318b.mo11102a(getSize() - size3, size3);
            } else if (size3 < 0) {
                interfaceC2318b.mo11103b(getSize(), -size3);
            }
        }
        insert.m11001j().m11179a(new Function3<LoadType, Boolean, AbstractC2397p, Unit>() { // from class: androidx.paging.PagePresenter$insertPage$1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(LoadType loadType, Boolean bool, AbstractC2397p abstractC2397p) {
                invoke(loadType, bool.booleanValue(), abstractC2397p);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull LoadType type, boolean z11, @NotNull AbstractC2397p state) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(state, "state");
                interfaceC2318b.mo11105d(type, z11, state);
            }
        });
    }

    /* renamed from: p */
    public final void m11100p(PageEvent pageEvent, InterfaceC2318b callback) {
        Intrinsics.checkNotNullParameter(pageEvent, "pageEvent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (pageEvent instanceof PageEvent.Insert) {
            m11099o((PageEvent.Insert) pageEvent, callback);
            return;
        }
        if (pageEvent instanceof PageEvent.C2295a) {
            m11091g((PageEvent.C2295a) pageEvent, callback);
        } else if (pageEvent instanceof PageEvent.C2296b) {
            PageEvent.C2296b c2296b = (PageEvent.C2296b) pageEvent;
            callback.mo11105d(c2296b.m11017i(), c2296b.m11015g(), c2296b.m11016h());
        }
    }

    public String toString() {
        int iMo11086b = mo11086b();
        ArrayList arrayList = new ArrayList(iMo11086b);
        for (int i11 = 0; i11 < iMo11086b; i11++) {
            arrayList.add(mo11093i(i11));
        }
        return "[(" + mo11088d() + " placeholders), " + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null) + ", (" + mo11090f() + " placeholders)]";
    }
}
