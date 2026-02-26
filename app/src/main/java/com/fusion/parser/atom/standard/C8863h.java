package com.fusion.parser.atom.standard;

import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.C8852o;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import kotlin.jvm.internal.Intrinsics;
import p592rx.C21316g;

/* renamed from: com.fusion.parser.atom.standard.h */
/* loaded from: classes.dex */
public final class C8863h extends ViewNodeFactory {

    /* renamed from: g */
    public final C8810a f27632g;

    public C8863h(int i11, int i12) {
        super(i11, i12);
        this.f27632g = new C8810a(AtomTypes.f27163d.m32988t());
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory, p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f27632g.m33149f(attributeId, node);
    }

    @Override // com.fusion.parser.atom.standard.ViewNodeFactory
    /* renamed from: r */
    public AbstractC8853p mo33021r(FusionAttributesScope fusionAttributesScope) {
        Intrinsics.checkNotNullParameter(fusionAttributesScope, "<this>");
        return new C8852o(m33466E(fusionAttributesScope), m33471u(fusionAttributesScope), m33465D(fusionAttributesScope));
    }
}
