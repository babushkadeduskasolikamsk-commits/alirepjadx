package se0;

import android.content.Context;
import be0.C3375a;
import be0.C3376b;
import com.fusion.FusionContext;
import com.fusion.engine.FusionView;
import com.fusion.engine.atom.box.BoxView;
import com.fusion.engine.render.ViewRendering;
import com.fusion.nodes.standard.C8849l;
import he0.C15111b;
import kotlin.jvm.internal.Intrinsics;
import ne0.AbstractC19435d;
import ne0.AbstractC19440i;
import ne0.AbstractC19447p;
import ru.aliexpress.mixer.experimental.AbstractC20907b;
import ru.aliexpress.mixer.experimental.InterfaceC20933k;
import ru.aliexpress.mixer.experimental.MixerView;
import ru.aliexpress.mixer.experimental.components.fusion.C20914d;
import ru.aliexpress.mixer.experimental.components.fusion.FusionComponent;

/* renamed from: se0.b */
/* loaded from: classes3.dex */
public final class C21525b extends ViewRendering {

    /* renamed from: d */
    public static final C21525b f63784d = new C21525b();

    /* renamed from: se0.b$a */
    public static final class a extends BoxView {

        /* renamed from: c */
        public C20914d f63785c;

        /* renamed from: d */
        public String f63786d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(context, null, 0, 6, null);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        /* renamed from: a */
        public final void m69075a(C8849l node, MixerView mixerView) {
            InterfaceC20933k interfaceC20933kM67059a;
            C15111b c15111bM69076b;
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(mixerView, "mixerView");
            String str = (String) node.m33351D().getValue();
            C3376b c3376bM62348a = AbstractC19440i.m62348a(node);
            if (str != null) {
                interfaceC20933kM67059a = InterfaceC20933k.f62083a.m67059a(str, c3376bM62348a != null ? c3376bM62348a.m15187a() : null);
            } else {
                interfaceC20933kM67059a = null;
            }
            FusionContext fusionContextM62371a = interfaceC20933kM67059a != null ? AbstractC19447p.m62371a(AbstractC19447p.m62373c(node.m33360h()), interfaceC20933kM67059a) : null;
            if (!Intrinsics.areEqual(str, this.f63786d) || fusionContextM62371a == null) {
                this.f63786d = null;
                this.f63785c = null;
                removeAllViews();
            }
            if (fusionContextM62371a == null || (c15111bM69076b = m69076b(node)) == null) {
                return;
            }
            C20914d c20914dM66967f = this.f63785c;
            if (c20914dM66967f == null) {
                FusionComponent fusionComponentM69072Q = C21525b.f63784d.m69072Q();
                if (fusionComponentM69072Q == null || (c20914dM66967f = fusionComponentM69072Q.m66967f(this, mixerView)) == null) {
                    return;
                } else {
                    addView(c20914dM66967f);
                }
            }
            C20914d c20914d = c20914dM66967f;
            this.f63786d = str;
            this.f63785c = c20914d;
            AbstractC19435d.m62337a(fusionContextM62371a, c3376bM62348a != null ? c3376bM62348a.m15188b() : null);
            FusionComponent fusionComponentM69072Q2 = C21525b.f63784d.m69072Q();
            if (fusionComponentM69072Q2 != null) {
                fusionComponentM69072Q2.m66965d(c20914d, mixerView, fusionContextM62371a, c15111bM69076b, interfaceC20933kM67059a);
            }
        }

        /* renamed from: b */
        public final C15111b m69076b(C8849l c8849l) {
            return AbstractC20907b.m66954c(c8849l.m33360h()).m66943c((String) c8849l.m33351D().getValue());
        }
    }

    /* renamed from: Q */
    public final FusionComponent m69072Q() {
        return C3375a.f11905a.m15184c();
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public a mo22295B(FusionView fusionView, C8849l node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new a(context);
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public void mo32580V(a view, C8849l node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        view.m69075a(node, ((C20914d) fusionView).getMixerView$mixer_release());
    }
}
