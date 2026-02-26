package ca0;

import com.fusion.InterfaceC8554b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: ca0.c */
/* loaded from: classes4.dex */
public abstract class AbstractC3639c {
    /* renamed from: a */
    public static final InterfaceC3638b m15835a(InterfaceC8554b interfaceC8554b) {
        Intrinsics.checkNotNullParameter(interfaceC8554b, "<this>");
        Object objMo32426r = interfaceC8554b.mo32426r(Reflection.getOrCreateKotlinClass(InterfaceC3638b.class));
        InterfaceC3638b interfaceC3638b = objMo32426r != null ? (InterfaceC3638b) objMo32426r : null;
        if (interfaceC3638b != null) {
            return interfaceC3638b;
        }
        Object objMo32425q = interfaceC8554b.mo32425q("toast-manager");
        if (objMo32425q instanceof InterfaceC3638b) {
            return (InterfaceC3638b) objMo32425q;
        }
        return null;
    }
}
