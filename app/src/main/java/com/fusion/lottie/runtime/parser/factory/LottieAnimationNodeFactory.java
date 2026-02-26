package com.fusion.lottie.runtime.parser.factory;

import com.fusion.lottie.identifiers.FusionLottieAtomsIds;
import com.fusion.lottie.runtime.parser.node.LottieAnimationNode;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p281hy.C15222a;
import p592rx.C21316g;
import p796yx.AbstractC23267c;
import uy.C22302f;

/* loaded from: classes.dex */
public final class LottieAnimationNodeFactory extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f27217g;

    public LottieAnimationNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f27217g = new C8810a(FusionLottieAtomsIds.f27209d.m33010d());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public LottieAnimationNode mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C15222a c15222aM33010d = FusionLottieAtomsIds.f27209d.m33010d();
        AbstractC8853p.f fVarM33466E = m33466E(fusionAttributesScope);
        AbstractC8853p.a aVarM33471u = m33471u(fusionAttributesScope);
        AbstractC8853p.e eVarM33465D = m33465D(fusionAttributesScope);
        InterfaceC8816f interfaceC8816fM33405f = fusionAttributesScope.m33405f(this.f27217g, c15222aM33010d.m53074y(), new Function1<Object, String>() { // from class: com.fusion.lottie.runtime.parser.factory.LottieAnimationNodeFactory$buildNode$1$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final String invoke(@Nullable Object obj) {
                return AbstractC18807q.m60513h(obj);
            }
        });
        C8810a c8810a = this.f27217g;
        C21316g c21316gM53069t = c15222aM33010d.m53069t();
        LottieAnimationNode.AbstractC8796b.c cVar = LottieAnimationNode.AbstractC8796b.f27242a;
        InterfaceC8816f interfaceC8816fM33405f2 = fusionAttributesScope.m33405f(c8810a, c21316gM53069t, new LottieAnimationNodeFactory$buildNode$1$2(cVar));
        InterfaceC8816f interfaceC8816fM33405f3 = fusionAttributesScope.m33405f(this.f27217g, c15222aM33010d.m53070u(), new Function1<Object, Long>() { // from class: com.fusion.lottie.runtime.parser.factory.LottieAnimationNodeFactory$buildNode$1$3
            {
                super(1);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Long invoke(@Nullable Object obj) {
                return this.this$0.m33018J(obj);
            }
        });
        InterfaceC8816f interfaceC8816fM33405f4 = fusionAttributesScope.m33405f(this.f27217g, c15222aM33010d.m53065p(), new LottieAnimationNodeFactory$buildNode$1$4(cVar));
        InterfaceC8816f interfaceC8816fM33405f5 = fusionAttributesScope.m33405f(this.f27217g, c15222aM33010d.m53066q(), new Function1<Object, Long>() { // from class: com.fusion.lottie.runtime.parser.factory.LottieAnimationNodeFactory$buildNode$1$5
            {
                super(1);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Long invoke(@Nullable Object obj) {
                return this.this$0.m33018J(obj);
            }
        });
        InterfaceC8816f interfaceC8816fM33405f6 = fusionAttributesScope.m33405f(this.f27217g, c15222aM33010d.m53073x(), new LottieAnimationNodeFactory$buildNode$1$6(LottieAnimationNode.ResizeMode.INSTANCE));
        InterfaceC8816f interfaceC8816fM33405f7 = fusionAttributesScope.m33405f(this.f27217g, c15222aM33010d.m53059j(), new Function1<Object, Float>() { // from class: com.fusion.lottie.runtime.parser.factory.LottieAnimationNodeFactory$buildNode$1$7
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
        InterfaceC8816f interfaceC8816fM33405f8 = fusionAttributesScope.m33405f(this.f27217g, c15222aM33010d.m53061l(), new LottieAnimationNodeFactory$buildNode$1$8(LottieAnimationNode.BackgroundBehavior.INSTANCE));
        C22302f c22302fM33017I = m33017I(fusionAttributesScope);
        InterfaceC8816f interfaceC8816fM33405f9 = fusionAttributesScope.m33405f(this.f27217g, c15222aM33010d.m53071v(), new LottieAnimationNodeFactory$buildNode$1$9(LottieAnimationNode.InterfaceC8797c.f27245a));
        InterfaceC8816f interfaceC8816fM33405f10 = fusionAttributesScope.m33405f(this.f27217g, c15222aM33010d.m53064o(), new LottieAnimationNodeFactory$buildNode$1$10(LottieAnimationNode.Direction.INSTANCE));
        InterfaceC8816f interfaceC8816fM33405f11 = fusionAttributesScope.m33405f(this.f27217g, c15222aM33010d.m53058B(), new Function1<Object, Boolean>() { // from class: com.fusion.lottie.runtime.parser.factory.LottieAnimationNodeFactory$buildNode$1$11
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        });
        C8810a c8810a2 = this.f27217g;
        C21316g c21316gM53068s = c15222aM33010d.m53068s();
        LottieAnimationNode.InterfaceC8795a.a aVar = LottieAnimationNode.InterfaceC8795a.f27237a;
        return new LottieAnimationNode(fVarM33466E, aVarM33471u, eVarM33465D, interfaceC8816fM33405f, interfaceC8816fM33405f2, interfaceC8816fM33405f3, interfaceC8816fM33405f4, interfaceC8816fM33405f5, interfaceC8816fM33405f6, interfaceC8816fM33405f7, interfaceC8816fM33405f8, c22302fM33017I, interfaceC8816fM33405f9, interfaceC8816fM33405f10, interfaceC8816fM33405f11, fusionAttributesScope.m33405f(c8810a2, c21316gM53068s, new LottieAnimationNodeFactory$buildNode$1$12(aVar)), fusionAttributesScope.m33405f(this.f27217g, c15222aM33010d.m53067r(), new LottieAnimationNodeFactory$buildNode$1$13(aVar)), fusionAttributesScope.m33405f(this.f27217g, c15222aM33010d.m53075z(), new Function1<Object, Map<String, ? extends String>>() { // from class: com.fusion.lottie.runtime.parser.factory.LottieAnimationNodeFactory$buildNode$1$14
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Map<String, ? extends String> invoke(@Nullable Object obj) {
                return this.this$0.m33019K(obj);
            }
        }));
    }

    /* renamed from: I */
    public final C22302f m33017I(FusionAttributesScope fusionAttributesScope) {
        return fusionAttributesScope.m33412m(this.f27217g, FusionLottieAtomsIds.f27209d.m33010d().m53060k());
    }

    /* renamed from: J */
    public final Long m33018J(Object obj) {
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof String) {
            return Long.valueOf(AbstractC23267c.m73639d((String) obj, 0L, 2, null));
        }
        return null;
    }

    /* renamed from: K */
    public final Map m33019K(Object obj) {
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f27217g.m33149f(attributeId, node);
    }
}
