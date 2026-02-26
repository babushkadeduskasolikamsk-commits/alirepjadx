package p298ih;

import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;

/* renamed from: ih.e */
/* loaded from: classes.dex */
public final class C15397e extends AerInterceptor {

    /* renamed from: a */
    public static final C15397e f45480a = new C15397e();

    @Override // com.aliexpress.aer.core.network.model.request.AerInterceptor, okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C19770y c19770yMo57731b = chain.mo57731b();
        String string = c19770yMo57731b.m63666l().toString();
        String strM53460c = C15393a.f45476b.m53460c(string);
        if (!Intrinsics.areEqual(string, strM53460c)) {
            c19770yMo57731b = chain.mo57731b().m63663i().m63678l(strM53460c).m63668b();
        }
        return chain.mo57730a(c19770yMo57731b);
    }
}
