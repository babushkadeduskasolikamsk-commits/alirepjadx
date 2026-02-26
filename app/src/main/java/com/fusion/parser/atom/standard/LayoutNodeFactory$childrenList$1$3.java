package com.fusion.parser.atom.standard;

import com.fusion.FusionContext;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.standard.AbstractC8842e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public /* synthetic */ class LayoutNodeFactory$childrenList$1$3 extends FunctionReferenceImpl implements Function2<FusionContext, FusionScope, List<? extends AbstractC8842e.b>> {
    public LayoutNodeFactory$childrenList$1$3(Object obj) {
        super(2, obj, LayoutNodeFactory.class, "viewChildren", "viewChildren(Lcom/fusion/FusionContext;Lcom/fusion/nodes/FusionScope;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    @NotNull
    public final List<AbstractC8842e.b> invoke(@NotNull FusionContext p02, @Nullable FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return ((LayoutNodeFactory) this.receiver).m33438O(p02, fusionScope);
    }
}
