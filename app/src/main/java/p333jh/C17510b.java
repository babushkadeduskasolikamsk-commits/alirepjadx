package p333jh;

import com.aliexpress.aer.core.network.shared.interceptors.old.auth.C5223a;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19766u;

/* renamed from: jh.b */
/* loaded from: classes.dex */
public final class C17510b implements InterfaceC19766u {
    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return chain.mo57730a(C5223a.f18108c.m21317a(chain.mo57731b().m63663i()).m63668b());
    }
}
