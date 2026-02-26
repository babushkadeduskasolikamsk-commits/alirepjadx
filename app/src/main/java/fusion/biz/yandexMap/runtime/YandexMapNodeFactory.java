package fusion.biz.yandexMap.runtime;

import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.biz.structure.BizAtomTypes;
import fusion.biz.yandexMap.runtime.attribute.C14583a;
import fusion.biz.yandexMap.runtime.attribute.C14584b;
import fusion.biz.yandexMap.runtime.attribute.C14585c;
import fusion.biz.yandexMap.runtime.attribute.LogoAttribute;
import fusion.biz.yandexMap.runtime.attribute.MapStyleConfigAttribute;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;
import s90.C21483a;

/* loaded from: classes3.dex */
public final class YandexMapNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f43081g;

    public YandexMapNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43081g = new C8810a(BizAtomTypes.f43015d.m51163n());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public YandexMapNode mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C21483a c21483aM51163n = BizAtomTypes.f43015d.m51163n();
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        LogoAttribute logoAttributeM51227a = LogoAttribute.f43082c.m51227a(fusionAttributesScope, this.f43081g);
        C8810a c8810a = this.f43081g;
        C21316g c21316gM68952l = c21483aM51163n.m68952l();
        C14584b.a aVar = C14584b.f43102f;
        InterfaceC8816f interfaceC8816fM33403d = fusionAttributesScope.m33403d(c8810a, c21316gM68952l, aVar.m51245a(null), new YandexMapNodeFactory$buildNode$1$1(aVar));
        C8810a c8810a2 = this.f43081g;
        C21316g c21316gM68957q = c21483aM51163n.m68957q();
        MapStyleConfigAttribute.C14582a c14582a = MapStyleConfigAttribute.f43093d;
        InterfaceC8816f interfaceC8816fM33403d2 = fusionAttributesScope.m33403d(c8810a2, c21316gM68957q, c14582a.m51235a(null), new YandexMapNodeFactory$buildNode$1$2(c14582a));
        InterfaceC8816f interfaceC8816fM33403d3 = fusionAttributesScope.m33403d(this.f43081g, c21483aM51163n.m68954n(), Boolean.FALSE, new Function1<Object, Boolean>() { // from class: fusion.biz.yandexMap.runtime.YandexMapNodeFactory$buildNode$1$3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        });
        InterfaceC8816f interfaceC8816fM33405f = fusionAttributesScope.m33405f(this.f43081g, c21483aM51163n.m68963w(), new Function1<Object, Long>() { // from class: fusion.biz.yandexMap.runtime.YandexMapNodeFactory$buildNode$1$4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Long invoke(@Nullable Object obj) {
                return AbstractC18807q.m60512g(obj);
            }
        });
        C8810a c8810a3 = this.f43081g;
        C21316g c21316gM68950j = c21483aM51163n.m68950j();
        C14583a.a aVar2 = C14583a.f43098d;
        InterfaceC8816f interfaceC8816fM33403d4 = fusionAttributesScope.m33403d(c8810a3, c21316gM68950j, aVar2.m51239a(null), new YandexMapNodeFactory$buildNode$1$5(aVar2));
        C8810a c8810a4 = this.f43081g;
        C21316g c21316gM68958r = c21483aM51163n.m68958r();
        C14585c.a aVar3 = C14585c.f43108f;
        return new YandexMapNode(fVarM33466E, aVarM33471u, eVarM33465D, logoAttributeM51227a, interfaceC8816fM33403d, interfaceC8816fM33403d2, interfaceC8816fM33403d3, interfaceC8816fM33405f, interfaceC8816fM33403d4, fusionAttributesScope.m33403d(c8810a4, c21316gM68958r, aVar3.m51251a(null), new YandexMapNodeFactory$buildNode$1$6(aVar3)), fusionAttributesScope.m33412m(this.f43081g, c21483aM51163n.m68961u()), fusionAttributesScope.m33412m(this.f43081g, c21483aM51163n.m68960t()), fusionAttributesScope.m33412m(this.f43081g, c21483aM51163n.m68962v()));
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f43081g.m33149f(attributeId, node);
    }
}
