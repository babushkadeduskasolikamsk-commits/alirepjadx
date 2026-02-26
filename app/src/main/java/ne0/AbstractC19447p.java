package ne0;

import com.fusion.FusionContext;
import ke0.C17757b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import ru.aliexpress.mixer.experimental.InterfaceC20930h;
import ru.aliexpress.mixer.experimental.InterfaceC20933k;

/* renamed from: ne0.p */
/* loaded from: classes6.dex */
public abstract class AbstractC19447p {
    /* renamed from: a */
    public static final FusionContext m62371a(InterfaceC19446o interfaceC19446o, InterfaceC20933k key) {
        Intrinsics.checkNotNullParameter(interfaceC19446o, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC20930h interfaceC20930hMo62370a = interfaceC19446o.mo62370a(key);
        C17757b c17757b = interfaceC20930hMo62370a instanceof C17757b ? (C17757b) interfaceC20930hMo62370a : null;
        if (c17757b == null) {
            return null;
        }
        return c17757b.m57792f();
    }

    /* renamed from: b */
    public static final void m62372b(FusionContext fusionContext, InterfaceC19446o provider) {
        Intrinsics.checkNotNullParameter(fusionContext, "<this>");
        Intrinsics.checkNotNullParameter(provider, "provider");
        fusionContext.mo32423o(Reflection.getOrCreateKotlinClass(InterfaceC19446o.class), provider);
    }

    /* renamed from: c */
    public static final InterfaceC19446o m62373c(FusionContext fusionContext) {
        Intrinsics.checkNotNullParameter(fusionContext, "<this>");
        Object objMo32411b = fusionContext.mo32411b(Reflection.getOrCreateKotlinClass(InterfaceC19446o.class));
        if (objMo32411b != null) {
            return (InterfaceC19446o) objMo32411b;
        }
        throw new NullPointerException("null cannot be cast to non-null type ru.aliexpress.mixer.fusion.extensions.WidgetControllerProvider");
    }
}
