package p429nb;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.util.concurrent.TimeUnit;
import okhttp3.C19769x;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19694f;

/* renamed from: nb.b */
/* loaded from: classes4.dex */
public class C19416b {
    /* renamed from: a */
    public C19769x m62231a() {
        C19769x.a aVar = new C19769x.a();
        long jM62232b = m62232b();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.m63633g(jM62232b, timeUnit);
        aVar.m63626X(m62232b(), timeUnit);
        aVar.m63622T(m62232b(), timeUnit);
        aVar.m63638l(true);
        return aVar.m63630d();
    }

    /* renamed from: b */
    public long m62232b() {
        return 30L;
    }

    /* renamed from: c */
    public InterfaceC19693e m62233c(C19770y c19770y, InterfaceC19694f interfaceC19694f) {
        InterfaceC19693e interfaceC19693eMo62955a = m62231a().mo62955a(c19770y);
        FirebasePerfOkHttpClient.enqueue(interfaceC19693eMo62955a, interfaceC19694f);
        return interfaceC19693eMo62955a;
    }
}
