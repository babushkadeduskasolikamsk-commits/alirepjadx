package p400lw;

import androidx.paging.AbstractC2394o;
import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.C8682a;
import com.fusion.nodes.attribute.C8811a;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.LazyListNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p400lw.AbstractC18993g;
import p690vy.AbstractC22597c;

/* renamed from: lw.c */
/* loaded from: classes.dex */
public final class C18989c implements InterfaceC18988b {

    /* renamed from: c */
    public int f55338c;

    /* renamed from: d */
    public C8811a f55339d;

    /* renamed from: e */
    public c f55340e;

    /* renamed from: f */
    public boolean f55341f;

    /* renamed from: i */
    public boolean f55344i;

    /* renamed from: a */
    public final C18987a f55336a = new C18987a();

    /* renamed from: b */
    public final Map f55337b = new LinkedHashMap();

    /* renamed from: g */
    public final List f55342g = new ArrayList();

    /* renamed from: h */
    public final List f55343h = new ArrayList();

    /* renamed from: lw.c$a */
    public static final class a {

        /* renamed from: a */
        public final List f55345a;

        /* renamed from: b */
        public final List f55346b;

        public /* synthetic */ a(List list, List list2, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, list2);
        }

        /* renamed from: a */
        public final List m60926a() {
            return this.f55346b;
        }

        /* renamed from: b */
        public final List m60927b() {
            return this.f55345a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C18991e.m60939d(this.f55345a, aVar.f55345a) && Intrinsics.areEqual(this.f55346b, aVar.f55346b);
        }

        public int hashCode() {
            return (C18991e.m60940e(this.f55345a) * 31) + this.f55346b.hashCode();
        }

        public String toString() {
            return "ArrayAdditionPath(path=" + C18991e.m60941f(this.f55345a) + ", arrayAdditions=" + this.f55346b + ")";
        }

        public a(List path, List arrayAdditions) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(arrayAdditions, "arrayAdditions");
            this.f55345a = path;
            this.f55346b = arrayAdditions;
        }
    }

    /* renamed from: lw.c$b */
    public static final class b {

        /* renamed from: a */
        public final List f55347a;

        /* renamed from: b */
        public final boolean f55348b;

        /* renamed from: c */
        public final C8811a f55349c;

        public /* synthetic */ b(List list, boolean z11, C8811a c8811a, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, z11, c8811a);
        }

        /* renamed from: a */
        public final C8811a m60928a() {
            return this.f55349c;
        }

        /* renamed from: b */
        public final boolean m60929b(List path) {
            Intrinsics.checkNotNullParameter(path, "path");
            return this.f55348b ? AbstractC22597c.m72000a(path, this.f55347a) : C18991e.m60939d(this.f55347a, path);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C18991e.m60939d(this.f55347a, bVar.f55347a) && this.f55348b == bVar.f55348b && Intrinsics.areEqual(this.f55349c, bVar.f55349c);
        }

        public int hashCode() {
            int iM60940e = ((C18991e.m60940e(this.f55347a) * 31) + AbstractC2394o.m11299a(this.f55348b)) * 31;
            C8811a c8811a = this.f55349c;
            return iM60940e + (c8811a == null ? 0 : C8811a.m33154e(c8811a.m33156g()));
        }

        public String toString() {
            return "PathInfo(path=" + C18991e.m60941f(this.f55347a) + ", isInDepth=" + this.f55348b + ", arrayAdditionWatcherInfo=" + this.f55349c + ")";
        }

        public b(List path, boolean z11, C8811a c8811a) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.f55347a = path;
            this.f55348b = z11;
            this.f55349c = c8811a;
        }
    }

    /* renamed from: lw.c$c */
    public static final class c {

        /* renamed from: a */
        public final InterfaceC18994h f55350a;

        /* renamed from: b */
        public final List f55351b;

        public c(InterfaceC18994h watcher) {
            Intrinsics.checkNotNullParameter(watcher, "watcher");
            this.f55350a = watcher;
            this.f55351b = new ArrayList();
        }

        /* renamed from: a */
        public final void m60930a(List path, boolean z11, C8811a c8811a) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.f55351b.add(new b(path, z11, c8811a, null));
        }

        /* renamed from: b */
        public final FusionContext m60931b() {
            return this.f55350a.getContext();
        }

        /* renamed from: c */
        public final List m60932c() {
            return this.f55351b;
        }

        /* renamed from: d */
        public final InterfaceC18994h m60933d() {
            return this.f55350a;
        }

        public String toString() {
            return super.toString() + "[watcher=" + this.f55350a + "]";
        }
    }

    @Override // p400lw.InterfaceC18988b
    /* renamed from: a */
    public Object mo60911a(List path, InterfaceC8554b context) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM60901g = this.f55336a.m60901g(path);
        c cVar = this.f55340e;
        if (cVar != null) {
            cVar.m60930a(path, this.f55338c != 0 && m60918h(objM60901g), this.f55339d);
        }
        return objM60901g;
    }

    /* renamed from: b */
    public final void m60912b() {
        this.f55342g.clear();
        this.f55343h.clear();
        this.f55341f = false;
    }

    /* renamed from: c */
    public final void m60913c(InterfaceC18994h watcher) {
        Intrinsics.checkNotNullParameter(watcher, "watcher");
        c cVar = this.f55340e;
        if (cVar != null) {
            if (watcher.getContext() == cVar.m60931b()) {
                if (!cVar.m60932c().isEmpty()) {
                    this.f55337b.put(watcher, cVar.m60932c());
                }
            } else if (watcher == cVar.m60933d()) {
                throw new IllegalArgumentException(("Initial recording must be started from parent molecule: " + cVar).toString());
            }
        }
        this.f55340e = null;
    }

    /* renamed from: d */
    public final int m60914d() {
        return this.f55338c;
    }

    /* renamed from: e */
    public final List m60915e() {
        if (this.f55343h.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Map map = this.f55337b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (((InterfaceC18994h) entry.getKey()).mo33166d() instanceof LazyListNode) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        for (a aVar : this.f55343h) {
            if (!aVar.m60926a().isEmpty()) {
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    InterfaceC18994h interfaceC18994h = (InterfaceC18994h) entry2.getKey();
                    for (b bVar : (List) entry2.getValue()) {
                        if (bVar.m60929b(aVar.m60927b())) {
                            interfaceC18994h.m60950a();
                            C8811a c8811aM60928a = bVar.m60928a();
                            if (c8811aM60928a == null) {
                                return null;
                            }
                            int iM33156g = c8811aM60928a.m33156g();
                            for (C8682a c8682a : aVar.m60926a()) {
                                AbstractC8853p abstractC8853pMo33166d = interfaceC18994h.mo33166d();
                                LazyListNode lazyListNode = abstractC8853pMo33166d instanceof LazyListNode ? (LazyListNode) abstractC8853pMo33166d : null;
                                if (lazyListNode == null) {
                                    return null;
                                }
                                arrayList.add(new C18992f(lazyListNode, c8682a, iM33156g, null));
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public final AbstractC18993g m60916f() {
        if (this.f55341f) {
            return AbstractC18993g.a.f55356a;
        }
        List listM60915e = m60915e();
        if (listM60915e == null) {
            return AbstractC18993g.a.f55356a;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = this.f55342g.iterator();
        while (it.hasNext()) {
            List listM60942g = ((C18991e) it.next()).m60942g();
            for (Map.Entry entry : this.f55337b.entrySet()) {
                InterfaceC18994h interfaceC18994h = (InterfaceC18994h) entry.getKey();
                Iterator it2 = ((List) entry.getValue()).iterator();
                while (it2.hasNext()) {
                    if (((b) it2.next()).m60929b(listM60942g)) {
                        interfaceC18994h.m60950a();
                        linkedHashSet.add(interfaceC18994h.mo33165b());
                    }
                }
            }
        }
        return new AbstractC18993g.b(linkedHashSet, listM60915e);
    }

    /* renamed from: g */
    public final boolean m60917g() {
        return (this.f55342g.isEmpty() && this.f55343h.isEmpty()) ? false : true;
    }

    /* renamed from: h */
    public final boolean m60918h(Object obj) {
        if (obj instanceof Map) {
            return true;
        }
        return obj instanceof List;
    }

    /* renamed from: i */
    public final void m60919i(InterfaceC18994h watcher) {
        Intrinsics.checkNotNullParameter(watcher, "watcher");
        this.f55337b.remove(watcher);
    }

    /* renamed from: j */
    public final boolean m60920j(InterfaceC8554b context, List path, Object obj, List arrayAdditions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(arrayAdditions, "arrayAdditions");
        if (this.f55340e != null) {
            throw new IllegalArgumentException(("Cannot mutate state during attribute evaluation " + this).toString());
        }
        boolean z11 = m60918h(this.f55336a.m60908n(context, obj, path)) || m60918h(obj);
        if (this.f55344i) {
            return false;
        }
        if (arrayAdditions.isEmpty()) {
            if (z11) {
                this.f55341f = true;
            }
            this.f55342g.add(C18991e.m60936a(path));
        } else {
            this.f55343h.add(new a(path, arrayAdditions, null));
        }
        return true;
    }

    /* renamed from: k */
    public final void m60921k(int i11) {
        this.f55338c = i11;
    }

    /* renamed from: l */
    public final void m60922l(InterfaceC18994h watcher) {
        Intrinsics.checkNotNullParameter(watcher, "watcher");
        c cVar = this.f55340e;
        if (cVar == null) {
            this.f55340e = new c(watcher);
            return;
        }
        FusionContext fusionContextM60931b = cVar.m60931b();
        InterfaceC18994h interfaceC18994hM60933d = cVar.m60933d();
        if (Intrinsics.areEqual(watcher.getContext(), fusionContextM60931b) || watcher == interfaceC18994hM60933d) {
            throw new IllegalArgumentException(("Double recording of same attribute: " + this.f55340e).toString());
        }
    }

    /* renamed from: m */
    public final Object m60923m(C8811a c8811a, Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (this.f55339d == null) {
            this.f55339d = c8811a;
            Object objInvoke = action.invoke();
            this.f55339d = null;
            return objInvoke;
        }
        throw new IllegalArgumentException(("Recording of array addition is already started: " + c8811a).toString());
    }

    /* renamed from: n */
    public final Object m60924n(Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.f55344i = true;
        Object objInvoke = action.invoke();
        this.f55344i = false;
        return objInvoke;
    }

    /* renamed from: o */
    public final Object m60925o(Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C8811a c8811a = this.f55339d;
        this.f55339d = null;
        Object objInvoke = action.invoke();
        this.f55339d = c8811a;
        return objInvoke;
    }
}
