package com.fusion.parser.atom.standard;

import com.fusion.FusionContext;
import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.C8811a;
import com.fusion.nodes.standard.C8844g;
import com.fusion.nodes.standard.LazyListNode;
import com.fusion.parser.atom.standard.InterfaceC8860e;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p535qx.C20546j;
import p536qy.AbstractC20555a;
import p592rx.C21316g;

/* renamed from: com.fusion.parser.atom.standard.d */
/* loaded from: classes.dex */
public final class C8859d extends AbstractC20555a implements InterfaceC8860e {

    /* renamed from: d */
    public final C8810a f27629d;

    /* renamed from: e */
    public C8858c f27630e;

    /* renamed from: f */
    public final List f27631f;

    public C8859d(int i11, int i12) {
        super(i11, i12);
        this.f27629d = new C8810a(AtomTypes.f27163d.m32982n());
        this.f27630e = new C8858c();
        this.f27631f = new ArrayList();
    }

    @Override // com.fusion.parser.atom.standard.InterfaceC8860e
    /* renamed from: a */
    public List mo33487a(FusionContext context, FusionScope fusionScope, int i11, LazyListNode node) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        C20546j c20546jM32982n = AtomTypes.f27163d.m32982n();
        int iM65738e = m65738e();
        int iM65739f = m65739f();
        Object objM65737d = m65737d(this.f27629d, c20546jM32982n.m65652k(), context, fusionScope);
        List listEmptyList = objM65737d instanceof List ? (List) objM65737d : null;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return CollectionsKt.listOf(new C8844g(fusionScope, context, iM65738e, iM65739f, i11, new C8844g.a(listEmptyList, this.f27629d.m33146c(c20546jM32982n.m65653l()) != null, this.f27631f, this.f27629d), AbstractC18807q.m60508c(m65737d(this.f27629d, c20546jM32982n.m65658q(), context, fusionScope))));
    }

    @Override // com.fusion.parser.atom.standard.InterfaceC8860e
    /* renamed from: b */
    public void mo33488b(FusionContext fusionContext) {
        InterfaceC8860e.a.m33491a(this, fusionContext);
    }

    @Override // p536qy.AbstractC20555a
    /* renamed from: c */
    public void mo33420c(AbstractC20555a factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        super.mo33420c(factory);
        this.f27630e.m33485d(factory instanceof ViewNodeFactory ? (ViewNodeFactory) factory : null);
        this.f27631f.add(this.f27630e);
        this.f27630e = new C8858c();
    }

    @Override // p536qy.AbstractC20555a
    /* renamed from: h */
    public void mo33020h(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33020h(attributeId, node);
        this.f27629d.m33149f(attributeId, node);
    }

    @Override // p536qy.AbstractC20555a
    /* renamed from: i */
    public void mo33421i(C21316g attributeId, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo33421i(attributeId, node);
        this.f27630e.m33484c(attributeId, node);
    }

    /* renamed from: k */
    public final C8811a m33489k(FusionContext context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (AbstractC18807q.m60508c(m65737d(this.f27629d, AtomTypes.f27163d.m32982n().m65657p(), context, fusionScope))) {
            return C8811a.m33150a(C8811a.m33151b(m65739f()));
        }
        return null;
    }

    /* renamed from: l */
    public InterfaceC8820b m33490l(C21316g attributeId) {
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        return this.f27629d.m33146c(attributeId);
    }
}
