package a80;

import com.yandex.pay.core.network.common.Header;
import com.yandex.pay.core.network.models.trust.ServiceToken;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19766u;

/* renamed from: a80.a */
/* loaded from: classes4.dex */
public final class C0151a implements InterfaceC19766u {

    /* renamed from: a */
    public final ServiceToken f323a;

    public C0151a(ServiceToken serviceToken) {
        Intrinsics.checkNotNullParameter(serviceToken, "serviceToken");
        this.f323a = serviceToken;
    }

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return chain.mo57730a(chain.mo57731b().m63663i().m63667a(Header.ServiceToken.getValue(), this.f323a.getValue()).m63668b());
    }
}
