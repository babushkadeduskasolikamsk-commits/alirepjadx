package com.fusion.identifiers.atoms;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p535qx.C20540d;
import p592rx.C21313d;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public /* synthetic */ class AtomTypes$flowRowUsage$2 extends FunctionReferenceImpl implements Function1<C21313d, C20540d> {
    public static final AtomTypes$flowRowUsage$2 INSTANCE = new AtomTypes$flowRowUsage$2();

    public AtomTypes$flowRowUsage$2() {
        super(1, C20540d.class, "<init>", "<init>(Lcom/fusion/identifiers/atoms/base/AtomTypeId;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final C20540d invoke(@NotNull C21313d p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return new C20540d(p02);
    }
}
