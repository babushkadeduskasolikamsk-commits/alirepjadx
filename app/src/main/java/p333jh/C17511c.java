package p333jh;

import com.aliexpress.aer.core.network.shared.interceptors.common.C5206e;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19766u;

/* renamed from: jh.c */
/* loaded from: classes.dex */
public final class C17511c implements InterfaceC19766u {
    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C5206e c5206e = C5206e.f18077a;
        String str = (String) c5206e.m21244d().getFirst();
        return chain.mo57730a(chain.mo57731b().m63663i().m63675i(str).m63667a(str, (String) c5206e.m21244d().getSecond()).m63668b());
    }
}
