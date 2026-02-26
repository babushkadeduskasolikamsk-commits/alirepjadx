package p251gz;

/* renamed from: gz.b */
/* loaded from: classes.dex */
public abstract class AbstractC14979b {
    /* renamed from: a */
    public static Object m52389a(int i11, Object obj, InterfaceC14978a interfaceC14978a, InterfaceC14980c interfaceC14980c) {
        Object objApply;
        if (i11 < 1) {
            return interfaceC14978a.apply(obj);
        }
        do {
            objApply = interfaceC14978a.apply(obj);
            obj = interfaceC14980c.mo52390a(obj, objApply);
            if (obj == null) {
                break;
            }
            i11--;
        } while (i11 >= 1);
        return objApply;
    }
}
