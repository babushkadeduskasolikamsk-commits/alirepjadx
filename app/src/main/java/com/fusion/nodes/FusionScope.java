package com.fusion.nodes;

import com.fusion.nodes.FusionScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.json.C18668a;
import kotlinx.serialization.json.JsonElement;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import p536qy.AbstractC20555a;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22159q2;
import ua0.C22101f;
import ua0.C22109g2;
import ua0.C22178v0;
import ua0.C22183w1;
import ua0.InterfaceC22137m0;
import va0.C22461p;

/* loaded from: classes.dex */
public final class FusionScope {

    /* renamed from: j */
    public static final C8809a f27302j = new C8809a(null);

    /* renamed from: a */
    public final List f27303a;

    /* renamed from: b */
    public final List f27304b;

    /* renamed from: c */
    public final List f27305c;

    /* renamed from: d */
    public final List f27306d;

    /* renamed from: e */
    public final List f27307e;

    /* renamed from: f */
    public final List f27308f;

    /* renamed from: g */
    public final List f27309g;

    /* renamed from: h */
    public final AbstractC20555a f27310h;

    /* renamed from: i */
    public final Lazy f27311i;

    /* renamed from: com.fusion.nodes.FusionScope$a */
    public static final class C8809a {
        public /* synthetic */ C8809a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final FusionScope m33137a(FusionScope fusionScope, int i11, Object obj) {
            FusionScope fusionScopeM33117l;
            return (fusionScope == null || (fusionScopeM33117l = FusionScope.m33117l(fusionScope, CollectionsKt.plus((Collection<? extends Pair>) fusionScope.f27303a, TuplesKt.m57998to(Integer.valueOf(i11), obj)), null, null, null, null, null, null, null, 254, null)) == null) ? new FusionScope(CollectionsKt.listOf(TuplesKt.m57998to(Integer.valueOf(i11), obj)), null, null, null, null, null, null, null, 254, null) : fusionScopeM33117l;
        }

        /* renamed from: b */
        public final FusionScope m33138b(FusionScope fusionScope, Object obj) {
            FusionScope fusionScopeM33117l;
            return (fusionScope == null || (fusionScopeM33117l = FusionScope.m33117l(fusionScope, null, null, null, CollectionsKt.plus((Collection<? extends Object>) fusionScope.f27306d, obj), null, null, null, null, 247, null)) == null) ? new FusionScope(null, null, null, CollectionsKt.listOf(obj), null, null, null, null, 247, null) : fusionScopeM33117l;
        }

        /* renamed from: c */
        public final FusionScope m33139c(FusionScope fusionScope, int i11, Object obj) {
            FusionScope fusionScopeM33117l;
            return (fusionScope == null || (fusionScopeM33117l = FusionScope.m33117l(fusionScope, null, null, null, null, null, null, CollectionsKt.plus((Collection<? extends Pair>) fusionScope.f27309g, TuplesKt.m57998to(Integer.valueOf(i11), obj)), null, 191, null)) == null) ? new FusionScope(null, null, null, null, null, null, CollectionsKt.listOf(TuplesKt.m57998to(Integer.valueOf(i11), obj)), null, 191, null) : fusionScopeM33117l;
        }

        /* renamed from: d */
        public final FusionScope m33140d(FusionScope fusionScope, int i11, Object obj) {
            FusionScope fusionScopeM33117l;
            return (fusionScope == null || (fusionScopeM33117l = FusionScope.m33117l(fusionScope, null, null, null, null, CollectionsKt.plus((Collection<? extends Pair>) fusionScope.f27307e, TuplesKt.m57998to(Integer.valueOf(i11), obj)), null, null, null, 239, null)) == null) ? new FusionScope(null, null, null, null, CollectionsKt.listOf(TuplesKt.m57998to(Integer.valueOf(i11), obj)), null, null, null, 239, null) : fusionScopeM33117l;
        }

        /* renamed from: e */
        public final FusionScope m33141e(FusionScope fusionScope, int i11, Object obj) {
            FusionScope fusionScopeM33117l;
            return (fusionScope == null || (fusionScopeM33117l = FusionScope.m33117l(fusionScope, null, null, null, null, null, CollectionsKt.plus((Collection<? extends Pair>) fusionScope.f27308f, TuplesKt.m57998to(Integer.valueOf(i11), obj)), null, null, 223, null)) == null) ? new FusionScope(null, null, null, null, null, CollectionsKt.listOf(TuplesKt.m57998to(Integer.valueOf(i11), obj)), null, null, 223, null) : fusionScopeM33117l;
        }

        /* renamed from: f */
        public final FusionScope m33142f(FusionScope fusionScope, Object obj, Object obj2) {
            FusionScope fusionScopeM33117l;
            return (fusionScope == null || (fusionScopeM33117l = FusionScope.m33117l(fusionScope, null, CollectionsKt.plus((Collection<? extends Object>) fusionScope.f27304b, obj), CollectionsKt.plus((Collection<? extends Object>) fusionScope.f27305c, obj2), null, null, null, null, null, 249, null)) == null) ? new FusionScope(null, CollectionsKt.listOf(obj), CollectionsKt.listOf(obj2), null, null, null, null, null, 249, null) : fusionScopeM33117l;
        }

        /* renamed from: g */
        public final FusionScope m33143g(FusionScope fusionScope, AbstractC20555a abstractC20555a) {
            AbstractC20555a abstractC20555a2;
            if (fusionScope != null) {
                abstractC20555a2 = abstractC20555a;
                FusionScope fusionScopeM33117l = FusionScope.m33117l(fusionScope, null, null, null, null, null, null, null, abstractC20555a2, 127, null);
                if (fusionScopeM33117l != null) {
                    return fusionScopeM33117l;
                }
            } else {
                abstractC20555a2 = abstractC20555a;
            }
            return new FusionScope(null, null, null, null, null, null, null, abstractC20555a2, 127, null);
        }

        public C8809a() {
        }
    }

    public FusionScope(List arrayElements, List mapKeys, List mapValues, List eventParams, List layoutEntries, List lazyListItems, List flowRowItems, AbstractC20555a abstractC20555a) {
        Intrinsics.checkNotNullParameter(arrayElements, "arrayElements");
        Intrinsics.checkNotNullParameter(mapKeys, "mapKeys");
        Intrinsics.checkNotNullParameter(mapValues, "mapValues");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        Intrinsics.checkNotNullParameter(layoutEntries, "layoutEntries");
        Intrinsics.checkNotNullParameter(lazyListItems, "lazyListItems");
        Intrinsics.checkNotNullParameter(flowRowItems, "flowRowItems");
        this.f27303a = arrayElements;
        this.f27304b = mapKeys;
        this.f27305c = mapValues;
        this.f27306d = eventParams;
        this.f27307e = layoutEntries;
        this.f27308f = lazyListItems;
        this.f27309g = flowRowItems;
        this.f27310h = abstractC20555a;
        this.f27311i = LazyKt.lazy(new Function0<Dto>() { // from class: com.fusion.nodes.FusionScope$dto$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FusionScope.Dto invoke() {
                List<Pair> list = this.this$0.f27303a;
                FusionScope fusionScope = this.this$0;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (Pair pair : list) {
                    arrayList.add(TuplesKt.m57998to(Integer.valueOf(((Number) pair.component1()).intValue()), fusionScope.m33132x(pair.component2())));
                }
                List list2 = this.this$0.f27304b;
                FusionScope fusionScope2 = this.this$0;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(fusionScope2.m33132x(it.next()));
                }
                List list3 = this.this$0.f27305c;
                FusionScope fusionScope3 = this.this$0;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(fusionScope3.m33132x(it2.next()));
                }
                List list4 = this.this$0.f27306d;
                FusionScope fusionScope4 = this.this$0;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                Iterator it3 = list4.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(fusionScope4.m33132x(it3.next()));
                }
                List<Pair> list5 = this.this$0.f27307e;
                FusionScope fusionScope5 = this.this$0;
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                for (Pair pair2 : list5) {
                    arrayList5.add(TuplesKt.m57998to(Integer.valueOf(((Number) pair2.component1()).intValue()), fusionScope5.m33132x(pair2.component2())));
                }
                List<Pair> list6 = this.this$0.f27308f;
                FusionScope fusionScope6 = this.this$0;
                ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                for (Pair pair3 : list6) {
                    arrayList6.add(TuplesKt.m57998to(Integer.valueOf(((Number) pair3.component1()).intValue()), fusionScope6.m33132x(pair3.component2())));
                }
                List<Pair> list7 = this.this$0.f27309g;
                FusionScope fusionScope7 = this.this$0;
                ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
                for (Pair pair4 : list7) {
                    arrayList7.add(TuplesKt.m57998to(Integer.valueOf(((Number) pair4.component1()).intValue()), fusionScope7.m33132x(pair4.component2())));
                }
                return new FusionScope.Dto(arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6, arrayList7);
            }
        });
    }

    /* renamed from: l */
    public static /* synthetic */ FusionScope m33117l(FusionScope fusionScope, List list, List list2, List list3, List list4, List list5, List list6, List list7, AbstractC20555a abstractC20555a, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = fusionScope.f27303a;
        }
        if ((i11 & 2) != 0) {
            list2 = fusionScope.f27304b;
        }
        if ((i11 & 4) != 0) {
            list3 = fusionScope.f27305c;
        }
        if ((i11 & 8) != 0) {
            list4 = fusionScope.f27306d;
        }
        if ((i11 & 16) != 0) {
            list5 = fusionScope.f27307e;
        }
        if ((i11 & 32) != 0) {
            list6 = fusionScope.f27308f;
        }
        if ((i11 & 64) != 0) {
            list7 = fusionScope.f27309g;
        }
        if ((i11 & 128) != 0) {
            abstractC20555a = fusionScope.f27310h;
        }
        List list8 = list7;
        AbstractC20555a abstractC20555a2 = abstractC20555a;
        List list9 = list5;
        List list10 = list6;
        return fusionScope.m33120k(list, list2, list3, list4, list9, list10, list8, abstractC20555a2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FusionScope)) {
            return false;
        }
        FusionScope fusionScope = (FusionScope) obj;
        return Intrinsics.areEqual(this.f27303a, fusionScope.f27303a) && Intrinsics.areEqual(this.f27304b, fusionScope.f27304b) && Intrinsics.areEqual(this.f27305c, fusionScope.f27305c) && Intrinsics.areEqual(this.f27306d, fusionScope.f27306d) && Intrinsics.areEqual(this.f27307e, fusionScope.f27307e) && Intrinsics.areEqual(this.f27308f, fusionScope.f27308f) && Intrinsics.areEqual(this.f27309g, fusionScope.f27309g) && Intrinsics.areEqual(this.f27310h, fusionScope.f27310h);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.f27303a.hashCode() * 31) + this.f27304b.hashCode()) * 31) + this.f27305c.hashCode()) * 31) + this.f27306d.hashCode()) * 31) + this.f27307e.hashCode()) * 31) + this.f27308f.hashCode()) * 31) + this.f27309g.hashCode()) * 31;
        AbstractC20555a abstractC20555a = this.f27310h;
        return iHashCode + (abstractC20555a == null ? 0 : abstractC20555a.hashCode());
    }

    /* renamed from: i */
    public final Object m33118i(Integer num) {
        Pair pair = (Pair) m33125q(this.f27303a, num);
        if (pair != null) {
            return pair.getSecond();
        }
        return null;
    }

    /* renamed from: j */
    public final Integer m33119j(Integer num) {
        Pair pair = (Pair) m33125q(this.f27303a, num);
        if (pair != null) {
            return (Integer) pair.getFirst();
        }
        return null;
    }

    /* renamed from: k */
    public final FusionScope m33120k(List arrayElements, List mapKeys, List mapValues, List eventParams, List layoutEntries, List lazyListItems, List flowRowItems, AbstractC20555a abstractC20555a) {
        Intrinsics.checkNotNullParameter(arrayElements, "arrayElements");
        Intrinsics.checkNotNullParameter(mapKeys, "mapKeys");
        Intrinsics.checkNotNullParameter(mapValues, "mapValues");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        Intrinsics.checkNotNullParameter(layoutEntries, "layoutEntries");
        Intrinsics.checkNotNullParameter(lazyListItems, "lazyListItems");
        Intrinsics.checkNotNullParameter(flowRowItems, "flowRowItems");
        return new FusionScope(arrayElements, mapKeys, mapValues, eventParams, layoutEntries, lazyListItems, flowRowItems, abstractC20555a);
    }

    /* renamed from: m */
    public final Object m33121m(Integer num) {
        return m33125q(this.f27306d, num);
    }

    /* renamed from: n */
    public final AbstractC20555a m33122n() {
        return this.f27310h;
    }

    /* renamed from: o */
    public final Object m33123o(Integer num) {
        Pair pair = (Pair) m33125q(this.f27309g, num);
        if (pair != null) {
            return pair.getSecond();
        }
        return null;
    }

    /* renamed from: p */
    public final Integer m33124p(Integer num) {
        Pair pair = (Pair) m33125q(this.f27309g, num);
        if (pair != null) {
            return (Integer) pair.getFirst();
        }
        return null;
    }

    /* renamed from: q */
    public final Object m33125q(List list, Integer num) {
        return CollectionsKt.getOrNull(list, num != null ? num.intValue() : 0);
    }

    /* renamed from: r */
    public final Object m33126r(Integer num) {
        Pair pair = (Pair) m33125q(this.f27307e, num);
        if (pair != null) {
            return pair.getSecond();
        }
        return null;
    }

    /* renamed from: s */
    public final Integer m33127s(Integer num) {
        Pair pair = (Pair) m33125q(this.f27307e, num);
        if (pair != null) {
            return (Integer) pair.getFirst();
        }
        return null;
    }

    /* renamed from: t */
    public final Object m33128t(Integer num) {
        Pair pair = (Pair) m33125q(this.f27308f, num);
        if (pair != null) {
            return pair.getSecond();
        }
        return null;
    }

    public String toString() {
        return "FusionScope(arrayElements=" + this.f27303a + ", mapKeys=" + this.f27304b + ", mapValues=" + this.f27305c + ", eventParams=" + this.f27306d + ", layoutEntries=" + this.f27307e + ", lazyListItems=" + this.f27308f + ", flowRowItems=" + this.f27309g + ", factory=" + this.f27310h + ")";
    }

    /* renamed from: u */
    public final Integer m33129u(Integer num) {
        Pair pair = (Pair) m33125q(this.f27308f, num);
        if (pair != null) {
            return (Integer) pair.getFirst();
        }
        return null;
    }

    /* renamed from: v */
    public final Object m33130v(Integer num) {
        return m33125q(this.f27304b, num);
    }

    /* renamed from: w */
    public final Object m33131w(Integer num) {
        return m33125q(this.f27305c, num);
    }

    /* renamed from: x */
    public final JsonElement m33132x(Object obj) {
        JsonElement jsonElementM60506a = AbstractC18807q.m60506a(obj);
        return jsonElementM60506a == null ? C18668a.INSTANCE : jsonElementM60506a;
    }

    public /* synthetic */ FusionScope(List list, List list2, List list3, List list4, List list5, List list6, List list7, AbstractC20555a abstractC20555a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? CollectionsKt.emptyList() : list, (i11 & 2) != 0 ? CollectionsKt.emptyList() : list2, (i11 & 4) != 0 ? CollectionsKt.emptyList() : list3, (i11 & 8) != 0 ? CollectionsKt.emptyList() : list4, (i11 & 16) != 0 ? CollectionsKt.emptyList() : list5, (i11 & 32) != 0 ? CollectionsKt.emptyList() : list6, (i11 & 64) != 0 ? CollectionsKt.emptyList() : list7, (i11 & 128) != 0 ? null : abstractC20555a);
    }

    @Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 32\u00020\u0001:\u0002$3B§\u0001\u0012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002\u0012\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002\u0012\u001a\b\u0002\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002¢\u0006\u0004\b\r\u0010\u000eB»\u0001\b\u0011\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u001a\u0010\n\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0018\u00010\u0002\u0012\u001a\u0010\u000b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0018\u00010\u0002\u0012\u001a\u0010\f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J(\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016HÁ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R)\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010%\u001a\u0004\b(\u0010'R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010'R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'R)\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b-\u0010%\u001a\u0004\b.\u0010'R)\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b0\u0010'R)\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b1\u0010%\u001a\u0004\b2\u0010'¨\u00064"}, m57991d2 = {"Lcom/fusion/nodes/FusionScope$Dto;", "", "", "Lkotlin/Pair;", "", "Lkotlinx/serialization/json/JsonElement;", "arrayElements", "keyValueKeys", "keyValueValues", "eventParams", "layoutEntries", "lazyListItems", "flowRowItems", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen1", "Lua0/q2;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/fusion/nodes/FusionScope$Dto;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getArrayElements", "()Ljava/util/List;", "getKeyValueKeys", "c", "getKeyValueValues", "d", "getEventParams", "e", "getLayoutEntries", "f", "getLazyListItems", "g", "getFlowRowItems", "Companion", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    @Serializable
    /* loaded from: classes4.dex */
    public static final /* data */ class Dto {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: h */
        public static final InterfaceC20417b[] f27312h;

        /* renamed from: i */
        public static final Dto f27313i;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List arrayElements;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List keyValueKeys;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List keyValueValues;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List eventParams;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final List layoutEntries;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final List lazyListItems;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final List flowRowItems;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/fusion/nodes/FusionScope$Dto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/fusion/nodes/FusionScope$Dto;", "serializer", "()Lqa0/b;", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final InterfaceC20417b serializer() {
                return C8808a.f27321a;
            }

            public Companion() {
            }
        }

        /* renamed from: com.fusion.nodes.FusionScope$Dto$a */
        public static final class C8808a implements InterfaceC22137m0 {

            /* renamed from: a */
            public static final C8808a f27321a;
            private static final /* synthetic */ C22109g2 descriptor;

            static {
                C8808a c8808a = new C8808a();
                f27321a = c8808a;
                C22109g2 c22109g2 = new C22109g2("com.fusion.nodes.FusionScope.Dto", c8808a, 7);
                c22109g2.m70506o("arrayElements", true);
                c22109g2.m70506o("keyValueKeys", true);
                c22109g2.m70506o("keyValueValues", true);
                c22109g2.m70506o("eventParams", true);
                c22109g2.m70506o("layoutEntries", true);
                c22109g2.m70506o("lazyListItems", true);
                c22109g2.m70506o("flowRowItems", true);
                descriptor = c22109g2;
            }

            @Override // qa0.InterfaceC20416a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Dto deserialize(InterfaceC21831e decoder) {
                int i11;
                List list;
                List list2;
                List list3;
                List list4;
                List list5;
                List list6;
                List list7;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                InterfaceC21492f descriptor2 = getDescriptor();
                InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor2);
                InterfaceC20417b[] interfaceC20417bArr = Dto.f27312h;
                int i12 = 6;
                List list8 = null;
                if (interfaceC21829cMo60071b.mo60364n()) {
                    List list9 = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 0, interfaceC20417bArr[0], null);
                    List list10 = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 1, interfaceC20417bArr[1], null);
                    List list11 = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 2, interfaceC20417bArr[2], null);
                    List list12 = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 3, interfaceC20417bArr[3], null);
                    List list13 = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 4, interfaceC20417bArr[4], null);
                    List list14 = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 5, interfaceC20417bArr[5], null);
                    list = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 6, interfaceC20417bArr[6], null);
                    list3 = list9;
                    list2 = list14;
                    list6 = list12;
                    list7 = list13;
                    list5 = list11;
                    list4 = list10;
                    i11 = 127;
                } else {
                    List list15 = null;
                    List list16 = null;
                    List list17 = null;
                    List list18 = null;
                    List list19 = null;
                    List list20 = null;
                    char c11 = 0;
                    int i13 = 0;
                    char c12 = 1;
                    boolean z11 = true;
                    while (z11) {
                        int iMo60093w = interfaceC21829cMo60071b.mo60093w(descriptor2);
                        switch (iMo60093w) {
                            case -1:
                                c11 = 0;
                                i12 = 6;
                                c12 = 1;
                                z11 = false;
                            case 0:
                                list8 = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 0, interfaceC20417bArr[c11], list8);
                                i13 |= 1;
                                c11 = 0;
                                i12 = 6;
                                c12 = 1;
                            case 1:
                                list17 = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 1, interfaceC20417bArr[c12], list17);
                                i13 |= 2;
                                i12 = 6;
                                c12 = 1;
                            case 2:
                                list18 = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 2, interfaceC20417bArr[2], list18);
                                i13 |= 4;
                                i12 = 6;
                            case 3:
                                list19 = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 3, interfaceC20417bArr[3], list19);
                                i13 |= 8;
                            case 4:
                                list20 = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 4, interfaceC20417bArr[4], list20);
                                i13 |= 16;
                            case 5:
                                list16 = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 5, interfaceC20417bArr[5], list16);
                                i13 |= 32;
                            case 6:
                                list15 = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, i12, interfaceC20417bArr[i12], list15);
                                i13 |= 64;
                            default:
                                throw new UnknownFieldException(iMo60093w);
                        }
                    }
                    i11 = i13;
                    list = list15;
                    list2 = list16;
                    list3 = list8;
                    list4 = list17;
                    list5 = list18;
                    list6 = list19;
                    list7 = list20;
                }
                interfaceC21829cMo60071b.mo60072c(descriptor2);
                return new Dto(i11, list3, list4, list5, list6, list7, list2, list, (AbstractC22159q2) null);
            }

            @Override // qa0.InterfaceC20427l
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void serialize(InterfaceC21832f encoder, Dto value) {
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value, "value");
                InterfaceC21492f descriptor2 = getDescriptor();
                InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(descriptor2);
                Dto.m33134b(value, interfaceC21830dMo60114b, descriptor2);
                interfaceC21830dMo60114b.mo60221c(descriptor2);
            }

            @Override // ua0.InterfaceC22137m0
            public InterfaceC20417b[] childSerializers() {
                InterfaceC20417b[] interfaceC20417bArr = Dto.f27312h;
                return new InterfaceC20417b[]{interfaceC20417bArr[0], interfaceC20417bArr[1], interfaceC20417bArr[2], interfaceC20417bArr[3], interfaceC20417bArr[4], interfaceC20417bArr[5], interfaceC20417bArr[6]};
            }

            @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
            public InterfaceC21492f getDescriptor() {
                return descriptor;
            }

            @Override // ua0.InterfaceC22137m0
            public InterfaceC20417b[] typeParametersSerializers() {
                return InterfaceC22137m0.a.m70582a(this);
            }
        }

        static {
            C22178v0 c22178v0 = C22178v0.f65814a;
            C22461p c22461p = C22461p.f66774a;
            f27312h = new InterfaceC20417b[]{new C22101f(new C22183w1(c22178v0, c22461p)), new C22101f(c22461p), new C22101f(c22461p), new C22101f(c22461p), new C22101f(new C22183w1(c22178v0, c22461p)), new C22101f(new C22183w1(c22178v0, c22461p)), new C22101f(new C22183w1(c22178v0, c22461p))};
            f27313i = new Dto((List) null, (List) null, (List) null, (List) null, (List) null, (List) null, (List) null, 127, (DefaultConstructorMarker) null);
        }

        public /* synthetic */ Dto(int i11, List list, List list2, List list3, List list4, List list5, List list6, List list7, AbstractC22159q2 abstractC22159q2) {
            this.arrayElements = (i11 & 1) == 0 ? CollectionsKt.emptyList() : list;
            if ((i11 & 2) == 0) {
                this.keyValueKeys = CollectionsKt.emptyList();
            } else {
                this.keyValueKeys = list2;
            }
            if ((i11 & 4) == 0) {
                this.keyValueValues = CollectionsKt.emptyList();
            } else {
                this.keyValueValues = list3;
            }
            if ((i11 & 8) == 0) {
                this.eventParams = CollectionsKt.emptyList();
            } else {
                this.eventParams = list4;
            }
            if ((i11 & 16) == 0) {
                this.layoutEntries = CollectionsKt.emptyList();
            } else {
                this.layoutEntries = list5;
            }
            if ((i11 & 32) == 0) {
                this.lazyListItems = CollectionsKt.emptyList();
            } else {
                this.lazyListItems = list6;
            }
            if ((i11 & 64) == 0) {
                this.flowRowItems = CollectionsKt.emptyList();
            } else {
                this.flowRowItems = list7;
            }
        }

        /* renamed from: b */
        public static final /* synthetic */ void m33134b(Dto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
            InterfaceC20417b[] interfaceC20417bArr = f27312h;
            if (output.mo60133u(serialDesc, 0) || !Intrinsics.areEqual(self.arrayElements, CollectionsKt.emptyList())) {
                output.mo69755k(serialDesc, 0, interfaceC20417bArr[0], self.arrayElements);
            }
            if (output.mo60133u(serialDesc, 1) || !Intrinsics.areEqual(self.keyValueKeys, CollectionsKt.emptyList())) {
                output.mo69755k(serialDesc, 1, interfaceC20417bArr[1], self.keyValueKeys);
            }
            if (output.mo60133u(serialDesc, 2) || !Intrinsics.areEqual(self.keyValueValues, CollectionsKt.emptyList())) {
                output.mo69755k(serialDesc, 2, interfaceC20417bArr[2], self.keyValueValues);
            }
            if (output.mo60133u(serialDesc, 3) || !Intrinsics.areEqual(self.eventParams, CollectionsKt.emptyList())) {
                output.mo69755k(serialDesc, 3, interfaceC20417bArr[3], self.eventParams);
            }
            if (output.mo60133u(serialDesc, 4) || !Intrinsics.areEqual(self.layoutEntries, CollectionsKt.emptyList())) {
                output.mo69755k(serialDesc, 4, interfaceC20417bArr[4], self.layoutEntries);
            }
            if (output.mo60133u(serialDesc, 5) || !Intrinsics.areEqual(self.lazyListItems, CollectionsKt.emptyList())) {
                output.mo69755k(serialDesc, 5, interfaceC20417bArr[5], self.lazyListItems);
            }
            if (!output.mo60133u(serialDesc, 6) && Intrinsics.areEqual(self.flowRowItems, CollectionsKt.emptyList())) {
                return;
            }
            output.mo69755k(serialDesc, 6, interfaceC20417bArr[6], self.flowRowItems);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Dto)) {
                return false;
            }
            Dto dto = (Dto) other;
            return Intrinsics.areEqual(this.arrayElements, dto.arrayElements) && Intrinsics.areEqual(this.keyValueKeys, dto.keyValueKeys) && Intrinsics.areEqual(this.keyValueValues, dto.keyValueValues) && Intrinsics.areEqual(this.eventParams, dto.eventParams) && Intrinsics.areEqual(this.layoutEntries, dto.layoutEntries) && Intrinsics.areEqual(this.lazyListItems, dto.lazyListItems) && Intrinsics.areEqual(this.flowRowItems, dto.flowRowItems);
        }

        public int hashCode() {
            return (((((((((((this.arrayElements.hashCode() * 31) + this.keyValueKeys.hashCode()) * 31) + this.keyValueValues.hashCode()) * 31) + this.eventParams.hashCode()) * 31) + this.layoutEntries.hashCode()) * 31) + this.lazyListItems.hashCode()) * 31) + this.flowRowItems.hashCode();
        }

        public String toString() {
            return "Dto(arrayElements=" + this.arrayElements + ", keyValueKeys=" + this.keyValueKeys + ", keyValueValues=" + this.keyValueValues + ", eventParams=" + this.eventParams + ", layoutEntries=" + this.layoutEntries + ", lazyListItems=" + this.lazyListItems + ", flowRowItems=" + this.flowRowItems + ")";
        }

        public Dto(List arrayElements, List keyValueKeys, List keyValueValues, List eventParams, List layoutEntries, List lazyListItems, List flowRowItems) {
            Intrinsics.checkNotNullParameter(arrayElements, "arrayElements");
            Intrinsics.checkNotNullParameter(keyValueKeys, "keyValueKeys");
            Intrinsics.checkNotNullParameter(keyValueValues, "keyValueValues");
            Intrinsics.checkNotNullParameter(eventParams, "eventParams");
            Intrinsics.checkNotNullParameter(layoutEntries, "layoutEntries");
            Intrinsics.checkNotNullParameter(lazyListItems, "lazyListItems");
            Intrinsics.checkNotNullParameter(flowRowItems, "flowRowItems");
            this.arrayElements = arrayElements;
            this.keyValueKeys = keyValueKeys;
            this.keyValueValues = keyValueValues;
            this.eventParams = eventParams;
            this.layoutEntries = layoutEntries;
            this.lazyListItems = lazyListItems;
            this.flowRowItems = flowRowItems;
        }

        public /* synthetic */ Dto(List list, List list2, List list3, List list4, List list5, List list6, List list7, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? CollectionsKt.emptyList() : list, (i11 & 2) != 0 ? CollectionsKt.emptyList() : list2, (i11 & 4) != 0 ? CollectionsKt.emptyList() : list3, (i11 & 8) != 0 ? CollectionsKt.emptyList() : list4, (i11 & 16) != 0 ? CollectionsKt.emptyList() : list5, (i11 & 32) != 0 ? CollectionsKt.emptyList() : list6, (i11 & 64) != 0 ? CollectionsKt.emptyList() : list7);
        }
    }
}
