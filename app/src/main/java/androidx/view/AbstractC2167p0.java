package androidx.view;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;

/* renamed from: androidx.lifecycle.p0 */
/* loaded from: classes.dex */
public abstract class AbstractC2167p0 {
    /* renamed from: a */
    public static final InterfaceC18448n0 m10401a(AbstractC2165o0 abstractC2165o0) throws IOException {
        Intrinsics.checkNotNullParameter(abstractC2165o0, "<this>");
        InterfaceC18448n0 interfaceC18448n0 = (InterfaceC18448n0) abstractC2165o0.m10399O("androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY");
        if (interfaceC18448n0 != null) {
            return interfaceC18448n0;
        }
        Object objM10400Q = abstractC2165o0.m10400Q("androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY", new C2144e(AbstractC18450n2.m59144b(null, 1, null).plus(C18527z0.m59438c().mo57683w0())));
        Intrinsics.checkNotNullExpressionValue(objM10400Q, "setTagIfAbsent(\n        …Main.immediate)\n        )");
        return (InterfaceC18448n0) objM10400Q;
    }
}
