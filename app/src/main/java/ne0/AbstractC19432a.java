package ne0;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.external.InterfaceC8679c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: ne0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC19432a {
    /* renamed from: a */
    public static final InterfaceC8679c m62329a(InterfaceC8554b interfaceC8554b) {
        Intrinsics.checkNotNullParameter(interfaceC8554b, "<this>");
        Object objMo32411b = interfaceC8554b.mo32411b(Reflection.getOrCreateKotlinClass(InterfaceC8679c.class));
        if (objMo32411b != null) {
            return (InterfaceC8679c) objMo32411b;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.fusion.external.MixerController");
    }

    /* renamed from: b */
    public static final InterfaceC8679c m62330b(FusionContext fusionContext) {
        Intrinsics.checkNotNullParameter(fusionContext, "<this>");
        Object objMo32411b = fusionContext.mo32411b(Reflection.getOrCreateKotlinClass(InterfaceC8679c.class));
        if (objMo32411b != null) {
            return (InterfaceC8679c) objMo32411b;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.fusion.external.MixerController");
    }

    /* renamed from: c */
    public static final void m62331c(FusionContext fusionContext, InterfaceC8679c controller) {
        Intrinsics.checkNotNullParameter(fusionContext, "<this>");
        Intrinsics.checkNotNullParameter(controller, "controller");
        fusionContext.mo32423o(Reflection.getOrCreateKotlinClass(InterfaceC8679c.class), controller);
    }
}
