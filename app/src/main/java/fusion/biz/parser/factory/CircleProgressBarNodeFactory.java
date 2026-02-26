package fusion.biz.parser.factory;

import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.biz.structure.BizAtomTypes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import l90.C18897a;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;
import q90.C20403a;

/* loaded from: classes3.dex */
public final class CircleProgressBarNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f43010g;

    public CircleProgressBarNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43010g = new C8810a(BizAtomTypes.f43015d.m51153d());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C18897a mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C20403a c20403aM51153d = BizAtomTypes.f43015d.m51153d();
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        InterfaceC8816f interfaceC8816fM33404e = fusionAttributesScope.m33404e(this.f43010g, c20403aM51153d.m65314m(), new Function1<Object, Float>() { // from class: fusion.biz.parser.factory.CircleProgressBarNodeFactory$buildNode$1$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Float invoke(@Nullable Object obj) {
                Double dM60511f = AbstractC18807q.m60511f(obj);
                if (dM60511f != null) {
                    return Float.valueOf((float) dM60511f.doubleValue());
                }
                return null;
            }
        });
        C8810a c8810a = this.f43010g;
        C21316g c21316gM65315n = c20403aM51153d.m65315n();
        ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
        return new C18897a(fVarM33466E, aVarM33471u, eVarM33465D, interfaceC8816fM33404e, fusionAttributesScope.m33404e(c8810a, c21316gM65315n, new CircleProgressBarNodeFactory$buildNode$1$2(c8855a)), fusionAttributesScope.m33404e(this.f43010g, c20403aM51153d.m65312k(), new CircleProgressBarNodeFactory$buildNode$1$3(c8855a)), fusionAttributesScope.m33404e(this.f43010g, c20403aM51153d.m65313l(), new CircleProgressBarNodeFactory$buildNode$1$4(c8855a)), fusionAttributesScope.m33404e(this.f43010g, c20403aM51153d.m65311j(), new Function1<Object, Integer>() { // from class: fusion.biz.parser.factory.CircleProgressBarNodeFactory$buildNode$1$5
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
        this.f43010g.m33149f(attributeId, node);
    }
}
