package bd;

import android.webkit.WebSettings;
import com.aliexpress.aer.core.network.shared.interceptors.common.C5206e;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;

/* renamed from: bd.b */
/* loaded from: classes.dex */
public final class C3351b implements InterfaceC19766u {
    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        String str = (String) C5206e.f18077a.m21244d().getFirst();
        String defaultUserAgent = WebSettings.getDefaultUserAgent(AbstractC8160a.m30717b());
        C19770y.a aVarM63675i = chain.mo57731b().m63663i().m63675i(str);
        Intrinsics.checkNotNull(defaultUserAgent);
        return chain.mo57730a(aVarM63675i.m63667a(str, defaultUserAgent).m63668b());
    }
}
