package com.fusion.parser.atom.standard;

import com.fusion.FusionContext;
import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.C8840c;
import com.fusion.nodes.standard.C8841d;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p535qx.C20539c;
import p536qy.AbstractC20555a;
import p592rx.C21316g;
import uy.C22302f;

/* loaded from: classes.dex */
public final class FlowRowNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f27608g;

    /* renamed from: h */
    public FlowRowUsageFactory f27609h;

    /* renamed from: i */
    public final List f27610i;

    public FlowRowNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f27608g = new C8810a(AtomTypes.f27163d.m32975g());
        this.f27609h = new FlowRowUsageFactory();
        this.f27610i = new ArrayList();
    }

    /* renamed from: H */
    public final List m33416H(FusionContext fusionContext, FusionScope fusionScope) {
        List list = this.f27610i;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C8841d c8841dM33423b = ((FlowRowUsageFactory) it.next()).m33423b(fusionContext, fusionScope);
            if (c8841dM33423b != null) {
                arrayList.add(c8841dM33423b);
            }
        }
        return arrayList;
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public C8840c mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C20539c c20539cM32975g = AtomTypes.f27163d.m32975g();
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        InterfaceC8816f interfaceC8816fM33419K = m33419K(fusionAttributesScope);
        C8810a c8810a = this.f27608g;
        C21316g c21316gM65622j = c20539cM32975g.m65622j();
        ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
        InterfaceC8816f interfaceC8816fM33404e = fusionAttributesScope.m33404e(c8810a, c21316gM65622j, new FlowRowNodeFactory$buildNode$1$1(c8855a));
        return new C8840c(fVarM33466E, aVarM33471u, eVarM33465D, interfaceC8816fM33419K, fusionAttributesScope.m33404e(this.f27608g, c20539cM32975g.m65623k(), new Function1<Object, Integer>() { // from class: com.fusion.parser.atom.standard.FlowRowNodeFactory$buildNode$1$3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Integer invoke(@Nullable Object obj) {
                Number number = obj instanceof Number ? (Number) obj : null;
                if (number != null) {
                    return Integer.valueOf(number.intValue());
                }
                return null;
            }
        }), fusionAttributesScope.m33404e(this.f27608g, c20539cM32975g.m65625m(), new FlowRowNodeFactory$buildNode$1$2(c8855a)), interfaceC8816fM33404e, m33418J(fusionAttributesScope));
    }

    /* renamed from: J */
    public final C22302f m33418J(FusionAttributesScope fusionAttributesScope) {
        return fusionAttributesScope.m33412m(this.f27608g, AtomTypes.f27163d.m32975g().m65626n());
    }

    /* renamed from: K */
    public final InterfaceC8816f m33419K(FusionAttributesScope fusionAttributesScope) {
        final C20539c c20539cM32975g = AtomTypes.f27163d.m32975g();
        return fusionAttributesScope.m33406g("parts", new Function2<FusionContext, FusionScope, List<? extends C8840c.b>>() { // from class: com.fusion.parser.atom.standard.FlowRowNodeFactory$parts$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final List<C8840c.b> invoke(@NotNull FusionContext context, @Nullable FusionScope fusionScope) {
                C8840c.b bVar;
                Intrinsics.checkNotNullParameter(context, "context");
                FlowRowNodeFactory flowRowNodeFactory = this.this$0;
                Object objM65737d = flowRowNodeFactory.m65737d(flowRowNodeFactory.f27608g, c20539cM32975g.m65624l(), context, fusionScope);
                List list = objM65737d instanceof List ? (List) objM65737d : null;
                List listM33416H = this.this$0.m33416H(context, fusionScope);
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
                    Map map = obj instanceof Map ? (Map) obj : null;
                    Object obj2 = map != null ? map.get("items") : null;
                    List list2 = obj2 instanceof List ? (List) obj2 : null;
                    if (list2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int i13 = 0;
                        for (Object obj3 : list2) {
                            int i14 = i13 + 1;
                            if (i13 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            FusionScope fusionScopeM33139c = FusionScope.f27302j.m33139c(fusionScope, i13, obj3);
                            Iterator it = listM33416H.iterator();
                            int i15 = 0;
                            while (true) {
                                if (!it.hasNext()) {
                                    i15 = -1;
                                    break;
                                }
                                C8841d c8841d = (C8841d) it.next();
                                if (((Boolean) c8841d.m33289c().invoke(fusionScopeM33139c)).booleanValue() && c8841d.m33288b() == i11) {
                                    break;
                                }
                                i15++;
                            }
                            C8841d c8841d2 = (C8841d) CollectionsKt.getOrNull(listM33416H, i15);
                            C8840c.a aVar = c8841d2 != null ? new C8840c.a(context, fusionScopeM33139c, c8841d2) : null;
                            if (aVar != null) {
                                arrayList2.add(aVar);
                            }
                            i13 = i14;
                        }
                        bVar = new C8840c.b(arrayList2);
                    } else {
                        bVar = null;
                    }
                    if (bVar != null) {
                        arrayList.add(bVar);
                    }
                    i11 = i12;
                }
                return arrayList;
            }
        });
    }

    @Override // p536qy.AbstractC20555a
    /* renamed from: c */
    public void mo33420c(AbstractC20555a factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        super.mo33420c(factory);
        this.f27609h.m33425d(factory instanceof ViewNodeFactory ? (ViewNodeFactory) factory : null);
        this.f27610i.add(this.f27609h);
        this.f27609h = new FlowRowUsageFactory();
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f27608g.m33149f(attributeId, node);
    }

    @Override // p536qy.AbstractC20555a
    /* renamed from: i */
    public void mo33421i(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33421i(attributeId, node);
        this.f27609h.m33424c(attributeId, node);
    }
}
