package com.fusion.engine.atom.flowrow;

import android.view.View;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class FusionFlowLayout$render$1 extends FunctionReferenceImpl implements Function2<View, AbstractC8853p, Unit> {
    public FusionFlowLayout$render$1(Object obj) {
        super(2, obj, FusionFlowLayout.class, "updateChildLayoutParams", "updateChildLayoutParams(Landroid/view/View;Lcom/fusion/nodes/standard/ViewNode;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(View view, AbstractC8853p abstractC8853p) {
        invoke2(view, abstractC8853p);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull View p02, @NotNull AbstractC8853p p12) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        Intrinsics.checkNotNullParameter(p12, "p1");
        ((FusionFlowLayout) this.receiver).m32606j(p02, p12);
    }
}
