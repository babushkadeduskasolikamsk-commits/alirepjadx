package com.fusion.parser.atom.standard;

import com.fusion.FusionContext;
import com.fusion.nodes.FusionScope;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uy.C22303g;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public /* synthetic */ class ViewNodeFactory$layoutAttributes$1$5 extends FunctionReferenceImpl implements Function2<FusionContext, FusionScope, C22303g> {
    public ViewNodeFactory$layoutAttributes$1$5(Object obj) {
        super(2, obj, ViewNodeFactory.class, "margin", "margin(Lcom/fusion/FusionContext;Lcom/fusion/nodes/FusionScope;)Lcom/fusion/types/FusionInsets;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final C22303g invoke(@NotNull FusionContext p02, @Nullable FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return ((ViewNodeFactory) this.receiver).m33472v(p02, fusionScope);
    }
}
