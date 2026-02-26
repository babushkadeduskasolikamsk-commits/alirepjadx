package com.fusion.lottie.identifiers;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p281hy.C15222a;
import p592rx.C21313d;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public /* synthetic */ class FusionLottieAtomsIds$lottieAnimation$2 extends FunctionReferenceImpl implements Function1<C21313d, C15222a> {
    public static final FusionLottieAtomsIds$lottieAnimation$2 INSTANCE = new FusionLottieAtomsIds$lottieAnimation$2();

    public FusionLottieAtomsIds$lottieAnimation$2() {
        super(1, C15222a.class, "<init>", "<init>(Lcom/fusion/identifiers/atoms/base/AtomTypeId;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final C15222a invoke(@NotNull C21313d p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return new C15222a(p02);
    }
}
