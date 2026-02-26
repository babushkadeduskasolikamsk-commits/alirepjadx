package kotlinx.serialization.json.internal;

import java.util.Set;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import ra0.AbstractC20722a;
import sa0.InterfaceC21492f;
import va0.AbstractC22454i;

/* renamed from: kotlinx.serialization.json.internal.q0 */
/* loaded from: classes6.dex */
public abstract class AbstractC18702q0 {

    /* renamed from: a */
    public static final Set f54262a = SetsKt.setOf((Object[]) new InterfaceC21492f[]{AbstractC20722a.m66312w(UInt.INSTANCE).getDescriptor(), AbstractC20722a.m66313x(ULong.INSTANCE).getDescriptor(), AbstractC20722a.m66311v(UByte.INSTANCE).getDescriptor(), AbstractC20722a.m66314y(UShort.INSTANCE).getDescriptor()});

    /* renamed from: a */
    public static final boolean m60228a(InterfaceC21492f interfaceC21492f) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        return interfaceC21492f.isInline() && Intrinsics.areEqual(interfaceC21492f, AbstractC22454i.m71711n());
    }

    /* renamed from: b */
    public static final boolean m60229b(InterfaceC21492f interfaceC21492f) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        return interfaceC21492f.isInline() && f54262a.contains(interfaceC21492f);
    }
}
