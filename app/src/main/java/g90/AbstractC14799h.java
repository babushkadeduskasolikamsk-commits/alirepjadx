package g90;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: g90.h */
/* loaded from: classes3.dex */
public abstract class AbstractC14799h {
    /* renamed from: a */
    public static final InterfaceC14798g m51972a(InterfaceC8554b interfaceC8554b) {
        Intrinsics.checkNotNullParameter(interfaceC8554b, "<this>");
        Object objMo32426r = interfaceC8554b.mo32426r(Reflection.getOrCreateKotlinClass(InterfaceC14798g.class));
        if (objMo32426r != null) {
            return (InterfaceC14798g) objMo32426r;
        }
        return null;
    }

    /* renamed from: b */
    public static final void m51973b(FusionContext fusionContext, InterfaceC14798g provider) {
        Intrinsics.checkNotNullParameter(fusionContext, "<this>");
        Intrinsics.checkNotNullParameter(provider, "provider");
        fusionContext.mo32423o(Reflection.getOrCreateKotlinClass(InterfaceC14798g.class), provider);
    }
}
