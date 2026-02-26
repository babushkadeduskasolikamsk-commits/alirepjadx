package fusion.p228ds.parser.factory.laimonFresh;

import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.TextNode;
import com.fusion.nodes.standard.TextValue;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.p228ds.parser.node.laimonFresh.LFRadioButtonNode;
import fusion.p228ds.structure.atoms.attributes.laimonFresh.C14640e;
import fusion.p228ds.structure.atoms.attributes.laimonFresh.LFAtomTypes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;

/* loaded from: classes3.dex */
public final class LFRadioButtonNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f43234g;

    /* renamed from: h */
    public final C8810a f43235h;

    public LFRadioButtonNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43234g = new C8810a(LFAtomTypes.f43413d.m51554h());
        this.f43235h = new C8810a(AtomTypes.f27163d.m32986r());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public LFRadioButtonNode mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        LFAtomTypes lFAtomTypes = LFAtomTypes.f43413d;
        C14640e c14640eM51554h = lFAtomTypes.m51554h();
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        InterfaceC8816f interfaceC8816fM33403d = fusionAttributesScope.m33403d(this.f43234g, c14640eM51554h.m51603w(), LFRadioButtonNode.IsChecked.f43281No, new LFRadioButtonNodeFactory$buildNode$1$1(LFRadioButtonNode.IsChecked.INSTANCE));
        C8810a c8810a = this.f43235h;
        AtomTypes atomTypes = AtomTypes.f27163d;
        InterfaceC8816f interfaceC8816fM33404e = fusionAttributesScope.m33404e(c8810a, atomTypes.m32986r().m65695s(), new LFRadioButtonNodeFactory$buildNode$1$2(TextValue.f27446a));
        C8810a c8810a2 = this.f43235h;
        C21316g c21316gM65696t = atomTypes.m32986r().m65696t();
        TextNode.C8834a.a aVar = TextNode.C8834a.f27436f;
        InterfaceC8816f interfaceC8816fM33403d2 = fusionAttributesScope.m33403d(c8810a2, c21316gM65696t, aVar.m33269a(), new LFRadioButtonNodeFactory$buildNode$1$3(aVar));
        InterfaceC8816f interfaceC8816fM33404e2 = fusionAttributesScope.m33404e(this.f43234g, lFAtomTypes.m51554h().m51590j(), new Function1<Object, String>() { // from class: fusion.ds.parser.factory.laimonFresh.LFRadioButtonNodeFactory$buildNode$1$4
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                if (obj != null) {
                    return obj.toString();
                }
                return null;
            }
        });
        InterfaceC8816f interfaceC8816fM33403d3 = fusionAttributesScope.m33403d(this.f43234g, lFAtomTypes.m51554h().m51592l(), aVar.m33269a(), new LFRadioButtonNodeFactory$buildNode$1$5(aVar));
        C8810a c8810a3 = this.f43234g;
        C21316g c21316gM51597q = lFAtomTypes.m51554h().m51597q();
        ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
        return new LFRadioButtonNode(fVarM33466E, aVarM33471u, eVarM33465D, interfaceC8816fM33404e, interfaceC8816fM33403d2, interfaceC8816fM33404e2, interfaceC8816fM33403d3, fusionAttributesScope.m33404e(c8810a3, c21316gM51597q, new LFRadioButtonNodeFactory$buildNode$1$6(c8855a)), fusionAttributesScope.m33404e(this.f43234g, lFAtomTypes.m51554h().m51604x(), new Function1<Object, Boolean>() { // from class: fusion.ds.parser.factory.laimonFresh.LFRadioButtonNodeFactory$buildNode$1$7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        }), fusionAttributesScope.m33404e(this.f43234g, lFAtomTypes.m51554h().m51599s(), new LFRadioButtonNodeFactory$buildNode$1$9(c8855a)), fusionAttributesScope.m33404e(this.f43234g, lFAtomTypes.m51554h().m51598r(), new LFRadioButtonNodeFactory$buildNode$1$10(c8855a)), fusionAttributesScope.m33404e(this.f43234g, lFAtomTypes.m51554h().m51593m(), new Function1<Object, String>() { // from class: fusion.ds.parser.factory.laimonFresh.LFRadioButtonNodeFactory$buildNode$1$11
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                if (obj != null) {
                    return obj.toString();
                }
                return null;
            }
        }), interfaceC8816fM33403d, fusionAttributesScope.m33404e(this.f43234g, c14640eM51554h.m51601u(), new LFRadioButtonNodeFactory$buildNode$1$8(LFRadioButtonNode.C14624a.f43282k)));
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f43234g.m33149f(attributeId, node);
        this.f43235h.m33149f(attributeId, node);
    }
}
