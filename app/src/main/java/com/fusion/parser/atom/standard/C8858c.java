package com.fusion.parser.atom.standard;

import com.fusion.FusionContext;
import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.InterfaceC8820b;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p535qx.C20545i;
import p592rx.C21316g;

/* renamed from: com.fusion.parser.atom.standard.c */
/* loaded from: classes.dex */
public final class C8858c {

    /* renamed from: a */
    public ViewNodeFactory f27627a;

    /* renamed from: b */
    public final C8810a f27628b = new C8810a(AtomTypes.f27163d.m32981m());

    /* renamed from: a */
    public final C8810a m33482a() {
        return this.f27628b;
    }

    /* renamed from: b */
    public final ViewNodeFactory m33483b() {
        return this.f27627a;
    }

    /* renamed from: c */
    public final void m33484c(C21316g id2, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(node, "node");
        this.f27628b.m33149f(id2, node);
    }

    /* renamed from: d */
    public final void m33485d(ViewNodeFactory viewNodeFactory) {
        this.f27627a = viewNodeFactory;
    }

    /* renamed from: e */
    public final boolean m33486e(FusionContext context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        C20545i c20545iM32981m = AtomTypes.f27163d.m32981m();
        if (!this.f27628b.m33148e(c20545iM32981m.m65650m())) {
            return true;
        }
        ViewNodeFactory viewNodeFactory = this.f27627a;
        if (viewNodeFactory == null) {
            return false;
        }
        return AbstractC18807q.m60508c(this.f27628b.m33144a(viewNodeFactory.m65738e(), c20545iM32981m.m65650m(), context, fusionScope));
    }
}
