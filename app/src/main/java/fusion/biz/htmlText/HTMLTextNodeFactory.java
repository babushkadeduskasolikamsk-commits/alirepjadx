package fusion.biz.htmlText;

import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.biz.htmlText.C14565a;
import fusion.biz.structure.BizAtomTypes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;
import q90.C20405c;

/* loaded from: classes3.dex */
public final class HTMLTextNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f42996g;

    public HTMLTextNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f42996g = new C8810a(BizAtomTypes.f43015d.m51159j());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C14565a mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C20405c c20405cM51159j = BizAtomTypes.f43015d.m51159j();
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        InterfaceC8816f interfaceC8816fM33404e = fusionAttributesScope.m33404e(this.f42996g, c20405cM51159j.m65318j(), new Function1<Object, String>() { // from class: fusion.biz.htmlText.HTMLTextNodeFactory$buildNode$1$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                return AbstractC18807q.m60513h(obj);
            }
        });
        C8810a c8810a = this.f42996g;
        C21316g c21316gM65319k = c20405cM51159j.m65319k();
        C14565a.a.C23717a c23717a = C14565a.a.f43003f;
        return new C14565a(fVarM33466E, aVarM33471u, eVarM33465D, interfaceC8816fM33404e, fusionAttributesScope.m33403d(c8810a, c21316gM65319k, c23717a.m51141a(), new HTMLTextNodeFactory$buildNode$1$2(c23717a)));
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f42996g.m33149f(attributeId, node);
    }
}
