package ne0;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.external.InterfaceC8677a;
import com.fusion.external.InterfaceC8678b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: ne0.b */
/* loaded from: classes3.dex */
public abstract class AbstractC19433b {
    /* renamed from: a */
    public static final InterfaceC8677a m62332a(InterfaceC8554b interfaceC8554b) {
        Intrinsics.checkNotNullParameter(interfaceC8554b, "<this>");
        Object objMo32411b = interfaceC8554b.mo32411b(Reflection.getOrCreateKotlinClass(InterfaceC8677a.class));
        if (objMo32411b != null) {
            return (InterfaceC8677a) objMo32411b;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.fusion.external.DeepLinkHandler");
    }

    /* renamed from: b */
    public static final InterfaceC8678b m62333b(FusionContext fusionContext) {
        Intrinsics.checkNotNullParameter(fusionContext, "<this>");
        Object objMo32411b = fusionContext.mo32411b(Reflection.getOrCreateKotlinClass(InterfaceC8678b.class));
        if (objMo32411b != null) {
            return (InterfaceC8678b) objMo32411b;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.fusion.external.InlineMixerController");
    }

    /* renamed from: c */
    public static final void m62334c(FusionContext fusionContext, InterfaceC8678b controller) {
        Intrinsics.checkNotNullParameter(fusionContext, "<this>");
        Intrinsics.checkNotNullParameter(controller, "controller");
        fusionContext.mo32423o(Reflection.getOrCreateKotlinClass(InterfaceC8678b.class), controller);
    }

    /* renamed from: d */
    public static final void m62335d(FusionContext fusionContext, InterfaceC8677a handler) {
        Intrinsics.checkNotNullParameter(fusionContext, "<this>");
        Intrinsics.checkNotNullParameter(handler, "handler");
        fusionContext.mo32413d(Reflection.getOrCreateKotlinClass(InterfaceC8677a.class), handler);
    }
}
