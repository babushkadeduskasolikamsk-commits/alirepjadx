package fusion.p228ds.parser.factory.laimonFresh;

import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.TextNode;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.p228ds.structure.atoms.attributes.laimonFresh.C14638c;
import fusion.p228ds.structure.atoms.attributes.laimonFresh.LFAtomTypes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;
import v90.C22440b;

/* loaded from: classes3.dex */
public final class LFInputLabelNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f43232g;

    public LFInputLabelNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43232g = new C8810a(LFAtomTypes.f43413d.m51552f());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C22440b mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C14638c c14638cM51552f = LFAtomTypes.f43413d.m51552f();
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        InterfaceC8816f interfaceC8816fM33404e = fusionAttributesScope.m33404e(this.f43232g, c14638cM51552f.m51581k(), new Function1<Object, String>() { // from class: fusion.ds.parser.factory.laimonFresh.LFInputLabelNodeFactory$buildNode$1$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                if (obj != null) {
                    return obj.toString();
                }
                return null;
            }
        });
        C8810a c8810a = this.f43232g;
        C21316g c21316gM51582l = c14638cM51552f.m51582l();
        TextNode.C8834a.a aVar = TextNode.C8834a.f27436f;
        InterfaceC8816f interfaceC8816fM33403d = fusionAttributesScope.m33403d(c8810a, c21316gM51582l, aVar.m33269a(), new LFInputLabelNodeFactory$buildNode$1$2(aVar));
        InterfaceC8816f interfaceC8816fM33404e2 = fusionAttributesScope.m33404e(this.f43232g, c14638cM51552f.m51580j(), new Function1<Object, String>() { // from class: fusion.ds.parser.factory.laimonFresh.LFInputLabelNodeFactory$buildNode$1$3
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                if (obj != null) {
                    return obj.toString();
                }
                return null;
            }
        });
        C8810a c8810a2 = this.f43232g;
        C21316g c21316gM51583m = c14638cM51552f.m51583m();
        Boolean bool = Boolean.FALSE;
        return new C22440b(fVarM33466E, aVarM33471u, eVarM33465D, interfaceC8816fM33404e, interfaceC8816fM33403d, interfaceC8816fM33404e2, fusionAttributesScope.m33403d(c8810a2, c21316gM51583m, bool, new Function1<Object, Boolean>() { // from class: fusion.ds.parser.factory.laimonFresh.LFInputLabelNodeFactory$buildNode$1$4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        }), fusionAttributesScope.m33403d(this.f43232g, c14638cM51552f.m51584n(), bool, new Function1<Object, Boolean>() { // from class: fusion.ds.parser.factory.laimonFresh.LFInputLabelNodeFactory$buildNode$1$5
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
        this.f43232g.m33149f(attributeId, node);
    }
}
