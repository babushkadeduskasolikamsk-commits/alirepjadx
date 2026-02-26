package com.fusion.parser.atom.standard;

import com.fusion.FusionContext;
import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8842e;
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
import p535qx.C20543g;
import p536qy.AbstractC20555a;
import p592rx.C21316g;

/* loaded from: classes.dex */
public abstract class LayoutNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f27614g;

    /* renamed from: h */
    public final List f27615h;

    /* renamed from: i */
    public List f27616i;

    /* renamed from: j */
    public boolean f27617j;

    public LayoutNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f27614g = new C8810a(AtomTypes.f27163d.m32978j());
        this.f27615h = new ArrayList();
    }

    /* renamed from: J */
    public final AbstractC8842e.a m33433J(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        InterfaceC8816f interfaceC8816fM33434K = m33434K(fusionAttributesScope);
        InterfaceC8816f interfaceC8816fM33436M = m33436M(fusionAttributesScope);
        C8810a c8810a = this.f27614g;
        AtomTypes atomTypes = AtomTypes.f27163d;
        return new AbstractC8842e.a(interfaceC8816fM33434K, interfaceC8816fM33436M, fusionAttributesScope.m33404e(c8810a, atomTypes.m32978j().m65641m(), new Function1<Object, Boolean>() { // from class: com.fusion.parser.atom.standard.LayoutNodeFactory$children$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        }), fusionAttributesScope.m33404e(this.f27614g, atomTypes.m32978j().m65640l(), new Function1<Object, Boolean>() { // from class: com.fusion.parser.atom.standard.LayoutNodeFactory$children$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        }));
    }

    /* renamed from: K */
    public final InterfaceC8816f m33434K(FusionAttributesScope fusionAttributesScope) {
        C20543g c20543gM32978j = AtomTypes.f27163d.m32978j();
        if (this.f27614g.m33146c(c20543gM32978j.m65638j()) == null) {
            return this.f27615h.isEmpty() ? fusionAttributesScope.m33409j(new Function0<List<? extends AbstractC8842e.b>>() { // from class: com.fusion.parser.atom.standard.LayoutNodeFactory$childrenList$1$2
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final List<? extends AbstractC8842e.b> invoke() {
                    return CollectionsKt.emptyList();
                }
            }) : fusionAttributesScope.m33406g("children", new LayoutNodeFactory$childrenList$1$3(this));
        }
        final boolean z11 = this.f27614g.m33146c(c20543gM32978j.m65639k()) != null;
        return fusionAttributesScope.m33406g("children", new Function2<FusionContext, FusionScope, List<? extends AbstractC8842e.b>>() { // from class: com.fusion.parser.atom.standard.LayoutNodeFactory$childrenList$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final List<AbstractC8842e.b> invoke(@NotNull FusionContext context, @Nullable FusionScope fusionScope) {
                Intrinsics.checkNotNullParameter(context, "context");
                return this.this$0.m33435L(context, fusionScope, z11);
            }
        });
    }

    /* renamed from: L */
    public final List m33435L(FusionContext fusionContext, FusionScope fusionScope, boolean z11) {
        Object objM65737d = m65737d(this.f27614g, AtomTypes.f27163d.m32978j().m65638j(), fusionContext, fusionScope);
        List list = objM65737d instanceof List ? (List) objM65737d : null;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            FusionScope.C8809a c8809a = FusionScope.f27302j;
            if (z11) {
                obj = null;
            }
            CollectionsKt.addAll(arrayList, m33438O(fusionContext, c8809a.m33140d(fusionScope, i11, obj)));
            i11 = i12;
        }
        return arrayList;
    }

    /* renamed from: M */
    public final InterfaceC8816f m33436M(FusionAttributesScope fusionAttributesScope) {
        List list = this.f27616i;
        return (list == null || list.isEmpty()) ? fusionAttributesScope.m33409j(new Function0<List<? extends AbstractC8842e.b>>() { // from class: com.fusion.parser.atom.standard.LayoutNodeFactory$loadingChildrenList$1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<? extends AbstractC8842e.b> invoke() {
                return CollectionsKt.emptyList();
            }
        }) : fusionAttributesScope.m33406g("loadingItems", new Function2<FusionContext, FusionScope, List<? extends AbstractC8842e.b>>() { // from class: com.fusion.parser.atom.standard.LayoutNodeFactory$loadingChildrenList$2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final List<AbstractC8842e.b> invoke(@NotNull FusionContext context, @Nullable FusionScope fusionScope) {
                Intrinsics.checkNotNullParameter(context, "context");
                LayoutNodeFactory layoutNodeFactory = this.this$0;
                return layoutNodeFactory.m33437N(layoutNodeFactory.f27616i, context, fusionScope);
            }
        });
    }

    /* renamed from: N */
    public final List m33437N(List list, FusionContext fusionContext, FusionScope fusionScope) {
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC20555a abstractC20555a = (AbstractC20555a) it.next();
            AbstractC8842e.b bVar = abstractC20555a instanceof ViewNodeFactory ? new AbstractC8842e.b((ViewNodeFactory) abstractC20555a, fusionContext, fusionScope) : null;
            if (bVar != null) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* renamed from: O */
    public final List m33438O(FusionContext fusionContext, FusionScope fusionScope) {
        return m33437N(this.f27615h, fusionContext, fusionScope);
    }

    @Override // p536qy.AbstractC20555a
    /* renamed from: c */
    public void mo33420c(AbstractC20555a factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        if (this.f27617j) {
            if (this.f27616i == null) {
                this.f27616i = new ArrayList();
            }
            List list = this.f27616i;
            if (list != null) {
                list.add(factory);
            }
        } else {
            this.f27615h.add(factory);
        }
        this.f27617j = false;
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f27614g.m33149f(attributeId, node);
    }

    @Override // p536qy.AbstractC20555a
    /* renamed from: i */
    public void mo33421i(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33421i(attributeId, node);
        if (Intrinsics.areEqual(attributeId, AtomTypes.f27163d.m32973e().m65637j())) {
            this.f27617j = true;
        }
    }
}
