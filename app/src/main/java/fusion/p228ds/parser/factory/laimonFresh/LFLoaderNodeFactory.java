package fusion.p228ds.parser.factory.laimonFresh;

import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.p228ds.structure.atoms.attributes.laimonFresh.C14639d;
import fusion.p228ds.structure.atoms.attributes.laimonFresh.LFAtomTypes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;
import v90.C22441c;

/* loaded from: classes3.dex */
public final class LFLoaderNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f43233g;

    public LFLoaderNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43233g = new C8810a(LFAtomTypes.f43413d.m51553g());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C22441c mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C14639d c14639dM51553g = LFAtomTypes.f43413d.m51553g();
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        C8810a c8810a = this.f43233g;
        C21316g c21316gM51587l = c14639dM51553g.m51587l();
        ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
        return new C22441c(fVarM33466E, aVarM33471u, eVarM33465D, fusionAttributesScope.m33404e(c8810a, c21316gM51587l, new LFLoaderNodeFactory$buildNode$1$1(c8855a)), fusionAttributesScope.m33404e(this.f43233g, c14639dM51553g.m51586k(), new LFLoaderNodeFactory$buildNode$1$2(c8855a)), fusionAttributesScope.m33404e(this.f43233g, c14639dM51553g.m51585j(), new LFLoaderNodeFactory$buildNode$1$3(c8855a)), fusionAttributesScope.m33403d(this.f43233g, c14639dM51553g.m51588m(), Boolean.FALSE, new Function1<Object, Boolean>() { // from class: fusion.ds.parser.factory.laimonFresh.LFLoaderNodeFactory$buildNode$1$4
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
        this.f43233g.m33149f(attributeId, node);
    }
}
