package bd;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19766u;

/* renamed from: bd.d */
/* loaded from: classes.dex */
public final class C3353d implements InterfaceC19766u {

    /* renamed from: a */
    public static final a f11879a = new a(null);

    /* renamed from: bd.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return chain.mo57730a(chain.mo57731b().m63663i().m63675i("User-Agent").m63667a("User-Agent", chain.mo57731b().m63660f().m63262b("User-Agent") + "-wv").m63668b());
    }
}
