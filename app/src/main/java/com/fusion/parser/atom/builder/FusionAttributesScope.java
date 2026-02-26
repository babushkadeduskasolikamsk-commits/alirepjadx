package com.fusion.parser.atom.builder;

import com.fusion.FusionContext;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.C8813c;
import com.fusion.nodes.attribute.C8814d;
import com.fusion.nodes.attribute.C8815e;
import com.fusion.nodes.attribute.C8817g;
import com.fusion.nodes.attribute.C8818h;
import com.fusion.nodes.attribute.C8819i;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p592rx.C21316g;
import uy.C22302f;

/* loaded from: classes.dex */
public final class FusionAttributesScope {

    /* renamed from: a */
    public final ViewNodeFactory f27600a;

    /* renamed from: b */
    public final C8819i f27601b;

    /* renamed from: c */
    public final FusionContext f27602c;

    /* renamed from: d */
    public final FusionScope f27603d;

    /* renamed from: e */
    public AbstractC8853p f27604e;

    /* renamed from: f */
    public final C8817g f27605f;

    /* renamed from: g */
    public final List f27606g;

    /* renamed from: h */
    public final List f27607h;

    public FusionAttributesScope(ViewNodeFactory factory, C8819i updateCallbackHolder, FusionContext initialContext, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(updateCallbackHolder, "updateCallbackHolder");
        Intrinsics.checkNotNullParameter(initialContext, "initialContext");
        this.f27600a = factory;
        this.f27601b = updateCallbackHolder;
        this.f27602c = initialContext;
        this.f27603d = fusionScope;
        this.f27605f = new C8817g(initialContext, fusionScope);
        this.f27606g = new ArrayList();
        this.f27607h = new ArrayList();
    }

    /* renamed from: d */
    public final InterfaceC8816f m33403d(final C8810a attrs, final C21316g attributeId, final Object obj, final Function1 transform) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(transform, "transform");
        InterfaceC8820b interfaceC8820bM33146c = attrs.m33146c(attributeId);
        return interfaceC8820bM33146c == null ? m33409j(new Function0<Object>() { // from class: com.fusion.parser.atom.builder.FusionAttributesScope$attr$expression$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return obj;
            }
        }) : interfaceC8820bM33146c.isConst() ? m33409j(new Function0<Object>() { // from class: com.fusion.parser.atom.builder.FusionAttributesScope$attr$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return transform.invoke(attrs.m33144a(this.f27600a.m65738e(), attributeId, this.f27602c, this.f27603d));
            }
        }) : m33411l(attributeId.m68543c(), new Function2<FusionContext, FusionScope, Object>() { // from class: com.fusion.parser.atom.builder.FusionAttributesScope$attr$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull FusionContext context, @Nullable FusionScope fusionScope) {
                Intrinsics.checkNotNullParameter(context, "context");
                return transform.invoke(attrs.m33144a(this.f27600a.m65738e(), attributeId, context, fusionScope));
            }
        });
    }

    /* renamed from: e */
    public final InterfaceC8816f m33404e(final C8810a attrs, final C21316g attributeId, final Function1 transform) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(transform, "transform");
        InterfaceC8820b interfaceC8820bM33146c = attrs.m33146c(attributeId);
        return interfaceC8820bM33146c == null ? m33409j(new Function0() { // from class: com.fusion.parser.atom.builder.FusionAttributesScope$attr$attrExpression$1
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Void invoke() {
                return null;
            }
        }) : interfaceC8820bM33146c.isConst() ? m33409j(new Function0<Object>() { // from class: com.fusion.parser.atom.builder.FusionAttributesScope$attr$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return transform.invoke(attrs.m33144a(this.f27600a.m65738e(), attributeId, this.f27602c, this.f27603d));
            }
        }) : m33411l(attributeId.m68543c(), new Function2<FusionContext, FusionScope, Object>() { // from class: com.fusion.parser.atom.builder.FusionAttributesScope$attr$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull FusionContext context, @Nullable FusionScope fusionScope) {
                Intrinsics.checkNotNullParameter(context, "context");
                return transform.invoke(attrs.m33144a(this.f27600a.m65738e(), attributeId, context, fusionScope));
            }
        });
    }

    /* renamed from: f */
    public final InterfaceC8816f m33405f(final C8810a attrs, final C21316g attributeId, final Function1 transform) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(transform, "transform");
        InterfaceC8820b interfaceC8820bM33146c = attrs.m33146c(attributeId);
        if (interfaceC8820bM33146c != null) {
            return interfaceC8820bM33146c.isConst() ? m33409j(new Function0<Object>() { // from class: com.fusion.parser.atom.builder.FusionAttributesScope$attrOrUndefined$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return transform.invoke(attrs.m33144a(this.f27600a.m65738e(), attributeId, this.f27602c, this.f27603d));
                }
            }) : m33411l(attributeId.m68543c(), new Function2<FusionContext, FusionScope, Object>() { // from class: com.fusion.parser.atom.builder.FusionAttributesScope$attrOrUndefined$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull FusionContext context, @Nullable FusionScope fusionScope) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return transform.invoke(attrs.m33144a(this.f27600a.m65738e(), attributeId, context, fusionScope));
                }
            });
        }
        C8818h c8818h = C8818h.f27344a;
        Intrinsics.checkNotNull(c8818h, "null cannot be cast to non-null type com.fusion.nodes.attribute.FusionAttribute<T of com.fusion.parser.atom.builder.FusionAttributesScope.attrOrUndefined?>");
        return c8818h;
    }

    /* renamed from: g */
    public final C8813c m33406g(String name, Function2 evaluate) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(evaluate, "evaluate");
        C8813c c8813c = new C8813c(name, this.f27601b, this.f27605f, evaluate);
        this.f27606g.add(c8813c);
        return c8813c;
    }

    /* renamed from: h */
    public final InterfaceC8816f m33407h(String name, C8810a attrs, C21316g[] ids, final Function2 evaluate) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(evaluate, "evaluate");
        for (C21316g c21316g : ids) {
            if (attrs.m33148e(c21316g)) {
                for (C21316g c21316g2 : ids) {
                    InterfaceC8820b interfaceC8820bM33146c = attrs.m33146c(c21316g2);
                    if (interfaceC8820bM33146c == null || !interfaceC8820bM33146c.isConst()) {
                        return m33411l(name, evaluate);
                    }
                }
                return m33409j(new Function0<Object>() { // from class: com.fusion.parser.atom.builder.FusionAttributesScope$complexAttr$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return evaluate.invoke(this.f27602c, this.f27603d);
                    }
                });
            }
        }
        return m33409j(new Function0() { // from class: com.fusion.parser.atom.builder.FusionAttributesScope$complexAttr$2
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Void invoke() {
                return null;
            }
        });
    }

    /* renamed from: i */
    public final InterfaceC8816f m33408i(String name, C8810a attrs, C21316g[] ids, final Function2 evaluate) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(evaluate, "evaluate");
        for (C21316g c21316g : ids) {
            if (attrs.m33148e(c21316g)) {
                for (C21316g c21316g2 : ids) {
                    InterfaceC8820b interfaceC8820bM33146c = attrs.m33146c(c21316g2);
                    if (interfaceC8820bM33146c == null || !interfaceC8820bM33146c.isConst()) {
                        return m33411l(name, evaluate);
                    }
                }
                return m33409j(new Function0<Object>() { // from class: com.fusion.parser.atom.builder.FusionAttributesScope$complexAttrOrUndefined$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return evaluate.invoke(this.f27602c, this.f27603d);
                    }
                });
            }
        }
        C8818h c8818h = C8818h.f27344a;
        Intrinsics.checkNotNull(c8818h, "null cannot be cast to non-null type com.fusion.nodes.attribute.FusionAttribute<T of com.fusion.parser.atom.builder.FusionAttributesScope.complexAttrOrUndefined?>");
        return c8818h;
    }

    /* renamed from: j */
    public final C8814d m33409j(Function0 valueProvider) {
        Intrinsics.checkNotNullParameter(valueProvider, "valueProvider");
        C8814d c8814d = new C8814d(valueProvider);
        this.f27607h.add(c8814d);
        return c8814d;
    }

    /* renamed from: k */
    public final void m33410k(AbstractC8853p node) {
        Intrinsics.checkNotNullParameter(node, "node");
        AbstractC8853p.b bVar = new AbstractC8853p.b(this.f27605f, this.f27600a, this.f27606g);
        Iterator it = this.f27606g.iterator();
        while (it.hasNext()) {
            ((C8815e) it.next()).m33169i(node);
        }
        Iterator it2 = this.f27607h.iterator();
        while (it2.hasNext()) {
            ((C8814d) it2.next()).m33162d(node);
        }
        node.m33372x(bVar);
        this.f27604e = node;
    }

    /* renamed from: l */
    public final C8815e m33411l(String str, Function2 function2) {
        C8815e c8815e = new C8815e(str, this.f27601b, this.f27605f, function2);
        this.f27606g.add(c8815e);
        return c8815e;
    }

    /* renamed from: m */
    public final C22302f m33412m(C8810a attrs, C21316g attributeId) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        InterfaceC8820b interfaceC8820bM33146c = attrs.m33146c(attributeId);
        if (interfaceC8820bM33146c == null) {
            return null;
        }
        return new C22302f(interfaceC8820bM33146c, attributeId, this.f27605f, this.f27600a);
    }

    /* renamed from: n */
    public final AbstractC8853p m33413n() {
        AbstractC8853p abstractC8853p = this.f27604e;
        if (abstractC8853p != null) {
            return abstractC8853p;
        }
        Intrinsics.throwUninitializedPropertyAccessException("node");
        return null;
    }
}
