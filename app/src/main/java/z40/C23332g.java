package z40;

import c50.C3613k;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import okhttp3.C19687a0;
import okhttp3.C19730t;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19694f;
import x40.C22913g;

/* renamed from: z40.g */
/* loaded from: classes.dex */
public class C23332g implements InterfaceC19694f {

    /* renamed from: a */
    public final InterfaceC19694f f69451a;

    /* renamed from: b */
    public final C22913g f69452b;

    /* renamed from: c */
    public final Timer f69453c;

    /* renamed from: d */
    public final long f69454d;

    public C23332g(InterfaceC19694f interfaceC19694f, C3613k c3613k, Timer timer, long j11) {
        this.f69451a = interfaceC19694f;
        this.f69452b = C22913g.m72571c(c3613k);
        this.f69454d = j11;
        this.f69453c = timer;
    }

    @Override // okhttp3.InterfaceC19694f
    /* renamed from: a */
    public void mo15947a(InterfaceC19693e interfaceC19693e, IOException iOException) {
        C19770y c19770yMo62953b = interfaceC19693e.mo62953b();
        if (c19770yMo62953b != null) {
            C19730t c19730tM63666l = c19770yMo62953b.m63666l();
            if (c19730tM63666l != null) {
                this.f69452b.m72589w(c19730tM63666l.m63312x().toString());
            }
            if (c19770yMo62953b.m63662h() != null) {
                this.f69452b.m72579j(c19770yMo62953b.m63662h());
            }
        }
        this.f69452b.m72583n(this.f69454d);
        this.f69452b.m72587u(this.f69453c.m43861c());
        AbstractC23333h.m73855d(this.f69452b);
        this.f69451a.mo15947a(interfaceC19693e, iOException);
    }

    @Override // okhttp3.InterfaceC19694f
    /* renamed from: b */
    public void mo15948b(InterfaceC19693e interfaceC19693e, C19687a0 c19687a0) {
        FirebasePerfOkHttpClient.m43836a(c19687a0, this.f69452b, this.f69454d, this.f69453c.m43861c());
        this.f69451a.mo15948b(interfaceC19693e, c19687a0);
    }
}
