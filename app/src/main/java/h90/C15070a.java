package h90;

import android.widget.TextView;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import fusion.biz.example.C14564a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: h90.a */
/* loaded from: classes3.dex */
public final class C15070a extends ViewRendering {

    /* renamed from: d */
    public static final C15070a f44612d = new C15070a();

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public TextView mo22295B(FusionView fusionView, C14564a node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        return new TextView(fusionView.getContext());
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void mo32580V(TextView view, C14564a node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        if (node.m51130B().mo33159c() || node.m51131C().mo33159c()) {
            String str = (String) node.m51130B().getValue();
            Integer num = (Integer) node.m51131C().getValue();
            if (str == null || num == null) {
                return;
            }
            view.setText(str + " " + num);
        }
    }
}
