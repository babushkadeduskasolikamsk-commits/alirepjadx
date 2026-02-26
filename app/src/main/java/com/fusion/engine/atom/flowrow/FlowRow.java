package com.fusion.engine.atom.flowrow;

import android.content.Context;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import com.fusion.engine.utils.AbstractC8661e;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.C8840c;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import uy.AbstractC22301e;

/* loaded from: classes.dex */
public final class FlowRow extends ViewRendering {

    /* renamed from: d */
    public static final FlowRow f26686d = new FlowRow();

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public FusionFlowLayout mo22295B(FusionView fusionView, final C8840c node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FusionFlowLayout fusionFlowLayout = new FusionFlowLayout(context, null, 0, 6, null);
        fusionFlowLayout.setClipToPadding(true);
        fusionFlowLayout.setClipChildren(true);
        fusionFlowLayout.setOnVisibleItemsCountChangedListener(new Function1<Integer, Unit>() { // from class: com.fusion.engine.atom.flowrow.FlowRow$makeView$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i11) {
                node.m33278B(i11);
            }
        });
        return fusionFlowLayout;
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void mo32580V(FusionFlowLayout view, C8840c node, FusionView fusionView) {
        int iM32804f;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        InterfaceC8816f interfaceC8816fM33282F = node.m33282F();
        int iM32804f2 = 0;
        if (interfaceC8816fM33282F.mo33159c()) {
            AbstractC22301e.b bVar = (AbstractC22301e.b) interfaceC8816fM33282F.getValue();
            if (bVar != null) {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                iM32804f = AbstractC8661e.m32804f(bVar, context);
            } else {
                iM32804f = 0;
            }
            view.setVerticalSpacing(iM32804f);
        }
        InterfaceC8816f interfaceC8816fM33279C = node.m33279C();
        if (interfaceC8816fM33279C.mo33159c()) {
            AbstractC22301e.b bVar2 = (AbstractC22301e.b) interfaceC8816fM33279C.getValue();
            if (bVar2 != null) {
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                iM32804f2 = AbstractC8661e.m32804f(bVar2, context2);
            }
            view.setHorizontalSpacing(iM32804f2);
        }
        InterfaceC8816f interfaceC8816fM33280D = node.m33280D();
        if (interfaceC8816fM33280D.mo33159c()) {
            Integer num = (Integer) interfaceC8816fM33280D.getValue();
            view.setMaxLinesCount(num != null ? num.intValue() : Integer.MAX_VALUE);
        }
        InterfaceC8816f interfaceC8816fM33281E = node.m33281E();
        if (interfaceC8816fM33281E.mo33159c()) {
            view.m32604h((List) interfaceC8816fM33281E.getValue(), fusionView);
        }
    }
}
