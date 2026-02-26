package fusion.p228ds.parser.factory.laimonFresh;

import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.TextNode;
import com.fusion.nodes.standard.TextValue;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.TextNodeFactoryKt;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.p228ds.structure.atoms.attributes.laimonFresh.LFAtomTypes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;
import u90.C22059a;
import u90.C22060b;
import u90.C22061c;
import u90.C22062d;
import v90.C22439a;

/* loaded from: classes3.dex */
public final class LFButtonNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f43229g;

    /* renamed from: h */
    public final C8810a f43230h;

    public LFButtonNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43229g = new C8810a(LFAtomTypes.f43413d.m51550d());
        this.f43230h = new C8810a(AtomTypes.f27163d.m32986r());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C22439a mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        C8810a c8810a = this.f43230h;
        AtomTypes atomTypes = AtomTypes.f27163d;
        InterfaceC8816f interfaceC8816fM33404e = fusionAttributesScope.m33404e(c8810a, atomTypes.m32986r().m65695s(), new LFButtonNodeFactory$buildNode$1(TextValue.f27446a));
        C8810a c8810a2 = this.f43230h;
        C21316g c21316gM65696t = atomTypes.m32986r().m65696t();
        TextNode.C8834a.a aVar = TextNode.C8834a.f27436f;
        InterfaceC8816f interfaceC8816fM33403d = fusionAttributesScope.m33403d(c8810a2, c21316gM65696t, aVar.m33269a(), new LFButtonNodeFactory$buildNode$2(aVar));
        C8810a c8810a3 = this.f43229g;
        LFAtomTypes lFAtomTypes = LFAtomTypes.f43413d;
        InterfaceC8816f interfaceC8816fM33404e2 = fusionAttributesScope.m33404e(c8810a3, lFAtomTypes.m51550d().m51555l(), new Function1<Object, String>() { // from class: fusion.ds.parser.factory.laimonFresh.LFButtonNodeFactory$buildNode$3
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                if (obj != null) {
                    return obj.toString();
                }
                return null;
            }
        });
        InterfaceC8816f interfaceC8816fM33403d2 = fusionAttributesScope.m33403d(this.f43229g, lFAtomTypes.m51550d().m51556m(), aVar.m33269a(), new LFButtonNodeFactory$buildNode$4(aVar));
        C8810a c8810a4 = this.f43229g;
        C21316g c21316gM51557n = lFAtomTypes.m51550d().m51557n();
        ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
        InterfaceC8816f interfaceC8816fM33404e3 = fusionAttributesScope.m33404e(c8810a4, c21316gM51557n, new LFButtonNodeFactory$buildNode$5(c8855a));
        InterfaceC8816f interfaceC8816fM33404e4 = fusionAttributesScope.m33404e(this.f43230h, atomTypes.m32986r().m65688l(), new LFButtonNodeFactory$buildNode$6(c8855a));
        InterfaceC8816f interfaceC8816fM33404e5 = fusionAttributesScope.m33404e(this.f43230h, atomTypes.m32986r().m65687k(), new LFButtonNodeFactory$buildNode$7(c8855a));
        C8810a c8810a5 = this.f43229g;
        C21316g c21316gM51566w = lFAtomTypes.m51550d().m51566w();
        Boolean bool = Boolean.FALSE;
        InterfaceC8816f interfaceC8816fM33403d3 = fusionAttributesScope.m33403d(c8810a5, c21316gM51566w, bool, new Function1<Object, Boolean>() { // from class: fusion.ds.parser.factory.laimonFresh.LFButtonNodeFactory$buildNode$8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        });
        InterfaceC8816f interfaceC8816fM33404e6 = fusionAttributesScope.m33404e(this.f43229g, lFAtomTypes.m51550d().m51563t(), new LFButtonNodeFactory$buildNode$9(C22062d.f65568f));
        C8810a c8810a6 = this.f43229g;
        C21316g c21316gM51560q = lFAtomTypes.m51550d().m51560q();
        C22059a.a aVar2 = C22059a.f65547j;
        InterfaceC8816f interfaceC8816fM33404e7 = fusionAttributesScope.m33404e(c8810a6, c21316gM51560q, new LFButtonNodeFactory$buildNode$10(aVar2));
        InterfaceC8816f interfaceC8816fM33404e8 = fusionAttributesScope.m33404e(this.f43229g, lFAtomTypes.m51550d().m51559p(), new LFButtonNodeFactory$buildNode$11(aVar2));
        C8810a c8810a7 = this.f43229g;
        C21316g c21316gM51561r = lFAtomTypes.m51550d().m51561r();
        C22060b.a aVar3 = C22060b.f65557d;
        return new C22439a(fVarM33466E, aVarM33471u, eVarM33465D, interfaceC8816fM33404e, interfaceC8816fM33403d, interfaceC8816fM33404e2, interfaceC8816fM33403d2, interfaceC8816fM33404e3, interfaceC8816fM33404e4, TextNodeFactoryKt.m33456a(fusionAttributesScope, this.f43229g), interfaceC8816fM33404e5, interfaceC8816fM33403d3, interfaceC8816fM33404e6, interfaceC8816fM33404e7, interfaceC8816fM33404e8, fusionAttributesScope.m33404e(c8810a7, c21316gM51561r, new LFButtonNodeFactory$buildNode$12(aVar3)), fusionAttributesScope.m33404e(this.f43229g, lFAtomTypes.m51550d().m51564u(), new LFButtonNodeFactory$buildNode$13(aVar3)), fusionAttributesScope.m33404e(this.f43229g, lFAtomTypes.m51550d().m51558o(), new Function1<Object, C22061c>() { // from class: fusion.ds.parser.factory.laimonFresh.LFButtonNodeFactory$buildNode$14
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final C22061c invoke(@Nullable Object obj) {
                return C22061c.f65561g.m70337a(LFAtomTypes.f43413d.m51550d().m51558o(), obj);
            }
        }), fusionAttributesScope.m33404e(this.f43229g, lFAtomTypes.m51550d().m51562s(), new Function1<Object, C22061c>() { // from class: fusion.ds.parser.factory.laimonFresh.LFButtonNodeFactory$buildNode$15
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final C22061c invoke(@Nullable Object obj) {
                return C22061c.f65561g.m70337a(LFAtomTypes.f43413d.m51550d().m51562s(), obj);
            }
        }), fusionAttributesScope.m33403d(this.f43229g, lFAtomTypes.m51550d().m51565v(), bool, new Function1<Object, Boolean>() { // from class: fusion.ds.parser.factory.laimonFresh.LFButtonNodeFactory$buildNode$16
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
        this.f43229g.m33149f(attributeId, node);
        this.f43230h.m33149f(attributeId, node);
    }
}
