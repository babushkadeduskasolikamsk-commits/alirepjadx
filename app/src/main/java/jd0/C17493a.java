package jd0;

import android.os.SystemClock;
import id0.AbstractC15378d;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ld0.AbstractC18915a;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;
import ru.aliexpress.mobile.performance.AbstractC21011s;
import ru.aliexpress.mobile.performance.C21009q;

/* renamed from: jd0.a */
/* loaded from: classes3.dex */
public class C17493a implements InterfaceC19766u {

    /* renamed from: a */
    public final String f50571a;

    public C17493a(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.f50571a = pageName;
    }

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C19770y c19770yMo57731b = chain.mo57731b();
            C19687a0 c19687a0Mo57730a = chain.mo57730a(c19770yMo57731b);
            AbstractC21011s.m67327a().mo67293b("service_response_time", this.f50571a, CollectionsKt.listOf(new C21009q("url", AbstractC18915a.m60816b(AbstractC15378d.m53419b(c19770yMo57731b.m63666l().toString()), 0, 1, null))), SystemClock.elapsedRealtime() - jElapsedRealtime);
            return c19687a0Mo57730a;
        } catch (Exception unused) {
            return chain.mo57730a(chain.mo57731b());
        }
    }
}
