package i90;

import android.content.Context;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import kotlin.jvm.internal.Intrinsics;
import l90.C18897a;

/* renamed from: i90.a */
/* loaded from: classes3.dex */
public final class C15345a extends ViewRendering {

    /* renamed from: d */
    public static final C15345a f45406d = new C15345a();

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public C15346b mo22295B(FusionView fusionView, C18897a node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C15346b(context);
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void mo32580V(C15346b view, C18897a node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        view.m53389d(node.m60748E());
        view.m53388c(node.m60746C());
        view.m53390e(node.m60749F());
        view.m53391f(node.m60747D());
        view.m53387b(node.m60745B());
    }
}
