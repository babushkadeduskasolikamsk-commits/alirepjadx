package fusion.biz.common;

import com.fusion.InterfaceC8554b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: fusion.biz.common.b */
/* loaded from: classes4.dex */
public abstract class AbstractC14556b {
    /* renamed from: a */
    public static final InterfaceC14551a m51125a(InterfaceC8554b interfaceC8554b) {
        Intrinsics.checkNotNullParameter(interfaceC8554b, "<this>");
        Object objMo32426r = interfaceC8554b.mo32426r(Reflection.getOrCreateKotlinClass(InterfaceC14551a.class));
        InterfaceC14551a interfaceC14551a = objMo32426r != null ? (InterfaceC14551a) objMo32426r : null;
        if (interfaceC14551a != null) {
            return interfaceC14551a;
        }
        Object objMo32425q = interfaceC8554b.mo32425q("clipboard-service");
        if (objMo32425q instanceof InterfaceC14551a) {
            return (InterfaceC14551a) objMo32425q;
        }
        return null;
    }
}
