package p742xe;

import android.app.Application;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.core.analytics.aer.AbstractC4733g;
import com.aliexpress.aer.core.analytics.aer.C4735i;
import com.aliexpress.aer.core.analytics.aer.C4739m;
import com.aliexpress.aer.core.analytics.network.aer.debug.AerAnalyticsConsoleSender;
import com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository;
import com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository;
import com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: xe.a */
/* loaded from: classes.dex */
public final class C22978a {

    /* renamed from: a */
    public static final C22978a f68245a = new C22978a();

    /* renamed from: a */
    public static final void m72830a(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        C22978a c22978a = f68245a;
        c22978a.m72831b(application);
        c22978a.m72832c(application);
        c22978a.m72833d(application);
        AerAnalyticsConsoleSender.m19985k();
    }

    /* renamed from: b */
    public final void m72831b(Application application) {
        C4735i.m19779d(application, AbstractC4733g.a.f17057b, new AerTrackerRepository(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0));
    }

    /* renamed from: c */
    public final void m72832c(Application application) {
        C4735i.m19779d(application, AbstractC4733g.b.f17058b, new MonetizationTrackerNetworkRepository(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0));
    }

    /* renamed from: d */
    public final void m72833d(Application application) {
        C4735i.m19779d(application, AbstractC4733g.c.f17059b, new TemporaryPushTrackerRepository(C4603d.f16735t.m19293p(), C4739m.f17068a));
    }
}
