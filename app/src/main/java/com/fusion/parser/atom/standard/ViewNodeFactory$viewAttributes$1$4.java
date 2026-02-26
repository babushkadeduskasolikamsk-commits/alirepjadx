package com.fusion.parser.atom.standard;

import com.fusion.FusionContext;
import com.fusion.nodes.FusionScope;
import io.appmetrica.analytics.impl.C15856P2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uy.C22297a;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public /* synthetic */ class ViewNodeFactory$viewAttributes$1$4 extends FunctionReferenceImpl implements Function2<FusionContext, FusionScope, C22297a> {
    public ViewNodeFactory$viewAttributes$1$4(Object obj) {
        super(2, obj, ViewNodeFactory.class, C15856P2.f46649g, "background(Lcom/fusion/FusionContext;Lcom/fusion/nodes/FusionScope;)Lcom/fusion/types/FusionBackground;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    @NotNull
    public final C22297a invoke(@NotNull FusionContext p02, @Nullable FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return ((ViewNodeFactory) this.receiver).m33467o(p02, fusionScope);
    }
}
