package fusion.biz.example;

import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.biz.structure.BizAtomTypes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;
import q90.C20404b;

/* loaded from: classes3.dex */
public final class ExampleNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f42989g;

    public ExampleNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f42989g = new C8810a(BizAtomTypes.f43015d.m51154e());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C14564a mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C20404b c20404bM51154e = BizAtomTypes.f43015d.m51154e();
        return new C14564a(m33466E(fusionAttributesScope), m33471u(fusionAttributesScope), m33465D(fusionAttributesScope), fusionAttributesScope.m33404e(this.f42989g, c20404bM51154e.m65316j(), new Function1<Object, String>() { // from class: fusion.biz.example.ExampleNodeFactory$buildNode$1$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                return AbstractC18807q.m60513h(obj);
            }
        }), fusionAttributesScope.m33404e(this.f42989g, c20404bM51154e.m65317k(), new Function1<Object, Integer>() { // from class: fusion.biz.example.ExampleNodeFactory$buildNode$1$2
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
        }));
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f42989g.m33149f(attributeId, node);
    }
}
