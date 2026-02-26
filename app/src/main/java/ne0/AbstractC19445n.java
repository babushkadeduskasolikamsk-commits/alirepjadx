package ne0;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: ne0.n */
/* loaded from: classes3.dex */
public abstract class AbstractC19445n {
    /* renamed from: a */
    public static final void m62368a(FusionContext fusionContext, C19444m context) {
        Intrinsics.checkNotNullParameter(fusionContext, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        fusionContext.mo32423o(Reflection.getOrCreateKotlinClass(C19444m.class), context);
    }

    /* renamed from: b */
    public static final C19444m m62369b(InterfaceC8554b interfaceC8554b) {
        Intrinsics.checkNotNullParameter(interfaceC8554b, "<this>");
        Object objMo32411b = interfaceC8554b.mo32411b(Reflection.getOrCreateKotlinClass(C19444m.class));
        if (objMo32411b != null) {
            return (C19444m) objMo32411b;
        }
        throw new NullPointerException("null cannot be cast to non-null type ru.aliexpress.mixer.fusion.extensions.TemplateContext");
    }
}
