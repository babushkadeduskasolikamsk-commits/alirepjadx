package fusion.biz.parser.factory;

import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.standard.C8843f;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.LayoutNodeFactory;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.biz.structure.BizAtomTypes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import l90.C18898b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;
import q90.C20406d;
import uy.C22302f;

/* loaded from: classes3.dex */
public final class HomeColumnNodeFactory extends LayoutNodeFactory {

    /* renamed from: k */
    public final C8810a f43011k;

    public HomeColumnNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43011k = new C8810a(BizAtomTypes.f43015d.m51155f());
    }

    /* renamed from: Q */
    private final C22302f m51144Q(FusionAttributesScope fusionAttributesScope) {
        return fusionAttributesScope.m33412m(this.f43011k, BizAtomTypes.f43015d.m51155f().m65320j());
    }

    /* renamed from: R */
    private final C22302f m51145R(FusionAttributesScope fusionAttributesScope) {
        return fusionAttributesScope.m33412m(this.f43011k, BizAtomTypes.f43015d.m51155f().m65321k());
    }

    /* renamed from: S */
    private final C8843f.a m51146S(FusionAttributesScope fusionAttributesScope) {
        C20406d c20406dM51155f = BizAtomTypes.f43015d.m51155f();
        boolean z11 = this.f43011k.m33148e(c20406dM51155f.m65325o()) && this.f43011k.m33148e(c20406dM51155f.m65322l());
        return new C8843f.a(fusionAttributesScope.m33403d(this.f43011k, c20406dM51155f.m65325o(), Boolean.FALSE, new Function1<Object, Boolean>() { // from class: fusion.biz.parser.factory.HomeColumnNodeFactory$pullToRefresh$1$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        }), z11, fusionAttributesScope.m33412m(this.f43011k, c20406dM51155f.m65322l()), fusionAttributesScope.m33403d(this.f43011k, c20406dM51155f.m65324n(), Boolean.valueOf(z11), new Function1<Object, Boolean>() { // from class: fusion.biz.parser.factory.HomeColumnNodeFactory$pullToRefresh$1$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        }));
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public C18898b mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        return new C18898b(m33466E(fusionAttributesScope), m33471u(fusionAttributesScope), m33465D(fusionAttributesScope), m33433J(fusionAttributesScope), fusionAttributesScope.m33404e(this.f43011k, BizAtomTypes.f43015d.m51155f().m65323m(), new HomeColumnNodeFactory$buildNode$1$1(ViewNodeFactory.f27624e)), m51144Q(fusionAttributesScope), m51145R(fusionAttributesScope), m51146S(fusionAttributesScope));
    }

    @Override // com.fusion.parser.atom.standard.LayoutNodeFactory, com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f43011k.m33149f(attributeId, node);
    }
}
