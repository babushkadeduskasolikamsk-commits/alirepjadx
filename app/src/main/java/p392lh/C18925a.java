package p392lh;

import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import jd0.C17493a;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19766u;

/* renamed from: lh.a */
/* loaded from: classes.dex */
public final class C18925a extends AerInterceptor {

    /* renamed from: a */
    public static final C18925a f55260a = new C18925a();

    /* renamed from: b */
    public static final C17493a f55261b = new C17493a("network_service");

    @Override // com.aliexpress.aer.core.network.model.request.AerInterceptor, okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return f55261b.intercept(chain);
    }
}
