package fusion.p228ds.parser.factory.old;

import aa0.C0161e;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.p228ds.parser.node.old.RadioButtonNode;
import fusion.p228ds.structure.atoms.DSAtomTypes;
import kotlin.jvm.internal.Intrinsics;
import p592rx.C21316g;

/* loaded from: classes3.dex */
public final class RadioButtonNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f43241g;

    public RadioButtonNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43241g = new C8810a(DSAtomTypes.f43403d.m51546h());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public RadioButtonNode mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C0161e c0161eM51546h = DSAtomTypes.f43403d.m51546h();
        return new RadioButtonNode(m33466E(fusionAttributesScope), m33471u(fusionAttributesScope), m33465D(fusionAttributesScope), fusionAttributesScope.m33403d(this.f43241g, c0161eM51546h.m530k(), RadioButtonNode.IsChecked.f43339No, new RadioButtonNodeFactory$buildNode$1$1(RadioButtonNode.IsChecked.INSTANCE)), fusionAttributesScope.m33404e(this.f43241g, c0161eM51546h.m529j(), new RadioButtonNodeFactory$buildNode$1$2(RadioButtonNode.C14631a.f43340e)));
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f43241g.m33149f(attributeId, node);
    }
}
