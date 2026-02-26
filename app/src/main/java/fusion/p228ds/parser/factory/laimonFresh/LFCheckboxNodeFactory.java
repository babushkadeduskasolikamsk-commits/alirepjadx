package fusion.p228ds.parser.factory.laimonFresh;

import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.TextNode;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.p228ds.parser.node.laimonFresh.LFCheckboxNode;
import fusion.p228ds.structure.atoms.attributes.laimonFresh.C14637b;
import fusion.p228ds.structure.atoms.attributes.laimonFresh.LFAtomTypes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;

/* loaded from: classes3.dex */
public final class LFCheckboxNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f43231g;

    public LFCheckboxNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43231g = new C8810a(LFAtomTypes.f43413d.m51551e());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public LFCheckboxNode mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        LFAtomTypes lFAtomTypes = LFAtomTypes.f43413d;
        C14637b c14637bM51551e = lFAtomTypes.m51551e();
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        InterfaceC8816f interfaceC8816fM33404e = fusionAttributesScope.m33404e(this.f43231g, lFAtomTypes.m51551e().m51574p(), new Function1<Object, String>() { // from class: fusion.ds.parser.factory.laimonFresh.LFCheckboxNodeFactory$buildNode$1$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                if (obj != null) {
                    return obj.toString();
                }
                return null;
            }
        });
        C8810a c8810a = this.f43231g;
        C21316g c21316gM51576r = lFAtomTypes.m51551e().m51576r();
        TextNode.C8834a.a aVar = TextNode.C8834a.f27436f;
        return new LFCheckboxNode(fVarM33466E, aVarM33471u, eVarM33465D, interfaceC8816fM33404e, fusionAttributesScope.m33403d(c8810a, c21316gM51576r, aVar.m33269a(), new LFCheckboxNodeFactory$buildNode$1$2(aVar)), fusionAttributesScope.m33404e(this.f43231g, lFAtomTypes.m51551e().m51568j(), new Function1<Object, String>() { // from class: fusion.ds.parser.factory.laimonFresh.LFCheckboxNodeFactory$buildNode$1$3
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                if (obj != null) {
                    return obj.toString();
                }
                return null;
            }
        }), fusionAttributesScope.m33403d(this.f43231g, lFAtomTypes.m51551e().m51570l(), aVar.m33269a(), new LFCheckboxNodeFactory$buildNode$1$4(aVar)), fusionAttributesScope.m33404e(this.f43231g, c14637bM51551e.m51573o(), new LFCheckboxNodeFactory$buildNode$1$5(LFCheckboxNode.C14622a.f43257i)), fusionAttributesScope.m33403d(this.f43231g, c14637bM51551e.m51577s(), LFCheckboxNode.IsChecked.f43256No, new LFCheckboxNodeFactory$buildNode$1$6(LFCheckboxNode.IsChecked.INSTANCE)), fusionAttributesScope.m33404e(this.f43231g, lFAtomTypes.m51551e().m51578t(), new Function1<Object, Boolean>() { // from class: fusion.ds.parser.factory.laimonFresh.LFCheckboxNodeFactory$buildNode$1$7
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
        this.f43231g.m33149f(attributeId, node);
    }
}
