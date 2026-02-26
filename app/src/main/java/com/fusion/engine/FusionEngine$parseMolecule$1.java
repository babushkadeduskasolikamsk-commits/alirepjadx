package com.fusion.engine;

import com.fusion.AbstractC8592e;
import com.fusion.FusionException;
import ea0.C14207g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Lea0/g;", "acc", "", "invoke", "(Lea0/g;)V", "<anonymous>"}, m57992k = 3, m57993mv = {1, 9, 0})
/* loaded from: classes4.dex */
final class FusionEngine$parseMolecule$1 extends Lambda implements Function1<C14207g, Unit> {

    /* renamed from: $e */
    final /* synthetic */ FusionException f26662$e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FusionEngine$parseMolecule$1(FusionException fusionException) {
        super(1);
        this.f26662$e = fusionException;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C14207g c14207g) {
        invoke2(c14207g);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull C14207g acc) {
        Intrinsics.checkNotNullParameter(acc, "acc");
        AbstractC8592e.m32545a(this.f26662$e, acc);
    }
}
