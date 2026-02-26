package com.fusion.parser.atom.standard;

import com.fusion.FusionContext;
import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.C8844g;
import com.fusion.nodes.standard.C8846i;
import com.fusion.nodes.standard.LazyListNode;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p536qy.AbstractC20555a;
import p592rx.C21316g;
import uy.C22302f;

/* loaded from: classes.dex */
public abstract class LazyListNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final List f27619g;

    /* renamed from: h */
    public final C8810a f27620h;

    public LazyListNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f27619g = new ArrayList();
        this.f27620h = new C8810a(AtomTypes.f27163d.m32980l());
    }

    /* renamed from: G */
    public final C8846i m33442G(FusionAttributesScope fusionAttributesScope, final FusionContext fusionContext, final FusionScope fusionScope) {
        int iM33173c = fusionAttributesScope.m33413n().m33362k().m33381b().m33173c();
        List<InterfaceC8860e> list = this.f27619g;
        ArrayList arrayList = new ArrayList();
        for (final InterfaceC8860e interfaceC8860e : list) {
            final FusionAttributesScope fusionAttributesScope2 = fusionAttributesScope;
            CollectionsKt.addAll(arrayList, (List) fusionContext.mo32421m().m60475c().m60923m(interfaceC8860e instanceof C8859d ? ((C8859d) interfaceC8860e).m33489k(fusionContext, fusionScope) : null, new Function0<List<? extends C8844g>>() { // from class: com.fusion.parser.atom.standard.LazyListNodeFactory$evaluateLazyListParts$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final List<? extends C8844g> invoke() {
                    InterfaceC8860e interfaceC8860e2 = interfaceC8860e;
                    FusionContext fusionContext2 = fusionContext;
                    FusionScope fusionScope2 = fusionScope;
                    int iM65739f = this.m65739f();
                    AbstractC8853p abstractC8853pM33413n = fusionAttributesScope2.m33413n();
                    Intrinsics.checkNotNull(abstractC8853pM33413n, "null cannot be cast to non-null type com.fusion.nodes.standard.LazyListNode");
                    return interfaceC8860e2.mo33487a(fusionContext2, fusionScope2, iM65739f, (LazyListNode) abstractC8853pM33413n);
                }
            }));
            fusionAttributesScope = fusionAttributesScope2;
        }
        return new C8846i(arrayList, iM33173c);
    }

    /* renamed from: H */
    public final InterfaceC8816f m33443H(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        return fusionAttributesScope.m33405f(this.f27620h, AtomTypes.f27163d.m32980l().m65661l(), new Function1<Object, Long>() { // from class: com.fusion.parser.atom.standard.LazyListNodeFactory$initScrollPosition$1$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Long invoke(@Nullable Object obj) {
                return AbstractC18807q.m60512g(obj);
            }
        });
    }

    /* renamed from: I */
    public final InterfaceC8816f m33444I(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        return fusionAttributesScope.m33405f(this.f27620h, AtomTypes.f27163d.m32980l().m65667r(), new Function1<Object, Boolean>() { // from class: com.fusion.parser.atom.standard.LazyListNodeFactory$isItemMarginEnabled$1$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        });
    }

    /* renamed from: J */
    public final InterfaceC8816f m33445J(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        return fusionAttributesScope.m33403d(this.f27620h, AtomTypes.f27163d.m32980l().m65668s(), Boolean.TRUE, new Function1<Object, Boolean>() { // from class: com.fusion.parser.atom.standard.LazyListNodeFactory$isScrollEnabled$1$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        });
    }

    /* renamed from: K */
    public final InterfaceC8816f m33446K(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        return fusionAttributesScope.m33403d(this.f27620h, AtomTypes.f27163d.m32980l().m65669t(), Boolean.FALSE, new Function1<Object, Boolean>() { // from class: com.fusion.parser.atom.standard.LazyListNodeFactory$isScrollIndicatorVisible$1$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        });
    }

    /* renamed from: L */
    public final InterfaceC8816f m33447L(final FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        return fusionAttributesScope.m33406g("items", new Function2<FusionContext, FusionScope, C8846i>() { // from class: com.fusion.parser.atom.standard.LazyListNodeFactory$items$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final C8846i invoke(@NotNull FusionContext context, @Nullable FusionScope fusionScope) {
                Intrinsics.checkNotNullParameter(context, "context");
                return this.this$0.m33442G(fusionAttributesScope, context, fusionScope);
            }
        });
    }

    /* renamed from: M */
    public final C22302f m33448M(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        return fusionAttributesScope.m33412m(this.f27620h, AtomTypes.f27163d.m32980l().m65662m());
    }

    /* renamed from: N */
    public final C22302f m33449N(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        return fusionAttributesScope.m33412m(this.f27620h, AtomTypes.f27163d.m32980l().m65663n());
    }

    /* renamed from: O */
    public final InterfaceC8816f m33450O(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        return fusionAttributesScope.m33404e(this.f27620h, AtomTypes.f27163d.m32980l().m65665p(), new Function1<Object, String>() { // from class: com.fusion.parser.atom.standard.LazyListNodeFactory$scrollToVisibleSubscribeKey$1$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                return AbstractC18807q.m60513h(obj);
            }
        });
    }

    /* renamed from: P */
    public final InterfaceC8816f m33451P(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        return fusionAttributesScope.m33404e(this.f27620h, AtomTypes.f27163d.m32980l().m65666q(), new LazyListNodeFactory$spacing$1$1(ViewNodeFactory.f27624e));
    }

    /* renamed from: b */
    public final void m33452b(FusionContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator it = this.f27619g.iterator();
        while (it.hasNext()) {
            ((InterfaceC8860e) it.next()).mo33488b(context);
        }
    }

    @Override // p536qy.AbstractC20555a
    /* renamed from: c */
    public void mo33420c(AbstractC20555a factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        if (factory instanceof InterfaceC8860e) {
            this.f27619g.add(factory);
        }
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f27620h.m33149f(attributeId, node);
    }
}
