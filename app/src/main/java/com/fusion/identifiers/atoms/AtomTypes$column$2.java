package com.fusion.identifiers.atoms;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p535qx.C20538b;
import p592rx.C21313d;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public /* synthetic */ class AtomTypes$column$2 extends FunctionReferenceImpl implements Function1<C21313d, C20538b> {
    public static final AtomTypes$column$2 INSTANCE = new AtomTypes$column$2();

    public AtomTypes$column$2() {
        super(1, C20538b.class, "<init>", "<init>(Lcom/fusion/identifiers/atoms/base/AtomTypeId;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final C20538b invoke(@NotNull C21313d p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return new C20538b(p02);
    }
}
