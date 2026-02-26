package fo;

import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import com.aliexpress.aer.core.network.shared.interceptors.common.C5206e;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19766u;

/* renamed from: fo.l */
/* loaded from: classes4.dex */
public final class C14530l extends AerInterceptor {

    /* renamed from: a */
    public static final C14530l f42920a = new C14530l();

    @Override // com.aliexpress.aer.core.network.model.request.AerInterceptor, okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Pair pairM21244d = C5206e.f18077a.m21244d();
        return chain.mo57730a(chain.mo57731b().m63663i().m63671e((String) pairM21244d.component1(), ((String) pairM21244d.component2()) + "-wv").m63668b());
    }
}
