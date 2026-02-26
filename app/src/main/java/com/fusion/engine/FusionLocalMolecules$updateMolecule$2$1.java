package com.fusion.engine;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Lcom/fusion/engine/g;", "it", "", "invoke", "(Lcom/fusion/engine/g;)Ljava/lang/Boolean;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 9, 0})
/* loaded from: classes4.dex */
final class FusionLocalMolecules$updateMolecule$2$1 extends Lambda implements Function1<InterfaceC8639g, Boolean> {
    final /* synthetic */ String $name;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FusionLocalMolecules$updateMolecule$2$1(String str) {
        super(1);
        this.$name = str;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final Boolean invoke(@NotNull InterfaceC8639g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.mo32558z(this.$name));
    }
}
