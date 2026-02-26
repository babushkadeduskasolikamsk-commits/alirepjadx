package fusion.p228ds.parser.factory.old;

import aa0.C0163g;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.p228ds.parser.node.old.SwitchNode;
import fusion.p228ds.structure.atoms.DSAtomTypes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;

/* loaded from: classes3.dex */
public final class SwitchNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f43243g;

    public SwitchNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43243g = new C8810a(DSAtomTypes.f43403d.m51548j());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public SwitchNode mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C0163g c0163gM51548j = DSAtomTypes.f43403d.m51548j();
        return new SwitchNode(m33466E(fusionAttributesScope), m33471u(fusionAttributesScope), m33465D(fusionAttributesScope), fusionAttributesScope.m33403d(this.f43243g, c0163gM51548j.m538m(), Boolean.FALSE, new Function1<Object, Boolean>() { // from class: fusion.ds.parser.factory.old.SwitchNodeFactory$buildNode$1$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        }), fusionAttributesScope.m33404e(this.f43243g, c0163gM51548j.m536k(), new Function1<Object, String>() { // from class: fusion.ds.parser.factory.old.SwitchNodeFactory$buildNode$1$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                return AbstractC18807q.m60513h(obj);
            }
        }), fusionAttributesScope.m33404e(this.f43243g, c0163gM51548j.m537l(), new SwitchNodeFactory$buildNode$1$3(ViewNodeFactory.f27624e)), fusionAttributesScope.m33404e(this.f43243g, c0163gM51548j.m535j(), new SwitchNodeFactory$buildNode$1$4(SwitchNode.StatePalette.f43353e)));
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f43243g.m33149f(attributeId, node);
    }
}
