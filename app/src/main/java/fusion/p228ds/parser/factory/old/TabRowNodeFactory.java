package fusion.p228ds.parser.factory.old;

import aa0.C0164h;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.TextNode;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.p228ds.parser.node.old.C14635d;
import fusion.p228ds.structure.atoms.DSAtomTypes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;

/* loaded from: classes3.dex */
public final class TabRowNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f43244g;

    public TabRowNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43244g = new C8810a(DSAtomTypes.f43403d.m51549k());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C14635d mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C0164h c0164hM51549k = DSAtomTypes.f43403d.m51549k();
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        C8810a c8810a = this.f43244g;
        C21316g c21316gM544n = c0164hM51549k.m544n();
        TextNode.C8834a.a aVar = TextNode.C8834a.f27436f;
        InterfaceC8816f interfaceC8816fM33403d = fusionAttributesScope.m33403d(c8810a, c21316gM544n, aVar.m33269a(), new TabRowNodeFactory$buildNode$1$1(aVar));
        InterfaceC8816f interfaceC8816fM33403d2 = fusionAttributesScope.m33403d(this.f43244g, c0164hM51549k.m546p(), aVar.m33269a(), new TabRowNodeFactory$buildNode$1$2(aVar));
        C8810a c8810a2 = this.f43244g;
        C21316g c21316gM545o = c0164hM51549k.m545o();
        ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
        return new C14635d(fVarM33466E, aVarM33471u, eVarM33465D, interfaceC8816fM33403d, interfaceC8816fM33403d2, fusionAttributesScope.m33404e(c8810a2, c21316gM545o, new TabRowNodeFactory$buildNode$1$3(c8855a)), fusionAttributesScope.m33404e(this.f43244g, c0164hM51549k.m540j(), new TabRowNodeFactory$buildNode$1$4(c8855a)), fusionAttributesScope.m33404e(this.f43244g, c0164hM51549k.m541k(), new TabRowNodeFactory$buildNode$1$5(C14635d.a.f43401b)), fusionAttributesScope.m33404e(this.f43244g, c0164hM51549k.m543m(), new Function1<Object, Integer>() { // from class: fusion.ds.parser.factory.old.TabRowNodeFactory$buildNode$1$6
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
        }), fusionAttributesScope.m33412m(this.f43244g, c0164hM51549k.m542l()));
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f43244g.m33149f(attributeId, node);
    }
}
