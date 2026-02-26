package fusion.biz.parser.factory;

import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.LayoutNodeFactory;
import fusion.biz.structure.BizAtomTypes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import l90.C18900d;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;
import q90.C20408f;

/* loaded from: classes3.dex */
public final class HomepageColumnNodeFactory extends LayoutNodeFactory {

    /* renamed from: k */
    public final C8810a f43012k;

    public HomepageColumnNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43012k = new C8810a(BizAtomTypes.f43015d.m51157h());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public C18900d mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C20408f c20408fM51157h = BizAtomTypes.f43015d.m51157h();
        return new C18900d(m33466E(fusionAttributesScope), m33471u(fusionAttributesScope), m33465D(fusionAttributesScope), m33433J(fusionAttributesScope), fusionAttributesScope.m33404e(this.f43012k, c20408fM51157h.m65327j(), new Function1<Object, String>() { // from class: fusion.biz.parser.factory.HomepageColumnNodeFactory$buildNode$1$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                return AbstractC18807q.m60513h(obj);
            }
        }), fusionAttributesScope.m33404e(this.f43012k, c20408fM51157h.m65328k(), new Function1<Object, String>() { // from class: fusion.biz.parser.factory.HomepageColumnNodeFactory$buildNode$1$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                return AbstractC18807q.m60513h(obj);
            }
        }), fusionAttributesScope.m33404e(this.f43012k, c20408fM51157h.m65329l(), new Function1<Object, String>() { // from class: fusion.biz.parser.factory.HomepageColumnNodeFactory$buildNode$1$3
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                return AbstractC18807q.m60513h(obj);
            }
        }));
    }

    @Override // com.fusion.parser.atom.standard.LayoutNodeFactory, com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f43012k.m33149f(attributeId, node);
    }
}
