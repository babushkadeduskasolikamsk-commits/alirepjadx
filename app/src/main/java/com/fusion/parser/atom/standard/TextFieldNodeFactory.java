package com.fusion.parser.atom.standard;

import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.TextFieldNode;
import com.fusion.nodes.standard.TextNode;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p535qx.C20551o;
import p592rx.C21316g;

/* loaded from: classes.dex */
public final class TextFieldNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f27622g;

    public TextFieldNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f27622g = new C8810a(AtomTypes.f27163d.m32987s());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public TextFieldNode mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C20551o c20551oM32987s = AtomTypes.f27163d.m32987s();
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        InterfaceC8816f interfaceC8816fM33404e = fusionAttributesScope.m33404e(this.f27622g, c20551oM32987s.m65683w(), new Function1<Object, String>() { // from class: com.fusion.parser.atom.standard.TextFieldNodeFactory$buildNode$1$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                return AbstractC18807q.m60513h(obj);
            }
        });
        InterfaceC8816f interfaceC8816fM33404e2 = fusionAttributesScope.m33404e(this.f27622g, c20551oM32987s.m65684x(), new TextFieldNodeFactory$buildNode$1$2(TextNode.C8834a.f27436f));
        C8810a c8810a = this.f27622g;
        C21316g c21316gM65674n = c20551oM32987s.m65674n();
        ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
        return new TextFieldNode(fVarM33466E, aVarM33471u, eVarM33465D, interfaceC8816fM33404e, interfaceC8816fM33404e2, fusionAttributesScope.m33404e(c8810a, c21316gM65674n, new TextFieldNodeFactory$buildNode$1$3(c8855a)), TextNodeFactoryKt.m33456a(fusionAttributesScope, this.f27622g), fusionAttributesScope.m33404e(this.f27622g, c20551oM32987s.m65673m(), new TextFieldNodeFactory$buildNode$1$4(c8855a)), fusionAttributesScope.m33404e(this.f27622g, c20551oM32987s.m65672l(), new TextFieldNodeFactory$buildNode$1$5(TextFieldNode.KeyboardOptions.f27405f)), new TextFieldNode.C8830a(fusionAttributesScope.m33412m(this.f27622g, c20551oM32987s.m65676p()), fusionAttributesScope.m33412m(this.f27622g, c20551oM32987s.m65677q()), fusionAttributesScope.m33412m(this.f27622g, c20551oM32987s.m65678r()), fusionAttributesScope.m33412m(this.f27622g, c20551oM32987s.m65679s()), fusionAttributesScope.m33412m(this.f27622g, c20551oM32987s.m65680t()), fusionAttributesScope.m33412m(this.f27622g, c20551oM32987s.m65681u())), fusionAttributesScope.m33412m(this.f27622g, c20551oM32987s.m65682v()), fusionAttributesScope.m33412m(this.f27622g, c20551oM32987s.m65675o()), fusionAttributesScope.m33404e(this.f27622g, c20551oM32987s.m65685y(), new Function1<Object, Boolean>() { // from class: com.fusion.parser.atom.standard.TextFieldNodeFactory$buildNode$1$6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        }));
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f27622g.m33149f(attributeId, node);
    }
}
