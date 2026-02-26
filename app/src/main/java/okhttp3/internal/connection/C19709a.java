package okhttp3.internal.connection;

import kc0.C17736g;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19766u;

/* renamed from: okhttp3.internal.connection.a */
/* loaded from: classes3.dex */
public final class C19709a implements InterfaceC19766u {

    /* renamed from: a */
    public static final C19709a f58023a = new C19709a();

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C17736g c17736g = (C17736g) chain;
        return C17736g.m57729e(c17736g, 0, c17736g.m57734f().m63139v(c17736g), null, 0, 0, 0, 61, null).mo57730a(c17736g.m57738j());
    }
}
