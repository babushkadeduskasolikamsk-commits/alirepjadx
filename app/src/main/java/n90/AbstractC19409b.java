package n90;

import com.fusion.InterfaceC8554b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: n90.b */
/* loaded from: classes4.dex */
public abstract class AbstractC19409b {
    /* renamed from: a */
    public static final InterfaceC19408a m62195a(InterfaceC8554b interfaceC8554b) {
        Intrinsics.checkNotNullParameter(interfaceC8554b, "<this>");
        Object objMo32426r = interfaceC8554b.mo32426r(Reflection.getOrCreateKotlinClass(InterfaceC19408a.class));
        InterfaceC19408a interfaceC19408a = objMo32426r != null ? (InterfaceC19408a) objMo32426r : null;
        if (interfaceC19408a != null) {
            return interfaceC19408a;
        }
        Object objMo32425q = interfaceC8554b.mo32425q("product-card-actions");
        if (objMo32425q instanceof InterfaceC19408a) {
            return (InterfaceC19408a) objMo32425q;
        }
        return null;
    }
}
