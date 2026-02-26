package ua0;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import sa0.InterfaceC21492f;

/* renamed from: ua0.m1 */
/* loaded from: classes3.dex */
public abstract class AbstractC22138m1 extends AbstractC22192y2 {
    /* renamed from: e0 */
    public abstract String mo60074e0(String str, String str2);

    /* renamed from: f0 */
    public String mo60154f0(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return descriptor.mo68983e(i11);
    }

    @Override // ua0.AbstractC22192y2
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public final String mo70583Z(InterfaceC21492f interfaceC21492f, int i11) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        return m70585h0(mo60154f0(interfaceC21492f, i11));
    }

    /* renamed from: h0 */
    public final String m70585h0(String nestedName) {
        Intrinsics.checkNotNullParameter(nestedName, "nestedName");
        String str = (String) m70690Y();
        if (str == null) {
            str = "";
        }
        return mo60074e0(str, nestedName);
    }

    /* renamed from: i0 */
    public final String m70586i0() {
        return m70691a0().isEmpty() ? "$" : CollectionsKt.joinToString$default(m70691a0(), ".", "$.", null, 0, null, null, 60, null);
    }
}
