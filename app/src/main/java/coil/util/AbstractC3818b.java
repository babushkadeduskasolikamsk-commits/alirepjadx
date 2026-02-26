package coil.util;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.C18451o;
import okhttp3.InterfaceC19693e;

/* renamed from: coil.util.b */
/* loaded from: classes3.dex */
public abstract class AbstractC3818b {
    /* renamed from: a */
    public static final Object m16511a(InterfaceC19693e interfaceC19693e, Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        C3827k c3827k = new C3827k(interfaceC19693e, c18451o);
        FirebasePerfOkHttpClient.enqueue(interfaceC19693e, c3827k);
        c18451o.mo59129l(c3827k);
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }
}
