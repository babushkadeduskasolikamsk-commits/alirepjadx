package bd;

import com.alibaba.aliexpress.gundam.ocean.header.SetCookieHeaderUtil;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.C19730t;
import okhttp3.InterfaceC19766u;

/* renamed from: bd.c */
/* loaded from: classes.dex */
public final class C3352c implements InterfaceC19766u {
    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C19730t c19730tM63666l = chain.call().mo62953b().m63666l();
        C19687a0 c19687a0Mo57730a = chain.mo57730a(chain.mo57731b());
        try {
            Result.Companion companion = Result.INSTANCE;
            for (Pair pair : c19687a0Mo57730a.m62868n()) {
                SetCookieHeaderUtil.f13868a.m17077c((String) pair.getFirst(), (String) pair.getSecond(), c19730tM63666l.toString());
            }
            Result.m74317constructorimpl(Unit.INSTANCE);
            return c19687a0Mo57730a;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
            return c19687a0Mo57730a;
        }
    }
}
