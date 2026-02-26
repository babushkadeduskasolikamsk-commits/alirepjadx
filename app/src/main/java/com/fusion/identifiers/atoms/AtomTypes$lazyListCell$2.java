package com.fusion.identifiers.atoms;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p535qx.C20545i;
import p592rx.C21313d;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public /* synthetic */ class AtomTypes$lazyListCell$2 extends FunctionReferenceImpl implements Function1<C21313d, C20545i> {
    public static final AtomTypes$lazyListCell$2 INSTANCE = new AtomTypes$lazyListCell$2();

    public AtomTypes$lazyListCell$2() {
        super(1, C20545i.class, "<init>", "<init>(Lcom/fusion/identifiers/atoms/base/AtomTypeId;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final C20545i invoke(@NotNull C21313d p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return new C20545i(p02);
    }
}
