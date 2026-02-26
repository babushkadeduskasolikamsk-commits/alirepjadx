package com.fusion.parser.atom.standard;

import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.standard.C8843f;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p535qx.C20544h;
import p592rx.C21316g;

/* loaded from: classes.dex */
public class LazyColumnNodeFactory extends LazyListNodeFactory {

    /* renamed from: i */
    public final C8810a f27618i;

    public LazyColumnNodeFactory(int i11, int i12) {
        super(i11, i12);
        this.f27618i = new C8810a(AtomTypes.f27163d.m32979k());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public C8843f mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C20544h c20544hM32979k = AtomTypes.f27163d.m32979k();
        return new C8843f(m33466E(fusionAttributesScope), m33471u(fusionAttributesScope), m33465D(fusionAttributesScope), m33447L(fusionAttributesScope), m33451P(fusionAttributesScope), m33443H(fusionAttributesScope), m33445J(fusionAttributesScope), m33446K(fusionAttributesScope), m33444I(fusionAttributesScope), m33450O(fusionAttributesScope), m33448M(fusionAttributesScope), m33449N(fusionAttributesScope), fusionAttributesScope.m33404e(this.f27618i, c20544hM32979k.m65642j(), new LazyColumnNodeFactory$buildNode$1$1(ViewNodeFactory.f27624e)), m33440R(fusionAttributesScope), this.f27618i.m33148e(c20544hM32979k.m65644l()));
    }

    /* renamed from: R */
    public final C8843f.a m33440R(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        C20544h c20544hM32979k = AtomTypes.f27163d.m32979k();
        boolean z11 = this.f27618i.m33148e(c20544hM32979k.m65646n()) && this.f27618i.m33148e(c20544hM32979k.m65643k());
        return new C8843f.a(fusionAttributesScope.m33403d(this.f27618i, c20544hM32979k.m65646n(), Boolean.FALSE, new Function1<Object, Boolean>() { // from class: com.fusion.parser.atom.standard.LazyColumnNodeFactory$pullToRefresh$1$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        }), z11, fusionAttributesScope.m33412m(this.f27618i, c20544hM32979k.m65643k()), fusionAttributesScope.m33403d(this.f27618i, c20544hM32979k.m65645m(), Boolean.valueOf(z11), new Function1<Object, Boolean>() { // from class: com.fusion.parser.atom.standard.LazyColumnNodeFactory$pullToRefresh$1$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(AbstractC18807q.m60508c(obj));
            }
        }));
    }

    @Override // com.fusion.parser.atom.standard.LazyListNodeFactory, com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f27618i.m33149f(attributeId, node);
    }
}
