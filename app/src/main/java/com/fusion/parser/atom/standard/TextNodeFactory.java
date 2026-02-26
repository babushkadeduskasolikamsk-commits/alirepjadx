package com.fusion.parser.atom.standard;

import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.TextNode;
import com.fusion.nodes.standard.TextValue;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.Nullable;
import p535qx.C20552p;
import p592rx.C21316g;

/* loaded from: classes.dex */
public final class TextNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f27623g;

    public TextNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f27623g = new C8810a(AtomTypes.f27163d.m32986r());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public TextNode mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C20552p c20552pM32986r = AtomTypes.f27163d.m32986r();
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        InterfaceC8816f interfaceC8816fM33405f = fusionAttributesScope.m33405f(this.f27623g, c20552pM32986r.m65695s(), new TextNodeFactory$buildNode$1$1(TextValue.f27446a));
        InterfaceC8816f interfaceC8816fM33405f2 = fusionAttributesScope.m33405f(this.f27623g, c20552pM32986r.m65696t(), new TextNodeFactory$buildNode$1$2(TextNode.C8834a.f27436f));
        InterfaceC8816f interfaceC8816fM33405f3 = fusionAttributesScope.m33405f(this.f27623g, c20552pM32986r.m65686j(), new TextNodeFactory$buildNode$1$3(TextNode.Align.INSTANCE));
        InterfaceC8816f interfaceC8816fM33405f4 = fusionAttributesScope.m33405f(this.f27623g, c20552pM32986r.m65694r(), new TextNodeFactory$buildNode$1$4(TextNode.Overflow.INSTANCE));
        InterfaceC8816f interfaceC8816fM33405f5 = fusionAttributesScope.m33405f(this.f27623g, c20552pM32986r.m65690n(), new Function1<Object, Integer>() { // from class: com.fusion.parser.atom.standard.TextNodeFactory$buildNode$1$5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Integer invoke(@Nullable Object obj) {
                Long lM60512g = AbstractC18807q.m60512g(obj);
                if (lM60512g != null) {
                    return Integer.valueOf((int) lM60512g.longValue());
                }
                return null;
            }
        });
        C8810a c8810a = this.f27623g;
        C21316g c21316gM65688l = c20552pM32986r.m65688l();
        ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
        return new TextNode(fVarM33466E, aVarM33471u, eVarM33465D, interfaceC8816fM33405f, interfaceC8816fM33405f2, interfaceC8816fM33405f3, interfaceC8816fM33405f4, interfaceC8816fM33405f5, fusionAttributesScope.m33405f(c8810a, c21316gM65688l, new TextNodeFactory$buildNode$1$6(c8855a)), TextNodeFactoryKt.m33456a(fusionAttributesScope, this.f27623g), fusionAttributesScope.m33405f(this.f27623g, c20552pM32986r.m65687k(), new TextNodeFactory$buildNode$1$7(c8855a)), fusionAttributesScope.m33412m(this.f27623g, c20552pM32986r.m65693q()), fusionAttributesScope.m33405f(this.f27623g, c20552pM32986r.m65691o(), new Function1<Object, Double>() { // from class: com.fusion.parser.atom.standard.TextNodeFactory$buildNode$1$8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Double invoke(@Nullable Object obj) {
                return AbstractC18807q.m60511f(obj);
            }
        }), fusionAttributesScope.m33412m(this.f27623g, c20552pM32986r.m65692p()));
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f27623g.m33149f(attributeId, node);
    }
}
