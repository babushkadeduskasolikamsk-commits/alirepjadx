package fusion.p228ds.atom.laimonFresh;

import android.content.Context;
import android.view.ViewGroup;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import com.fusion.engine.utils.AbstractC8675s;
import com.fusion.nodes.standard.TextNode;
import kotlin.jvm.internal.Intrinsics;
import v90.C22440b;

/* renamed from: fusion.ds.atom.laimonFresh.d */
/* loaded from: classes3.dex */
public final class C14608d extends ViewRendering {

    /* renamed from: d */
    public static final C14608d f43161d = new C14608d();

    /* renamed from: T */
    public static final void m51333T(C14610f this_updateText, C22440b node) {
        Intrinsics.checkNotNullParameter(this_updateText, "$this_updateText");
        Intrinsics.checkNotNullParameter(node, "$node");
        this_updateText.m51353q(((Boolean) node.m71655E().getValue()).booleanValue(), (String) node.m71652B().getValue());
    }

    /* renamed from: Q */
    public final void m51334Q(C14610f c14610f, C22440b c22440b) {
        if ((c22440b.m71652B().mo33159c() || c22440b.m71655E().mo33159c() || c22440b.m71656F().mo33159c()) && ((Boolean) c22440b.m71656F().getValue()).booleanValue()) {
            c14610f.m51353q(((Boolean) c22440b.m71655E().getValue()).booleanValue(), (String) c22440b.m71652B().getValue());
        }
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public C14610f mo22295B(FusionView fusionView, C22440b node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C14610f c14610f = new C14610f(context);
        c14610f.setIncludeFontPadding(false);
        c14610f.setMaxLines(1);
        c14610f.setPivotX(0.0f);
        c14610f.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return c14610f;
    }

    /* renamed from: S */
    public final void m51336S(final C14610f c14610f, final C22440b c22440b) {
        if (c22440b.m71653C().mo33159c() || c22440b.m71654D().mo33159c() || c22440b.m71656F().mo33159c()) {
            c14610f.setText((CharSequence) c22440b.m71653C().getValue());
            AbstractC8675s.m32848m(c14610f, ((TextNode.C8834a) c22440b.m71654D().getValue()).m33266d(), ((TextNode.C8834a) c22440b.m71654D().getValue()).m33265c(), ((TextNode.C8834a) c22440b.m71654D().getValue()).m33264b(), null);
            if (((Boolean) c22440b.m71656F().getValue()).booleanValue()) {
                c14610f.post(new Runnable() { // from class: fusion.ds.atom.laimonFresh.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        C14608d.m51333T(c14610f, c22440b);
                    }
                });
            }
        }
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public void mo32580V(C14610f view, C22440b node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        C14608d c14608d = f43161d;
        c14608d.m51336S(view, node);
        c14608d.m51334Q(view, node);
    }
}
