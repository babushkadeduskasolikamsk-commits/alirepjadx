package p673vb;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.util.concurrent.TimeUnit;
import okhttp3.C19769x;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;

/* renamed from: vb.c */
/* loaded from: classes4.dex */
public abstract class AbstractC22474c {

    /* renamed from: a */
    public static C19769x f66799a;

    static {
        C19769x.a aVar = new C19769x.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.m63633g(30L, timeUnit);
        aVar.m63626X(30L, timeUnit);
        aVar.m63622T(30L, timeUnit);
        aVar.m63638l(true);
        f66799a = aVar.m63630d();
    }

    /* renamed from: a */
    public static InterfaceC19693e m71750a(C19770y c19770y, C22472a c22472a) {
        InterfaceC19693e interfaceC19693eMo62955a = f66799a.mo62955a(c19770y);
        FirebasePerfOkHttpClient.enqueue(interfaceC19693eMo62955a, c22472a);
        return interfaceC19693eMo62955a;
    }
}
