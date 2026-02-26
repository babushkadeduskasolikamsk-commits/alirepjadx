package fusion.biz.parser.factory;

import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.LazyListNodeFactory;
import fusion.biz.structure.BizAtomTypes;
import kotlin.jvm.internal.Intrinsics;
import l90.C18899c;
import p592rx.C21316g;
import uy.C22302f;

/* renamed from: fusion.biz.parser.factory.a */
/* loaded from: classes3.dex */
public final class C14566a extends LazyListNodeFactory {

    /* renamed from: i */
    public final C8810a f43014i;

    public C14566a(int i11, int i12) {
        super(i11, i12);
        this.f43014i = new C8810a(BizAtomTypes.f43015d.m51156g());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public C18899c mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        return new C18899c(m33466E(fusionAttributesScope), m33471u(fusionAttributesScope), m33465D(fusionAttributesScope), m33447L(fusionAttributesScope), m33451P(fusionAttributesScope), m33443H(fusionAttributesScope), m33445J(fusionAttributesScope), m33446K(fusionAttributesScope), m33444I(fusionAttributesScope), m33450O(fusionAttributesScope), null, null, m51151R(fusionAttributesScope));
    }

    /* renamed from: R */
    public final C22302f m51151R(FusionAttributesScope fusionAttributesScope) {
        return fusionAttributesScope.m33412m(this.f43014i, BizAtomTypes.f43015d.m51156g().m65326j());
    }

    @Override // com.fusion.parser.atom.standard.LazyListNodeFactory, com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f43014i.m33149f(attributeId, node);
    }
}
