package fusion.p228ds.parser.factory.old;

import aa0.C0160d;
import com.fusion.FusionContext;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.LazyListNodeFactory;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.p228ds.parser.node.old.PagingRowNode;
import fusion.p228ds.structure.atoms.DSAtomTypes;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;
import uy.AbstractC22301e;
import uy.C22297a;
import uy.C22298b;
import uy.C22300d;
import uy.C22303g;
import uy.InterfaceC22299c;

/* loaded from: classes3.dex */
public final class PagingRowNodeFactory extends LazyListNodeFactory {

    /* renamed from: i */
    public final C8810a f43240i;

    public PagingRowNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f43240i = new C8810a(DSAtomTypes.f43403d.m51545g());
    }

    /* renamed from: A */
    public final C22303g m51419A(FusionContext fusionContext, FusionScope fusionScope) {
        C0160d c0160dM51545g = DSAtomTypes.f43403d.m51545g();
        ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
        AbstractC22301e.b bVarM33479c = c8855a.m33479c(m65737d(this.f43240i, c0160dM51545g.m517p(), fusionContext, fusionScope));
        AbstractC22301e.b bVarM33479c2 = c8855a.m33479c(m65737d(this.f43240i, c0160dM51545g.m515n(), fusionContext, fusionScope));
        AbstractC22301e.b bVarM33479c3 = c8855a.m33479c(m65737d(this.f43240i, c0160dM51545g.m516o(), fusionContext, fusionScope));
        AbstractC22301e.b bVarM33479c4 = c8855a.m33479c(m65737d(this.f43240i, c0160dM51545g.m514m(), fusionContext, fusionScope));
        if (bVarM33479c2 == null && bVarM33479c == null && bVarM33479c3 == null && bVarM33479c4 == null) {
            return null;
        }
        return new C22303g(bVarM33479c2, bVarM33479c, bVarM33479c3, bVarM33479c4);
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public PagingRowNode mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        final C0160d c0160dM51545g = DSAtomTypes.f43403d.m51545g();
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        InterfaceC8816f interfaceC8816fM33447L = m33447L(fusionAttributesScope);
        C8810a c8810a = this.f43240i;
        C21316g c21316gM512k = c0160dM51545g.m512k();
        ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
        return new PagingRowNode(fVarM33466E, aVarM33471u, eVarM33465D, interfaceC8816fM33447L, m33451P(fusionAttributesScope), m33443H(fusionAttributesScope), m33445J(fusionAttributesScope), m33446K(fusionAttributesScope), m33444I(fusionAttributesScope), m33450O(fusionAttributesScope), fusionAttributesScope.m33407h("lazyListBackground", this.f43240i, new C21316g[]{c0160dM51545g.m523v(), c0160dM51545g.m510A(), c0160dM51545g.m527z(), c0160dM51545g.m524w()}, new Function2<FusionContext, FusionScope, C22297a>() { // from class: fusion.ds.parser.factory.old.PagingRowNodeFactory$buildNode$1$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final C22297a invoke(@NotNull FusionContext context, @Nullable FusionScope fusionScope) {
                Intrinsics.checkNotNullParameter(context, "context");
                C22298b c22298bM51426q = this.this$0.m51426q(context, fusionScope);
                InterfaceC22299c.a aVar = InterfaceC22299c.f66315b;
                PagingRowNodeFactory pagingRowNodeFactory = this.this$0;
                InterfaceC22299c interfaceC22299cM71156a = aVar.m71156a(pagingRowNodeFactory.m65737d(pagingRowNodeFactory.f43240i, c0160dM51545g.m523v(), context, fusionScope));
                PagingRowNodeFactory pagingRowNodeFactory2 = this.this$0;
                return new C22297a(c22298bM51426q, C22300d.f66325e.m71173a(pagingRowNodeFactory2.m65737d(pagingRowNodeFactory2.f43240i, c0160dM51545g.m510A(), context, fusionScope)), interfaceC22299cM71156a);
            }
        }), fusionAttributesScope.m33404e(c8810a, c21316gM512k, new PagingRowNodeFactory$buildNode$1$1(c8855a)), fusionAttributesScope.m33404e(this.f43240i, c0160dM51545g.m513l(), new PagingRowNodeFactory$buildNode$1$2(c8855a)), new PagingRowNode.C14629a(fusionAttributesScope.m33404e(this.f43240i, c0160dM51545g.m522u(), new PagingRowNodeFactory$buildNode$1$3(c8855a)), fusionAttributesScope.m33404e(this.f43240i, c0160dM51545g.m521t(), new PagingRowNodeFactory$buildNode$1$4(c8855a))), fusionAttributesScope.m33407h("pagingIndicatorAttributes", this.f43240i, new C21316g[]{c0160dM51545g.m520s(), c0160dM51545g.m512k(), c0160dM51545g.m513l(), c0160dM51545g.m519r(), c0160dM51545g.m518q(), c0160dM51545g.m517p(), c0160dM51545g.m515n(), c0160dM51545g.m516o(), c0160dM51545g.m514m()}, new PagingRowNodeFactory$buildNode$1$6(this)), null, null, fusionAttributesScope.m33404e(this.f43240i, c0160dM51545g.m511j(), new Function1<Object, Map<Object, ? extends Object>>() { // from class: fusion.ds.parser.factory.old.PagingRowNodeFactory$buildNode$1$7
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Map<Object, ? extends Object> invoke(@Nullable Object obj) {
                if (obj instanceof Map) {
                    return (Map) obj;
                }
                return null;
            }
        }));
    }

    /* renamed from: U */
    public final Long m51421U(C21316g c21316g, FusionContext fusionContext, FusionScope fusionScope) {
        return ViewNodeFactory.f27624e.m33477a(m65737d(this.f43240i, c21316g, fusionContext, fusionScope));
    }

    /* renamed from: V */
    public final PagingRowNode.PagingIndicatorAttributes m51422V(FusionContext fusionContext, FusionScope fusionScope) {
        C0160d c0160dM51545g = DSAtomTypes.f43403d.m51545g();
        return new PagingRowNode.PagingIndicatorAttributes(m51425Y(fusionContext, fusionScope), m51421U(c0160dM51545g.m512k(), fusionContext, fusionScope), m51421U(c0160dM51545g.m513l(), fusionContext, fusionScope), m51419A(fusionContext, fusionScope), m51424X(fusionContext, fusionScope), m51423W(fusionContext, fusionScope));
    }

    /* renamed from: W */
    public final PagingRowNode.PagingIndicatorAttributes.Position m51423W(FusionContext fusionContext, FusionScope fusionScope) {
        return PagingRowNode.PagingIndicatorAttributes.Position.INSTANCE.m51495a(m65737d(this.f43240i, DSAtomTypes.f43403d.m51545g().m518q(), fusionContext, fusionScope));
    }

    /* renamed from: X */
    public final AbstractC22301e.b m51424X(FusionContext fusionContext, FusionScope fusionScope) {
        return ViewNodeFactory.f27624e.m33479c(m65737d(this.f43240i, DSAtomTypes.f43403d.m51545g().m519r(), fusionContext, fusionScope));
    }

    /* renamed from: Y */
    public final PagingRowNode.PagingIndicatorAttributes.Style m51425Y(FusionContext fusionContext, FusionScope fusionScope) {
        return PagingRowNode.PagingIndicatorAttributes.Style.INSTANCE.m51496a(m65737d(this.f43240i, DSAtomTypes.f43403d.m51545g().m520s(), fusionContext, fusionScope));
    }

    @Override // com.fusion.parser.atom.standard.LazyListNodeFactory, com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f43240i.m33149f(attributeId, node);
    }

    /* renamed from: q */
    public final C22298b m51426q(FusionContext fusionContext, FusionScope fusionScope) {
        C0160d c0160dM51545g = DSAtomTypes.f43403d.m51545g();
        ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
        AbstractC22301e.b bVarM33479c = c8855a.m33479c(m65737d(this.f43240i, c0160dM51545g.m527z(), fusionContext, fusionScope));
        Long lM33477a = c8855a.m33477a(m65737d(this.f43240i, c0160dM51545g.m524w(), fusionContext, fusionScope));
        AbstractC22301e.b bVarM33479c2 = c8855a.m33479c(m65737d(this.f43240i, c0160dM51545g.m526y(), fusionContext, fusionScope));
        AbstractC22301e.b bVarM33479c3 = c8855a.m33479c(m65737d(this.f43240i, c0160dM51545g.m525x(), fusionContext, fusionScope));
        if (bVarM33479c == null && lM33477a == null) {
            return null;
        }
        return new C22298b(bVarM33479c, lM33477a, bVarM33479c2, bVarM33479c3);
    }
}
