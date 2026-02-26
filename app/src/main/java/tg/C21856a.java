package tg;

import android.net.Uri;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p518qg.InterfaceC20473a;
import p554rg.AbstractC20815g;
import p554rg.C20809a;
import sg.C21540g;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;
import sg.InterfaceC21538e;

/* renamed from: tg.a */
/* loaded from: classes4.dex */
public final class C21856a implements InterfaceC21538e {

    /* renamed from: b */
    public final InterfaceC5141d f64910b;

    public C21856a(InterfaceC5141d presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.f64910b = presenter;
    }

    @Override // sg.InterfaceC21538e
    /* renamed from: a */
    public boolean mo69135a(Uri uri, Map params, InterfaceC5178m interfaceC5178m) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            return new a(null, null, null, 0, 15, null).mo69127a(uri, params, this.f64910b, new C21857b(CollectionsKt.listOfNotNull(interfaceC5178m)));
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    @Override // sg.InterfaceC21538e
    /* renamed from: b */
    public boolean mo69136b(String str, Map map, InterfaceC5178m interfaceC5178m) {
        return InterfaceC21538e.b.m69137a(this, str, map, interfaceC5178m);
    }

    /* renamed from: tg.a$a */
    public static final class a implements InterfaceC21536c {

        /* renamed from: a */
        public final List f64911a;

        /* renamed from: b */
        public final List f64912b;

        /* renamed from: c */
        public final InterfaceC20473a f64913c;

        /* renamed from: d */
        public final int f64914d;

        public a(List interceptors, List coordinators, InterfaceC20473a interfaceC20473a, int i11) {
            Intrinsics.checkNotNullParameter(interceptors, "interceptors");
            Intrinsics.checkNotNullParameter(coordinators, "coordinators");
            this.f64911a = interceptors;
            this.f64912b = coordinators;
            this.f64913c = interfaceC20473a;
            this.f64914d = i11;
        }

        /* renamed from: c */
        public static /* synthetic */ a m69838c(a aVar, List list, List list2, InterfaceC20473a interfaceC20473a, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                list = aVar.f64911a;
            }
            if ((i12 & 2) != 0) {
                list2 = aVar.f64912b;
            }
            if ((i12 & 4) != 0) {
                interfaceC20473a = aVar.f64913c;
            }
            if ((i12 & 8) != 0) {
                i11 = aVar.f64914d;
            }
            return aVar.m69839b(list, list2, interfaceC20473a, i11);
        }

        @Override // sg.InterfaceC21536c
        /* renamed from: a */
        public boolean mo69127a(Uri uri, Map params, InterfaceC5141d presenter, InterfaceC21536c.a screenCloseCallbackList) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(presenter, "presenter");
            Intrinsics.checkNotNullParameter(screenCloseCallbackList, "screenCloseCallbackList");
            Boolean boolM69844h = m69844h(uri, params, presenter, screenCloseCallbackList);
            if (boolM69844h != null) {
                return boolM69844h.booleanValue();
            }
            Boolean boolM69843g = m69843g(uri, params, presenter, screenCloseCallbackList);
            if (boolM69843g != null) {
                return boolM69843g.booleanValue();
            }
            return false;
        }

        /* renamed from: b */
        public final a m69839b(List interceptors, List coordinators, InterfaceC20473a interfaceC20473a, int i11) {
            Intrinsics.checkNotNullParameter(interceptors, "interceptors");
            Intrinsics.checkNotNullParameter(coordinators, "coordinators");
            return new a(interceptors, coordinators, interfaceC20473a, i11);
        }

        /* renamed from: d */
        public final InterfaceC20473a m69840d(Uri uri) {
            Object next;
            Iterator it = this.f64912b.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                List listMo17402a = ((InterfaceC20473a) next).mo17402a();
                if (!(listMo17402a instanceof Collection) || !listMo17402a.isEmpty()) {
                    Iterator it2 = listMo17402a.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC20815g.m66662a((C20809a) it2.next(), uri)) {
                            break loop0;
                        }
                    }
                }
            }
            InterfaceC20473a interfaceC20473a = (InterfaceC20473a) next;
            return interfaceC20473a == null ? this.f64913c : interfaceC20473a;
        }

        /* renamed from: e */
        public final Integer m69841e(Uri uri) {
            int i11 = this.f64914d + 1;
            int lastIndex = CollectionsKt.getLastIndex(this.f64911a);
            if (i11 > lastIndex) {
                return null;
            }
            while (!m69842f((InterfaceC21534a) this.f64911a.get(i11), uri)) {
                if (i11 == lastIndex) {
                    return null;
                }
                i11++;
            }
            return Integer.valueOf(i11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f64911a, aVar.f64911a) && Intrinsics.areEqual(this.f64912b, aVar.f64912b) && Intrinsics.areEqual(this.f64913c, aVar.f64913c) && this.f64914d == aVar.f64914d;
        }

        /* renamed from: f */
        public final boolean m69842f(InterfaceC21534a interfaceC21534a, Uri uri) {
            List listMo16851a = interfaceC21534a.mo16851a();
            if (listMo16851a.isEmpty()) {
                return true;
            }
            List list = listMo16851a;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC20815g.m66663b((C20809a) it.next(), uri)) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: g */
        public final Boolean m69843g(Uri uri, Map map, InterfaceC5141d interfaceC5141d, InterfaceC21536c.a aVar) {
            InterfaceC20473a interfaceC20473aM69840d = m69840d(uri);
            InterfaceC5178m interfaceC5178mM69132d = aVar.m69132d();
            PresenterImpl.C5149a c5149a = PresenterImpl.f17930k;
            c5149a.m21066b(interfaceC5178mM69132d);
            Boolean boolValueOf = interfaceC20473aM69840d != null ? Boolean.valueOf(interfaceC20473aM69840d.mo17443b(uri, map, interfaceC5141d, interfaceC5178mM69132d)) : null;
            c5149a.m21066b(null);
            return boolValueOf;
        }

        /* renamed from: h */
        public final Boolean m69844h(Uri uri, Map map, InterfaceC5141d interfaceC5141d, InterfaceC21536c.a aVar) {
            Integer numM69841e = m69841e(uri);
            if (numM69841e == null) {
                return null;
            }
            int iIntValue = numM69841e.intValue();
            return Boolean.valueOf(((InterfaceC21534a) this.f64911a.get(iIntValue)).mo16852b(m69838c(this, null, null, null, iIntValue, 7, null), uri, map, interfaceC5141d, aVar));
        }

        public int hashCode() {
            int iHashCode = ((this.f64911a.hashCode() * 31) + this.f64912b.hashCode()) * 31;
            InterfaceC20473a interfaceC20473a = this.f64913c;
            return ((iHashCode + (interfaceC20473a == null ? 0 : interfaceC20473a.hashCode())) * 31) + this.f64914d;
        }

        public String toString() {
            return "InterceptorChainImpl(interceptors=" + this.f64911a + ", coordinators=" + this.f64912b + ", fallbackCoordinator=" + this.f64913c + ", interceptorIndex=" + this.f64914d + ")";
        }

        public /* synthetic */ a(List list, List list2, InterfaceC20473a interfaceC20473a, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? CollectionsKt.toList(C21540g.f63831a.m69147c()) : list, (i12 & 2) != 0 ? CollectionsKt.toList(C21540g.f63831a.m69145a()) : list2, (i12 & 4) != 0 ? C21540g.f63831a.m69146b() : interfaceC20473a, (i12 & 8) != 0 ? -1 : i11);
        }
    }
}
