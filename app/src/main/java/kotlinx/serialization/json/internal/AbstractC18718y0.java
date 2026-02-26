package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.modules.AbstractC18721b;
import sa0.AbstractC21488b;
import sa0.AbstractC21490d;
import sa0.AbstractC21491e;
import sa0.AbstractC21500n;
import sa0.AbstractC21501o;
import sa0.InterfaceC21492f;
import va0.AbstractC22443a;

/* renamed from: kotlinx.serialization.json.internal.y0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18718y0 {
    /* renamed from: a */
    public static final InterfaceC21492f m60262a(InterfaceC21492f interfaceC21492f, AbstractC18721b module) {
        InterfaceC21492f interfaceC21492fM60262a;
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        Intrinsics.checkNotNullParameter(module, "module");
        if (!Intrinsics.areEqual(interfaceC21492f.getKind(), AbstractC21500n.a.f63755a)) {
            return interfaceC21492f.isInline() ? m60262a(interfaceC21492f.mo68985g(0), module) : interfaceC21492f;
        }
        InterfaceC21492f interfaceC21492fM68977b = AbstractC21488b.m68977b(module, interfaceC21492f);
        return (interfaceC21492fM68977b == null || (interfaceC21492fM60262a = m60262a(interfaceC21492fM68977b, module)) == null) ? interfaceC21492f : interfaceC21492fM60262a;
    }

    /* renamed from: b */
    public static final WriteMode m60263b(AbstractC22443a abstractC22443a, InterfaceC21492f desc) {
        Intrinsics.checkNotNullParameter(abstractC22443a, "<this>");
        Intrinsics.checkNotNullParameter(desc, "desc");
        AbstractC21500n kind = desc.getKind();
        if (kind instanceof AbstractC21490d) {
            return WriteMode.POLY_OBJ;
        }
        if (Intrinsics.areEqual(kind, AbstractC21501o.b.f63758a)) {
            return WriteMode.LIST;
        }
        if (!Intrinsics.areEqual(kind, AbstractC21501o.c.f63759a)) {
            return WriteMode.OBJ;
        }
        InterfaceC21492f interfaceC21492fM60262a = m60262a(desc.mo68985g(0), abstractC22443a.mo65355a());
        AbstractC21500n kind2 = interfaceC21492fM60262a.getKind();
        if ((kind2 instanceof AbstractC21491e) || Intrinsics.areEqual(kind2, AbstractC21500n.b.f63756a)) {
            return WriteMode.MAP;
        }
        if (abstractC22443a.m71659f().m71679c()) {
            return WriteMode.LIST;
        }
        throw AbstractC18717y.m60252d(interfaceC21492fM60262a);
    }
}
