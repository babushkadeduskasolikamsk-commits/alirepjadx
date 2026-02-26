package com.fusion.identifiers.atoms;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p535qx.C20546j;
import p592rx.C21313d;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public /* synthetic */ class AtomTypes$lazyListPart$2 extends FunctionReferenceImpl implements Function1<C21313d, C20546j> {
    public static final AtomTypes$lazyListPart$2 INSTANCE = new AtomTypes$lazyListPart$2();

    public AtomTypes$lazyListPart$2() {
        super(1, C20546j.class, "<init>", "<init>(Lcom/fusion/identifiers/atoms/base/AtomTypeId;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final C20546j invoke(@NotNull C21313d p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return new C20546j(p02);
    }
}
