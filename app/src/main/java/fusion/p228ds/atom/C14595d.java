package fusion.p228ds.atom;

import android.content.Context;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import fusion.p228ds.parser.node.old.C14632a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fusion.ds.atom.d */
/* loaded from: classes3.dex */
public final class C14595d extends ViewRendering {

    /* renamed from: d */
    public static final C14595d f43125d = new C14595d();

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public C14596e mo22295B(FusionView fusionView, C14632a node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C14596e(context);
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void mo32580V(C14596e view, C14632a node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        view.m51280d(node);
    }
}
