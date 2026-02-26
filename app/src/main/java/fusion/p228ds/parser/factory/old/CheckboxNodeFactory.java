package fusion.p228ds.parser.factory.old;

import aa0.C0157a;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.p228ds.parser.node.old.CheckboxNode;
import fusion.p228ds.structure.atoms.DSAtomTypes;
import kotlin.jvm.internal.Intrinsics;
import p592rx.C21316g;

/* loaded from: classes3.dex */
public final class CheckboxNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f43236g;

    public CheckboxNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43236g = new C8810a(DSAtomTypes.f43403d.m51542d());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public CheckboxNode mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C0157a c0157aM51542d = DSAtomTypes.f43403d.m51542d();
        return new CheckboxNode(m33466E(fusionAttributesScope), m33471u(fusionAttributesScope), m33465D(fusionAttributesScope), fusionAttributesScope.m33403d(this.f43236g, c0157aM51542d.m495k(), CheckboxNode.IsChecked.f43299No, new CheckboxNodeFactory$buildNode$1$1(CheckboxNode.IsChecked.INSTANCE)), fusionAttributesScope.m33404e(this.f43236g, c0157aM51542d.m494j(), new CheckboxNodeFactory$buildNode$1$2(CheckboxNode.C14626a.f43300f)));
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f43236g.m33149f(attributeId, node);
    }
}
