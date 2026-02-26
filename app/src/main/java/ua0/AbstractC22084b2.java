package ua0;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.MissingFieldException;
import sa0.InterfaceC21492f;

/* renamed from: ua0.b2 */
/* loaded from: classes6.dex */
public abstract class AbstractC22084b2 {
    /* renamed from: a */
    public static final void m70440a(int i11, int i12, InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i13 = (~i11) & i12;
        for (int i14 = 0; i14 < 32; i14++) {
            if ((i13 & 1) != 0) {
                arrayList.add(descriptor.mo68983e(i14));
            }
            i13 >>>= 1;
        }
        throw new MissingFieldException(arrayList, descriptor.mo68986h());
    }
}
