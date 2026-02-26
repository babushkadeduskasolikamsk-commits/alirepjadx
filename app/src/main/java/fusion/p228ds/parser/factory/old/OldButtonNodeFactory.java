package fusion.p228ds.parser.factory.old;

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
import fusion.p228ds.parser.node.old.C14633b;
import fusion.p228ds.structure.atoms.DSAtomTypes;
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

/* loaded from: classes3.dex */
public final class OldButtonNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f43238g;

    /* renamed from: h */
    public final C8810a f43239h;

    public OldButtonNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43238g = new C8810a(DSAtomTypes.f43403d.m51544f());
        this.f43239h = new C8810a(AtomTypes.f27163d.m32986r());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C14633b mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        C8810a c8810a = this.f43239h;
        AtomTypes atomTypes = AtomTypes.f27163d;
        InterfaceC8816f interfaceC8816fM33404e = fusionAttributesScope.m33404e(c8810a, atomTypes.m32986r().m65695s(), new OldButtonNodeFactory$buildNode$1(TextValue.f27446a));
        C8810a c8810a2 = this.f43239h;
        C21316g c21316gM65696t = atomTypes.m32986r().m65696t();
        TextNode.C8834a.a aVar = TextNode.C8834a.f27436f;
        InterfaceC8816f interfaceC8816fM33403d = fusionAttributesScope.m33403d(c8810a2, c21316gM65696t, aVar.m33269a(), new OldButtonNodeFactory$buildNode$2(aVar));
        C8810a c8810a3 = this.f43238g;
        DSAtomTypes dSAtomTypes = DSAtomTypes.f43403d;
        InterfaceC8816f interfaceC8816fM33404e2 = fusionAttributesScope.m33404e(c8810a3, dSAtomTypes.m51544f().m501l(), new Function1<Object, String>() { // from class: fusion.ds.parser.factory.old.OldButtonNodeFactory$buildNode$3
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                if (obj != null) {
                    return obj.toString();
                }
                return null;
            }
        });
        InterfaceC8816f interfaceC8816fM33403d2 = fusionAttributesScope.m33403d(this.f43238g, dSAtomTypes.m51544f().m502m(), aVar.m33269a(), new OldButtonNodeFactory$buildNode$4(aVar));
        C8810a c8810a4 = this.f43238g;
        C21316g c21316gM503n = dSAtomTypes.m51544f().m503n();
        ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
        return new C14633b(fVarM33466E, aVarM33471u, eVarM33465D, interfaceC8816fM33404e, interfaceC8816fM33403d, interfaceC8816fM33404e2, interfaceC8816fM33403d2, fusionAttributesScope.m33404e(c8810a4, c21316gM503n, new OldButtonNodeFactory$buildNode$5(c8855a)), fusionAttributesScope.m33404e(this.f43239h, atomTypes.m32986r().m65688l(), new OldButtonNodeFactory$buildNode$6(c8855a)), TextNodeFactoryKt.m33456a(fusionAttributesScope, this.f43238g), fusionAttributesScope.m33404e(this.f43239h, atomTypes.m32986r().m65687k(), new OldButtonNodeFactory$buildNode$7(c8855a)), fusionAttributesScope.m33403d(this.f43238g, dSAtomTypes.m51544f().m509t(), Boolean.FALSE, new Function1<Object, Boolean>() { // from class: fusion.ds.parser.factory.old.OldButtonNodeFactory$buildNode$8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        }), fusionAttributesScope.m33404e(this.f43238g, dSAtomTypes.m51544f().m508s(), new OldButtonNodeFactory$buildNode$9(C22062d.f65568f)), fusionAttributesScope.m33404e(this.f43238g, dSAtomTypes.m51544f().m506q(), new OldButtonNodeFactory$buildNode$10(C22059a.f65547j)), fusionAttributesScope.m33404e(this.f43238g, dSAtomTypes.m51544f().m505p(), new OldButtonNodeFactory$buildNode$11(C22060b.f65557d)), fusionAttributesScope.m33404e(this.f43238g, dSAtomTypes.m51544f().m504o(), new Function1<Object, C22061c>() { // from class: fusion.ds.parser.factory.old.OldButtonNodeFactory$buildNode$12
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final C22061c invoke(@Nullable Object obj) {
                return C22061c.f65561g.m70337a(DSAtomTypes.f43403d.m51544f().m504o(), obj);
            }
        }), fusionAttributesScope.m33404e(this.f43238g, dSAtomTypes.m51544f().m507r(), new Function1<Object, C22061c>() { // from class: fusion.ds.parser.factory.old.OldButtonNodeFactory$buildNode$13
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final C22061c invoke(@Nullable Object obj) {
                return C22061c.f65561g.m70337a(DSAtomTypes.f43403d.m51544f().m507r(), obj);
            }
        }));
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f43238g.m33149f(attributeId, node);
        this.f43239h.m33149f(attributeId, node);
    }
}
