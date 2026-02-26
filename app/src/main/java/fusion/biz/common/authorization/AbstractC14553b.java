package fusion.biz.common.authorization;

import com.fusion.InterfaceC8554b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: fusion.biz.common.authorization.b */
/* loaded from: classes4.dex */
public abstract class AbstractC14553b {
    /* renamed from: a */
    public static final InterfaceC14552a m51123a(InterfaceC8554b interfaceC8554b) {
        Intrinsics.checkNotNullParameter(interfaceC8554b, "<this>");
        Object objMo32426r = interfaceC8554b.mo32426r(Reflection.getOrCreateKotlinClass(InterfaceC14552a.class));
        InterfaceC14552a interfaceC14552a = objMo32426r != null ? (InterfaceC14552a) objMo32426r : null;
        if (interfaceC14552a != null) {
            return interfaceC14552a;
        }
        Object objMo32425q = interfaceC8554b.mo32425q("authorization-service");
        if (objMo32425q instanceof InterfaceC14552a) {
            return (InterfaceC14552a) objMo32425q;
        }
        return null;
    }
}
