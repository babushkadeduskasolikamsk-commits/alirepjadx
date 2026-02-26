package rf0;

import hh0.AbstractC15131a;
import ih0.InterfaceC15398a;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import ru.mail.libverify.p568c.InterfaceC21117b;
import ru.mail.libverify.p570f.C21126c;
import ru.mail.libverify.p588t.InterfaceC21267y;

/* renamed from: rf0.a */
/* loaded from: classes6.dex */
public final class C20805a {

    /* renamed from: a */
    public final InterfaceC21267y f61565a;

    /* renamed from: b */
    public final InterfaceC20806b f61566b;

    /* renamed from: c */
    public final Object f61567c = new Object();

    /* renamed from: d */
    public final Runnable f61568d = new a();

    /* renamed from: e */
    public final InterfaceC15398a f61569e;

    /* renamed from: f */
    public Future f61570f;

    /* renamed from: rf0.a$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            C20805a.this.m66645b();
        }
    }

    public C20805a(InterfaceC21267y interfaceC21267y, InterfaceC20806b interfaceC20806b, InterfaceC21117b interfaceC21117b) {
        this.f61565a = interfaceC21267y;
        this.f61566b = interfaceC20806b;
        this.f61569e = interfaceC21117b.mo67724b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0266, code lost:
    
        if (r13 == null) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x02fb, code lost:
    
        if (r13 != null) goto L160;
     */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0298 A[Catch: all -> 0x0135, TryCatch #14 {all -> 0x0135, blocks: (B:63:0x0127, B:86:0x0168, B:102:0x018f, B:104:0x0195, B:105:0x01ab, B:158:0x0261, B:165:0x0278, B:168:0x027e, B:161:0x026c, B:172:0x028a, B:174:0x0290, B:177:0x0298, B:179:0x029c, B:181:0x02a6, B:182:0x02c6, B:183:0x02dd, B:185:0x02e1, B:197:0x02f6, B:108:0x01c3), top: B:233:0x0127 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x030a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0290 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0286 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0286 A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m66645b() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 861
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rf0.C20805a.m66645b():void");
    }

    /* renamed from: c */
    public final boolean m66646c(int i11) {
        if (!((C21126c.b) this.f61566b).m67888h()) {
            AbstractC15131a.m52853b("FetcherExecutor", "fetcher start not allowed");
            return false;
        }
        if (i11 >= 20) {
            AbstractC15131a.m52853b("FetcherExecutor", "fetcher request max attempts reached");
            return false;
        }
        boolean zMo66651b = ((C21126c.b) this.f61566b).m67881a().mo66651b();
        if (!zMo66651b) {
            long j11 = i11;
            long jM67884d = (500 * j11 * j11) + ((C21126c.b) this.f61566b).m67884d();
            AbstractC15131a.m52855d("FetcherExecutor", "wait timeout %d on attempt (%d)", Long.valueOf(jM67884d), Integer.valueOf(i11));
            if (jM67884d < 0) {
                AbstractC15131a.m52857f("FetcherExecutor", "fetcher timeout check failed");
                return false;
            }
            if (jM67884d != 0) {
                synchronized (this.f61567c) {
                    try {
                        try {
                            this.f61567c.wait(jM67884d);
                        } catch (InterruptedException e11) {
                            AbstractC15131a.m52857f("FetcherExecutor", "fetcher thread was interrupted");
                            throw e11;
                        }
                    } finally {
                    }
                }
            }
        }
        if (!((C21126c.b) this.f61566b).m67888h()) {
            AbstractC15131a.m52853b("FetcherExecutor", "fetcher start blocked");
            return false;
        }
        if (!this.f61565a.getNetwork().mo52150c()) {
            AbstractC15131a.m52853b("FetcherExecutor", "fetcher start blocked, no network");
            return false;
        }
        if (zMo66651b || !this.f61565a.isLowBattery()) {
            return true;
        }
        AbstractC15131a.m52853b("FetcherExecutor", "fetcher start blocked, low battery");
        return false;
    }

    /* renamed from: d */
    public final void m66647d() throws ExecutionException, InterruptedException {
        Future future = this.f61570f;
        if (future != null) {
            future.cancel(true);
            try {
                this.f61570f.get();
            } catch (Exception unused) {
                AbstractC15131a.m52853b("FetcherExecutor", "fetcher thread stopped");
            }
            this.f61570f = null;
        }
        m66648e();
    }

    /* renamed from: e */
    public final void m66648e() {
        AbstractC15131a.m52855d("FetcherExecutor", "fetcher thread start requested, future %s", this.f61570f);
        if (this.f61570f == null) {
            this.f61570f = ((C21126c.b) this.f61566b).m67881a().mo66650a().submit(this.f61568d);
        }
    }

    /* renamed from: f */
    public final void m66649f() throws ExecutionException, InterruptedException {
        AbstractC15131a.m52855d("FetcherExecutor", "fetcher thread stop requested, future %s", this.f61570f);
        Future future = this.f61570f;
        if (future != null) {
            future.cancel(true);
            try {
                this.f61570f.get();
            } catch (Exception unused) {
                AbstractC15131a.m52853b("FetcherExecutor", "fetcher thread stopped");
            }
            this.f61570f = null;
        }
    }
}
