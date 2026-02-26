package ne0;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: ne0.f */
/* loaded from: classes3.dex */
public abstract class AbstractC19437f {
    /* renamed from: a */
    public static final void m62343a(FusionContext fusionContext, C19436e context) {
        Intrinsics.checkNotNullParameter(fusionContext, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        fusionContext.mo32423o(Reflection.getOrCreateKotlinClass(C19436e.class), context);
    }

    /* renamed from: b */
    public static final C19436e m62344b(InterfaceC8554b interfaceC8554b) {
        Intrinsics.checkNotNullParameter(interfaceC8554b, "<this>");
        Object objMo32411b = interfaceC8554b.mo32411b(Reflection.getOrCreateKotlinClass(C19436e.class));
        if (objMo32411b != null) {
            return (C19436e) objMo32411b;
        }
        throw new NullPointerException("null cannot be cast to non-null type ru.aliexpress.mixer.fusion.extensions.MixerContext");
    }
}
