package p609sw;

import android.content.Context;
import android.widget.ImageView;
import com.fusion.engine.FusionView;
import com.fusion.engine.atom.image.FusionImageView;
import com.fusion.engine.render.ViewRendering;
import com.fusion.engine.utils.AbstractC8661e;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.ImageNode;
import cx.AbstractC13849a;
import kotlin.jvm.internal.Intrinsics;
import p760xw.InterfaceC23044b;
import p760xw.InterfaceC23045c;

/* renamed from: sw.a */
/* loaded from: classes.dex */
public final class C21643a extends ViewRendering {

    /* renamed from: d */
    public static final C21643a f64016d = new C21643a();

    /* renamed from: sw.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f64017a;

        static {
            int[] iArr = new int[ImageNode.ResizeMode.values().length];
            try {
                iArr[ImageNode.ResizeMode.ScaleToFill.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageNode.ResizeMode.AspectFit.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageNode.ResizeMode.AspectFill.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f64017a = iArr;
        }
    }

    /* renamed from: P */
    public final InterfaceC23045c m69375P(int i11, Double d11) {
        return i11 != -2 ? i11 != -1 ? i11 != 0 ? new InterfaceC23045c.b(i11) : (d11 == null || Intrinsics.areEqual(d11, 0.0d)) ? new InterfaceC23045c.b(0) : InterfaceC23045c.c.f68413a : InterfaceC23045c.a.f68411a : InterfaceC23045c.c.f68413a;
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public ImageView mo22295B(FusionView fusionView, ImageNode node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new FusionImageView(context, null, 0, 6, null);
    }

    /* renamed from: R */
    public final void m69377R(ImageView imageView, InterfaceC8816f interfaceC8816f) {
        if (interfaceC8816f.mo33159c()) {
            ImageNode.ResizeMode resizeMode = (ImageNode.ResizeMode) interfaceC8816f.getValue();
            int i11 = resizeMode == null ? -1 : a.f64017a[resizeMode.ordinal()];
            ImageView.ScaleType scaleType = i11 != 1 ? (i11 == 2 || i11 != 3) ? ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_XY;
            imageView.setScaleType(scaleType);
        }
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public void mo32580V(ImageView imageView, ImageNode node, FusionView fusionView) {
        ImageView view = imageView;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(imageView, node, fusionView);
        view.setClipToOutline(true);
        view.setCropToPadding(true);
        m69377R(view, node.m33202G());
        int i11 = 0;
        InterfaceC8816f[] interfaceC8816fArr = {node.m33203H(), node.m33204I(), node.m33200E(), node.m33201F(), node.mo33037j().m33378d(), node.mo33037j().m33379e(), node.mo33037j().m33376b(), node.m33198C(), node.m33199D()};
        while (i11 < 9) {
            if (interfaceC8816fArr[i11].mo33159c()) {
                InterfaceC8816f interfaceC8816fM33379e = node.mo33037j().m33379e();
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Integer numM32806h = AbstractC8661e.m32806h(interfaceC8816fM33379e, context);
                int iIntValue = numM32806h != null ? numM32806h.intValue() : -2;
                InterfaceC8816f interfaceC8816fM33376b = node.mo33037j().m33376b();
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Integer numM32806h2 = AbstractC8661e.m32806h(interfaceC8816fM33376b, context2);
                int iIntValue2 = numM32806h2 != null ? numM32806h2.intValue() : -2;
                Double dM33367r = node.m33367r();
                InterfaceC23044b.a aVar = InterfaceC23044b.f68408a;
                String str = (String) node.m33203H().getValue();
                Long l11 = (Long) node.m33204I().getValue();
                ImageNode.AbstractC8825b abstractC8825b = (ImageNode.AbstractC8825b) node.m33200E().getValue();
                Long l12 = (Long) node.m33201F().getValue();
                ImageNode.AbstractC8825b abstractC8825b2 = (ImageNode.AbstractC8825b) node.m33198C().getValue();
                Long l13 = (Long) node.m33199D().getValue();
                ImageNode.AbstractC8824a abstractC8824a = (ImageNode.AbstractC8824a) node.m33197B().getValue();
                if (abstractC8824a == null) {
                    abstractC8824a = ImageNode.AbstractC8824a.b.f27383b;
                }
                InterfaceC23045c interfaceC23045cM69375P = m69375P(iIntValue, dM33367r);
                InterfaceC23045c interfaceC23045cM69375P2 = m69375P(iIntValue2, dM33367r);
                AbstractC13849a.m49137a(node.m33360h());
                aVar.m72975c(str, view, l11, abstractC8825b, l12, abstractC8825b2, l13, abstractC8824a, interfaceC23045cM69375P, interfaceC23045cM69375P2, null, node.m33360h().mo32416g());
                return;
            }
            i11++;
            view = imageView;
        }
    }
}
