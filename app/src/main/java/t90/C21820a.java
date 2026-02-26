package t90;

import android.view.View;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import fusion.p228ds.parser.node.old.C14634c;
import fusion.p228ds.structure.atoms.ShimmerShape;
import kotlin.jvm.internal.Intrinsics;
import wd0.AbstractC22735c;

/* renamed from: t90.a */
/* loaded from: classes3.dex */
public final class C21820a extends ViewRendering {

    /* renamed from: d */
    public static final C21820a f64818d = new C21820a();

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public View mo22295B(FusionView fusionView, C14634c node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        View view = new View(fusionView.getContext());
        view.setTag(AbstractC22735c.f67547h, new ViewOnLayoutChangeListenerC21822c(view));
        return view;
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void mo32580V(View view, C14634c node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        if (node.m51540C().mo33159c() || node.m51539B().mo33159c()) {
            Object tag = view.getTag(AbstractC22735c.f67547h);
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type fusion.ds.atom.shimmer.ShimmerHelper");
            ViewOnLayoutChangeListenerC21822c viewOnLayoutChangeListenerC21822c = (ViewOnLayoutChangeListenerC21822c) tag;
            viewOnLayoutChangeListenerC21822c.m69735d((ShimmerShape) node.m51540C().getValue());
            Long l11 = (Long) node.m51539B().getValue();
            viewOnLayoutChangeListenerC21822c.m69734c(l11 != null ? (int) l11.longValue() : -1);
            view.setBackground(viewOnLayoutChangeListenerC21822c.m69733b().getDrawable());
            view.setClipToOutline(false);
        }
    }
}
