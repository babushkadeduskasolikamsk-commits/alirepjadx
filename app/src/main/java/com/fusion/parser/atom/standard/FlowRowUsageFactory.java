package com.fusion.parser.atom.standard;

import com.fusion.FusionContext;
import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.standard.C8841d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p535qx.C20540d;
import p592rx.C21316g;

/* loaded from: classes.dex */
public final class FlowRowUsageFactory {

    /* renamed from: a */
    public ViewNodeFactory f27611a;

    /* renamed from: b */
    public final C8810a f27612b = new C8810a(AtomTypes.f27163d.m32976h());

    /* renamed from: b */
    public final C8841d m33423b(final FusionContext context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        final C20540d c20540dM32976h = AtomTypes.f27163d.m32976h();
        final ViewNodeFactory viewNodeFactory = this.f27611a;
        if (viewNodeFactory == null) {
            return null;
        }
        Object objM65737d = viewNodeFactory.m65737d(this.f27612b, c20540dM32976h.m65627j(), context, fusionScope);
        Integer num = objM65737d instanceof Integer ? (Integer) objM65737d : null;
        return new C8841d(num != null ? num.intValue() : -1, new Function1<FusionScope, Boolean>() { // from class: com.fusion.parser.atom.standard.FlowRowUsageFactory$create$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@Nullable FusionScope fusionScope2) {
                return Boolean.valueOf(AbstractC18807q.m60508c(viewNodeFactory.m65737d(this.f27612b, c20540dM32976h.m65628k(), context, fusionScope2)));
            }
        }, viewNodeFactory);
    }

    /* renamed from: c */
    public final void m33424c(C21316g id2, InterfaceC8820b node) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(node, "node");
        this.f27612b.m33149f(id2, node);
    }

    /* renamed from: d */
    public final void m33425d(ViewNodeFactory viewNodeFactory) {
        this.f27611a = viewNodeFactory;
    }
}
