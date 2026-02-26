package fusion.p228ds.parser.factory.old;

import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.p228ds.parser.node.old.C14634c;
import fusion.p228ds.structure.atoms.DSAtomTypes;
import fusion.p228ds.structure.atoms.ShimmerShape;
import kotlin.jvm.internal.Intrinsics;
import p592rx.C21316g;

/* loaded from: classes3.dex */
public final class ShimmerNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f43242g;

    public ShimmerNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43242g = new C8810a(DSAtomTypes.f43403d.m51547i());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f43242g.m33149f(attributeId, node);
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: r */
    public AbstractC8853p mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        C8810a c8810a = this.f43242g;
        DSAtomTypes dSAtomTypes = DSAtomTypes.f43403d;
        return new C14634c(fVarM33466E, aVarM33471u, eVarM33465D, fusionAttributesScope.m33403d(c8810a, dSAtomTypes.m51547i().m532j(), ShimmerShape.Block, ShimmerNodeFactory$buildNode$1.INSTANCE), fusionAttributesScope.m33404e(this.f43242g, dSAtomTypes.m51547i().m533k(), new ShimmerNodeFactory$buildNode$2(ViewNodeFactory.f27624e)));
    }
}
