package ua0;

import kotlin.jvm.internal.Intrinsics;
import sa0.InterfaceC21492f;

/* renamed from: ua0.n1 */
/* loaded from: classes3.dex */
public abstract class AbstractC22143n1 extends AbstractC22196z2 {
    /* renamed from: Z */
    public abstract String mo60111Z(String str, String str2);

    /* renamed from: a0 */
    public abstract String mo60113a0(InterfaceC21492f interfaceC21492f, int i11);

    @Override // ua0.AbstractC22196z2
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final String mo70591W(InterfaceC21492f interfaceC21492f, int i11) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        return m70593c0(mo60113a0(interfaceC21492f, i11));
    }

    /* renamed from: c0 */
    public final String m70593c0(String nestedName) {
        Intrinsics.checkNotNullParameter(nestedName, "nestedName");
        String str = (String) m70717V();
        if (str == null) {
            str = "";
        }
        return mo60111Z(str, nestedName);
    }
}
