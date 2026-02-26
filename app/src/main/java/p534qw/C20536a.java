package p534qw;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.fusion.engine.FusionView;
import com.fusion.engine.atom.Layout;
import com.fusion.engine.atom.box.BoxView;
import com.fusion.engine.utils.AbstractC8661e;
import com.fusion.engine.utils.AbstractC8676t;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;
import p629tx.C21952a;
import uy.C22303g;

/* renamed from: qw.a */
/* loaded from: classes.dex */
public final class C20536a extends Layout {

    /* renamed from: d */
    public static final C20536a f60374d = new C20536a();

    @Override // com.fusion.engine.atom.Layout
    /* renamed from: S */
    public void mo32577S(View childView, AbstractC8853p childNode) {
        boolean z11;
        Intrinsics.checkNotNullParameter(childView, "childView");
        Intrinsics.checkNotNullParameter(childNode, "childNode");
        AbstractC8853p.a aVarMo33037j = childNode.mo33037j();
        Context context = childView.getContext();
        ViewGroup.LayoutParams layoutParams = childView.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        boolean z12 = true;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            z11 = true;
        } else {
            z11 = false;
        }
        if (aVarMo33037j.m33379e().mo33159c()) {
            InterfaceC8816f interfaceC8816fM33379e = aVarMo33037j.m33379e();
            Intrinsics.checkNotNull(context);
            Integer numM32806h = AbstractC8661e.m32806h(interfaceC8816fM33379e, context);
            layoutParams2.width = numM32806h != null ? numM32806h.intValue() : -2;
            z11 = true;
        }
        if (aVarMo33037j.m33376b().mo33159c()) {
            InterfaceC8816f interfaceC8816fM33376b = aVarMo33037j.m33376b();
            Intrinsics.checkNotNull(context);
            Integer numM32806h2 = AbstractC8661e.m32806h(interfaceC8816fM33376b, context);
            layoutParams2.height = numM32806h2 != null ? numM32806h2.intValue() : -2;
            z11 = true;
        }
        if (aVarMo33037j.m33375a().mo33159c()) {
            C21952a c21952a = (C21952a) aVarMo33037j.m33375a().getValue();
            layoutParams2.gravity = c21952a != null ? Integer.valueOf(f60374d.m32581W(c21952a)).intValue() : -1;
            z11 = true;
        }
        if (aVarMo33037j.m33377c().mo33159c()) {
            C22303g c22303g = (C22303g) aVarMo33037j.m33377c().getValue();
            Intrinsics.checkNotNull(context);
            AbstractC8676t.m32854e(layoutParams2, c22303g, context);
        } else {
            z12 = z11;
        }
        if (z12) {
            childView.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.fusion.engine.atom.Layout
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public FrameLayout mo32574P(FusionView fusionView) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new BoxView(context, null, 0, 6, null);
    }
}
