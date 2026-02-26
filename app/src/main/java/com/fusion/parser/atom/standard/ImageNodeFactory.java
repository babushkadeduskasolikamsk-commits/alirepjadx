package com.fusion.parser.atom.standard;

import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.ImageNode;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import p535qx.C20541e;
import p592rx.C21316g;
import p796yx.AbstractC23267c;

/* loaded from: classes.dex */
public final class ImageNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f27613g;

    public ImageNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f27613g = new C8810a(AtomTypes.f27163d.m32977i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public final Long m33427H(Object obj) {
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof String) {
            return Long.valueOf(AbstractC23267c.m73639d((String) obj, 0L, 2, null));
        }
        return null;
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public ImageNode mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C20541e c20541eM32977i = AtomTypes.f27163d.m32977i();
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        InterfaceC8816f interfaceC8816fM33404e = fusionAttributesScope.m33404e(this.f27613g, c20541eM32977i.m65635p(), new Function1<Object, String>() { // from class: com.fusion.parser.atom.standard.ImageNodeFactory$buildNode$1$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                if (obj instanceof String) {
                    return (String) obj;
                }
                return null;
            }
        });
        C8810a c8810a = this.f27613g;
        C21316g c21316gM65632m = c20541eM32977i.m65632m();
        ImageNode.AbstractC8825b.c cVar = ImageNode.AbstractC8825b.f27385a;
        return new ImageNode(fVarM33466E, aVarM33471u, eVarM33465D, interfaceC8816fM33404e, fusionAttributesScope.m33404e(c8810a, c21316gM65632m, new ImageNodeFactory$buildNode$1$2(cVar)), fusionAttributesScope.m33404e(this.f27613g, c20541eM32977i.m65633n(), new Function1<Object, Long>() { // from class: com.fusion.parser.atom.standard.ImageNodeFactory$buildNode$1$3
            {
                super(1);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Long invoke(@Nullable Object obj) {
                return this.this$0.m33427H(obj);
            }
        }), fusionAttributesScope.m33404e(this.f27613g, c20541eM32977i.m65636q(), new Function1<Object, Long>() { // from class: com.fusion.parser.atom.standard.ImageNodeFactory$buildNode$1$4
            {
                super(1);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Long invoke(@Nullable Object obj) {
                return this.this$0.m33427H(obj);
            }
        }), fusionAttributesScope.m33404e(this.f27613g, c20541eM32977i.m65634o(), new ImageNodeFactory$buildNode$1$5(ImageNode.ResizeMode.INSTANCE)), fusionAttributesScope.m33404e(this.f27613g, c20541eM32977i.m65629j(), new ImageNodeFactory$buildNode$1$6(ImageNode.AbstractC8824a.f27382a)), fusionAttributesScope.m33404e(this.f27613g, c20541eM32977i.m65630k(), new ImageNodeFactory$buildNode$1$7(cVar)), fusionAttributesScope.m33404e(this.f27613g, c20541eM32977i.m65631l(), new Function1<Object, Long>() { // from class: com.fusion.parser.atom.standard.ImageNodeFactory$buildNode$1$8
            {
                super(1);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Long invoke(@Nullable Object obj) {
                return this.this$0.m33427H(obj);
            }
        }));
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f27613g.m33149f(attributeId, node);
    }
}
