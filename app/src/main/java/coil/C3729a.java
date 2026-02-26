package coil;

import coil.decode.InterfaceC3745i;
import coil.fetch.C3776k;
import coil.fetch.InterfaceC3773h;
import coil.request.C3799k;
import coil.util.AbstractC3819c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p323j6.InterfaceC17438b;
import p356k6.InterfaceC17685d;

/* renamed from: coil.a */
/* loaded from: classes3.dex */
public final class C3729a {

    /* renamed from: a */
    public final List f12730a;

    /* renamed from: b */
    public final List f12731b;

    /* renamed from: c */
    public final List f12732c;

    /* renamed from: d */
    public final List f12733d;

    /* renamed from: e */
    public final List f12734e;

    public /* synthetic */ C3729a(List list, List list2, List list3, List list4, List list5, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, list4, list5);
    }

    /* renamed from: a */
    public final List m16076a() {
        return this.f12734e;
    }

    /* renamed from: b */
    public final List m16077b() {
        return this.f12733d;
    }

    /* renamed from: c */
    public final List m16078c() {
        return this.f12730a;
    }

    /* renamed from: d */
    public final List m16079d() {
        return this.f12732c;
    }

    /* renamed from: e */
    public final List m16080e() {
        return this.f12731b;
    }

    /* renamed from: f */
    public final String m16081f(Object obj, C3799k c3799k) {
        List list = this.f12732c;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Pair pair = (Pair) list.get(i11);
            InterfaceC17438b interfaceC17438b = (InterfaceC17438b) pair.component1();
            if (((Class) pair.component2()).isAssignableFrom(obj.getClass())) {
                Intrinsics.checkNotNull(interfaceC17438b, "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>");
                String strMo56974a = interfaceC17438b.mo56974a(obj, c3799k);
                if (strMo56974a != null) {
                    return strMo56974a;
                }
            }
        }
        return null;
    }

    /* renamed from: g */
    public final Object m16082g(Object obj, C3799k c3799k) {
        List list = this.f12731b;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Pair pair = (Pair) list.get(i11);
            InterfaceC17685d interfaceC17685d = (InterfaceC17685d) pair.component1();
            if (((Class) pair.component2()).isAssignableFrom(obj.getClass())) {
                Intrinsics.checkNotNull(interfaceC17685d, "null cannot be cast to non-null type coil.map.Mapper<kotlin.Any, *>");
                Object objMo57607a = interfaceC17685d.mo57607a(obj, c3799k);
                if (objMo57607a != null) {
                    obj = objMo57607a;
                }
            }
        }
        return obj;
    }

    /* renamed from: h */
    public final a m16083h() {
        return new a(this);
    }

    /* renamed from: i */
    public final Pair m16084i(C3776k c3776k, C3799k c3799k, ImageLoader imageLoader, int i11) {
        int size = this.f12734e.size();
        while (i11 < size) {
            InterfaceC3745i interfaceC3745iMo16139a = ((InterfaceC3745i.a) this.f12734e.get(i11)).mo16139a(c3776k, c3799k, imageLoader);
            if (interfaceC3745iMo16139a != null) {
                return TuplesKt.m57998to(interfaceC3745iMo16139a, Integer.valueOf(i11));
            }
            i11++;
        }
        return null;
    }

    /* renamed from: j */
    public final Pair m16085j(Object obj, C3799k c3799k, ImageLoader imageLoader, int i11) {
        int size = this.f12733d.size();
        while (i11 < size) {
            Pair pair = (Pair) this.f12733d.get(i11);
            InterfaceC3773h.a aVar = (InterfaceC3773h.a) pair.component1();
            if (((Class) pair.component2()).isAssignableFrom(obj.getClass())) {
                Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type coil.fetch.Fetcher.Factory<kotlin.Any>");
                InterfaceC3773h interfaceC3773hMo16264a = aVar.mo16264a(obj, c3799k, imageLoader);
                if (interfaceC3773hMo16264a != null) {
                    return TuplesKt.m57998to(interfaceC3773hMo16264a, Integer.valueOf(i11));
                }
            }
            i11++;
        }
        return null;
    }

    public C3729a(List list, List list2, List list3, List list4, List list5) {
        this.f12730a = list;
        this.f12731b = list2;
        this.f12732c = list3;
        this.f12733d = list4;
        this.f12734e = list5;
    }

    /* renamed from: coil.a$a */
    public static final class a {

        /* renamed from: a */
        public final List f12735a;

        /* renamed from: b */
        public final List f12736b;

        /* renamed from: c */
        public final List f12737c;

        /* renamed from: d */
        public final List f12738d;

        /* renamed from: e */
        public final List f12739e;

        public a() {
            this.f12735a = new ArrayList();
            this.f12736b = new ArrayList();
            this.f12737c = new ArrayList();
            this.f12738d = new ArrayList();
            this.f12739e = new ArrayList();
        }

        /* renamed from: a */
        public final a m16086a(InterfaceC3745i.a aVar) {
            this.f12739e.add(aVar);
            return this;
        }

        /* renamed from: b */
        public final a m16087b(InterfaceC3773h.a aVar, Class cls) {
            this.f12738d.add(TuplesKt.m57998to(aVar, cls));
            return this;
        }

        /* renamed from: c */
        public final a m16088c(InterfaceC17438b interfaceC17438b, Class cls) {
            this.f12737c.add(TuplesKt.m57998to(interfaceC17438b, cls));
            return this;
        }

        /* renamed from: d */
        public final a m16089d(InterfaceC17685d interfaceC17685d, Class cls) {
            this.f12736b.add(TuplesKt.m57998to(interfaceC17685d, cls));
            return this;
        }

        /* renamed from: e */
        public final C3729a m16090e() {
            return new C3729a(AbstractC3819c.m16512a(this.f12735a), AbstractC3819c.m16512a(this.f12736b), AbstractC3819c.m16512a(this.f12737c), AbstractC3819c.m16512a(this.f12738d), AbstractC3819c.m16512a(this.f12739e), null);
        }

        /* renamed from: f */
        public final List m16091f() {
            return this.f12739e;
        }

        /* renamed from: g */
        public final List m16092g() {
            return this.f12738d;
        }

        public a(C3729a c3729a) {
            this.f12735a = CollectionsKt.toMutableList((Collection) c3729a.m16078c());
            this.f12736b = CollectionsKt.toMutableList((Collection) c3729a.m16080e());
            this.f12737c = CollectionsKt.toMutableList((Collection) c3729a.m16079d());
            this.f12738d = CollectionsKt.toMutableList((Collection) c3729a.m16077b());
            this.f12739e = CollectionsKt.toMutableList((Collection) c3729a.m16076a());
        }
    }

    public C3729a() {
        this(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
    }
}
