package com.fusion.nodes.standard;

import androidx.paging.AbstractC2394o;
import com.fusion.FusionContext;
import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.FusionScope;
import com.fusion.parser.atom.standard.C8858c;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kw.InterfaceC18805o;

/* renamed from: com.fusion.nodes.standard.g */
/* loaded from: classes.dex */
public final class C8844g {

    /* renamed from: a */
    public final FusionScope f27503a;

    /* renamed from: b */
    public final FusionContext f27504b;

    /* renamed from: c */
    public final int f27505c;

    /* renamed from: d */
    public final int f27506d;

    /* renamed from: e */
    public final int f27507e;

    /* renamed from: f */
    public final a f27508f;

    /* renamed from: g */
    public final boolean f27509g;

    /* renamed from: h */
    public final int f27510h;

    /* renamed from: com.fusion.nodes.standard.g$a */
    public static final class a {

        /* renamed from: a */
        public final List f27511a;

        /* renamed from: b */
        public final boolean f27512b;

        /* renamed from: c */
        public final List f27513c;

        /* renamed from: d */
        public final C8810a f27514d;

        public a(List items, boolean z11, List lazyListCells, C8810a partAttributes) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(lazyListCells, "lazyListCells");
            Intrinsics.checkNotNullParameter(partAttributes, "partAttributes");
            this.f27511a = items;
            this.f27512b = z11;
            this.f27513c = lazyListCells;
            this.f27514d = partAttributes;
        }

        /* renamed from: a */
        public final boolean m33317a() {
            return this.f27512b;
        }

        /* renamed from: b */
        public final List m33318b() {
            return this.f27511a;
        }

        /* renamed from: c */
        public final List m33319c() {
            return this.f27513c;
        }

        /* renamed from: d */
        public final C8810a m33320d() {
            return this.f27514d;
        }

        /* renamed from: e */
        public final boolean m33321e(a other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return m33322f(this.f27511a, other.f27511a) && this.f27512b == other.f27512b && this.f27513c == other.f27513c && this.f27514d == other.f27514d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f27511a, aVar.f27511a) && this.f27512b == aVar.f27512b && Intrinsics.areEqual(this.f27513c, aVar.f27513c) && Intrinsics.areEqual(this.f27514d, aVar.f27514d);
        }

        /* renamed from: f */
        public final boolean m33322f(List list, List list2) {
            if (list == list2) {
                return true;
            }
            if ((list instanceof InterfaceC18805o) && (list2 instanceof InterfaceC18805o)) {
                return ((InterfaceC18805o) list).mo60502b((InterfaceC18805o) list2);
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f27511a.hashCode() * 31) + AbstractC2394o.m11299a(this.f27512b)) * 31) + this.f27513c.hashCode()) * 31) + this.f27514d.hashCode();
        }

        public String toString() {
            return "DslAttributes(items=" + this.f27511a + ", indexOnly=" + this.f27512b + ", lazyListCells=" + this.f27513c + ", partAttributes=" + this.f27514d + ")";
        }
    }

    public C8844g(FusionScope fusionScope, FusionContext context, int i11, int i12, int i13, a attributes, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.f27503a = fusionScope;
        this.f27504b = context;
        this.f27505c = i11;
        this.f27506d = i12;
        this.f27507e = i13;
        this.f27508f = attributes;
        this.f27509g = z11;
        this.f27510h = attributes.m33318b().size();
    }

    /* renamed from: b */
    public final boolean m33305b() {
        List listM33318b = this.f27508f.m33318b();
        return (listM33318b instanceof InterfaceC18805o) || !TypeIntrinsics.isMutableList(listM33318b);
    }

    /* renamed from: c */
    public final Object m33306c(FusionScope fusionScope, C8858c c8858c) {
        return c8858c.m33482a().m33144a(this.f27505c, AtomTypes.f27163d.m32981m().m65647j(), this.f27504b, fusionScope);
    }

    /* renamed from: d */
    public final ViewNodeFactory m33307d(int i11) {
        Pair pairM33316m = m33316m(i11);
        if (pairM33316m == null) {
            return null;
        }
        return ((C8858c) pairM33316m.component2()).m33483b();
    }

    /* renamed from: e */
    public final FusionContext m33308e() {
        return this.f27504b;
    }

    /* renamed from: f */
    public final List m33309f() {
        return this.f27508f.m33318b();
    }

    /* renamed from: g */
    public final int m33310g() {
        return this.f27506d;
    }

    /* renamed from: h */
    public final int m33311h() {
        return this.f27510h;
    }

    /* renamed from: i */
    public final boolean m33312i(C8844g other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.f27508f.m33321e(other.f27508f) && this.f27504b == other.f27504b && this.f27505c == other.f27505c && this.f27506d == other.f27506d && this.f27507e == other.f27507e && this.f27509g == other.f27509g;
    }

    /* renamed from: j */
    public final boolean m33313j() {
        return this.f27509g;
    }

    /* renamed from: k */
    public final C8847j m33314k(int i11) {
        AtomTypes.f27163d.m32981m();
        Pair pairM33316m = m33316m(i11);
        if (pairM33316m == null) {
            return null;
        }
        FusionScope fusionScope = (FusionScope) pairM33316m.component1();
        C8858c c8858c = (C8858c) pairM33316m.component2();
        ViewNodeFactory viewNodeFactoryM33483b = c8858c.m33483b();
        if (viewNodeFactoryM33483b == null) {
            return null;
        }
        return new C8847j(m33306c(fusionScope, c8858c), c8858c.m33482a(), this.f27508f.m33320d(), this.f27507e, this.f27504b, fusionScope, viewNodeFactoryM33483b, i11, (this.f27508f.m33318b().size() - i11) - 1);
    }

    /* renamed from: l */
    public final void m33315l(InterfaceC18805o.a observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        List listM33318b = this.f27508f.m33318b();
        Intrinsics.checkNotNull(listM33318b, "null cannot be cast to non-null type com.fusion.data.ObservableList");
        ((InterfaceC18805o) listM33318b).mo60503d(observer);
    }

    /* renamed from: m */
    public final Pair m33316m(int i11) {
        Object next;
        FusionScope.C8809a c8809a = FusionScope.f27302j;
        FusionScope fusionScope = this.f27503a;
        Object obj = this.f27508f.m33318b().get(i11);
        if (this.f27508f.m33317a()) {
            obj = null;
        }
        FusionScope fusionScopeM33141e = c8809a.m33141e(fusionScope, i11, obj);
        Iterator it = this.f27508f.m33319c().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((C8858c) next).m33486e(this.f27504b, fusionScopeM33141e)) {
                break;
            }
        }
        C8858c c8858c = (C8858c) next;
        if (c8858c == null) {
            return null;
        }
        return TuplesKt.m57998to(fusionScopeM33141e, c8858c);
    }
}
