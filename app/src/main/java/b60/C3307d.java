package b60;

import com.twitter.sdk.android.core.Session;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterAuthToken;
import com.twitter.sdk.android.core.internal.oauth.C13037a;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.C19728r;
import okhttp3.C19730t;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;

/* renamed from: b60.d */
/* loaded from: classes5.dex */
public class C3307d implements InterfaceC19766u {

    /* renamed from: a */
    public final Session f11737a;

    /* renamed from: b */
    public final TwitterAuthConfig f11738b;

    public C3307d(Session session, TwitterAuthConfig twitterAuthConfig) {
        this.f11737a = session;
        this.f11738b = twitterAuthConfig;
    }

    /* renamed from: a */
    public String m14973a(C19770y c19770y) {
        return new C13037a().m46752a(this.f11738b, (TwitterAuthToken) this.f11737a.m46650a(), null, c19770y.m63662h(), c19770y.m63666l().toString(), m14974b(c19770y));
    }

    /* renamed from: b */
    public Map m14974b(C19770y c19770y) {
        HashMap map = new HashMap();
        if ("POST".equals(c19770y.m63662h().toUpperCase(Locale.US))) {
            AbstractC19771z abstractC19771zM63655a = c19770y.m63655a();
            if (abstractC19771zM63655a instanceof C19728r) {
                C19728r c19728r = (C19728r) abstractC19771zM63655a;
                for (int i11 = 0; i11 < c19728r.m63255c(); i11++) {
                    map.put(c19728r.m63253a(i11), c19728r.m63256d(i11));
                }
            }
        }
        return map;
    }

    /* renamed from: c */
    public C19730t m14975c(C19730t c19730t) {
        C19730t.a aVarM63334s = c19730t.m63300k().m63334s(null);
        int iM63307s = c19730t.m63307s();
        for (int i11 = 0; i11 < iM63307s; i11++) {
            aVarM63334s.m63317b(AbstractC3309f.m14983c(c19730t.m63305q(i11)), AbstractC3309f.m14983c(c19730t.m63306r(i11)));
        }
        return aVarM63334s.m63321f();
    }

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a aVar) {
        C19770y c19770yMo57731b = aVar.mo57731b();
        C19770y c19770yM63668b = c19770yMo57731b.m63663i().m63679m(m14975c(c19770yMo57731b.m63666l())).m63668b();
        return aVar.mo57730a(c19770yM63668b.m63663i().m63671e("Authorization", m14973a(c19770yM63668b)).m63668b());
    }
}
