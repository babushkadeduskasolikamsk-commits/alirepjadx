package com.fusion.parser.atom.standard;

import com.fusion.FusionContext;
import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.C8819i;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import io.appmetrica.analytics.impl.C15856P2;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.C18668a;
import kotlinx.serialization.json.JsonPrimitive;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p535qx.C20554r;
import p536qy.AbstractC20555a;
import p592rx.C21316g;
import p629tx.C21952a;
import p796yx.AbstractC23267c;
import uy.AbstractC22301e;
import uy.C22297a;
import uy.C22298b;
import uy.C22300d;
import uy.C22303g;
import uy.C22304h;
import uy.InterfaceC22299c;
import va0.AbstractC22454i;

/* loaded from: classes.dex */
public abstract class ViewNodeFactory extends AbstractC20555a {

    /* renamed from: e */
    public static final C8855a f27624e = new C8855a(null);

    /* renamed from: f */
    public static final AbstractC8853p.e f27625f = new AbstractC8853p.e(null, null, null);

    /* renamed from: d */
    public final C8810a f27626d;

    /* renamed from: com.fusion.parser.atom.standard.ViewNodeFactory$a */
    public static final class C8855a {
        public /* synthetic */ C8855a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Long m33477a(Object obj) {
            if (obj instanceof Number) {
                return Long.valueOf(((Number) obj).longValue());
            }
            if (obj instanceof C18668a) {
                return null;
            }
            if (obj instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) obj;
                Long lM71713p = AbstractC22454i.m71713p(jsonPrimitive);
                return Long.valueOf(lM71713p != null ? lM71713p.longValue() : AbstractC23267c.m73639d(jsonPrimitive.mo59971b(), 0L, 2, null));
            }
            if (!(obj instanceof String)) {
                return null;
            }
            String str = (String) obj;
            Long longOrNull = StringsKt.toLongOrNull(str);
            return Long.valueOf(longOrNull != null ? longOrNull.longValue() : AbstractC23267c.m73639d(str, 0L, 2, null));
        }

        /* renamed from: b */
        public final AbstractC22301e m33478b(Object obj) {
            if (obj instanceof Number) {
                long jLongValue = ((Number) obj).longValue();
                if (jLongValue == -1) {
                    return AbstractC22301e.c.a.f66333b;
                }
                if (jLongValue == -2) {
                    return AbstractC22301e.c.b.f66334b;
                }
                AbstractC22301e.b bVarM33479c = m33479c(obj);
                return bVarM33479c != null ? bVarM33479c : AbstractC22301e.c.b.f66334b;
            }
            if (obj instanceof C18668a) {
                return AbstractC22301e.c.b.f66334b;
            }
            if (obj instanceof JsonPrimitive) {
                return m33478b(((JsonPrimitive) obj).mo59971b());
            }
            if (Intrinsics.areEqual(obj, "fill")) {
                return AbstractC22301e.c.a.f66333b;
            }
            if (Intrinsics.areEqual(obj, "wrap")) {
                return AbstractC22301e.c.b.f66334b;
            }
            AbstractC22301e.b bVarM33479c2 = m33479c(obj);
            return bVarM33479c2 != null ? bVarM33479c2 : AbstractC22301e.c.b.f66334b;
        }

        /* renamed from: c */
        public final AbstractC22301e.b m33479c(Object obj) {
            if (obj instanceof AbstractC22301e.b) {
                return (AbstractC22301e.b) obj;
            }
            if (obj instanceof Long) {
                return new AbstractC22301e.b.a(((Number) obj).longValue());
            }
            if (obj instanceof Double) {
                return new AbstractC22301e.b.a(((Number) obj).doubleValue());
            }
            if (obj instanceof String) {
                return AbstractC22301e.f66330a.m71175b((String) obj);
            }
            if (!(obj instanceof C18668a) && (obj instanceof JsonPrimitive)) {
                return AbstractC22301e.f66330a.m71175b(((JsonPrimitive) obj).mo59971b());
            }
            return null;
        }

        public C8855a() {
        }
    }

    public ViewNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f27626d = new C8810a(AtomTypes.f27163d.m32989u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public final C22303g m33457A(FusionContext fusionContext, FusionScope fusionScope) {
        C20554r c20554rM32989u = AtomTypes.f27163d.m32989u();
        C8855a c8855a = f27624e;
        AbstractC22301e.b bVarM33479c = c8855a.m33479c(m65737d(this.f27626d, c20554rM32989u.m65706J(), fusionContext, fusionScope));
        AbstractC22301e.b bVarM33479c2 = c8855a.m33479c(m65737d(this.f27626d, c20554rM32989u.m65708L(), fusionContext, fusionScope));
        AbstractC22301e.b bVarM33479c3 = c8855a.m33479c(m65737d(this.f27626d, c20554rM32989u.m65707K(), fusionContext, fusionScope));
        AbstractC22301e.b bVarM33479c4 = c8855a.m33479c(m65737d(this.f27626d, c20554rM32989u.m65705I(), fusionContext, fusionScope));
        if (bVarM33479c == null && bVarM33479c2 == null && bVarM33479c3 == null && bVarM33479c4 == null) {
            return null;
        }
        return new C22303g(bVarM33479c, bVarM33479c2, bVarM33479c3, bVarM33479c4);
    }

    /* renamed from: q */
    private final C22298b m33462q(FusionContext fusionContext, FusionScope fusionScope) {
        C20554r c20554rM32989u = AtomTypes.f27163d.m32989u();
        C8855a c8855a = f27624e;
        AbstractC22301e.b bVarM33479c = c8855a.m33479c(m65737d(this.f27626d, c20554rM32989u.m65726p(), fusionContext, fusionScope));
        Long lM33477a = c8855a.m33477a(m65737d(this.f27626d, c20554rM32989u.m65723m(), fusionContext, fusionScope));
        AbstractC22301e.b bVarM33479c2 = c8855a.m33479c(m65737d(this.f27626d, c20554rM32989u.m65725o(), fusionContext, fusionScope));
        AbstractC22301e.b bVarM33479c3 = c8855a.m33479c(m65737d(this.f27626d, c20554rM32989u.m65724n(), fusionContext, fusionScope));
        if (bVarM33479c == null && lM33477a == null) {
            return null;
        }
        return new C22298b(bVarM33479c, lM33477a, bVarM33479c2, bVarM33479c3);
    }

    /* renamed from: B */
    public final InterfaceC8816f m33463B(FusionAttributesScope fusionAttributesScope) {
        final C20554r c20554rM32989u = AtomTypes.f27163d.m32989u();
        return fusionAttributesScope.m33408i("semantics", this.f27626d, new C21316g[]{c20554rM32989u.m65711O(), c20554rM32989u.m65710N()}, new Function2<FusionContext, FusionScope, C22304h>() { // from class: com.fusion.parser.atom.standard.ViewNodeFactory$semantics$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final C22304h invoke(@NotNull FusionContext context, @Nullable FusionScope fusionScope) {
                Intrinsics.checkNotNullParameter(context, "context");
                ViewNodeFactory viewNodeFactory = this.this$0;
                Object objM65737d = viewNodeFactory.m65737d(viewNodeFactory.f27626d, c20554rM32989u.m65711O(), context, fusionScope);
                String str = objM65737d instanceof String ? (String) objM65737d : null;
                ViewNodeFactory viewNodeFactory2 = this.this$0;
                Object objM65737d2 = viewNodeFactory2.m65737d(viewNodeFactory2.f27626d, c20554rM32989u.m65710N(), context, fusionScope);
                return new C22304h(str, objM65737d2 instanceof String ? (String) objM65737d2 : null);
            }
        });
    }

    /* renamed from: C */
    public final AbstractC8853p.c m33464C(FusionAttributesScope fusionAttributesScope, final FusionContext fusionContext, final FusionScope fusionScope) {
        final C20554r c20554rM32989u = AtomTypes.f27163d.m32989u();
        if (this.f27626d.m33148e(c20554rM32989u.m65713Q()) || this.f27626d.m33148e(c20554rM32989u.m65712P())) {
            return new AbstractC8853p.c(LazyKt.lazy(new Function0<Long>() { // from class: com.fusion.parser.atom.standard.ViewNodeFactory$stateAttributes$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final Long invoke() {
                    ViewNodeFactory viewNodeFactory = this.this$0;
                    return AbstractC18807q.m60512g(viewNodeFactory.m65737d(viewNodeFactory.f27626d, c20554rM32989u.m65712P(), fusionContext, fusionScope));
                }
            }), fusionAttributesScope.m33404e(this.f27626d, c20554rM32989u.m65713Q(), new Function1<Object, String>() { // from class: com.fusion.parser.atom.standard.ViewNodeFactory$stateAttributes$1$2
                @Override // kotlin.jvm.functions.Function1
                @Nullable
                public final String invoke(@Nullable Object obj) {
                    return AbstractC18807q.m60513h(obj);
                }
            }));
        }
        return null;
    }

    /* renamed from: D */
    public final AbstractC8853p.e m33465D(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C20554r c20554rM32989u = AtomTypes.f27163d.m32989u();
        return (this.f27626d.m33148e(c20554rM32989u.m65704H()) || this.f27626d.m33148e(c20554rM32989u.m65700D()) || this.f27626d.m33148e(c20554rM32989u.m65701E())) ? new AbstractC8853p.e(fusionAttributesScope.m33412m(this.f27626d, c20554rM32989u.m65704H()), fusionAttributesScope.m33412m(this.f27626d, c20554rM32989u.m65700D()), fusionAttributesScope.m33412m(this.f27626d, c20554rM32989u.m65701E())) : f27625f;
    }

    /* renamed from: E */
    public final AbstractC8853p.f m33466E(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C20554r c20554rM32989u = AtomTypes.f27163d.m32989u();
        InterfaceC8816f interfaceC8816fM33405f = fusionAttributesScope.m33405f(this.f27626d, c20554rM32989u.m65714R(), new Function1<Object, String>() { // from class: com.fusion.parser.atom.standard.ViewNodeFactory$viewAttributes$1$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                return AbstractC18807q.m60513h(obj);
            }
        });
        InterfaceC8816f interfaceC8816fM33405f2 = fusionAttributesScope.m33405f(this.f27626d, c20554rM32989u.m65720j(), new Function1<Object, Float>() { // from class: com.fusion.parser.atom.standard.ViewNodeFactory$viewAttributes$1$2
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
        InterfaceC8816f interfaceC8816fM33408i = fusionAttributesScope.m33408i("padding", this.f27626d, new C21316g[]{c20554rM32989u.m65708L(), c20554rM32989u.m65707K(), c20554rM32989u.m65706J(), c20554rM32989u.m65705I()}, new ViewNodeFactory$viewAttributes$1$3(this));
        InterfaceC8816f interfaceC8816fM33408i2 = fusionAttributesScope.m33408i(C15856P2.f46649g, this.f27626d, new C21316g[]{c20554rM32989u.m65721k(), c20554rM32989u.m65727q(), c20554rM32989u.m65726p(), c20554rM32989u.m65723m(), c20554rM32989u.m65725o(), c20554rM32989u.m65724n()}, new ViewNodeFactory$viewAttributes$1$4(this));
        InterfaceC8816f interfaceC8816fM33405f3 = fusionAttributesScope.m33405f(this.f27626d, c20554rM32989u.m65719W(), new Function1<Object, Boolean>() { // from class: com.fusion.parser.atom.standard.ViewNodeFactory$viewAttributes$1$5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        });
        InterfaceC8816f interfaceC8816fM33405f4 = fusionAttributesScope.m33405f(this.f27626d, c20554rM32989u.m65717U(), new Function1<Object, Boolean>() { // from class: com.fusion.parser.atom.standard.ViewNodeFactory$viewAttributes$1$6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        });
        InterfaceC8816f interfaceC8816fM33405f5 = fusionAttributesScope.m33405f(this.f27626d, c20554rM32989u.m65718V(), new Function1<Object, Boolean>() { // from class: com.fusion.parser.atom.standard.ViewNodeFactory$viewAttributes$1$7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        });
        InterfaceC8816f interfaceC8816fM33463B = m33463B(fusionAttributesScope);
        InterfaceC8816f interfaceC8816fM33405f6 = fusionAttributesScope.m33405f(this.f27626d, c20554rM32989u.m65709M(), new Function1<Object, Double>() { // from class: com.fusion.parser.atom.standard.ViewNodeFactory$viewAttributes$1$8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Double invoke(@Nullable Object obj) {
                return AbstractC18807q.m60511f(obj);
            }
        });
        C8810a c8810a = this.f27626d;
        C21316g c21316gM65697A = c20554rM32989u.m65697A();
        C8855a c8855a = f27624e;
        return new AbstractC8853p.f(interfaceC8816fM33405f, interfaceC8816fM33405f2, interfaceC8816fM33408i, interfaceC8816fM33408i2, interfaceC8816fM33405f4, interfaceC8816fM33405f3, interfaceC8816fM33405f5, interfaceC8816fM33463B, interfaceC8816fM33405f6, fusionAttributesScope.m33405f(c8810a, c21316gM65697A, new ViewNodeFactory$viewAttributes$1$9(c8855a)), fusionAttributesScope.m33405f(this.f27626d, c20554rM32989u.m65736z(), new ViewNodeFactory$viewAttributes$1$10(c8855a)), fusionAttributesScope.m33405f(this.f27626d, c20554rM32989u.m65735y(), new ViewNodeFactory$viewAttributes$1$11(c8855a)), fusionAttributesScope.m33405f(this.f27626d, c20554rM32989u.m65734x(), new ViewNodeFactory$viewAttributes$1$12(c8855a)));
    }

    @Override // p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f27626d.m33149f(attributeId, node);
    }

    /* renamed from: o */
    public final C22297a m33467o(FusionContext fusionContext, FusionScope fusionScope) {
        return new C22297a(m33462q(fusionContext, fusionScope), m33469s(fusionContext, fusionScope), InterfaceC22299c.f66315b.m71156a(m65737d(this.f27626d, AtomTypes.f27163d.m32989u().m65721k(), fusionContext, fusionScope)));
    }

    /* renamed from: p */
    public final Object m33468p(final FusionContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final C20554r c20554rM32989u = AtomTypes.f27163d.m32989u();
        return context.mo32421m().m60475c().m60924n(new Function0<Object>() { // from class: com.fusion.parser.atom.standard.ViewNodeFactory$beforeViewCreate$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Object invoke() {
                ViewNodeFactory viewNodeFactory = this.this$0;
                return viewNodeFactory.m65737d(viewNodeFactory.f27626d, c20554rM32989u.m65722l(), context, null);
            }
        });
    }

    /* renamed from: r */
    public abstract AbstractC8853p mo33021r(FusionAttributesScope fusionAttributesScope);

    /* renamed from: s */
    public final C22300d m33469s(FusionContext fusionContext, FusionScope fusionScope) {
        Object objM65737d = m65737d(this.f27626d, AtomTypes.f27163d.m32989u().m65727q(), fusionContext, fusionScope);
        if (objM65737d != null) {
            return C22300d.f66325e.m71173a(objM65737d);
        }
        return null;
    }

    /* renamed from: t */
    public final AbstractC8853p m33470t(FusionContext context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        C8819i c8819i = new C8819i();
        FusionAttributesScope fusionAttributesScope = new FusionAttributesScope(this, c8819i, context, fusionScope);
        String strMo32416g = context.mo32416g();
        AbstractC8853p abstractC8853pMo33021r = mo33021r(fusionAttributesScope);
        abstractC8853pMo33021r.m33369t(m33464C(fusionAttributesScope, context, fusionScope));
        abstractC8853pMo33021r.m33373y(c8819i);
        abstractC8853pMo33021r.m33371w(strMo32416g + "-" + abstractC8853pMo33021r.mo33036d() + m65738e());
        fusionAttributesScope.m33410k(abstractC8853pMo33021r);
        return abstractC8853pMo33021r;
    }

    /* renamed from: u */
    public final AbstractC8853p.a m33471u(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C20554r c20554rM32989u = AtomTypes.f27163d.m32989u();
        C8810a c8810a = this.f27626d;
        C21316g c21316gM65716T = c20554rM32989u.m65716T();
        C8855a c8855a = f27624e;
        return new AbstractC8853p.a(fusionAttributesScope.m33405f(c8810a, c21316gM65716T, new ViewNodeFactory$layoutAttributes$1$1(c8855a)), fusionAttributesScope.m33405f(this.f27626d, c20554rM32989u.m65729s(), new ViewNodeFactory$layoutAttributes$1$2(c8855a)), fusionAttributesScope.m33405f(this.f27626d, c20554rM32989u.m65715S(), new Function1<Object, Double>() { // from class: com.fusion.parser.atom.standard.ViewNodeFactory$layoutAttributes$1$3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Double invoke(@Nullable Object obj) {
                return AbstractC18807q.m60511f(obj);
            }
        }), fusionAttributesScope.m33405f(this.f27626d, c20554rM32989u.m65728r(), new ViewNodeFactory$layoutAttributes$1$4(C21952a.f65351b)), fusionAttributesScope.m33408i("margin", this.f27626d, new C21316g[]{c20554rM32989u.m65733w(), c20554rM32989u.m65732v(), c20554rM32989u.m65731u(), c20554rM32989u.m65730t()}, new ViewNodeFactory$layoutAttributes$1$5(this)));
    }

    /* renamed from: v */
    public final C22303g m33472v(FusionContext fusionContext, FusionScope fusionScope) {
        C20554r c20554rM32989u = AtomTypes.f27163d.m32989u();
        C8855a c8855a = f27624e;
        AbstractC22301e.b bVarM33479c = c8855a.m33479c(m65737d(this.f27626d, c20554rM32989u.m65731u(), fusionContext, fusionScope));
        AbstractC22301e.b bVarM33479c2 = c8855a.m33479c(m65737d(this.f27626d, c20554rM32989u.m65733w(), fusionContext, fusionScope));
        AbstractC22301e.b bVarM33479c3 = c8855a.m33479c(m65737d(this.f27626d, c20554rM32989u.m65732v(), fusionContext, fusionScope));
        AbstractC22301e.b bVarM33479c4 = c8855a.m33479c(m65737d(this.f27626d, c20554rM32989u.m65730t(), fusionContext, fusionScope));
        if (bVarM33479c == null && bVarM33479c2 == null && bVarM33479c3 == null && bVarM33479c4 == null) {
            return null;
        }
        return new C22303g(bVarM33479c, bVarM33479c2, bVarM33479c3, bVarM33479c4);
    }

    /* renamed from: w */
    public final void m33473w(FusionContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        m65737d(this.f27626d, AtomTypes.f27163d.m32989u().m65698B(), context, null);
    }

    /* renamed from: x */
    public final void m33474x(FusionContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        m65737d(this.f27626d, AtomTypes.f27163d.m32989u().m65699C(), context, null);
    }

    /* renamed from: y */
    public final Object m33475y(FusionContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m65737d(this.f27626d, AtomTypes.f27163d.m32989u().m65702F(), context, null);
    }

    /* renamed from: z */
    public final Object m33476z(FusionContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m65737d(this.f27626d, AtomTypes.f27163d.m32989u().m65703G(), context, null);
    }
}
