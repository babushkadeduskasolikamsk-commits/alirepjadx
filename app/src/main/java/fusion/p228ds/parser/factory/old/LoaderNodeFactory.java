package fusion.p228ds.parser.factory.old;

import aa0.C0158b;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.p228ds.parser.node.old.C14632a;
import fusion.p228ds.structure.atoms.DSAtomTypes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;

/* loaded from: classes3.dex */
public final class LoaderNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f43237g;

    public LoaderNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43237g = new C8810a(DSAtomTypes.f43403d.m51543e());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C14632a mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C0158b c0158bM51543e = DSAtomTypes.f43403d.m51543e();
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        C8810a c8810a = this.f43237g;
        C21316g c21316gM499l = c0158bM51543e.m499l();
        ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
        return new C14632a(fVarM33466E, aVarM33471u, eVarM33465D, fusionAttributesScope.m33404e(c8810a, c21316gM499l, new LoaderNodeFactory$buildNode$1$1(c8855a)), fusionAttributesScope.m33404e(this.f43237g, c0158bM51543e.m498k(), new LoaderNodeFactory$buildNode$1$2(c8855a)), fusionAttributesScope.m33404e(this.f43237g, c0158bM51543e.m497j(), new LoaderNodeFactory$buildNode$1$3(c8855a)), fusionAttributesScope.m33403d(this.f43237g, c0158bM51543e.m500m(), Boolean.FALSE, new Function1<Object, Boolean>() { // from class: fusion.ds.parser.factory.old.LoaderNodeFactory$buildNode$1$4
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
        this.f43237g.m33149f(attributeId, node);
    }
}
