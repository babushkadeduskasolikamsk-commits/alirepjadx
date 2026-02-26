package ua0;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import sa0.AbstractC21496j;
import sa0.AbstractC21500n;
import sa0.InterfaceC21492f;

/* renamed from: ua0.h2 */
/* loaded from: classes3.dex */
public abstract class AbstractC22114h2 {
    /* renamed from: a */
    public static final int m70524a(InterfaceC21492f interfaceC21492f, InterfaceC21492f[] typeParams) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        int iHashCode = (interfaceC21492f.mo68986h().hashCode() * 31) + Arrays.hashCode(typeParams);
        Iterable iterableM68997a = AbstractC21496j.m68997a(interfaceC21492f);
        Iterator it = iterableM68997a.iterator();
        int iHashCode2 = 1;
        int i11 = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i12 = i11 * 31;
            String strMo68986h = ((InterfaceC21492f) it.next()).mo68986h();
            if (strMo68986h != null) {
                iHashCode3 = strMo68986h.hashCode();
            }
            i11 = i12 + iHashCode3;
        }
        Iterator it2 = iterableM68997a.iterator();
        while (it2.hasNext()) {
            int i13 = iHashCode2 * 31;
            AbstractC21500n kind = ((InterfaceC21492f) it2.next()).getKind();
            iHashCode2 = i13 + (kind != null ? kind.hashCode() : 0);
        }
        return (((iHashCode * 31) + i11) * 31) + iHashCode2;
    }
}
